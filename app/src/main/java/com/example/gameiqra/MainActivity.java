package com.example.gameiqra;

import android.content.Intent;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView questionTextView;
    private RadioGroup optionsRadioGroup;
    private RadioButton option1RadioButton;
    private RadioButton option2RadioButton;
    private RadioButton option3RadioButton;
    private Button submitButton;
    private Button restartButton;

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    private String[] questions = {
            "Huruf ini ب adalah?",
            "Huruf ini ح adalah?",
            "Huruf ini ث adalah?",
            "Manakah huruf Qaf?",
            "Manakah huruf Nun?"
    };

    private String[] answers = {"C", "A", "B", "A", "C"};

    private int currentQuestionIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionTextView = findViewById(R.id.questionTextView);
        optionsRadioGroup = findViewById(R.id.optionsRadioGroup);
        option1RadioButton = findViewById(R.id.option1RadioButton);
        option2RadioButton = findViewById(R.id.option2RadioButton);
        option3RadioButton = findViewById(R.id.option3RadioButton);
        submitButton = findViewById(R.id.submitButton);
        restartButton = findViewById(R.id.restartButton);

        sharedPreferences = getSharedPreferences("GameIqra", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();

        loadQuestion();

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int checkedRadioButtonId = optionsRadioGroup.getCheckedRadioButtonId();
                if (checkedRadioButtonId != -1) {
                    String selectedAnswer = getSelectedAnswer(checkedRadioButtonId);
                    if (selectedAnswer.equals(answers[currentQuestionIndex])) {
                        score += 20;
                    }

                    currentQuestionIndex++;

                    if (currentQuestionIndex < questions.length) {
                        saveScore(score);
                        optionsRadioGroup.clearCheck();
                        loadQuestion(); // Memuat pertanyaan berikutnya setelah memperbarui skor
                    } else {
                        saveScore(score);
                        showResult(); // Memanggil showResult() setelah semua pertanyaan telah dijawab
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Silakan pilih jawaban terlebih dahulu", Toast.LENGTH_SHORT).show();
                }
            }
        });

        restartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                restartQuiz();
            }
        });

        Button homeButton = findViewById(R.id.homeButton);
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnToHome();
            }
        });

    }

    private void loadQuestion() {
        questionTextView.setText(questions[currentQuestionIndex]);
        option1RadioButton.setText("A. " + getOptionByIndex(currentQuestionIndex, 1));
        option2RadioButton.setText("B. " + getOptionByIndex(currentQuestionIndex, 2));
        option3RadioButton.setText("C. " + getOptionByIndex(currentQuestionIndex, 3));
    }

    private String getOptionByIndex(int questionIndex, int optionIndex) {
        String[][] options = {
                {"Ta", "Tsa", "Ba"},
                {"Ha", "Kha", "Jim"},
                {"Ghain", "Tsa", "Qaf"},
                {"ق", "ع", "ف"},
                {"ث", "ب", "ن"}
        };
        return options[questionIndex][optionIndex - 1];
    }

    private String getSelectedAnswer(int checkedRadioButtonId) {
        RadioButton selectedRadioButton = findViewById(checkedRadioButtonId);
        String selectedAnswer = selectedRadioButton.getText().toString();
        return selectedAnswer.substring(0, 1); // Mengambil huruf pertama dari jawaban (A, B, atau C)
    }

    private void saveScore(int score) {
        editor.putInt("score", score);
        editor.apply();
    }

    private void showResult() {
        int totalScore = questions.length * 20;
        int userScore = sharedPreferences.getInt("score", 0);
        String result = "Nilai kamu : " + userScore + " / " + totalScore;
        questionTextView.setText(result);
        optionsRadioGroup.setVisibility(View.GONE);
        submitButton.setEnabled(false);
        restartButton.setVisibility(View.VISIBLE);
    }

    private void restartQuiz() {
        currentQuestionIndex = 0;
        score = 0;
        optionsRadioGroup.setVisibility(View.VISIBLE);
        submitButton.setEnabled(true);
        restartButton.setVisibility(View.GONE);
        loadQuestion();
    }

    private void returnToHome() {
        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
        startActivity(intent);
        finish(); // Menutup activity saat ini agar tidak kembali lagi ketika tombol "Back" ditekan
    }

}
