package com.example.bmicalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        EditText editWeight , editHeightFt , editHeightInch;
        Button btnCalculate;
        TextView txtResult;
        LinearLayout main;


        editWeight = findViewById(R.id.editWeight);
        editHeightFt= findViewById(R.id.editHeightFt);
        editHeightInch = findViewById(R.id.editHeightInch);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);
        main = findViewById(R.id.main);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int wt = Integer.parseInt(editWeight.getText().toString());
                int feet = Integer.parseInt(editHeightFt.getText().toString());
                int inch = Integer.parseInt(editHeightInch.getText().toString());

                int totalInch = feet*12 + inch;
                double totalCm = totalInch*2.53;
                double totalM = totalCm/100;

                double bmi = wt/(totalM*totalM);

                if(bmi>25){
                    txtResult.setText("You are Overweight!");
                    main.setBackgroundColor(getResources().getColor(R.color.red));
                }else if (bmi<18) {
                    txtResult.setText("You are Underweight!");
                    main.setBackgroundColor(getResources().getColor(R.color.yellow));
                }else{
                    txtResult.setText("You are Healthy!");
                    main.setBackgroundColor(getResources().getColor(R.color.green));
                }

            }
        });

    }
    }