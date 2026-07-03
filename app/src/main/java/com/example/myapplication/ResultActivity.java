package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView tvResult;
    private TextView tvPraise;
    private Button btnRestart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = findViewById(R.id.tvResult);
        tvPraise = findViewById(R.id.tvPraise);
        btnRestart = findViewById(R.id.btnRestart);

        // Activity2(InputActivity)에서 넘어온 계산 결과 받기
        Intent receivedIntent = getIntent();
        double bmr = receivedIntent.getDoubleExtra("bmr", 0);
        double tdee = receivedIntent.getDoubleExtra("tdee", 0);
        double intake = receivedIntent.getDoubleExtra("intake", 0);

        // 소비 - 섭취 = 칼로리 수지
        double diff = tdee - intake;

        StringBuilder result = new StringBuilder();
        result.append(String.format("기초대사량(BMR): %.0f kcal\n", bmr));
        result.append(String.format("소비 칼로리(TDEE): %.0f kcal\n", tdee));
        result.append(String.format("섭취 칼로리: %.0f kcal\n", intake));

        if (diff >= 0) {
            result.append(String.format("칼로리 부족(적자): %.0f kcal", diff));
        } else {
            result.append(String.format("칼로리 초과(잉여): %.0f kcal", -diff));
        }
        tvResult.setText(result.toString());

        // 500kcal 이상 적자면 칭찬 문구
        if (diff >= 500) {
            tvPraise.setText("참 잘했어요! \uD83D\uDC4D");
        } else if (diff >= 0) {
            tvPraise.setText(String.format("조금만 더 힘내요! (500kcal 적자까지 %.0fkcal 남음)", 500 - diff));
        } else {
            tvPraise.setText("오늘은 칼로리 초과예요. 내일 다시 도전!");
        }

        // 처음 화면(Activity1)으로 돌아가기
        btnRestart.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}