
package com.example.studymateai;

import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PlannerActivity extends AppCompatActivity {

    EditText etTask;
    Button btnAddTask;
    LinearLayout taskContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planner);

        etTask = findViewById(R.id.etTask);
        btnAddTask = findViewById(R.id.btnAddTask);
        taskContainer = findViewById(R.id.taskContainer);

        btnAddTask.setOnClickListener(v -> {

            String task = etTask.getText().toString().trim();

            if (task.isEmpty()) {
                etTask.setError("Please enter a study task");
                etTask.requestFocus();
                return;
            }

            TextView taskView = new TextView(this);

            taskView.setText("📖  " + task);
            taskView.setTextSize(16);
            taskView.setTextColor(Color.rgb(48, 35, 70));
            taskView.setPadding(18, 18, 18, 18);
            taskView.setBackgroundColor(Color.WHITE);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, 12);
            taskView.setLayoutParams(params);

            taskContainer.addView(taskView);

            etTask.setText("");

            Toast.makeText(
                    this,
                    "Study task added!",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
