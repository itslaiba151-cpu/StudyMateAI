
package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class PresentationActivity extends AppCompatActivity {

    EditText etTopic;
    Spinner spinnerSlides, spinnerStyle;
    Button btnGenerate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_presentation);

        etTopic = findViewById(R.id.etTopic);
        spinnerSlides = findViewById(R.id.spinnerSlides);
        spinnerStyle = findViewById(R.id.spinnerStyle);
        btnGenerate = findViewById(R.id.btnGenerate);

        String[] slides = {"5 Slides", "6 Slides", "8 Slides", "10 Slides"};
        String[] styles = {"Professional", "Creative", "Minimal", "Academic"};

        ArrayAdapter<String> slideAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, slides);
        slideAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        spinnerSlides.setAdapter(slideAdapter);

        ArrayAdapter<String> styleAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, styles);
        styleAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        spinnerStyle.setAdapter(styleAdapter);

        btnGenerate.setOnClickListener(v -> {
            String topic = etTopic.getText().toString().trim();

            if (topic.isEmpty()) {
                etTopic.setError("Please enter presentation topic");
                etTopic.requestFocus();
                return;
            }

            String slideText = spinnerSlides.getSelectedItem().toString();
            int slideCount = Integer.parseInt(
                    slideText.replace(" Slides", ""));

            String style = spinnerStyle.getSelectedItem().toString();

            Intent intent = new Intent(
                    PresentationActivity.this, SlidesActivity.class);

            intent.putExtra("topic", topic);
            intent.putExtra("slideCount", slideCount);
            intent.putExtra("style", style);

            startActivity(intent);
        });
    }
}
