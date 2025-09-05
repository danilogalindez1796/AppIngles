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

public class animacion4pp extends AppCompatActivity {
    VideoView videoanim;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_animacion4pp);

        videoanim=findViewById(R.id.video1p);
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.animacion4pp);
        videoanim.setVideoURI(videoUri);

        videoanim.start();

        videoanim.setOnCompletionListener(mp -> {
            Intent intent = new Intent(animacion4pp.this,Pregunta5.class);
            startActivity(intent);
            finish();
        });
    }
}