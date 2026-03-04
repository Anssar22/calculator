package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    private EditText display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean isNew = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        GridLayout grid = findViewById(R.id.buttonsGrid);

        // Назначаем обработчик всем кнопкам
        for (int i = 0; i < grid.getChildCount(); i++) {
            View v = grid.getChildAt(i);
            if (v instanceof Button)
                v.setOnClickListener(this::click);
        }
    }

    private void click(View v) {

        String value = ((Button) v).getText().toString();

        // Цифры
        if ("0123456789".contains(value)) {
            if (isNew) {
                display.setText(value);
                isNew = false;


            } else {
                display.append(value);

            }
        }

        // Операции
        else if ("+-*/".contains(value)) {
            firstNumber = Double.parseDouble(display.getText().toString());
            operator = value;
            isNew = true;
        }

        // Равно
        else if (value.equals("=")) {
            double second = Double.parseDouble(display.getText().toString());
            double result = 0;

            switch (operator) {
                case "+": result = firstNumber + second; break;
                case "-": result = firstNumber - second; break;
                case "*": result = firstNumber * second; break;
                case "/":
                    if (second != 0) result = firstNumber / second;
                    else {
                        display.setText("Ошибка");
                        return;
                    }
            }

            display.setText(String.valueOf(result));
            isNew = true;
        }

        // Очистка
        else if (value.equals("C")) {
            display.setText("");
            firstNumber = 0;
            operator = "";
            isNew = true;
        }
    }
}
