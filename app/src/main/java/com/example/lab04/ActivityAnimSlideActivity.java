package com.example.lab04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityAnimSlideActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_anim_transition);

        TextView tvTitle = findViewById(R.id.tv_screen_title);
        tvTitle.setText("Bài 3b: Chuyển Activity (Phải qua Trái)");

        ImageView ivLogo = findViewById(R.id.iv_uit_logo);
        ivLogo.setOnClickListener(v -> {
            Intent intent = new Intent(ActivityAnimSlideActivity.this, NewActivity.class);
            intent.putExtra("source_title", "Từ Bài 3b (Phải qua Trái)");
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        Button btnBack = findViewById(R.id.btn_back_menu);
        btnBack.setOnClickListener(v -> finish());
    }
}