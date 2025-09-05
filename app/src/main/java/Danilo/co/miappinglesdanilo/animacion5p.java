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

public class animacion5p extends AppCompatActivity {
    VideoView videoanim;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_animacion5p);

        videoanim=findViewById(R.id.video1p);
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.animacion5p);
        videoanim.setVideoURI(videoUri);
        videoanim.start();

        videoanim.setOnCompletionListener(mp -> {
            Intent intent = new Intent(animacion5p.this,Pregunta11.class);
            startActivity(intent);
            finish();
        });
    }
}