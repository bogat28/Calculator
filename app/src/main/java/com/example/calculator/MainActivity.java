package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button buttonAdd, buttonSubtract, buttonDivide, buttonMultiply, buttonPower, buttonClean;
    private TextView operation, result;
    private EditText number1, number2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация кнопок
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSubtract = findViewById(R.id.buttonSubtract);
        buttonDivide = findViewById(R.id.buttonDivide);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonPower = findViewById(R.id.buttonPower);
        buttonClean = findViewById(R.id.buttonClean);

        // Инициализация TextView
        operation = findViewById(R.id.operation);
        result = findViewById(R.id.result);

        // Инициализация EditText
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);

        // Установка слушателей
        buttonAdd.setOnClickListener(this);
        buttonSubtract.setOnClickListener(this);
        buttonDivide.setOnClickListener(this);
        buttonMultiply.setOnClickListener(this);
        buttonPower.setOnClickListener(this);
        buttonClean.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        float num1 = 0;
        float num2 = 0;
        float res = 0;

        // Обработка кнопки очистки
        if (v.getId() == R.id.buttonClean) {
            number1.setText("");
            number2.setText("");
            operation.setText("");
            result.setText("");
            return;
        }

        // Проверка ввода для остальных операций
        String strNum1 = number1.getText().toString();
        String strNum2 = number2.getText().toString();

        if (strNum1.isEmpty() || strNum2.isEmpty()) {
            result.setText("Введите числа");
            return;
        }

        try {
            num1 = Float.parseFloat(strNum1);
            num2 = Float.parseFloat(strNum2);
        } catch (NumberFormatException e) {
            result.setText("Ошибка ввода");
            return;
        }

        int id = v.getId();
        if (id == R.id.buttonAdd) {
            operation.setText("+");
            res = num1 + num2;
        } else if (id == R.id.buttonSubtract) {
            operation.setText("-");
            res = num1 - num2;
        } else if (id == R.id.buttonMultiply) {
            operation.setText("*");
            res = num1 * num2;
        } else if (id == R.id.buttonDivide) {
            if (num2 == 0) {
                result.setText("На 0 делить нельзя");
                operation.setText("/");
                return;
            }
            operation.setText("/");
            res = num1 / num2;
        } else if (id == R.id.buttonPower) {
            operation.setText("^");
            res = (float) Math.pow(num1, num2);
        }

        // Отображение результата
        // Если результат целое число, отображаем без десятичной части
        if (res == (int) res) {
            result.setText(String.valueOf((int) res));
        } else {
            result.setText(String.valueOf(res));
        }
    }
}