package Danilo.co.miappinglesdanilo;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Colores extends AppCompatActivity {
    Button btnRed,btnBlue,btnYellow;
    TextView textcolors;
    ImageView imgRojo,imgAzul,imgAmarillo;
    MediaPlayer sonidoRed,sonidoBlue,sonidoYellow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_colores);

        textcolors = findViewById(R.id.textColores);

        sonidoRed = MediaPlayer.create(this,R.raw.red);
        sonidoBlue = MediaPlayer.create(this,R.raw.blue);
        sonidoYellow = MediaPlayer.create(this,R.raw.yellow);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);

        imgRojo = findViewById(R.id.imgRojo);

        imgRojo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnRed.setText("\uD835\uDE81\uD835\uDE8E\uD835\uDE8D\n");
                sonidoRed.start();
                imgRojo.startAnimation(siguiente);
            }
        });
        imgAzul = findViewById(R.id.imgAzul);
        imgAzul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnBlue.setText("\uD835\uDE71\uD835\uDE95\uD835\uDE9E\uD835\uDE8E\n");
                sonidoBlue.start();
                imgAzul.startAnimation(siguiente);
            }
        });
        imgAmarillo = findViewById(R.id.imgAmarillo);
        imgAmarillo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnYellow.setText("\uD835\uDE88\uD835\uDE8E\uD835\uDE95\uD835\uDE95\uD835\uDE98\uD835\uDEA0\n");
                sonidoYellow.start();
                imgAmarillo.startAnimation(siguiente);
            }
        });

        btnRed =findViewById(R.id.btnRojo);
        btnBlue =findViewById(R.id.btnAzul);
        btnYellow = findViewById(R.id.btnAmarillo);
    }
}