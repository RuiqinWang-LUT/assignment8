package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText input1;
    EditText input2;
    TextView resultView;

    Button addBtn;
    Button subBtn;
    Button mulBtn;
    Button divBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input1 = findViewById(R.id.inputFirstNumber);
        input2 = findViewById(R.id.inputSecondNumber);
        resultView = findViewById(R.id.textResult);

        addBtn = findViewById(R.id.buttonPlus);
        subBtn = findViewById(R.id.buttonMinus);
        mulBtn = findViewById(R.id.buttonMultiply);
        divBtn = findViewById(R.id.buttonDivide);

        addBtn.setOnClickListener(v -> calculate("+"));
        subBtn.setOnClickListener(v -> calculate("-"));
        mulBtn.setOnClickListener(v -> calculate("*"));
        divBtn.setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String operator){

        String firstText = input1.getText().toString();
        String secondText = input2.getText().toString();

        if(firstText.length() == 0 || secondText.length() == 0){
            resultView.setText("Result: enter numbers");
            return;
        }

        double num1 = Double.parseDouble(firstText);
        double num2 = Double.parseDouble(secondText);

        double answer = 0;

        if(operator.equals("+")){
            answer = num1 + num2;
        }
        else if(operator.equals("-")){
            answer = num1 - num2;
        }
        else if(operator.equals("*")){
            answer = num1 * num2;
        }
        else if(operator.equals("/")){

            if(num2 == 0){
                resultView.setText("Result: cannot divide by zero");
                return;
            }

            answer = num1 / num2;
        }

        resultView.setText("Result: " + answer);
    }
}