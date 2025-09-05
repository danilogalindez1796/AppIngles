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

public class main3 extends AppCompatActivity {
    Button btnmatematicas, btnIngles, btnespañol;
    MediaPlayer sonido;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main3);

        sonido= MediaPlayer.create(this,R.raw.boton);        btnmatematicas =findViewById(R.id.btnMatematicas3);
        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnmatematicas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irmatematicas = new Intent(main3.this,  Pregunta9.class);
                startActivity(irmatematicas);
                btnmatematicas.startAnimation(siguiente);
                sonido.start();
            }
        });
        btnIngles =findViewById(R.id.btningles3);
        Animation siguiente2 = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnIngles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irIngles = new Intent(main3.this, Jugar.class);
                startActivity(irIngles);
                btnIngles.startAnimation(siguiente2);
                sonido.start();
            }

        });
        btnespañol =findViewById(R.id.btnEspañol3);
        Animation siguiente3 = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnespañol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irEspanol = new Intent(main3.this,Pregunta14.class);
                startActivity(irEspanol);
                btnespañol.startAnimation(siguiente3);
                sonido.start();
            }
        });
    }
}