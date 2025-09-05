package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class opciones extends AppCompatActivity {
    Button btnJugar,btnAprender,btnscroll;
    MediaPlayer sonido;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_opciones);

        sonido= MediaPlayer.create(this,R.raw.boton);

        btnAprender = findViewById(R.id.btnAprender);
        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnAprender.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IrAprender = new Intent(opciones.this, MainActivity2.class);
                startActivity(IrAprender);
                btnAprender.startAnimation(siguiente);
                sonido.start();
            }
        });

        btnJugar= findViewById(R.id.btnJugar);
        Animation siguiente2 = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnJugar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent Irjugar = new Intent(opciones.this, main3.class);
                startActivity(Irjugar);
                btnJugar.startAnimation(siguiente2);
                sonido.start();
            }
        });

        btnscroll= findViewById(R.id.btnScroll);
        Animation siguiente3 = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnscroll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IrMas = new Intent(opciones.this,menuentrete.class);
                startActivity(IrMas);
                btnscroll.startAnimation(siguiente3);
                sonido.start();
            }

        });

        };
    }
