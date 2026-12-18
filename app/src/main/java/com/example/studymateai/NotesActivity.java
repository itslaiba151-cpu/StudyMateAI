package com.example.studymateai;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NotesActivity extends AppCompatActivity {

    EditText etNotesTopic;
    Spinner spinnerNotesType;
    Button btnCreateNotes;
    TextView txtNotesResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        etNotesTopic = findViewById(R.id.etNotesTopic);
        spinnerNotesType = findViewById(R.id.spinnerNotesType);
        btnCreateNotes = findViewById(R.id.btnCreateNotes);
        txtNotesResult = findViewById(R.id.txtNotesResult);

        String[] noteTypes = {
                "Short Notes",
                "Detailed Notes",
                "Exam Preparation",
                "Important Points"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                noteTypes
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerNotesType.setAdapter(adapter);

        btnCreateNotes.setOnClickListener(v -> {

            String topic = etNotesTopic.getText().toString().trim();
            String type = spinnerNotesType.getSelectedItem().toString();

            if (topic.isEmpty()) {
                etNotesTopic.setError("Please enter a topic");
                etNotesTopic.requestFocus();
                return;
            }

            String result =
                    "📚 Study Notes\n\n" +
                            "Topic: " + topic + "\n" +
                            "Type: " + type + "\n\n" +
                            "Introduction:\n" +
                            topic + " is an important study topic.\n\n" +
                            "Key Points:\n" +
                            "• Understand the basic concepts.\n" +
                            "• Learn important definitions.\n" +
                            "• Study practical examples.\n" +
                            "• Revise the main points regularly.\n\n" +
                            "Conclusion:\n" +
                            "Review these points to improve your understanding.";

            txtNotesResult.setText(result);
        });
    }
}
