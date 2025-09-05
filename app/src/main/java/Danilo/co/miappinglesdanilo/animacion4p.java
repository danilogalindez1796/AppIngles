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

public class animacion4p extends AppCompatActivity {
    VideoView videoanim;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animacion4p);

        videoanim=findViewById(R.id.video1p);
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.animacion4p);
        videoanim.setVideoURI(videoUri);

        videoanim.start();

        String origen = getIntent().getStringExtra("origen");

        videoanim.setOnCompletionListener(mp -> {
        Intent intent = null;
        switch (origen) {
            case "Preguntamate4":
                intent = new Intent(animacion4p.this, main3.class);  // Ir a Pregunta2
                break;
            case "Preguntaespa4":
                intent = new Intent(animacion4p.this, main3.class);  // Ir a Pregunta3
                break;
        }
        startActivity(intent);
        finish();
    });
}
}