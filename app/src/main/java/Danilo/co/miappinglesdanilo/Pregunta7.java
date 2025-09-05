package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Pregunta7 extends AppCompatActivity {
    int puntos=0;
    TextView txtpuntos;
    MediaPlayer sonidoError,sonidoCorrecto;
    Button btnopcion1,btnopcion2,btnopcion3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_pregunta7);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);

        txtpuntos=findViewById(R.id.textPuntos);

        Intent maspuntos= getIntent();
        puntos=maspuntos.getIntExtra("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : ", 2);
        txtpuntos.setText("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : " +puntos);

        sonidoCorrecto= MediaPlayer.create(this,R.raw.correcto);
        sonidoError= MediaPlayer.create(this,R.raw.error);

        btnopcion1 = findViewById(R.id.btnJuegoMulti1);
        btnopcion1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnopcion1.startAnimation(siguiente);
                puntos++;
                txtpuntos.setText("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : " + puntos);
                maspuntos.putExtra("\uD835\uDE7F\uD835\uDE9E\uD835\uDE97\uD835\uDE9D\uD835\uDE98\uD835\uDE9C : ", puntos);
                Intent IrPregunta6 = new Intent(Pregunta7.this,animacion3p.class);
                IrPregunta6.putExtra("origen", "Preguntamate3");
                sonidoCorrecto.start();
                startActivity(IrPregunta6);
                finish();
            }


        });
        btnopcion2 = findViewById(R.id.btnJuegoMulti2);
        btnopcion2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnopcion2.startAnimation(siguiente);
                sonidoError.start();


            }
        });

        btnopcion3 = findViewById(R.id.btnJuegoMulti3);
        btnopcion3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnopcion3.startAnimation(siguiente);
                sonidoError.start();
            }

        });
    }
}