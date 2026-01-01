package com.vetrameez.mastai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class DrugInteractions extends AppCompatActivity {

    private Spinner spinnerFirstDrug, spinnerSecondDrug;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_drug_interactions);

        spinnerFirstDrug = findViewById(R.id.spinnerFirstDrug);
        spinnerSecondDrug = findViewById(R.id.spinnerSecondDrug);

        ArrayAdapter<CharSequence> adapter1 = ArrayAdapter.createFromResource(this,
                R.array.spinnerFirstDrug, android.R.layout.simple_spinner_item);
        ArrayAdapter<CharSequence> adapter2 = ArrayAdapter.createFromResource(this,
                R.array.spinnerSecondDrug, android.R.layout.simple_spinner_item);

        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        AdView mAdView = findViewById(R.id.adView);
        MobileAds.initialize(this);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);


        spinnerFirstDrug.setAdapter(adapter1);
        spinnerSecondDrug.setAdapter(adapter2);

        Button button = findViewById(R.id.check);
        // Set a click listener for the button
        button.setOnClickListener(v -> {
            String selectedOption1 = spinnerFirstDrug.getSelectedItem().toString();
            String selectedOption2 = spinnerSecondDrug.getSelectedItem().toString();

            if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, fda.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, fda.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this,noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Penicillin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this,noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Oxytetracycline") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this,Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, fda.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this,noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Amoxicillin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this,Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Cefixime") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Ceftriaxone") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, fda.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, fda.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Gentamycin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this,not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this,antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Enrofloxacin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tylosin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Spectinomycin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this,Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this,Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, fda.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this,Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this,Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this,noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Metronidazole") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Chloramphenicol") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Lincomycin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Trimethoprim") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Streptomycin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Colistin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tulathromycin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Clarithromycin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Florfenicol") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Metronidazole")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this,not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Tiamulin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this,Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Rifampin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Norfloxacin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, noeffect.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Erythromycin") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Doxycycline") && selectedOption2.equals("Bacitracin")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Penicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Oxytetracycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Amoxicillin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Cefixime")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Ceftriaxone")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Gentamycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Enrofloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Tylosin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Spectinomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Chloramphenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Lincomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Trimethoprim")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Streptomycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Colistin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Tulathromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Clarithromycin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Florfenicol")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Tiamulin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Rifampin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Norfloxacin")) {
                Intent intent = new Intent(DrugInteractions.this, not_studied.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Erythromycin")) {
                Intent intent = new Intent(DrugInteractions.this, Double.class);
                startActivity(intent);
            } else if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Doxycycline")) {
                Intent intent = new Intent(DrugInteractions.this, antagonism.class);
                startActivity(intent);
            } else {
                if (selectedOption1.equals("Bacitracin") && selectedOption2.equals("Bacitracin")) {
                    Toast.makeText(this, "Same Antibiotic (Caution: Overdose)", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "Same Antibiotic (Caution: Overdose)", Toast.LENGTH_LONG).show();
                }
            }


        });
    }}
