package com.vetrameez.mastai;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

import java.lang.Double;

public class Buffalo_Dosage extends AppCompatActivity {

    Spinner spinnerDrug;
    EditText mgMlEditText;
    EditText animalWeightEditText;
    EditText dosageMlEditText;
    EditText dosageMlMaxEdittext;
    Button calculateDosageButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buffalo_dosage);

        AdView mAdView = findViewById(R.id.adView);
        MobileAds.initialize(this);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);



        spinnerDrug = findViewById(R.id.spinnerDrug);
        mgMlEditText = findViewById(R.id.mg_ml);
        animalWeightEditText = findViewById(R.id.animal_weight);
        dosageMlEditText = findViewById(R.id.dosage_ml);
        dosageMlMaxEdittext= findViewById(R.id.maxdosage_ml);
        calculateDosageButton = findViewById(R.id.calculate_dosage);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.spinnerFirstDrug, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDrug.setAdapter(adapter);

        calculateDosageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDosage();
            }
        });
    }

    private void calculateDosage() {
        String selectedDrug = spinnerDrug.getSelectedItem().toString();
        String mgMlString = mgMlEditText.getText().toString();
        String animalWeightString = animalWeightEditText.getText().toString();

        double dosagePerKg;
        double minimumDosage;
        double maximumDosage;


        if (!selectedDrug.isEmpty() && !mgMlString.isEmpty() && !animalWeightString.isEmpty()) {


            double mgMl = Double.parseDouble(mgMlString);
            double animalWeight = Double.parseDouble(animalWeightString);

            // Determine dosage per kg based on the selected drug
            switch (selectedDrug) {
                case "Oxytetracycline":
                case "Ceftriaxone":
                case "Chloramphenicol":
                case "Florfenicol":
                case "Spectinomycin":
                    dosagePerKg = 20; // Example dosage per kg for Enrofloxacin
                    break;
                case "Amoxicillin":
                case "Rifampin":
                case "Norfloxacin":
                    dosagePerKg = 15; // Example dosage per kg for Florfenicol
                    break;
                case "Cefixime":
                    dosagePerKg= 8;
                    break;
                case "Gentamycin":
                case "Streptomycin":
                case "Clarithromycin":
                    dosagePerKg = 5;
                    break;
                case "Enrofloxacin":
                    dosagePerKg= 3;
                    break;
                case "Doxycycline":
                case "Erythromycin":
                    dosagePerKg= 4;
                    break;
                case "Tylosin":
                case "Tiamulin":
                case "Lincomycin":
                case "Metronidazole":
                    dosagePerKg= 10;
                    break;
                case "Trimethoprim":
                    dosagePerKg= 25;
                    break;
                case "Colistin":
                    dosagePerKg= 50000;
                    Toast.makeText(getApplicationContext(), "Caution: This medicine uses I.U. as dosage", Toast.LENGTH_LONG).show();
                    break;
                case "Tulathromycin":
                    dosagePerKg= 2.5;
                    break;
                case "Bacitracin":
                    dosagePerKg= 0.1;
                    break;
                case "Penicillin":
                    dosagePerKg= 20000;
                    Toast.makeText(getApplicationContext(), "Caution: This medicine uses I.U. as dosage", Toast.LENGTH_SHORT).show();
                    break;


                default:
                    // Default dosage per kg, if drug not found
                    dosagePerKg = 0;
                    break;
            }

            if (dosagePerKg != 0) {
                minimumDosage = (dosagePerKg * animalWeight) / mgMl;
                maximumDosage = minimumDosage * 1.2; // Example: maximum dosage is 20% higher than minimum dosage

                // Set the minimum dosage
                dosageMlEditText.setText(String.valueOf(minimumDosage));

                // Set the maximum dosage
                dosageMlMaxEdittext.setText(String.valueOf(maximumDosage));
            } else {
                dosageMlEditText.setHint(R.string.dosage_ml_hint);
                dosageMlMaxEdittext.setText("");
            }
        }
    }

}
