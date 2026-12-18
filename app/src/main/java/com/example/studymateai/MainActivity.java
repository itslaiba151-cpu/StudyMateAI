
package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout cardPresentation;
    LinearLayout cardNotes;
    LinearLayout cardQuiz;
    LinearLayout cardAssistant;
    LinearLayout cardPlanner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cardPresentation = findViewById(R.id.cardPresentation);
        cardNotes = findViewById(R.id.cardNotes);
        cardQuiz = findViewById(R.id.cardQuiz);
        cardAssistant = findViewById(R.id.cardAssistant);
        cardPlanner = findViewById(R.id.cardPlanner);

        cardPresentation.setOnClickListener(v ->
                startActivity(new Intent(this, PresentationActivity.class)));

        cardNotes.setOnClickListener(v ->
                startActivity(new Intent(this, NotesActivity.class)));

        cardQuiz.setOnClickListener(v ->
                startActivity(new Intent(this, QuizActivity.class)));

        cardAssistant.setOnClickListener(v ->
                startActivity(new Intent(this, AssistantActivity.class)));

        cardPlanner.setOnClickListener(v ->
                startActivity(new Intent(this, PlannerActivity.class)));
    }
}
