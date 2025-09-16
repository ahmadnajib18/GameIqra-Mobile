package com.example.gameiqra;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
    private Button startButton;
    private Button highscoreButton;
    private Button fathahButton;
    private Button fathahduaButton;
    private MediaPlayer mediaPlayer;
    private Button soundButton;
    private boolean isSoundOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        startButton = findViewById(R.id.startButton);
        highscoreButton = findViewById(R.id.highscoreButton);
        fathahButton = findViewById(R.id.fathahButton);
        fathahduaButton = findViewById(R.id.fathahduaButton);
        soundButton = findViewById(R.id.soundButton);
        soundButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleSound();
            }
        });

        mediaPlayer = MediaPlayer.create(this, R.raw.backsoundd);

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        highscoreButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, HighScoreActivity.class);
                startActivity(intent);
            }
        });

        fathahButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, FathahActivity.class);
                startActivity(intent);
            }
        });

        fathahduaButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, FathahduaActivity.class);
                startActivity(intent);
            }
        });
    }

    private void toggleSound() {
        if (isSoundOn) {
            mediaPlayer.pause();
            soundButton.setSelected(false);
        } else {
            mediaPlayer.start();
            soundButton.setSelected(true);
        }
        isSoundOn = !isSoundOn;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
