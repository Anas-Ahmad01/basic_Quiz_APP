package com.example.android_project1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rg1, rg2, rg3, rg4, rg5;


    private static final int correct_Q1 = R.id.Q1_1;
    private static final int correct_Q2 = R.id.Q2_2;
    private static final int correct_Q3 = R.id.Q3_1;
    private static final int correct_Q4 = R.id.Q4_1;
    private static final int correct_Q5 = R.id.Q5_1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        rg1 = findViewById(R.id.R1);
        rg2 = findViewById(R.id.R2);
        rg3 = findViewById(R.id.R3);
        rg4 = findViewById(R.id.R4);
        rg5 = findViewById(R.id.R5);

        Button submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(v -> {
            int correctCount = 0;


            if (rg1.getCheckedRadioButtonId() == correct_Q1) correctCount++;


            if (rg2.getCheckedRadioButtonId() == correct_Q2) correctCount++;

            if (rg3.getCheckedRadioButtonId() == correct_Q3) correctCount++;

            if (rg4.getCheckedRadioButtonId() == correct_Q4) correctCount++;

            if (rg5.getCheckedRadioButtonId() == correct_Q5) correctCount++;

            String message = "You got " + correctCount + " out of 5 correct!";
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
        });
    }
}