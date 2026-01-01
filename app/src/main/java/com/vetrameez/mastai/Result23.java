package com.vetrameez.mastai;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;

public class Result23 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result23);
        CardView myCardView = findViewById(R.id.cardView2);
        myCardView.setOnClickListener(v -> {

            Intent intent = new Intent(Result23.this, med.class);
            startActivity(intent);
        });
    }
}
