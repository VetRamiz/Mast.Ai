package com.vetrameez.mastai;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class Disclaimer extends AppCompatActivity {

    private static final int DELAY_TIME_MILLISECONDS = 2000; // 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disclaimer); // Set your disclaimer layout

        new Handler().postDelayed(() -> {
            // Start MainActivity after 2 seconds
            Intent intent = new Intent(Disclaimer.this, MainActivity.class);
            startActivity(intent);
            finish(); // Close the Disclaimer activity
        }, DELAY_TIME_MILLISECONDS);
    }
}
