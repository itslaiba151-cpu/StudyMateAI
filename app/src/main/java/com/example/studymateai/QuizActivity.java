
package com.example.studymateai;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    EditText etQuizTopic;
    Spinner spinnerDifficulty;
    Button btnGenerateQuiz;
    TextView txtQuizResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        etQuizTopic = findViewById(R.id.etQuizTopic);
        spinnerDifficulty = findViewById(R.id.spinnerDifficulty);
        btnGenerateQuiz = findViewById(R.id.btnGenerateQuiz);
        txtQuizResult = findViewById(R.id.txtQuizResult);

        String[] levels = {"Easy", "Medium", "Hard"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                levels
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerDifficulty.setAdapter(adapter);

        btnGenerateQuiz.setOnClickListener(v -> {

            String topic = etQuizTopic.getText().toString().trim();

            if (topic.isEmpty()) {
                etQuizTopic.setError("Please enter a quiz topic");
                etQuizTopic.requestFocus();
                return;
            }

            String level = spinnerDifficulty.getSelectedItem().toString();

            String result =
                    "🧠 YOUR PRACTICE QUIZ\n\n" +
                            "Topic: " + topic + "\n" +
                            "Difficulty: " + level + "\n\n" +
                            "Q1. What is " + topic + "?\n" +
                            "A. A programming concept\n" +
                            "B. A computer device\n" +
                            "C. An operating system\n" +
                            "D. None of these\n\n" +
                            "Q2. Why is " + topic + " important?\n" +
                            "A. It improves understanding\n" +
                            "B. It is always unnecessary\n" +
                            "C. It has no applications\n" +
                            "D. None of these\n\n" +
                            "Q3. Which is the best way to learn " +
                            topic + "?\n" +
                            "A. Practice and revision\n" +
                            "B. Avoid studying\n" +
                            "C. Ignore examples\n" +
                            "D. None of these\n\n" +
                            "Correct Answers: 1-A, 2-A, 3-A\n\n" +
                            "Made with StudyMate AI 💜";

            txtQuizResult.setText(result);
        });
    }
}
