package org.lld.gaurang.twopower11;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.GestureDetectorCompat;

import org.lld.gaurang.twopower11.Entity.Board;
import org.lld.gaurang.twopower11.service.GameService;
import org.lld.gaurang.twopower11.service.GameServiceImpl;

public class MainActivity extends AppCompatActivity {

    private Board board;
    private GameService gameService;
    private GridLayout gridLayout;
    private GestureDetectorCompat gestureDetector;
    private Button settingsButton;
    private SharedPreferences sharedPreferences;
    
    private int targetNumber = 2048;
    private boolean randomPowerEnabled = false;
    
    private ActivityResultLauncher<Intent> settingsLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridLayout = findViewById(R.id.grid_layout);
        settingsButton = findViewById(R.id.settings_button);
        gestureDetector = new GestureDetectorCompat(this, new SwipeListener());

        // Load preferences
        sharedPreferences = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);
        loadSettings();
        
        // Register activity result launcher for settings
        settingsLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        // Settings were saved, reload and restart game
                        loadSettings();
                        initializeGame();
                    }
                }
        );

        // Settings button click listener
        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            settingsLauncher.launch(intent);
        });

        initializeGame();
    }
    
    private void loadSettings() {
        targetNumber = sharedPreferences.getInt(SettingsActivity.KEY_TARGET_NUMBER, 2048);
        randomPowerEnabled = sharedPreferences.getBoolean(SettingsActivity.KEY_RANDOM_POWER, false);
    }
    
    private void initializeGame() {
        board = new Board(4, targetNumber, 2, randomPowerEnabled);
        gameService = new GameServiceImpl();
        gameService.initialiseGame(board);
        updateUI();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        gestureDetector.onTouchEvent(event);
        return super.onTouchEvent(event);
    }

    private void updateUI() {
        gridLayout.removeAllViews();
        int[][] boardArray = board.getBoard();
        
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                TextView cell = createTileView(boardArray[i][j]);
                
                // Set layout parameters with proper spacing
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = 0;
                params.height = 0;
                params.rowSpec = GridLayout.spec(i, 1, 1f);
                params.columnSpec = GridLayout.spec(j, 1, 1f);
                
                // Add margins between tiles
                int margin = (int) getResources().getDimension(R.dimen.tile_margin);
                params.setMargins(margin, margin, margin, margin);
                
                cell.setLayoutParams(params);
                
                // Add pop-in animation for new tiles
                if (boardArray[i][j] != 0) {
                    animateTile(cell);
                }
                
                gridLayout.addView(cell);
            }
        }
        
        if (board.checkWin()) {
            showStatus("You Won!");
        } else if (board.isGameOver()) {
            showStatus("Game Over");
        }
    }
    
    private TextView createTileView(int value) {
        TextView tile = new TextView(this);
        
        // Set text
        if (value == 0) {
            tile.setText("");
        } else {
            tile.setText(String.valueOf(value));
        }
        
        // Set text appearance
        tile.setGravity(android.view.Gravity.CENTER);
        tile.setTypeface(null, Typeface.BOLD);
        
        // Set text size based on number length
        if (value >= 1000) {
            tile.setTextSize(28);
        } else if (value >= 100) {
            tile.setTextSize(32);
        } else {
            tile.setTextSize(36);
        }
        
        // Set background and text color based on value
        int backgroundRes = getTileBackground(value);
        tile.setBackground(ContextCompat.getDrawable(this, backgroundRes));
        
        // Set text color (darker for lighter tiles, lighter for darker tiles)
        if (value <= 4) {
            tile.setTextColor(ContextCompat.getColor(this, R.color.text_light));
        } else {
            tile.setTextColor(ContextCompat.getColor(this, R.color.text_dark));
        }
        
        // Add elevation for depth effect
        tile.setElevation(4f);
        
        return tile;
    }
    
    private int getTileBackground(int value) {
        switch (value) {
            case 0:
                return R.drawable.tile_empty;
            case 2:
                return R.drawable.tile_2;
            case 4:
                return R.drawable.tile_4;
            case 8:
                return R.drawable.tile_8;
            case 16:
                return R.drawable.tile_16;
            case 32:
                return R.drawable.tile_32;
            case 64:
                return R.drawable.tile_64;
            case 128:
                return R.drawable.tile_128;
            case 256:
                return R.drawable.tile_256;
            case 512:
                return R.drawable.tile_512;
            case 1024:
                return R.drawable.tile_1024;
            case 2048:
                return R.drawable.tile_2048;
            default:
                return R.drawable.tile_super;
        }
    }
    
    private void animateTile(TextView tile) {
        // Scale animation - pop in effect
        tile.setScaleX(0f);
        tile.setScaleY(0f);
        tile.setAlpha(0f);
        
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(tile, "scaleX", 0f, 1.1f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(tile, "scaleY", 0f, 1.1f, 1f);
        ObjectAnimator alpha = ObjectAnimator.ofFloat(tile, "alpha", 0f, 1f);
        
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleX, scaleY, alpha);
        animatorSet.setDuration(200);
        animatorSet.start();
    }

    private void showStatus(String status) {
        TextView gameStatus = findViewById(R.id.game_status);
        Button restartButton = findViewById(R.id.restart_button);
        
        gameStatus.setText(status);
        gameStatus.setVisibility(android.view.View.VISIBLE);
        restartButton.setVisibility(android.view.View.VISIBLE);
        
        // Animate the status banner
        gameStatus.setAlpha(0f);
        gameStatus.setScaleX(0.5f);
        gameStatus.setScaleY(0.5f);
        
        ObjectAnimator alphaAnim = ObjectAnimator.ofFloat(gameStatus, "alpha", 0f, 1f);
        ObjectAnimator scaleXAnim = ObjectAnimator.ofFloat(gameStatus, "scaleX", 0.5f, 1.1f, 1f);
        ObjectAnimator scaleYAnim = ObjectAnimator.ofFloat(gameStatus, "scaleY", 0.5f, 1.1f, 1f);
        
        AnimatorSet statusAnimSet = new AnimatorSet();
        statusAnimSet.playTogether(alphaAnim, scaleXAnim, scaleYAnim);
        statusAnimSet.setDuration(400);
        statusAnimSet.start();
        
        // Animate the restart button with a slight delay
        restartButton.setAlpha(0f);
        restartButton.setTranslationY(50f);
        
        ObjectAnimator buttonAlpha = ObjectAnimator.ofFloat(restartButton, "alpha", 0f, 1f);
        ObjectAnimator buttonTranslation = ObjectAnimator.ofFloat(restartButton, "translationY", 50f, 0f);
        
        AnimatorSet buttonAnimSet = new AnimatorSet();
        buttonAnimSet.playTogether(buttonAlpha, buttonTranslation);
        buttonAnimSet.setDuration(300);
        buttonAnimSet.setStartDelay(200);
        buttonAnimSet.start();
        
        restartButton.setOnClickListener(v -> {
            initializeGame();
            gameStatus.setVisibility(android.view.View.GONE);
            restartButton.setVisibility(android.view.View.GONE);
        });
    }

    private class SwipeListener extends GestureDetector.SimpleOnGestureListener {
        private static final int SWIPE_THRESHOLD = 100;
        private static final int SWIPE_VELOCITY_THRESHOLD = 100;

        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            float diffX = e2.getX() - e1.getX();
            float diffY = e2.getY() - e1.getY();
            if (Math.abs(diffX) > Math.abs(diffY)) {
                if (Math.abs(diffX) > SWIPE_THRESHOLD && Math.abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
                    if (diffX > 0) {
                        gameService.updateBoardState(board, "1"); // Right
                    } else {
                        gameService.updateBoardState(board, "0"); // Left
                    }
                    updateUI();
                    return true;
                }
            } else {
                if (Math.abs(diffY) > SWIPE_THRESHOLD && Math.abs(velocityY) > SWIPE_VELOCITY_THRESHOLD) {
                    if (diffY > 0) {
                        gameService.updateBoardState(board, "3"); // Down
                    } else {
                        gameService.updateBoardState(board, "2"); // Up
                    }
                    updateUI();
                    return true;
                }
            }
            return false;
        }
    }
}

