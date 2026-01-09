package com.example.e_vidhya;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class secondActivity extends AppCompatActivity {
    MaterialCardView cardDS, cardAndroid, cardWeb, cardPython, cardAI, cardCyber;
    Button btnContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        cardDS = findViewById(R.id.cardDS);
        cardAndroid = findViewById(R.id.cardAndroid);
        cardWeb = findViewById(R.id.cardWeb);
        cardPython = findViewById(R.id.cardPython);
        cardAI = findViewById(R.id.cardAI);
        cardCyber = findViewById(R.id.cardCyber);
        btnContact = findViewById(R.id.btnContact);

        cardDS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              Intent intent = new Intent(secondActivity.this, dataScienceActivity.class);
               startActivity(intent);
            }
        });

       cardAndroid.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Intent intent = new Intent(secondActivity.this, androidActivity.class);
               startActivity(intent);
           }
       });
//
        cardWeb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(secondActivity.this, webDev.class);
                startActivity(intent);
            }
        });
//
        cardPython.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(secondActivity.this, pythonProgramming.class);
                startActivity(intent);
            }
        });
//
        cardAI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(secondActivity.this, artificialIntelligent.class);
                startActivity(intent);
            }
        });
//
        cardCyber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(secondActivity.this, cyberSecurity.class);
                startActivity(intent);

            }
        });

         btnContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(secondActivity.this, "Opening Dialer.....", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:9974150236"));
                startActivity(intent);

            }

        });
    }
}