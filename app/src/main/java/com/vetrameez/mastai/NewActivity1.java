package com.vetrameez.mastai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class NewActivity1 extends AppCompatActivity {

    private Spinner spinner1, spinner2, spinner3, spinner4;

    private com.vetrameez.mastai.AppDataManager appDataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new1);

        appDataManager = AppDataManager.getInstance(this);

        // Initialize the spinners and button
        spinner1 = findViewById(R.id.spinner);
        spinner2 = findViewById(R.id.spinner2);
        spinner3 = findViewById(R.id.spinner3);
        spinner4 = findViewById(R.id.spinner4);

        // Populate the spinners with options
        ArrayAdapter<CharSequence> adapter1 = ArrayAdapter.createFromResource(this,
                R.array.spinner, android.R.layout.simple_spinner_item);
        ArrayAdapter<CharSequence> adapter2 = ArrayAdapter.createFromResource(this,
                R.array.spinner2, android.R.layout.simple_spinner_item);
        ArrayAdapter<CharSequence> adapter3 = ArrayAdapter.createFromResource(this,
                R.array.spinner3, android.R.layout.simple_spinner_item);
        ArrayAdapter<CharSequence> adapter4 = ArrayAdapter.createFromResource(this,
                R.array.spinner4, android.R.layout.simple_spinner_item);
        ArrayAdapter<CharSequence> adapter5 = ArrayAdapter.createFromResource(this,
                R.array.spinner5, android.R.layout.simple_spinner_item);

        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapter3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapter4.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapter5.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);


        spinner1.setAdapter(adapter1);
        spinner2.setAdapter(adapter2);
        spinner3.setAdapter(adapter3);
        spinner4.setAdapter(adapter4);

        spinner1.setSelection(adapter1.getPosition(appDataManager.getSelectedOption1()));
        spinner2.setSelection(adapter2.getPosition(appDataManager.getSelectedOption2()));
        spinner3.setSelection(adapter3.getPosition(appDataManager.getSelectedOption3()));
        spinner4.setSelection(adapter4.getPosition(appDataManager.getSelectedOption4()));


                Button button = findViewById(R.id.button);
                // Set a click listener for the button
                button.setOnClickListener(v -> {
                    String selectedOption1 = spinner1.getSelectedItem().toString();
                    String selectedOption2 = spinner2.getSelectedItem().toString();
                    String selectedOption3 = spinner3.getSelectedItem().toString();
                    String selectedOption4 = spinner4.getSelectedItem().toString();

                    appDataManager.setSelectedOption1(selectedOption1);
                    appDataManager.setSelectedOption2(selectedOption2);
                    appDataManager.setSelectedOption3(selectedOption3);
                    appDataManager.setSelectedOption4(selectedOption4);


                    // Determine the pattern of selection and open the respective activity
                    if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result1.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result2.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result3.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result4.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result5.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result6.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result7.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result8.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result4.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result7.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result9.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result9.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result4.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result4.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result9.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result9.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result9.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result10.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result10.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result10.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result16.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result16.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result16.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result17.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result10.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result10.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result17.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result19.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result19.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result19.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result19.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result20.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result20.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result21.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result22.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result22.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result22.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result23.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result26.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Normal")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result27.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result3F.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result3F.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result4.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result6.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result6.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result7.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result30.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result30.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result30.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result30.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result30.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result30.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result28.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result28.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result28.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result16.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result16.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result16.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result26.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result26.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result26.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result11.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result22.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result9.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);

                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result10.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result23.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result23.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result23.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result22.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result22.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result13.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result13.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result23.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result23.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result20.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result20.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result21.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result21.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result32.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result32.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result28.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result28.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result28.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result28.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result34.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result34.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result34.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result35.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result35.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result14.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result15.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result33.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result18.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result17.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result35.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result35.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result12.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result35.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result35.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result35.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result24.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result29.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result29.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result29.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result29.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result29.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result29.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result36.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result36.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result36.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result37.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result37.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result37.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result37.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result38.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result38.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result38.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result38.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result39.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result39.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result31.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result39.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result39.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result40.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result40.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result40.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result40.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result41.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result25.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Fever+Toxemia")) {
                        Intent intent = new Intent(NewActivity1.this, Result40.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result42.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result43.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result43.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result43.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result45.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result45.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result45.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Normal") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result47.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result45.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result45.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result45.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pinkish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result45.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result44.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result40.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result47.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result47.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result46.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Red") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result47.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result48.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result48.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result48.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result48.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result50.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result50.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result50.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Pure Blood") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result50.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result51.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Normal") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result52.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result52.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result52.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result53.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result53.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Clots") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result53.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Small Abscess") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Hard") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Fibrosis") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result49.class);
                        startActivity(intent);
                    } else if (selectedOption1.equals("Watery") && selectedOption2.equals("Gangrene") && selectedOption3.equals("Brownish") && selectedOption4.equals("Hypothermia/Downer")) {
                        Intent intent = new Intent(NewActivity1.this, Result53.class);
                        startActivity(intent);

                    } else {
                        Intent intent = new Intent(NewActivity1.this, DefaultResults.class);
                        startActivity(intent);
                    }
                    Button ulcer_button = findViewById(R.id.ulcer_button);
                    ulcer_button.setOnClickListener(buttonView2 -> {
                        Intent intent1 = new Intent(NewActivity1.this, Result55.class);
                        startActivity(intent1);

                        Button vesicles_button = findViewById(R.id.vesicles_button);
                        vesicles_button.setOnClickListener(buttonView3 -> {
                            Intent intent2 = new Intent(NewActivity1.this, Result54.class);
                            startActivity(intent2);
                }); 
            });
        });
    }  }