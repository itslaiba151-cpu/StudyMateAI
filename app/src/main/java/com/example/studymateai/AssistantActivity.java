
package com.example.studymateai;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AssistantActivity extends AppCompatActivity {

    EditText etQuestion;
    Button btnAskAI;
    TextView txtAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assistant);

        etQuestion = findViewById(R.id.etQuestion);
        btnAskAI = findViewById(R.id.btnAskAI);
        txtAnswer = findViewById(R.id.txtAnswer);

        btnAskAI.setOnClickListener(v -> {

            String question = etQuestion.getText().toString().trim();

            if (question.isEmpty()) {
                etQuestion.setError("Please enter your question");
                etQuestion.requestFocus();
                return;
            }

            String answer =
                    "StudyMate AI Assistant\n\n" +
                            "Your Question:\n" + question + "\n\n" +
                            "Study Tip:\n" +
                            "Break this topic into smaller parts. " +
                            "Understand the basic concepts, read examples, " +
                            "and practice regularly.\n\n" +
                            "Keep learning and revising!";

            txtAnswer.setText(answer);
        });
    }
}
