package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.QuickContactBadge;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    MediaPlayer sonido;
    Button bntsiguiente;
ImageView imgLogo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sonido= MediaPlayer.create(this,R.raw.boton);





        imgLogo = findViewById(R.id.imgLogo);
        imgLogo.setVisibility(View.VISIBLE);
        Animation logo = AnimationUtils.loadAnimation(this, R.anim.animacion2);
        imgLogo.startAnimation(logo);

        bntsiguiente = findViewById(R.id.btnSiguiente);
        bntsiguiente.setVisibility(View.VISIBLE);
        Animation siguiente2 = AnimationUtils.loadAnimation(this, R.anim.animacion1);
        bntsiguiente.startAnimation(siguiente2);
        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        bntsiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irMenu = new Intent(MainActivity.this,opciones.class);
                startActivity(irMenu);
                bntsiguiente.startAnimation(siguiente);
                sonido.start();
            }
        });
    }
}