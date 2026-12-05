package com.example.lab04;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new);

        String modeInfo = getIntent().getStringExtra("mode_info");
        TextView tvTitle = findViewById(R.id.tv_screen_title);
        if (tvTitle != null) {
            tvTitle.setText(modeInfo != null ? modeInfo : "Bài 3: New Activity");
        }

        Button btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }
}