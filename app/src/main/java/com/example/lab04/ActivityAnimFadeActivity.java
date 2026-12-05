package com.example.lab04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityAnimFadeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_anim_transition);

        TextView tvTitle = findViewById(R.id.tv_screen_title);
        tvTitle.setText("Bài 3a: Chuyển Activity (Fade In / Fade Out)");

        ImageView ivLogo = findViewById(R.id.iv_uit_logo);
        ivLogo.setOnClickListener(v -> {
            Intent intent = new Intent(ActivityAnimFadeActivity.this, NewActivity.class);
            intent.putExtra("source_title", "Từ Bài 3a (Fade In/Out)");
            startActivity(intent);
            overridePendingTransition(R.anim.anim_fade_in, R.anim.anim_fade_out);
        });

        Button btnBack = findViewById(R.id.btn_back_menu);
        btnBack.setOnClickListener(v -> finish());
    }
}