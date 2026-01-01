package com.vetrameez.mastai;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class med extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_med);
        Button med = findViewById(R.id.med);
        med.setOnClickListener(buttonView2 -> {
            Intent intent = new Intent(med.this, DrugInteractions.class);
            startActivity(intent);

        });
}}