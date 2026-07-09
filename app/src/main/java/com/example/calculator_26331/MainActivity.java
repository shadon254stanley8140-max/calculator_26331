package com.example.calculator_26331;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    private TextView display;
    private final StringBuilder currentInput = new StringBuilder();
    private Double firstOperand = null;
    private String operator = null;
    private boolean isOperatorClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        display = findViewById(R.id.display);

        setNumberClickListener(R.id.btn_0, "0");
        setNumberClickListener(R.id.btn_1, "1");
        setNumberClickListener(R.id.btn_2, "2");
        setNumberClickListener(R.id.btn_3, "3");
        setNumberClickListener(R.id.btn_4, "4");
        setNumberClickListener(R.id.btn_5, "5");
        setNumberClickListener(R.id.btn_6, "6");
        setNumberClickListener(R.id.btn_7, "7");
        setNumberClickListener(R.id.btn_8, "8");
        setNumberClickListener(R.id.btn_9, "9");
        setNumberClickListener(R.id.btn_dot, ".");

        setOperatorClickListener(R.id.btn_plus, "+");
        setOperatorClickListener(R.id.btn_minus, "-");
        setOperatorClickListener(R.id.btn_multiply, "*");
        setOperatorClickListener(R.id.btn_divide, "/");

        findViewById(R.id.btn_equals).setOnClickListener(v -> calculate());
        findViewById(R.id.btn_ac).setOnClickListener(v -> clear());
        findViewById(R.id.btn_del).setOnClickListener(v -> deleteLast());
        findViewById(R.id.btn_percent).setOnClickListener(v -> applyPercent());
        findViewById(R.id.btn_sqrt).setOnClickListener(v -> calculateSqrt());
    }

    private void setNumberClickListener(int id, String val) {
        findViewById(id).setOnClickListener(v -> {
            if (isOperatorClicked) {
                currentInput.setLength(0);
                isOperatorClicked = false;
            }
            if (Objects.equals(val, ".") && currentInput.toString().contains(".")) return;
            if (Objects.equals(currentInput.toString(), "0") && !Objects.equals(val, ".")) {
                currentInput.setLength(0);
            }
            currentInput.append(val);
            display.setText(currentInput.toString());
        });
    }

    private void setOperatorClickListener(int id, String op) {
        findViewById(id).setOnClickListener(v -> {
            if (currentInput.length() > 0) {
                if (firstOperand != null && operator != null) {
                    calculateNoReset();
                } else {
                    firstOperand = Double.parseDouble(currentInput.toString());
                }
                operator = op;
                isOperatorClicked = true;
            } else if (firstOperand != null) {
                operator = op;
            }
        });
    }

    private void calculate() {
        if (firstOperand != null && operator != null && currentInput.length() > 0) {
            double secondOperand = Double.parseDouble(currentInput.toString());
            double result;
            switch (operator) {
                case "+": result = firstOperand + secondOperand; break;
                case "-": result = firstOperand - secondOperand; break;
                case "*": result = firstOperand * secondOperand; break;
                case "/": 
                    if (secondOperand != 0) {
                        result = firstOperand / secondOperand;
                    } else {
                        display.setText(getString(R.string.error));
                        clearState();
                        return;
                    }
                    break;
                default: result = 0;
            }
            showResult(result);
            firstOperand = result;
            operator = null;
            isOperatorClicked = true;
        }
    }

    private void calculateNoReset() {
        if (firstOperand != null && operator != null && currentInput.length() > 0) {
            double secondOperand = Double.parseDouble(currentInput.toString());
            double result;
            switch (operator) {
                case "+": result = firstOperand + secondOperand; break;
                case "-": result = firstOperand - secondOperand; break;
                case "*": result = firstOperand * secondOperand; break;
                case "/": 
                    if (secondOperand != 0) result = firstOperand / secondOperand;
                    else result = 0;
                    break;
                default: result = 0;
            }
            firstOperand = result;
            showResult(result);
        }
    }

    private void showResult(double result) {
        DecimalFormat format = new DecimalFormat("0.######");
        String formatted = format.format(result);
        display.setText(formatted);
        currentInput.setLength(0);
        currentInput.append(formatted);
    }

    private void clear() {
        currentInput.setLength(0);
        firstOperand = null;
        operator = null;
        isOperatorClicked = false;
        display.setText(getString(R.string.num_0));
    }

    private void clearState() {
        currentInput.setLength(0);
        firstOperand = null;
        operator = null;
        isOperatorClicked = false;
    }

    private void deleteLast() {
        if (currentInput.length() > 0) {
            currentInput.deleteCharAt(currentInput.length() - 1);
            if (currentInput.length() == 0) {
                display.setText(getString(R.string.num_0));
            } else {
                display.setText(currentInput.toString());
            }
        }
    }

    private void applyPercent() {
        if (currentInput.length() > 0) {
            double val = Double.parseDouble(currentInput.toString());
            val = val / 100;
            showResult(val);
        }
    }

    private void calculateSqrt() {
        if (currentInput.length() > 0) {
            double val = Double.parseDouble(currentInput.toString());
            if (val >= 0) {
                showResult(Math.sqrt(val));
            } else {
                display.setText(getString(R.string.error));
                clearState();
            }
        }
    }
}
