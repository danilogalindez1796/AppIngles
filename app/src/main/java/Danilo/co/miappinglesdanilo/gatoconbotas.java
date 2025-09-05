package Danilo.co.miappinglesdanilo;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class gatoconbotas extends AppCompatActivity {
    MediaPlayer sonidogato;
    Button narrar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gatoconbotas);

        narrar = findViewById(R.id.btnOK3);
        sonidogato = MediaPlayer.create(this, R.raw.narraciongato);
        narrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidogato.start();

            }
        });
    }

        @Override
        protected void onStop() {
            super.onStop();
            if (sonidogato != null && sonidogato.isPlaying()) {
                sonidogato.stop();
                sonidogato.release();
                sonidogato = null;}
    }


    }
