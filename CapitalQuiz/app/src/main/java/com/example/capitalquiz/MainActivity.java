package com.example.capitalquiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Buttons
    private Button trueButton;
    private Button falseButton;
    private Button nextButton;

    // TextView
    private TextView questionText;

    // Question array (Model)
    private Question[] questions = {
            new Question(R.string.ques_il, true),
            new Question(R.string.ques_ca, false),
            new Question(R.string.ques_ny, false),
            new Question(R.string.ques_tx, false),
            new Question(R.string.ques_wa, true)
    };

    // Keeps track of current question
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect buttons and TextView to layout
        trueButton = findViewById(R.id.button);
        falseButton = findViewById(R.id.button2);
        nextButton = findViewById(R.id.button3);
        questionText = findViewById(R.id.textView);

        // Display first question
        updateQuestion();

        // Next button listener
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex = (currentIndex + 1) % questions.length;
                updateQuestion();
            }
        });

        // True button listener
        trueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(true);
            }
        });

        // False button listener
        falseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(false);
            }
        });
    }

    // Updates the question text
    private void updateQuestion() {
        int questionResId = questions[currentIndex].textResId;
        questionText.setText(questionResId);
    }

    // Checks if answer is correct
    private void checkAnswer(boolean userAnswer) {
        boolean correctAnswer = questions[currentIndex].answer;

        int messageResId = (userAnswer == correctAnswer)
                ? R.string.correct
                : R.string.incorrect;

        Toast.makeText(getApplicationContext(),
                messageResId,
                Toast.LENGTH_SHORT).show();
    }
}