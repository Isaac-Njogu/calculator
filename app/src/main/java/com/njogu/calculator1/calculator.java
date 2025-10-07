package com.njogu.calculator1;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class calculator extends AppCompatActivity {
    TextView input,output;
    private String currentoperator = "";
    private double operand1 = 0;
    Button modulus,seven,eight,nine,delete,ac,four,five,six,multiply,divide,one,two,three,add,subtract,zero,dot,ans,equal;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.calculator);
        modulus=findViewById(R.id.modulus);
        input=findViewById(R.id.input);
        output=findViewById(R.id.output);
        seven=findViewById(R.id.seven);
        eight=findViewById(R.id.eight);
        nine=findViewById(R.id.nine);
        delete=findViewById(R.id.delete);
        ac=findViewById(R.id.ac);
        four=findViewById(R.id.four);
        five=findViewById(R.id.five);
        six=findViewById(R.id.six);
        multiply=findViewById(R.id.multiply);
        divide=findViewById(R.id.divide);
        one=findViewById(R.id.one);
        two=findViewById(R.id.two);
        three=findViewById(R.id.three);
        add=findViewById(R.id.add);
        subtract=findViewById(R.id.subtract);
        zero=findViewById(R.id.zero);
        dot=findViewById(R.id.dot);
        ans=findViewById(R.id.ans);
        equal=findViewById(R.id.equal);
        modulus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentTex=input.getText().toString();
                String newText = currentTex + "%";
                input.setText(newText);
            }
        });
        seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "7";
                input.setText(newText);
            }
        });
        eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "8";
                input.setText(newText);
            }
        });
        nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "9";
                input.setText(newText);
            }
        });
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText=input.getText().toString();
                String newText = currentText.substring(0, currentText.length() - 1);
                input.setText(newText);
            }
        });
        ac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = "";
                input.setText(newText);
                output.setText(newText);
            }
        });
        four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "4";
                input.setText(newText);
            }
        });
        five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "5";
                input.setText(newText);
            }
        });
        six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "6";
                input.setText(newText);
            }
        });

       multiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "×";
                input.setText(newText);
            }
        });
        divide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "÷";
                input.setText(newText);
            }
        });
        one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "1";
                input.setText(newText);
            }
        });
        two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "2";
                input.setText(newText);
            }
        });
        three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "3";
                input.setText(newText);
            }
        });
        add.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "+";
                input.setText(newText);
            }
        });
        subtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "-";
                input.setText(newText);
            }
        });
        zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + "0";
                input.setText(newText);
            }
        });
        dot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();
                String newText = currentText + ".";
                input.setText(newText);
            }
        });
        equal.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                String expression = input.getText().toString();

                if (expression.isEmpty()) {
                    output.setText("0");
                    return;
                }
                String operator = "";
                if (expression.contains("+")) {
                    operator = "+";
                } else if (expression.contains("-")) {
                    operator = "-";
                } else if (expression.contains("×")) {
                    operator = "×";
                } else if (expression.contains("÷")) {
                    operator = "÷";
                } else if (expression.contains("%")) {
                    operator = "%";
                }

                if (operator.isEmpty()) {
                    output.setText(expression);
                    return;
                }

                String[] parts = expression.split("\\" + operator);
                if (parts.length < 2) {
                    output.setText("Invalid Expression");
                    return;
                }

                String firstNumber = parts[0];
                String secondNumber = parts[1];

                try {
                    double num1 = Double.parseDouble(firstNumber);
                    double num2 = Double.parseDouble(secondNumber);
                    double result = 0;

                    switch (operator) {
                        case "+":
                            result = num1 + num2;
                            break;
                        case "-":
                            result = num1 - num2;
                            break;
                        case "×":
                            result = num1 * num2;
                            break;
                        case "÷":
                            if (num2 == 0) {
                                output.setText("Invalid");
                                return;
                            }
                            result = num1 / num2;
                            break;
                        case "%":
                            result = num1 % num2;
                            break;
                    }
                    output.setText("" + result);
                    input.setText(String.valueOf(expression));
                } catch (NumberFormatException e) {
                    output.setText("Error: Invalid Number");
                }
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}