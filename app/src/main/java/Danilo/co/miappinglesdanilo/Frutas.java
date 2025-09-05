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

public class Frutas extends AppCompatActivity {
    Button btnManzana,btnNaranja,btnBanana;
    TextView textfruts;
    ImageView imgmanzana,imgNaranja,imgBanana;
    MediaPlayer sonidomanzana,sonidoorange,sonidoBanana;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frutas);

        textfruts = findViewById(R.id.textFrutas);

        sonidomanzana= MediaPlayer.create(this,R.raw.apple);
        sonidoorange = MediaPlayer.create(this,R.raw.orange);
        sonidoBanana = MediaPlayer.create(this,R.raw.banana);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);

        imgmanzana = findViewById(R.id.imgManzana);

        imgmanzana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnManzana.setText("\uD835\uDE70\uD835\uDE99\uD835\uDE99\uD835\uDE95\uD835\uDE8E\n");
                sonidomanzana.start();
                imgmanzana.startAnimation(siguiente);
            }
        });

        imgNaranja = findViewById(R.id.imgNaranja);

        imgNaranja.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                btnNaranja.setText("\uD835\uDE7E\uD835\uDE9B\uD835\uDE8A\uD835\uDE97\uD835\uDE90\uD835\uDE8E\n");
                sonidoorange.start();
                imgNaranja.startAnimation(siguiente);
            }
        });


        imgBanana = findViewById(R.id.imgBanana);

        imgBanana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                btnBanana.setText("\uD835\uDE71\uD835\uDE8A\uD835\uDE97\uD835\uDE8A\uD835\uDE97\uD835\uDE8A\n");
                sonidoBanana.start();
                imgBanana.startAnimation(siguiente);
            }
        });

        btnManzana =findViewById(R.id.btnManzana);
        btnNaranja =findViewById(R.id.btnNaranja);
        btnBanana = findViewById(R.id.btnBanana);

    }
}