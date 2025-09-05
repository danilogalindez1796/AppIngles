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

public class animacion8p extends AppCompatActivity {
    VideoView videoanim;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_animacion8p);
        setContentView(R.layout.activity_animacion7p);
        videoanim=findViewById(R.id.video1p);
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.animacion8p);
        videoanim.setVideoURI(videoUri);
        videoanim.start();
        videoanim.setOnCompletionListener(mp -> {
            Intent intent = new Intent(animacion8p.this,main3.class);
            startActivity(intent);
            finish();
        });
    }
}