package com.example.ex_04; // Ensure this matches your package

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tvResult, tvSolution;
    String currentInput = "";
    double num1 = 0, num2 = 0;
    String operator = "";
    boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);
        tvSolution = findViewById(R.id.tvSolution);

        // Assign IDs to buttons and set listener
        assignId(R.id.btnC);
        assignId(R.id.btnAC);
        assignId(R.id.btnBracketOpen);
        assignId(R.id.btnBracketClose);
        assignId(R.id.btnDivide);
        assignId(R.id.btnMultiply);
        assignId(R.id.btnPlus);
        assignId(R.id.btnMinus);
        assignId(R.id.btnEquals);
        assignId(R.id.btn0);
        assignId(R.id.btn1);
        assignId(R.id.btn2);
        assignId(R.id.btn3);
        assignId(R.id.btn4);
        assignId(R.id.btn5);
        assignId(R.id.btn6);
        assignId(R.id.btn7);
        assignId(R.id.btn8);
        assignId(R.id.btn9);
        assignId(R.id.btnDot);
    }

    void assignId(int id) {
        Button btn = findViewById(id);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        Button button = (Button) view;
        String btnText = button.getText().toString();

        if (btnText.equals("AC")) {
            currentInput = "";
            num1 = 0;
            num2 = 0;
            operator = "";
            tvResult.setText("0");
            tvSolution.setText("");
            return;
        }

        if (btnText.equals("C")) {
            if (!currentInput.isEmpty()) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                tvResult.setText(currentInput.isEmpty() ? "0" : currentInput);
            }
            return;
        }

        if (btnText.equals("=")) {
            if(!currentInput.isEmpty() && !operator.isEmpty()) {
                num2 = Double.parseDouble(currentInput);
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if(num2 != 0) result = num1 / num2;
                        break;
                }

                // Remove decimal if it's a whole number (e.g., 5.0 -> 5)
                if (result == (long) result) {
                    tvResult.setText(String.format("%d", (long) result));
                } else {
                    tvResult.setText(String.format("%s", result));
                }

                tvSolution.setText(""); // Clear top text
                // Reset for next calculation
                currentInput = "";
                operator = "";
            }
            return;
        }

        if (btnText.equals("+") || btnText.equals("-") || btnText.equals("*") || btnText.equals("/")) {
            if (!currentInput.isEmpty()) {
                num1 = Double.parseDouble(currentInput);
                operator = btnText;
                tvSolution.setText(currentInput + " " + operator);
                currentInput = "";
                tvResult.setText("0");
            }
            return;
        }

        // Handle Numbers and Dot
        if (currentInput.length() < 10) { // Limit length
            currentInput += btnText;
            tvResult.setText(currentInput);
        }
    }
}