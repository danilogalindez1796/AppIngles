package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class animacion2p extends AppCompatActivity {
    VideoView videoanim;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_animacion2p);
        videoanim=findViewById(R.id.video1p);
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.animacion2p);
        videoanim.setVideoURI(videoUri);

        videoanim.start();
        String origen = getIntent().getStringExtra("origen");

        videoanim.setOnCompletionListener(mp -> {
            Intent intent = null;
            switch (origen) {
                case "Preguntamate2":
                    intent = new Intent(animacion2p.this, Pregunta7.class);  // Ir a Pregunta2
                    break;
                case "Preguntaespa2":
                    intent = new Intent(animacion2p.this, Pregunta16.class);  // Ir a Pregunta3
                    break;
                case "preguntaingles2":
                    intent = new Intent(animacion2p.this, Pregunta3.class);  // Ir a la pantalla principal por defecto
                    break;
            }
            startActivity(intent);
            finish();
        });
    }
}