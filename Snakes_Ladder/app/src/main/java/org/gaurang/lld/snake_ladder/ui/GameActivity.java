package org.gaurang.lld.snake_ladder.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import org.gaurang.lld.snake_ladder.Entity.Board;
import org.gaurang.lld.snake_ladder.Entity.Dice;
import org.gaurang.lld.snake_ladder.Entity.Player;
import org.gaurang.lld.snake_ladder.R;

import java.util.ArrayList;
import java.util.List;

public class GameActivity extends AppCompatActivity {

    private BoardView boardView;
    private DiceView diceView;
    private MaterialButton rollDiceButton;
    private TextView currentTurnTextView;
    private TextView player1InfoTextView;
    private TextView player2InfoTextView;

    private Board board;
    private List<Player> players;
    private Dice dice;
    private int currentPlayerIndex = 0;
    private boolean isProcessingTurn = false;
    private Handler handler;
    
    // For tracking consecutive 6s rule
    private int consecutiveSixes = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        handler = new Handler(Looper.getMainLooper());

        // Initialize views
        boardView = findViewById(R.id.boardView);
        diceView = findViewById(R.id.diceView);
        rollDiceButton = findViewById(R.id.rollDiceButton);
        currentTurnTextView = findViewById(R.id.currentTurnTextView);
        player1InfoTextView = findViewById(R.id.player1InfoTextView);
        player2InfoTextView = findViewById(R.id.player2InfoTextView);

        // Get players from intent
        ArrayList<Player> playerList = getIntent().getParcelableArrayListExtra("players");
        if (playerList == null || playerList.size() < 2) {
            finish();
            return;
        }

        // Initialize game
        board = new Board(100);
        board.setPlayers(playerList);
        players = board.getPlayers();
        dice = new Dice(6);

        boardView.setBoard(board);
        updateUI();

        // Set up dice click
        diceView.setOnClickListener(v -> rollDice());
        rollDiceButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        if (isProcessingTurn || diceView.isRolling() || boardView.isAnimating()) {
            return;
        }

        isProcessingTurn = true;
        rollDiceButton.setEnabled(false);

        // Animate button press
        animateButtonPress(rollDiceButton);

        Player currentPlayer = players.get(currentPlayerIndex);
        int diceValue = dice.getValue();

