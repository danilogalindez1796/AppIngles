package Danilo.co.miappinglesdanilo;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Vocales extends AppCompatActivity {
     VideoView videoVocales;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_vocales);

        videoVocales = findViewById(R.id.videoVocales);

        videoVocales.setVideoPath("android.resource://" + getPackageName() + "/" + R.raw.vocales);


        videoVocales.setMediaController(new MediaController(this));

        videoVocales.start();

    }
    }

