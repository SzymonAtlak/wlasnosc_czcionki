package com.example.wlasnosc_czcionki;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView size;
    private TextView textsize;
    private SeekBar bar;
    private Button accept;

    String[] cytaty = {
            "Dzień dobry",
            "Good morning",
            "Buenos dias"
    };

    int indeks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        size = findViewById(R.id.TextSize);
        textsize = findViewById(R.id.quoteTextView);
        bar = findViewById(R.id.SeekBar);
        accept = findViewById(R.id.quoteButton);

        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                size.setText("Rozmiar: " + progress);
                textsize.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        accept.setOnClickListener(v -> {
            indeks++;
            if (indeks == 3) {
                indeks = 0;
            }
            textsize.setText(cytaty[indeks]);
        });
    }
}