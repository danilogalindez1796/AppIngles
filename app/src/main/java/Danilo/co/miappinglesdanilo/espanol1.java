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

public class espanol1 extends AppCompatActivity {

ImageView imgletraA, imgletraB, imgletraC,imgletraD, imgletraE,imgletraF, imgletraG, imgletraH,imgletraI;
    MediaPlayer sonidoA,sonidoB, sonidoC, sonidoD, sonidoE, sonidoF, sonidoG, sonidoH, sonidoI;
    Button btnsiguientes,btnVocales;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_espanol1);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);


        imgletraA = findViewById(R.id.imgLetraA);
        imgletraB = findViewById(R.id.imgLetraB);
        imgletraC = findViewById(R.id.imgLetraC);
        imgletraD = findViewById(R.id.imgLetraD);
        imgletraE = findViewById(R.id.imgLetraE);
        imgletraF = findViewById(R.id.imgLetraF);
        imgletraG = findViewById(R.id.imgLetraG);
        imgletraH = findViewById(R.id.imgLetraH);
        imgletraI = findViewById(R.id.imgLetraI);

        btnVocales=findViewById(R.id.btnVocales);
        btnVocales.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IrVocales = new Intent(espanol1.this,Vocales.class);
                startActivity(IrVocales);
                btnVocales.startAnimation(siguiente);

            }
        });

        btnsiguientes = findViewById(R.id.btnSiguiente2);
        btnsiguientes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IrProxima = new Intent(espanol1.this,espanol2.class);
                startActivity(IrProxima);
                btnsiguientes.startAnimation(siguiente);

            }
        });


        sonidoA = MediaPlayer.create(this,R.raw.sonidoa);
        sonidoB = MediaPlayer.create(this,R.raw.sonidob);
        sonidoC = MediaPlayer.create(this,R.raw.sonidoc);
        sonidoD = MediaPlayer.create(this,R.raw.sonidod);
        sonidoE = MediaPlayer.create(this,R.raw.sonidoe);
        sonidoF = MediaPlayer.create(this,R.raw.sonidof);
        sonidoG = MediaPlayer.create(this,R.raw.sonidog);
        sonidoH = MediaPlayer.create(this,R.raw.sonidoh);
        sonidoI = MediaPlayer.create(this,R.raw.sonidoi);

        imgletraA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoA.start();
                imgletraA.startAnimation(siguiente);

            }
        });

        imgletraB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraB.startAnimation(siguiente);

                sonidoB.start();
            }
        });
        imgletraC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraC.startAnimation(siguiente);
                sonidoC.start();
            }
        });
        imgletraD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraD.startAnimation(siguiente);
                sonidoD.start();
            }
        });
        imgletraE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraE.startAnimation(siguiente);

                sonidoE.start();
            }
        });
        imgletraF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraF.startAnimation(siguiente);
                sonidoF.start();
            }
        });

        imgletraG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraG.startAnimation(siguiente);
                sonidoG.start();
            }
        });

        imgletraH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraH.startAnimation(siguiente);
                sonidoH.start();
            }
        });

        imgletraI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraI.startAnimation(siguiente);
                sonidoI.start();
            }
        });
    }
}