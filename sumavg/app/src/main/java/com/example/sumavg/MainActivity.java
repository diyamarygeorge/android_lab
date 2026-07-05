package com.example.sumavg;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;



public class MainActivity extends AppCompatActivity {
    EditText mark1,mark2,mark3;
    Button btn;
    TextView sumt,avgt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mark1 = findViewById(R.id.mark1);
        mark2 = findViewById(R.id.mark2);
        mark3 = findViewById(R.id.mark3);

        sumt = findViewById(R.id.sumText);

        avgt = findViewById(R.id.avgText);
        btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int m1 = Integer.parseInt(mark1.getText().toString());
                int m2 = Integer.parseInt(mark2.getText().toString());
                int m3 = Integer.parseInt(mark3.getText().toString());

                int sum = m1+m2+m3;
                double avg = sum/3.0;

                sumt.setText("Sum: " + sum);
                avgt.setText("Average: " + avg);

            }
        });
    }
}