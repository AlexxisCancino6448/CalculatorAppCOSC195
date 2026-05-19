package com.example.calculatorappcosc195;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView displayText;

    private double firstNumber = 0;
    private String operator = "";
    private boolean newInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        displayText = findViewById(R.id.displayText);

        // number buttons
        int[] numberButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2,
                R.id.btn3, R.id.btn4, R.id.btn5,
                R.id.btn6, R.id.btn7, R.id.btn8,
                R.id.btn9
        };

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            onNumberClick(b.getText().toString());
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberListener);
        }

        // operator buttons
        findViewById(R.id.btnPlus).setOnClickListener(v -> onOperatorClick("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> onOperatorClick("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> onOperatorClick("x"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> onOperatorClick("/"));

        // other buttons
        findViewById(R.id.btnEquals).setOnClickListener(v -> onEqualsClick());
        findViewById(R.id.btnClear).setOnClickListener(v -> onClearClick());

        findViewById(R.id.btnDecimal).setOnClickListener(v -> onDecimalClick());
        findViewById(R.id.btnPercent).setOnClickListener(v -> onPercentClick());
        findViewById(R.id.btnBackspace).setOnClickListener(v -> onBackspaceClick());
    }

    // number input
    private void onNumberClick(String number) {

        if (newInput) {
            displayText.setText(number);
            newInput = false;
        } else {
            displayText.append(number);
        }
    }

    // operator
    private void onOperatorClick(String op) {

        firstNumber = Double.parseDouble(displayText.getText().toString());
        operator = op;
        newInput = true;
    }

    // equals
    private void onEqualsClick() {

        double secondNumber =
                Double.parseDouble(displayText.getText().toString());

        double result = 0;

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "x":
                result = firstNumber * secondNumber;
                break;

            case "/":
                if (secondNumber == 0) {
                    displayText.setText("Error");
                    newInput = true;
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        if (result == (int) result) {
            displayText.setText(String.valueOf((int) result));
        } else {
            displayText.setText(String.valueOf(result));
        }

        newInput = true;
    }

    // clear
    private void onClearClick() {
        displayText.setText("0");
        firstNumber = 0;
        operator = "";
        newInput = true;
    }

    // decimal
    private void onDecimalClick() {

        String current = displayText.getText().toString();

        if (newInput) {
            displayText.setText("0.");
            newInput = false;
        } else if (!current.contains(".")) {
            displayText.append(".");
        }
    }

    // percentage
    private void onPercentClick() {

        double value = Double.parseDouble(displayText.getText().toString());
        value = value / 100;

        displayText.setText(String.valueOf(value));
        newInput = true;
    }

    // backspace
    private void onBackspaceClick() {

        String current = displayText.getText().toString();

        if (current.length() > 1) {
            current = current.substring(0, current.length() - 1);
            displayText.setText(current);
        } else {
            displayText.setText("0");
            newInput = true;
        }
    }
}