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

public class espanol2 extends AppCompatActivity {
    ImageView imgletraJ, imgletraK, imgletraL,imgletraM, imgletraN,imgletraÑ, imgletraO, imgletraP,imgletraQ;
    MediaPlayer sonidoJ,sonidoK, sonidoL, sonidoM, sonidoN, sonidoÑ, sonidoO, sonidoP, sonidoQ;
    Button btnsiguientes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_espanol2);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);


        imgletraJ = findViewById(R.id.imgLetraJ);
        imgletraK = findViewById(R.id.imgLetraK);
        imgletraL = findViewById(R.id.imgLetraL);
        imgletraM = findViewById(R.id.imgLetraM);
        imgletraN = findViewById(R.id.imgLetraN);
        imgletraÑ = findViewById(R.id.imgLetraN2);
        imgletraO = findViewById(R.id.imgLetraO);
        imgletraP = findViewById(R.id.imgLetraP);
        imgletraQ = findViewById(R.id.imgLetraQ);

        btnsiguientes = findViewById(R.id.btnSiguiente3);
        btnsiguientes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IrProxima = new Intent(espanol2.this,espanol3.class);
                startActivity(IrProxima);
                btnsiguientes.startAnimation(siguiente);

            }
        });



        sonidoJ = MediaPlayer.create(this,R.raw.sonidoj);
        sonidoK = MediaPlayer.create(this,R.raw.sonidok);
        sonidoL = MediaPlayer.create(this,R.raw.sonidol);
        sonidoM = MediaPlayer.create(this,R.raw.sonidom);
        sonidoN = MediaPlayer.create(this,R.raw.sonidon);

        sonidoO = MediaPlayer.create(this,R.raw.sonidoo);
        sonidoP = MediaPlayer.create(this,R.raw.sonidop);
        sonidoQ = MediaPlayer.create(this,R.raw.sonidoq);

        imgletraJ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraJ.startAnimation(siguiente);

                sonidoJ.start();
            }
        });

        imgletraK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraK.startAnimation(siguiente);
                sonidoK.start();
            }
        });
        imgletraL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraL.startAnimation(siguiente);
                sonidoL.start();
            }
        });
        imgletraM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraM.startAnimation(siguiente);
                sonidoM.start();
            }
        });
        imgletraN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraN.startAnimation(siguiente);
                sonidoN.start();
            }
        });


        imgletraO.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraO.startAnimation(siguiente);
                sonidoO.start();
            }
        });

        imgletraP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraP.startAnimation(siguiente);
                sonidoP.start();
            }
        });

        imgletraQ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgletraQ.startAnimation(siguiente);
                sonidoQ.start();
            }

        });
    }
}