package org.gaurang.lld.snake_ladder.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import org.gaurang.lld.snake_ladder.Entity.Player;
import org.gaurang.lld.snake_ladder.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText player1NameEditText;
    private TextInputEditText player2NameEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        player1NameEditText = findViewById(R.id.player1NameEditText);
        player2NameEditText = findViewById(R.id.player2NameEditText);

        findViewById(R.id.startGameButton).setOnClickListener(v -> startGame());
    }

    private void startGame() {
        String player1Name = player1NameEditText.getText() != null ? 
                player1NameEditText.getText().toString().trim() : "";
        String player2Name = player2NameEditText.getText() != null ? 
                player2NameEditText.getText().toString().trim() : "";

        if (TextUtils.isEmpty(player1Name)) {
            player1Name = "Player 1";
        }

        if (TextUtils.isEmpty(player2Name)) {
            player2Name = "Player 2";
        }

        if (player1Name.equals(player2Name)) {
            Toast.makeText(this, "Please enter different names for players!", 
                    Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player(player1Name, Color.parseColor("#2196F3"))); // Blue
        players.add(new Player(player2Name, Color.parseColor("#E91E63"))); // Pink

        Intent intent = new Intent(this, GameActivity.class);
        intent.putParcelableArrayListExtra("players", players);
        startActivity(intent);
    }
}
