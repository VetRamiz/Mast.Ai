package com.vetrameez.mastai;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class DoseCalculation extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dose_calculation);
        Button button5 = findViewById(R.id.button5);
        Button button6 = findViewById(R.id.button6);

        AdView mAdView = findViewById(R.id.adView);
        MobileAds.initialize(this);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);

        AdView mAdView2 = findViewById(R.id.adView2);
        MobileAds.initialize(this);
        AdRequest adRequest2 = new AdRequest.Builder().build();
        mAdView2.loadAd(adRequest2);


        button5.setOnClickListener(buttonView5 -> {
            Intent intent = new Intent(DoseCalculation.this, Buffalo_Dosage.class);
            startActivity(intent);
        });

        button6.setOnClickListener(buttonView6 -> {
            Intent intent = new Intent(DoseCalculation.this, Goat_Dosage.class); // Change NewActivity1 to the desired activity
            startActivity(intent);
        });
    }
}