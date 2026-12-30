package com.example.simplecalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
	
	EditText etNum1, etNum2;
	Button btnAdd, btnSub, btnMul, btnDiv;
	TextView tvResult;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		etNum1 = findViewById(R.id.etNum1);
		etNum2 = findViewById(R.id.etNum2);
		
		btnAdd = findViewById(R.id.btnAdd);
		btnSub = findViewById(R.id.btnSub);
		btnMul = findViewById(R.id.btnMul);
		btnDiv = findViewById(R.id.btnDiv);
		
		tvResult = findViewById(R.id.tvResult);
		
		btnAdd.setOnClickListener(v -> calculate('+'));
		
		btnSub.setOnClickListener(v -> calculate('-'));
		
		btnMul.setOnClickListener(v -> calculate('*'));
		
		btnDiv.setOnClickListener(v -> calculate('/'));
	}
	
	private void calculate(char operator) {
		
		String s1 = etNum1.getText().toString();
		String s2 = etNum2.getText().toString();
		
		if (s1.isEmpty() || s2.isEmpty()) {
			Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
			return;
		}
		
		double num1 = Double.parseDouble(s1);
		double num2 = Double.parseDouble(s2);
		double result = 0;
		
		if (operator == '+') {
			result = num1 + num2;
		} else if (operator == '-') {
			result = num1 - num2;
		} else if (operator == '*') {
			result = num1 * num2;
		} else if (operator == '/') {
			if (num2 == 0) {
				Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
				return;
			}
			result = num1 / num2;
		}
		
		tvResult.setText("Result: " + result);
	}
}
