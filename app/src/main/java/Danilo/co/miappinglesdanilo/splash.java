package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class splash extends AppCompatActivity {
    ImageView imgsplash;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        imgsplash = findViewById(R.id.imgsplash);
        imgsplash.setVisibility(View.INVISIBLE);
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.animacion1);
        imgsplash.startAnimation(fadeIn);


        new Handler().postDelayed(() -> {
            Intent irinicio = new Intent(splash.this, MainActivity.class);
            startActivity(irinicio);
            finish();
        }, 3100);
    }
}