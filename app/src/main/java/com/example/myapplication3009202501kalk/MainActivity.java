package com.example.myapplication3009202501kalk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    Button b0;
    Button b1;
    Button b2;
    Button b3;
    Button b4;
    Button b5;
    Button b6;
    Button b7;
    Button b8;
    Button b9;

//    usable buttmons

    Button bclear;
    Button bback;
    Button bproc;
    Button bdziel;
    Button bmnoz;
    Button bmin;
    Button bplus;
    Button bpi;
    Button bdot;
    Button bequal;

//    editText
    EditText editText;

// dane
    String Liczba = "";
    float liczbaCashe1 = 0;
    float liczbaCashe2;
    float liczbaCashe3;
    String dzialanie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        b0 = findViewById(R.id.b0);
        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);
        b3 = findViewById(R.id.b3);
        b4 = findViewById(R.id.b4);
        b5 = findViewById(R.id.b5);
        b6 = findViewById(R.id.b6);
        b7 = findViewById(R.id.b7);
        b8 = findViewById(R.id.b8);
        b9 = findViewById(R.id.b9);

        // usable buttmons

        bclear = findViewById(R.id.bclear);
        bback = findViewById(R.id.bback);
        bproc = findViewById(R.id.bproc);
        bdziel = findViewById(R.id.bdziel);
        bmnoz = findViewById(R.id.bmnoz);
        bmin = findViewById(R.id.bmin);
        bplus = findViewById(R.id.bplus);
        bpi = findViewById(R.id.bpi);
        bdot = findViewById(R.id.bdot);
        bequal = findViewById(R.id.bequal);

        // editText

        editText = findViewById(R.id.editText);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        b0.setOnClickListener(v -> editText.setText(Liczba += "0"));
        b1.setOnClickListener(v -> editText.setText(Liczba += "1"));
        b2.setOnClickListener(v -> editText.setText(Liczba += "2"));
        b3.setOnClickListener(v -> editText.setText(Liczba += "3"));
        b4.setOnClickListener(v -> editText.setText(Liczba += "4"));
        b5.setOnClickListener(v -> editText.setText(Liczba += "5"));
        b6.setOnClickListener(v -> editText.setText(Liczba += "6"));
        b7.setOnClickListener(v -> editText.setText(Liczba += "7"));
        b8.setOnClickListener(v -> editText.setText(Liczba += "8"));
        b9.setOnClickListener(v -> editText.setText(Liczba += "9"));
        bdot.setOnClickListener(v -> editText.setText(Liczba += "."));

        bclear.setOnClickListener(v -> {
            Liczba = "";
            liczbaCashe1 = 0;
            liczbaCashe2 = 0;
            liczbaCashe3 = 0;

            editText.setText("");
        });

        bback.setOnClickListener(v -> {
            Liczba = Liczba.substring(0, Liczba.length() - 1);
            editText.setText(Liczba);
        });

        bproc.setOnClickListener(v -> {
            dzialanie = "proc";
            if (liczbaCashe1 == 0) {
                pobierz();
            } else {
                oblicz();
            }
        });

        bdziel.setOnClickListener(v -> {
            dzialanie = "dziel";
            if (liczbaCashe1 == 0) {
                pobierz();
            } else {
                oblicz();
            }
        });

        bmnoz.setOnClickListener(v -> {
            dzialanie = "mnoz";
            if (liczbaCashe1 == 0) {
                pobierz();
            } else {
                oblicz();
            }
        });

        bmin.setOnClickListener(v -> {
            dzialanie = "min";

            if (liczbaCashe1 == 0) {
                pobierz();
            } else {
                oblicz();
            }
        });

        bplus.setOnClickListener(v -> {
            dzialanie = "plus";

            if (liczbaCashe1 == 0) {
                pobierz();
            } else {
                oblicz();
            }
        });

        bpi.setOnClickListener(v -> {
            dzialanie = "pio";

            pobierz();
            liczbaCashe3 = (float) (liczbaCashe1 * 3.14);

            editText.setText(String.valueOf(liczbaCashe3));

            liczbaCashe1 = liczbaCashe3;
            liczbaCashe2 = 0;
            liczbaCashe3 = 0;
        });

        bequal.setOnClickListener(v -> {
            oblicz();
        });
    }

    private void pobierz(){
        liczbaCashe1 = Float.parseFloat(editText.getText().toString());
        editText.setText("");
        Liczba = "";
    }
    private void oblicz(){
        liczbaCashe2 = Float.parseFloat(editText.getText().toString());
        liczbaCashe3 = liczbaCashe1 + liczbaCashe2;

        if(dzialanie == "plus"){
            liczbaCashe3 = liczbaCashe1 + liczbaCashe2;
        } else if (dzialanie == "min") {
            liczbaCashe3 = liczbaCashe1 - liczbaCashe2;
        } else if (dzialanie == "mnoz") {
            liczbaCashe3 = liczbaCashe1 * liczbaCashe2;
        } else if (dzialanie == "dziel") {
            liczbaCashe3 = liczbaCashe1 / liczbaCashe2;
        } else if (dzialanie == "proc") {
            liczbaCashe3 = liczbaCashe1 / liczbaCashe2 * 100;
        }

        editText.setText(String.valueOf(liczbaCashe3));

        liczbaCashe1 = liczbaCashe3;
        liczbaCashe2 = 0;
        liczbaCashe3 = 0;
        Liczba = "";
    }
}