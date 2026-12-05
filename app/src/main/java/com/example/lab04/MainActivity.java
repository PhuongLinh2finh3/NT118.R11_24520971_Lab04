package com.example.lab04;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnFadeInXml, btnFadeInCode,
            btnFadeOutXml, btnFadeOutCode,
            btnBlinkXml, btnBlinkCode,
            btnZoomInXml, btnZoomInCode,
            btnZoomOutXml, btnZoomOutCode,
            btnRotateXml, btnRotateCode,
            btnMoveXml, btnMoveCode,
            btnSlideUpXml, btnSlideUpCode,
            btnBounceXml, btnBounceCode,
            btnCombineXml, btnCombineCode;

    private Button btnModeBai3a, btnModeBai3b;
    private ImageView ivUitLogo;
    private Animation.AnimationListener animationListener;
    private boolean isSlideRightToLeft = true;

    private interface AnimationProvider {
        Animation create();
    }

    private void findViewsByIds() {
        ivUitLogo = findViewById(R.id.iv_uit_logo);
        btnModeBai3a = findViewById(R.id.btn_mode_bai3a);
        btnModeBai3b = findViewById(R.id.btn_mode_bai3b);

        btnFadeInXml = findViewById(R.id.btn_fade_in_xml);
        btnFadeInCode = findViewById(R.id.btn_fade_in_code);
        btnFadeOutXml = findViewById(R.id.btn_fade_out_xml);
        btnFadeOutCode = findViewById(R.id.btn_fade_out_code);
        btnBlinkXml = findViewById(R.id.btn_blink_xml);
        btnBlinkCode = findViewById(R.id.btn_blink_code);
        btnZoomInXml = findViewById(R.id.btn_zoom_in_xml);
        btnZoomInCode = findViewById(R.id.btn_zoom_in_code);
        btnZoomOutXml = findViewById(R.id.btn_zoom_out_xml);
        btnZoomOutCode = findViewById(R.id.btn_zoom_out_code);
        btnRotateXml = findViewById(R.id.btn_rotate_xml);
        btnRotateCode = findViewById(R.id.btn_rotate_code);
        btnMoveXml = findViewById(R.id.btn_move_xml);
        btnMoveCode = findViewById(R.id.btn_move_code);
        btnSlideUpXml = findViewById(R.id.btn_slide_up_xml);
        btnSlideUpCode = findViewById(R.id.btn_slide_up_code);
        btnBounceXml = findViewById(R.id.btn_bounce_xml);
        btnBounceCode = findViewById(R.id.btn_bounce_code);
        btnCombineXml = findViewById(R.id.btn_combine_xml);
        btnCombineCode = findViewById(R.id.btn_combine_code);
    }

    private void initVariables() {
        animationListener = new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                Toast.makeText(getApplicationContext(), "Animation Stopped",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        };
    }

    private void updateScreenTitle() {
        TextView tvTitle = findViewById(R.id.tv_screen_title);
        if (tvTitle != null) {
            tvTitle.setText(isSlideRightToLeft
                    ? "Bài 1, 2 & 3b: Click Logo -> Phải qua Trái"
                    : "Bài 1, 2 & 3a: Click Logo -> Fade In/Out");
        }
    }

    private void openNewActivity() {
        Intent intent = new Intent(MainActivity.this, NewActivity.class);
        int enterAnim = isSlideRightToLeft ? R.anim.slide_in_right : R.anim.anim_fade_in;
        int exitAnim = isSlideRightToLeft ? R.anim.slide_out_left : R.anim.anim_fade_out;
        intent.putExtra("mode_info", isSlideRightToLeft
                ? "Bài 3b: New Activity (Phải qua Trái)"
                : "Bài 3a: New Activity (Fade In/Out)");

        ActivityOptions options = ActivityOptions.makeCustomAnimation(
                MainActivity.this, enterAnim, exitAnim);
        startActivity(intent, options.toBundle());
    }

    private void handleClickAnimationXml(Button btn, int animId) {
        if (btn == null || ivUitLogo == null) return;
        final Animation animation = AnimationUtils.loadAnimation(MainActivity.this, animId);
        animation.setAnimationListener(animationListener);
        btn.setOnClickListener(v -> ivUitLogo.startAnimation(animation));
    }

    private void handleClickAnimationCode(Button btn, final AnimationProvider provider) {
        if (btn == null || ivUitLogo == null) return;
        btn.setOnClickListener(v -> {
            Animation animation = provider.create();
            animation.setAnimationListener(animationListener);
            ivUitLogo.startAnimation(animation);
        });
    }

    private Animation initFadeInAnimation() {
        AlphaAnimation animation = new AlphaAnimation(0f, 1f);
        animation.setDuration(1000);
        animation.setFillAfter(true);
        return animation;
    }

    private Animation initFadeOutAnimation() {
        AlphaAnimation animation = new AlphaAnimation(1f, 0f);
        animation.setDuration(1000);
        animation.setFillAfter(true);
        return animation;
    }

    private Animation initBlinkAnimation() {
        AlphaAnimation animation = new AlphaAnimation(0f, 1f);
        animation.setDuration(300);
        animation.setRepeatMode(Animation.REVERSE);
        animation.setRepeatCount(3);
        return animation;
    }

    private Animation initZoomInAnimation() {
        ScaleAnimation animation = new ScaleAnimation(
                1f, 3f, 1f, 3f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(1000);
        animation.setFillAfter(true);
        return animation;
    }

    private Animation initZoomOutAnimation() {
        ScaleAnimation animation = new ScaleAnimation(
                1f, 0.5f, 1f, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(1000);
        animation.setFillAfter(true);
        return animation;
    }

    private Animation initRotateAnimation() {
        RotateAnimation animation = new RotateAnimation(
                0f, 360f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(600);
        animation.setRepeatCount(2);
        animation.setRepeatMode(Animation.RESTART);
        animation.setInterpolator(new CycleInterpolator(1f));
        return animation;
    }

    private Animation initMoveAnimation() {
        TranslateAnimation animation = new TranslateAnimation(
                Animation.RELATIVE_TO_PARENT, 0f,
                Animation.RELATIVE_TO_PARENT, 0.75f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f);
        animation.setDuration(800);
        animation.setFillAfter(true);
        animation.setInterpolator(new LinearInterpolator());
        return animation;
    }

    private Animation initSlideUpAnimation() {
        ScaleAnimation animation = new ScaleAnimation(
                1f, 1f, 1f, 0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0f);
        animation.setDuration(500);
        animation.setFillAfter(true);
        return animation;
    }

    private Animation initBounceAnimation() {
        ScaleAnimation animation = new ScaleAnimation(
                1f, 1f, 0f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(500);
        animation.setFillAfter(true);
        animation.setInterpolator(new BounceInterpolator());
        return animation;
    }

    private Animation initCombineAnimation() {
        AnimationSet set = new AnimationSet(false);
        set.setFillAfter(true);
        set.setInterpolator(new LinearInterpolator());

        ScaleAnimation scaleAnimation = new ScaleAnimation(
                1f, 3f, 1f, 3f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        scaleAnimation.setDuration(4000);

        RotateAnimation rotateAnimation = new RotateAnimation(
                0f, 360f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        rotateAnimation.setDuration(500);
        rotateAnimation.setRepeatCount(2);
        rotateAnimation.setRepeatMode(Animation.RESTART);

        set.addAnimation(scaleAnimation);
        set.addAnimation(rotateAnimation);
        return set;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewsByIds();
        initVariables();
        updateScreenTitle();

        if (btnModeBai3a != null) {
            btnModeBai3a.setOnClickListener(v -> {
                isSlideRightToLeft = false;
                updateScreenTitle();
                Toast.makeText(this, "Chế độ Bài 3a: Bấm Logo -> Fade In/Out",
                        Toast.LENGTH_SHORT).show();
            });
        }

        if (btnModeBai3b != null) {
            btnModeBai3b.setOnClickListener(v -> {
                isSlideRightToLeft = true;
                updateScreenTitle();
                Toast.makeText(this, "Chế độ Bài 3b: Bấm Logo -> Đẩy Phải qua Trái",
                        Toast.LENGTH_SHORT).show();
            });
        }

        if (ivUitLogo != null) {
            ivUitLogo.setOnClickListener(v -> openNewActivity());
        }

        // Bài 1: XML
        handleClickAnimationXml(btnFadeInXml, R.anim.anim_fade_in);
        handleClickAnimationXml(btnFadeOutXml, R.anim.anim_fade_out);
        handleClickAnimationXml(btnBlinkXml, R.anim.anim_blink);
        handleClickAnimationXml(btnZoomInXml, R.anim.anim_zoom_in);
        handleClickAnimationXml(btnZoomOutXml, R.anim.anim_zoom_out);
        handleClickAnimationXml(btnRotateXml, R.anim.anim_rotate);
        handleClickAnimationXml(btnMoveXml, R.anim.anim_move);
        handleClickAnimationXml(btnSlideUpXml, R.anim.anim_slide_up);
        handleClickAnimationXml(btnBounceXml, R.anim.anim_bounce);
        handleClickAnimationXml(btnCombineXml, R.anim.anim_combine);

        // Bài 2: Code Java
        handleClickAnimationCode(btnFadeInCode, this::initFadeInAnimation);
        handleClickAnimationCode(btnFadeOutCode, this::initFadeOutAnimation);
        handleClickAnimationCode(btnBlinkCode, this::initBlinkAnimation);
        handleClickAnimationCode(btnZoomInCode, this::initZoomInAnimation);
        handleClickAnimationCode(btnZoomOutCode, this::initZoomOutAnimation);
        handleClickAnimationCode(btnRotateCode, this::initRotateAnimation);
        handleClickAnimationCode(btnMoveCode, this::initMoveAnimation);
        handleClickAnimationCode(btnSlideUpCode, this::initSlideUpAnimation);
        handleClickAnimationCode(btnBounceCode, this::initBounceAnimation);
        handleClickAnimationCode(btnCombineCode, this::initCombineAnimation);
    }
}