        // Roll the dice with animation
        diceView.rollDice(diceValue, value -> {
            // Wait a bit after dice roll completes
            handler.postDelayed(() -> processPlayerMove(currentPlayer, value), 300);
        });
    }

    private void processPlayerMove(Player player, int diceValue) {
        // Check for three consecutive 6s rule
        if (diceValue == 6) {
            consecutiveSixes++;
            if (consecutiveSixes == 3) {
                // Three 6s in a row - void the turn!
                Toast.makeText(this, "⚠️ Three 6s in a row! " + player.getName() + 
                        "'s turn is voided!", Toast.LENGTH_LONG).show();
                consecutiveSixes = 0; // Reset counter
                
                handler.postDelayed(() -> {
                    nextTurn();
                }, 2000);
                return;
            }
        } else {
            consecutiveSixes = 0; // Reset if not a 6
        }
        
        int currentPosition = player.getPosition();
        int tentativePosition = currentPosition + diceValue;

        if (tentativePosition > board.getSize()) {
            // Can't move, stay in place
            Toast.makeText(this, player.getName() + " needs exactly " + 
                    (board.getSize() - currentPosition) + " to win!", 
                    Toast.LENGTH_SHORT).show();
            
            handler.postDelayed(() -> {
                nextTurn();
            }, 1500);
            return;
        }

        // Move to tentative position first
        boardView.animatePlayerMovement(player, currentPosition, tentativePosition, () -> {
            // Check for snake or ladder
            int finalPosition = board.getFinalPosition(tentativePosition);
            
            if (finalPosition != tentativePosition) {
                // There's a snake or ladder
                if (board.hasSnakeAt(tentativePosition)) {
                    // Snake bite!
                    Toast.makeText(this, "🐍 Snake Bite! " + player.getName() + 
                            " slides down to " + finalPosition, Toast.LENGTH_SHORT).show();
                    
                    handler.postDelayed(() -> {
                        player.setPosition(finalPosition);
                        boardView.animatePlayerMovement(player, tentativePosition, finalPosition, () -> {
                            checkWinCondition(player, finalPosition);
                        });
                    }, 500);
                } else if (board.hasLadderAt(tentativePosition)) {
                    // Ladder climb!
                    Toast.makeText(this, "🪜 Ladder! " + player.getName() + 
                            " climbs up to " + finalPosition, Toast.LENGTH_SHORT).show();
                    
                    handler.postDelayed(() -> {
                        player.setPosition(finalPosition);
                        boardView.animatePlayerMovement(player, tentativePosition, finalPosition, () -> {
                            checkWinCondition(player, finalPosition);
                        });
                    }, 500);
                } else {
                    player.setPosition(finalPosition);
                    checkWinCondition(player, finalPosition);
                }
            } else {
                player.setPosition(finalPosition);
                checkWinCondition(player, finalPosition);
            }
        });
    }

    private void checkWinCondition(Player player, int position) {
        if (position == board.getSize()) {
            // Player wins!
            handler.postDelayed(() -> showWinnerDialog(player), 500);
        } else {
            // Check if the last roll was a 6 (and not 3 sixes in a row)
            if (dice.getValue() == 6 && consecutiveSixes < 3) {
                // Double chance! Same player rolls again
                Toast.makeText(this, "🎲 Rolled a 6! " + player.getName() + 
                        " gets another turn!", Toast.LENGTH_SHORT).show();
                handler.postDelayed(() -> {
                    isProcessingTurn = false;
                    rollDiceButton.setEnabled(true);
                    updateUI();
                }, 1000);
            } else {
                handler.postDelayed(() -> nextTurn(), 800);
            }
        }
    }

    private void nextTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        consecutiveSixes = 0; // Reset consecutive 6s when turn changes
        isProcessingTurn = false;
        rollDiceButton.setEnabled(true);
        updateUI();
    }

    private void updateUI() {
        Player currentPlayer = players.get(currentPlayerIndex);
        currentTurnTextView.setText("Current Turn: " + currentPlayer.getName());
        
        if (players.size() >= 1) {
            Player p1 = players.get(0);
            player1InfoTextView.setText(p1.getName() + ": " + p1.getPosition());
            player1InfoTextView.setTextColor(p1.getColor());
        }
        
        if (players.size() >= 2) {
            Player p2 = players.get(1);
            player2InfoTextView.setText(p2.getName() + ": " + p2.getPosition());
            player2InfoTextView.setTextColor(p2.getColor());
        }

        // Highlight current player's info
        if (currentPlayerIndex == 0) {
            player1InfoTextView.setTextSize(18);
            player1InfoTextView.setAlpha(1f);
            player2InfoTextView.setTextSize(16);
            player2InfoTextView.setAlpha(0.6f);
        } else {
            player2InfoTextView.setTextSize(18);
            player2InfoTextView.setAlpha(1f);
            player1InfoTextView.setTextSize(16);
            player1InfoTextView.setAlpha(0.6f);
        }
    }

    private void showWinnerDialog(Player winner) {
        new AlertDialog.Builder(this)
                .setTitle("🎉 Congratulations! 🎉")
                .setMessage(winner.getName() + " wins the game!")
                .setPositiveButton("New Game", (dialog, which) -> {
                    finish();
                })
                .setNegativeButton("Exit", (dialog, which) -> {
                    finish();
                })
                .setCancelable(false)
                .show();
    }

    private void animateButtonPress(View view) {
        ObjectAnimator scaleDownX = ObjectAnimator.ofFloat(view, "scaleX", 0.95f);
        ObjectAnimator scaleDownY = ObjectAnimator.ofFloat(view, "scaleY", 0.95f);
        scaleDownX.setDuration(100);
        scaleDownY.setDuration(100);

        AnimatorSet scaleDown = new AnimatorSet();
        scaleDown.play(scaleDownX).with(scaleDownY);

        ObjectAnimator scaleUpX = ObjectAnimator.ofFloat(view, "scaleX", 1f);
        ObjectAnimator scaleUpY = ObjectAnimator.ofFloat(view, "scaleY", 1f);
        scaleUpX.setDuration(100);
        scaleUpY.setDuration(100);

        AnimatorSet scaleUp = new AnimatorSet();
        scaleUp.play(scaleUpX).with(scaleUpY);

        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(scaleUp).after(scaleDown);
        animatorSet.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
