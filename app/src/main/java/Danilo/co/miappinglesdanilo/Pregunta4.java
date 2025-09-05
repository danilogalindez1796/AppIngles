package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Pregunta4 extends AppCompatActivity {
    int puntos=0;
    TextView txtpuntos;
    MediaPlayer sonidoError,sonidoCorrecto;
    ImageView imgOpcion1, imgOpcion2, imgOpcion3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_pregunta4);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        txtpuntos=findViewById(R.id.textPuntos);
        Intent maspuntos= getIntent();
        puntos=maspuntos.getIntExtra("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : ", 3);
        txtpuntos.setText("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : "+puntos);

        sonidoCorrecto = MediaPlayer.create(this, R.raw.correcto);
        sonidoError = MediaPlayer.create(this, R.raw.error);



        imgOpcion1 = findViewById(R.id.imgAzuljuego);
        imgOpcion1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgOpcion1.startAnimation(siguiente);
                puntos++;
                txtpuntos.setText("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : "+ puntos);
                maspuntos.putExtra("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : ", puntos);
                Intent IrProxima = new Intent(Pregunta4.this, animacion4pp.class);
                sonidoCorrecto.start();
                startActivity(IrProxima);
                finish();
            }
        });
        imgOpcion2 = findViewById(R.id.imgRojojuego);
        imgOpcion2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgOpcion2.startAnimation(siguiente);
                sonidoError.start();

            }
        });
        imgOpcion3 = findViewById(R.id.imgAmarillojuego);
        imgOpcion3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgOpcion3.startAnimation(siguiente);
                sonidoError.start();


            }

        });
    }
}