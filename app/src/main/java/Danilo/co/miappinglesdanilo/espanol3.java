package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class espanol3 extends AppCompatActivity {
    ImageView imgletraR, imgletraS, imgletraT,imgletraU, imgletraV,imgletraW, imgletraX, imgletraY,imgletraZ;
    MediaPlayer sonidoR,sonidoS, sonidoT, sonidoU, sonidoV, sonidoW, sonidoX, sonidoY, sonidoZ;
    Button btnVolver;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_espanol3);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);


        imgletraR = findViewById(R.id.imgLetraR);
        imgletraS = findViewById(R.id.imgLetraS);
        imgletraT = findViewById(R.id.imgLetraT);
        imgletraU = findViewById(R.id.imgLetraU);
        imgletraV = findViewById(R.id.imgLetraV);
        imgletraW = findViewById(R.id.imgLetraW);
        imgletraX = findViewById(R.id.imgLetraX);
        imgletraY = findViewById(R.id.imgLetraY);
        imgletraZ = findViewById(R.id.imgLetraZ);

        btnVolver = findViewById(R.id.btnSiguiente4);
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IrProxima = new Intent(espanol3.this,MainActivity2.class);
                startActivity(IrProxima);
                btnVolver.startAnimation(siguiente);

            }
        });


        sonidoR = MediaPlayer.create(this,R.raw.sonidor);
        sonidoS = MediaPlayer.create(this,R.raw.sonidos);
        sonidoT = MediaPlayer.create(this,R.raw.sonidot);
        sonidoU = MediaPlayer.create(this,R.raw.sonidou);
        sonidoV = MediaPlayer.create(this,R.raw.sonidov);
        sonidoW = MediaPlayer.create(this,R.raw.sonidow);
        sonidoX = MediaPlayer.create(this,R.raw.sonidox);
        sonidoY = MediaPlayer.create(this,R.raw.sonidoy);
        sonidoZ = MediaPlayer.create(this,R.raw.sonidoz);

        imgletraR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoR.start();
                imgletraR.startAnimation(siguiente);

            }
        });

        imgletraS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoS.start();
                imgletraS.startAnimation(siguiente);

            }
        });
        imgletraT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoT.start();
                imgletraT.startAnimation(siguiente);
            }
        });
        imgletraU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoU.start();
                imgletraU.startAnimation(siguiente);

            }
        });
        imgletraV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoV.start();
                imgletraV.startAnimation(siguiente);

            }
        });


        imgletraW.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoW.start();
                imgletraW.startAnimation(siguiente);

            }
        });

        imgletraX.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoX.start();
                imgletraX.startAnimation(siguiente);

            }
        });

        imgletraY.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoY.start();
                imgletraY.startAnimation(siguiente);

            }

        });
        imgletraZ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoZ.start();
                imgletraZ.startAnimation(siguiente);

            }

        });
    }
}