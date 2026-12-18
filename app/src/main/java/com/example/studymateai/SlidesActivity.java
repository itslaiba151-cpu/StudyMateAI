
package com.example.studymateai;

import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SlidesActivity extends AppCompatActivity {

    TextView txtSlideTopic;
    LinearLayout slidesContainer;
    Button btnBack;

    String topic;

    String[] headings = {
            "Introduction",
            "Overview",
            "Key Concepts",
            "Importance",
            "Main Features",
            "Applications",
            "Advantages",
            "Challenges",
            "Future Scope",
            "Conclusion"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slides);

        txtSlideTopic = findViewById(R.id.txtSlideTopic);
        slidesContainer = findViewById(R.id.slidesContainer);
        btnBack = findViewById(R.id.btnBack);

        topic = getIntent().getStringExtra("topic");

        int slideCount = getIntent().getIntExtra("slideCount", 5);

        if (topic == null || topic.trim().isEmpty()) {
            topic = "My Presentation";
        }

        txtSlideTopic.setText("Topic: " + topic);

        slideCount = Math.max(1, Math.min(slideCount, 10));

        for (int i = 0; i < slideCount; i++) {
            addSlide(i + 1, headings[i]);
        }

        btnBack.setOnClickListener(v -> finish());
    }

    private void addSlide(int number, String heading) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(24, 26, 24, 26);
        card.setBackgroundColor(Color.WHITE);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 24);
        card.setLayoutParams(params);

        TextView slideNumber = new TextView(this);
        slideNumber.setText("SLIDE " + number);
        slideNumber.setTextColor(Color.rgb(118, 80, 181));
        slideNumber.setTextSize(14);
        slideNumber.setTypeface(null, Typeface.BOLD);

        TextView title = new TextView(this);
        title.setText(number == 1 ? topic : heading);
        title.setTextColor(Color.rgb(48, 35, 70));
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 14, 0, 14);

        TextView section = new TextView(this);
        section.setText(heading);
        section.setTextColor(Color.rgb(118, 80, 181));
        section.setTextSize(18);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(0, 5, 0, 12);

        TextView description = new TextView(this);
        description.setText(getDescription(number));
        description.setTextColor(Color.rgb(75, 65, 90));
        description.setTextSize(16);
        description.setLineSpacing(9, 1.1f);
        description.setPadding(0, 5, 0, 18);

        TextView pointsTitle = new TextView(this);
        pointsTitle.setText("Important Points");
        pointsTitle.setTextColor(Color.rgb(48, 35, 70));
        pointsTitle.setTextSize(18);
        pointsTitle.setTypeface(null, Typeface.BOLD);
        pointsTitle.setPadding(0, 8, 0, 10);

        TextView points = new TextView(this);
        points.setText(getPoints(number));
        points.setTextColor(Color.rgb(90, 82, 105));
        points.setTextSize(16);
        points.setLineSpacing(8, 1.1f);
        points.setPadding(0, 0, 0, 18);

        TextView exampleTitle = new TextView(this);
        exampleTitle.setText("Example / Explanation");
        exampleTitle.setTextColor(Color.rgb(48, 35, 70));
        exampleTitle.setTextSize(17);
        exampleTitle.setTypeface(null, Typeface.BOLD);
        exampleTitle.setPadding(0, 5, 0, 8);

        TextView example = new TextView(this);
        example.setText(getExample(number));
        example.setTextColor(Color.rgb(90, 82, 105));
        example.setTextSize(15);
        example.setLineSpacing(8, 1.1f);
        example.setPadding(0, 0, 0, 18);

        TextView takeaway = new TextView(this);
        takeaway.setText(
                "KEY TAKEAWAY\n" +
                        getTakeaway(number)
        );
        takeaway.setTextColor(Color.rgb(118, 80, 181));
        takeaway.setTextSize(15);
        takeaway.setTypeface(null, Typeface.BOLD);
        takeaway.setLineSpacing(7, 1.1f);
        takeaway.setPadding(14, 16, 14, 16);
        takeaway.setBackgroundColor(Color.rgb(244, 238, 255));

        card.addView(slideNumber);
        card.addView(title);
        card.addView(section);
        card.addView(description);
        card.addView(pointsTitle);
        card.addView(points);
        card.addView(exampleTitle);
        card.addView(example);
        card.addView(takeaway);

        slidesContainer.addView(card);
    }

    private String getDescription(int number) {

        switch (number) {

            case 1:
                return "Welcome to this presentation about " + topic +
                        ". This topic is an important subject that can be " +
                        "understood by learning its basic meaning, background, " +
                        "main ideas and real-world relevance. In this presentation, " +
                        "we will explore its major aspects step by step and " +
                        "develop a clear understanding of the subject.";

            case 2:
                return "To understand " + topic +
                        ", we first need to look at its overall structure. " +
                        "It includes different ideas, elements and processes " +
                        "that work together. Understanding the overall picture " +
                        "makes it easier to learn individual concepts and " +
                        "recognize how they are connected.";

            case 3:
                return "The key concepts of " + topic +
                        " provide the foundation for understanding the subject. " +
                        "Each concept explains a particular idea or part of the " +
                        "topic. Learning these concepts carefully helps students " +
                        "build knowledge and understand more advanced material.";

            case 4:
                return topic +
                        " is worth studying because knowledge of this subject " +
                        "can improve understanding, support learning and help " +
                        "people make informed decisions. Its importance can " +
                        "be understood by examining its role in education, " +
                        "daily activities and different professional fields.";

            case 5:
                return "The main features of " + topic +
                        " describe its important characteristics. These features " +
                        "help us identify the subject, understand how it works " +
                        "and distinguish its different parts. Studying each " +
                        "feature gives us a clearer picture of the topic.";

            case 6:
                return "The applications of " + topic +
                        " explain where and how its ideas can be used. " +
                        "Different situations may require different approaches. " +
                        "Learning about applications connects theoretical " +
                        "knowledge with practical understanding.";

            case 7:
                return "There are several possible benefits associated with " +
                        topic + ". Understanding these advantages helps us " +
                        "recognize the value of the subject and identify " +
                        "situations where it can be useful. The benefits " +
                        "depend on the context and method of use.";

            case 8:
                return "Like many other subjects, " + topic +
                        " may involve certain difficulties. These can include " +
                        "a lack of knowledge, limited resources, practical " +
                        "limitations or changing requirements. Understanding " +
                        "challenges helps us think about possible improvements.";

            case 9:
                return "The future of " + topic +
                        " may bring new developments, ideas and opportunities. " +
                        "Further learning, research and innovation can help " +
                        "improve the way this subject is understood and used. " +
                        "Continuous improvement will remain important.";

            default:
                return "In conclusion, " + topic +
                        " is a subject that can be understood by studying " +
                        "its introduction, concepts, importance, features, " +
                        "applications and challenges. The ideas discussed " +
                        "throughout this presentation provide a basic " +
                        "overview of the topic.";
        }
    }

    private String getPoints(int number) {

        String[] commonPoints = {
                "1. Understand the basic meaning of the topic.",
                "2. Learn its important definitions and terminology.",
                "3. Identify its major elements and characteristics.",
                "4. Connect theoretical ideas with practical situations.",
                "5. Revise the important concepts for better understanding."
        };

        StringBuilder result = new StringBuilder();

        for (String point : commonPoints) {
            result.append("• ").append(point).append("\n\n");
        }

        return result.toString();
    }

    private String getExample(int number) {

        return "For example, while studying " + topic +
                ", a student can begin with its basic definition, " +
                "identify its main components, explore a practical situation " +
                "and explain what has been learned. This step-by-step approach " +
                "makes the subject easier to understand and remember.";
    }

    private String getTakeaway(int number) {

        switch (number) {
            case 1:
                return "A clear introduction creates a strong foundation.";
            case 2:
                return "Understanding the overall picture makes learning easier.";
            case 3:
                return "Basic concepts are the foundation of deeper knowledge.";
            case 4:
                return "Understanding importance helps us recognize the value of a topic.";
            case 5:
                return "Features help explain the characteristics of a subject.";
            case 6:
                return "Applications connect knowledge with practical situations.";
            case 7:
                return "Advantages help us understand the possible benefits.";
            case 8:
                return "Recognizing challenges is the first step towards improvement.";
            case 9:
                return "Continuous learning can create new opportunities.";
            default:
                return "A complete understanding comes from learning and revising all major points.";
        }
    }
}
