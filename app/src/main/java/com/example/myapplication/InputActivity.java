package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InputActivity extends AppCompatActivity {

    private Spinner spinnerActivity;
    private EditText etCaloriesIntake;
    private Button btnCalculate;

    // 활동량 선택지에 대응하는 활동계수
    private final double[] activityFactors = {1.2, 1.375, 1.55, 1.725, 1.9};

    // Activity1에서 전달받은 사용자 정보
    private double weight;
    private double height;
    private int age;
    private boolean isMale;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        spinnerActivity = findViewById(R.id.spinnerActivity);
        etCaloriesIntake = findViewById(R.id.etCaloriesIntake);
        btnCalculate = findViewById(R.id.btnCalculate);

        // Activity1(MainActivity)에서 넘어온 데이터 받기
        Intent receivedIntent = getIntent();
        weight = receivedIntent.getDoubleExtra("weight", 0);
        height = receivedIntent.getDoubleExtra("height", 0);
        age = receivedIntent.getIntExtra("age", 0);
        isMale = receivedIntent.getBooleanExtra("isMale", true);

        btnCalculate.setOnClickListener(v -> goToResultActivity());
    }

    private void goToResultActivity() {
        String intakeStr = etCaloriesIntake.getText().toString();

        if (intakeStr.isEmpty()) {
            Toast.makeText(this, "섭취 칼로리를 입력해주세요.", Toast.LENGTH_SHORT).show();
            return;
        }

        double intake = Double.parseDouble(intakeStr);

        // 1. BMR 계산 (Mifflin-St Jeor 공식)
        double bmr;
        if (isMale) {
            bmr = 10 * weight + 6.25 * height - 5 * age + 5;
        } else {
            bmr = 10 * weight + 6.25 * height - 5 * age - 161;
        }

        // 2. 활동량 반영 -> 소비 칼로리(TDEE)
        double activityFactor = activityFactors[spinnerActivity.getSelectedItemPosition()];
        double tdee = bmr * activityFactor;

        // Activity3(ResultActivity)로 계산 결과 전달
        Intent intent = new Intent(InputActivity.this, ResultActivity.class);
        intent.putExtra("bmr", bmr);
        intent.putExtra("tdee", tdee);
        intent.putExtra("intake", intake);
        startActivity(intent);
    }
}