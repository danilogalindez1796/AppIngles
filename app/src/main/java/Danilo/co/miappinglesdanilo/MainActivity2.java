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

public class MainActivity2 extends AppCompatActivity {
    Button btnmatematicas, btnIngles, btnespañol;
    MediaPlayer sonido;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main2);

        sonido= MediaPlayer.create(this,R.raw.boton);

        btnmatematicas =findViewById(R.id.btnMatematicas);
        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnmatematicas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irmatematicas = new Intent(MainActivity2.this, Matematicas.class);
                startActivity(irmatematicas);
                btnmatematicas.startAnimation(siguiente);
                sonido.start();
            }
            });

        btnIngles =findViewById(R.id.btningles2);
        Animation siguiente2 = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnIngles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irIngles = new Intent(MainActivity2.this,Menuapp.class);
                startActivity(irIngles);
                btnIngles.startAnimation(siguiente2);
                sonido.start();
            }
        });

        btnespañol =findViewById(R.id.btnEspañol);
        Animation siguiente3 = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        btnespañol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irEspanol = new Intent(MainActivity2.this,espanol1.class);
                startActivity(irEspanol);
                btnespañol.startAnimation(siguiente3);
                sonido.start();
            }
        });
    }
}