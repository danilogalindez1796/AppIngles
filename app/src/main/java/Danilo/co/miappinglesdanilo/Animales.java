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

public class Animales extends AppCompatActivity {
    Button btnCat,btnDog,btnMouse;
    TextView textanimals;
    ImageView imgGato,imgPerro,imgRaton;
    MediaPlayer sonidoCat,sonidoDog,sonidomouse;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animales);

        textanimals = findViewById(R.id.textAnimales);

        sonidoCat= MediaPlayer.create(this,R.raw.cat);
        sonidoDog = MediaPlayer.create(this,R.raw.dog);
        sonidomouse = MediaPlayer.create(this,R.raw.mouse);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);

        imgGato = findViewById(R.id.imgGato);
        imgGato.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnCat.setText("\uD835\uDE72\uD835\uDE8A\uD835\uDE9D\n");
                sonidoCat.start();
                imgGato.startAnimation(siguiente);
            }
        });

        imgPerro = findViewById(R.id.imgPerro);
        imgPerro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnDog.setText("\uD835\uDE73\uD835\uDE98\uD835\uDE90\n");
                sonidoDog.start();
                imgPerro.startAnimation(siguiente);

            }
        });
        imgRaton = findViewById(R.id.imgRaton);
        imgRaton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnMouse.setText("\uD835\uDE7C\uD835\uDE98\uD835\uDE9E\uD835\uDE9C\uD835\uDE8E\n");
                sonidomouse.start();
                imgRaton.startAnimation(siguiente);
            }
        });



        btnCat =findViewById(R.id.btnGato);
        btnDog =findViewById(R.id.btnPerro);
        btnMouse = findViewById(R.id.btnRaton);

    }
}