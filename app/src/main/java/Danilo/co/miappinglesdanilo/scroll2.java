package Danilo.co.miappinglesdanilo;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class scroll2 extends AppCompatActivity {
    ImageView imgSol, imgMercurio, imgVenus, imgTierra, imgMarte, imgJupiter, imgSaturno, imgneptuno, imgUrano;
    MediaPlayer sndsol, sndMercurio, sndVenus, sndTierra, sndMarte, sndJupiter, sndSaturno, sndNeptuno, sndUrano;
    boolean reproducir1 = false, reproducir2 = false, reproducir3 = false, reproducir4 = false, reproducir5 = false, reproducir6 = false,reproducir7 = false, reproducir8 = false, reproducir9 = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_scroll2);

        imgSol = findViewById(R.id.imgSol);
        sndsol = MediaPlayer.create(this, R.raw.sol);
        imgSol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if ( reproducir1) {
                    sndsol.pause();
                    sndsol.seekTo(0);
                } else {
                    sndsol.start();
                }
                reproducir1 = !reproducir1;
            }
        });

        imgMercurio = findViewById(R.id.imgMercurio);
        sndMercurio = MediaPlayer.create(this, R.raw.mercurio);
        imgMercurio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir2) {
                    sndMercurio.pause();
                    sndMercurio.seekTo(0);
                } else {
                    sndMercurio.start();
                }
                reproducir2 = !reproducir2;
            }
        });

        imgVenus = findViewById(R.id.imgVenus);
        sndVenus = MediaPlayer.create(this, R.raw.venus);
        imgVenus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir3) {
                    sndVenus.pause();
                    sndVenus.seekTo(0);
                } else {
                    sndVenus.start();
                }
                reproducir3 = !reproducir3;
            }
        });

        imgTierra = findViewById(R.id.imgtierra);
        sndTierra = MediaPlayer.create(this, R.raw.tierra);
        imgTierra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir4) {
                    sndTierra.pause();
                    sndTierra.seekTo(0);
                } else {
                    sndTierra.start();
                }
                reproducir4 = !reproducir4;
            }
        });
        imgMarte = findViewById(R.id.imgMarte);
        sndMarte = MediaPlayer.create(this, R.raw.marte);
        imgMarte.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir5) {
                    sndMarte.pause();
                    sndMarte.seekTo(0);
                } else {
                    sndMarte.start();
                }
                reproducir5 = !reproducir5;
            }
        });

        imgJupiter = findViewById(R.id.imgJupiter);
        sndJupiter = MediaPlayer.create(this, R.raw.jupiter);
        imgJupiter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir6) {
                    sndJupiter.pause();
                    sndJupiter.seekTo(0);
                } else {
                    sndJupiter.start();
                }
                reproducir6 = !reproducir6;
            }
        });
        imgSaturno = findViewById(R.id.imgSaturno);
        sndSaturno = MediaPlayer.create(this, R.raw.saturno);
        imgSaturno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir7) {
                    sndSaturno.pause();
                    sndSaturno.seekTo(0);
                } else {
                    sndSaturno.start();
                }
                reproducir7 = !reproducir7;
            }
        });
        imgneptuno = findViewById(R.id.imgNeptuno);
        sndNeptuno = MediaPlayer.create(this, R.raw.neptuno);
        imgneptuno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir8) {
                    sndNeptuno.pause();
                    sndNeptuno.seekTo(0);
                } else {
                    sndNeptuno.start();
                }
                reproducir8 = !reproducir8;
            }
        });
        imgUrano = findViewById(R.id.imgUrano);
        sndUrano = MediaPlayer.create(this, R.raw.urano);
        imgUrano.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (reproducir9) {
                    sndUrano.pause();
                    sndUrano.seekTo(0);
                } else {
                    sndUrano.start();
                }
                reproducir9 = !reproducir9;
            }
        });
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (sndsol != null) {
            sndsol.release();
            sndsol = null;
        }
        if (sndMercurio != null) {
            sndMercurio.release();
            sndMercurio = null;
        }
        if (sndVenus != null) {
            sndVenus.release();
            sndVenus = null;
        }
        if (sndTierra != null) {
            sndTierra.release();
            sndTierra = null;
        }
        if (sndMarte != null) {
            sndMarte.release();
            sndMarte = null;
        }
        if (sndJupiter != null) {
            sndJupiter.release();
            sndJupiter = null;
        }
        if (sndSaturno != null) {
            sndSaturno.release();
            sndSaturno = null;
        }
        if (sndNeptuno != null) {
            sndNeptuno.release();
            sndNeptuno = null;
        }
        if (sndUrano != null) {
            sndUrano.release();
            sndUrano = null;

        }

    }
}