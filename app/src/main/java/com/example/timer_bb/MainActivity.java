package com.example.timer_bb;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button buttonStart, buttonStop, buttonReset;
    TextView textViewCzas;
    int ileSekund = 0;
    boolean czyLiczy = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        textViewCzas = findViewById(R.id.buttonCzas);
        buttonStart = findViewById(R.id.button);
        buttonStop = findViewById(R.id.button2);
        buttonReset = findViewById(R.id.button3);

        Handler handler = new Handler();
        handler.post(
                new Runnable() {
                    @Override
                    public void run() {
                        if(czyLiczy){
                            ileSekund++;
                            //textViewCzas.setText(""+ileSekund);
                            wyswietlCzas(ileSekund);
                        }
                        handler.postDelayed(this, 1000);
                    }
                }
        );

        buttonStart.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        czyLiczy = true;
                    }
                }
        );
        buttonStop.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        czyLiczy = false;
                    }
                }
        );
        buttonReset.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        czyLiczy = false;
                        ileSekund=0;
                        textViewCzas.setText("00:00:00");
                    }
                }
        );
    }

    private void wyswietlCzas(int ile){
        int sekund = ile%60;
        int minuty = (ile/60)%60;
        int godziny = ile/3600;
        textViewCzas.setText(String.format("%02d:%02d:%02d", godziny, minuty, sekund));
    }
}