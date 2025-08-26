package com.example.semaforo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView ivRed1;
    ImageView ivYellow1;
    ImageView ivGreen1;

    ImageView ivRed2;
    ImageView ivYellow2;
    ImageView ivGreen2;

    Button btnHilo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivRed1 = findViewById(R.id.ivRed1);
        ivYellow1 = findViewById(R.id.ivYellow1);
        ivGreen1 = findViewById(R.id.ivGreen1);

        ivRed2 = findViewById(R.id.ivRed2);
        ivYellow2 = findViewById(R.id.ivYellow2);
        ivGreen2 = findViewById(R.id.ivGreen2);

        btnHilo = findViewById(R.id.btnHilo);

        btnHilo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Thread hiloSemaforo = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        while (true) {

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    definirColores(1f, 0.3f, 0.3f, 0.3f, 0.3f, 1f);
                                }
                            });
                            try { Thread.sleep(5000); } catch (InterruptedException e) { e.printStackTrace(); }

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    definirColores(1f, 0.3f, 0.3f, 0.3f, 1f, 0.3f);
                                }
                            });
                            try { Thread.sleep(5000); } catch (InterruptedException e) { e.printStackTrace(); }

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    definirColores(0.3f, 0.3f, 1f, 1f, 0.3f, 0.3f);
                                }
                            });
                            try { Thread.sleep(5000); } catch (InterruptedException e) { e.printStackTrace(); }

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    definirColores(0.3f, 1f, 0.3f, 1f, 0.3f, 0.3f);
                                }
                            });
                            try { Thread.sleep(5000); } catch (InterruptedException e) { e.printStackTrace(); }

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    definirColores(1f, 0.3f, 0.3f, 0.3f, 0.3f, 1f);
                                }
                            });
                            try { Thread.sleep(5000); } catch (InterruptedException e) { e.printStackTrace(); }

                        }
                    }
                });
                hiloSemaforo.start();
            }
        });
    }

    private void definirColores(float red1, float yellow1, float green1, float red2, float yellow2, float green2) {
        ivRed1.setAlpha(red1);
        ivYellow1.setAlpha(yellow1);
        ivGreen1.setAlpha(green1);
        ivRed2.setAlpha(red2);
        ivYellow2.setAlpha(yellow2);
        ivGreen2.setAlpha(green2);
    }
}
