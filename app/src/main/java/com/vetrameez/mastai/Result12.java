package com.vetrameez.mastai;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;


public class Result12 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result12);

        CardView myCardView = findViewById(R.id.cardView2);
        myCardView.setOnClickListener(v -> {

             Intent intent = new Intent(Result12.this, med.class);
             startActivity(intent);
        });
    }
}
