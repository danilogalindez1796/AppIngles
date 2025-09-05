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

public class elprincipe extends AppCompatActivity {
    MediaPlayer sonidoprincipe;
    Button narrar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_elprincipe);

        narrar = findViewById(R.id.btnOK4);
        sonidoprincipe = MediaPlayer.create(this,R.raw.narracionprincipe);
        narrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sonidoprincipe.start();

            }
        });
    }
    @Override
    protected void onStop() {
        super.onStop();
        if (sonidoprincipe != null && sonidoprincipe.isPlaying()) {
            sonidoprincipe.stop();
            sonidoprincipe.release();
            sonidoprincipe = null;
        }
    }
}