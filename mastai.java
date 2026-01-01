package com.example.mastai;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class NewActivity2 extends AppCompatActivity {

    private Spinner spinner1, spinner2, spinner3, spinner4, spinner5; // Add the required number of spinners

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new1);

        // Initialize the spinners and button
        spinner1 = findViewById(R.id.spinner);
        spinner2 = findViewById(R.id.spinner2);
        spinner3 = findViewById(R.id.spinner3);
        spinner4= findViewById(R.id.spinner4);
        spinner5= findViewById(R.id.spinner5);
        Button button = findViewById(R.id.button);

        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt("button1_selection", spinner1.getSelectedItemPosition());
        editor.putInt("button2_selection", spinner2.getSelectedItemPosition());
        editor.putInt("button3_selection", spinner3.getSelectedItemPosition());
        editor.putInt("button4_selection", spinner4.getSelectedItemPosition());
        editor.putInt("button5_selection", spinner5.getSelectedItemPosition());

        editor.apply();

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
        spinner5.setAdapter(adapter5);

        // Set a click listener for the button
        button.setOnClickListener(v -> {
            // Get the selected options from the spinners
            String selectedOption1 = spinner1.getSelectedItem().toString();
            String selectedOption2 = spinner2.getSelectedItem().toString();
            String selectedOption3 = spinner3.getSelectedItem().toString();
            String selectedOption4= spinner4.getSelectedItem(). toString();
            String selectedOption5= spinner5.getSelectedItem(). toString();

            // Determine the pattern of selection and open the respective activity
            if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result1.class);
                intent.putExtra("result", "Result 1");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result2.class);
                intent.putExtra("result", "Result 2");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result3.class);
                intent.putExtra("result", "Result 3");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
               Intent intent= new Intent(NewActivity2.this, Result4.class);
               intent.putExtra("result", "Result4");
               startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result5.class);
                intent.putExtra("result", "Result5");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result6.class);
                intent.putExtra("result", "Result6");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result7.class);
                intent.putExtra("result", "Result7");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result8.class);
                intent.putExtra("result", "Result8");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result4.class);
                intent.putExtra("result", "Result4");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result7.class);
                intent.putExtra("result", "Result7");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result9.class);
                intent.putExtra("result", "Result9");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result9.class);
                intent.putExtra("result", "Result9");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result4.class);
                intent.putExtra("result", "Result4");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result4.class);
                intent.putExtra("result", "Result4");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result9.class);
                intent.putExtra("result", "Result9");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result9.class);
                intent.putExtra("result", "Result9");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result9.class);
                intent.putExtra("result", "Result9");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result10.class);
                intent.putExtra("result", "Result10");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result10.class);
                intent.putExtra("result", "Result10");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result10.class);
                intent.putExtra("result", "Result10");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result 11");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result16.class);
                intent.putExtra("result", "Result16");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result16.class);
                intent.putExtra("result", "Result16");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result16.class);
                intent.putExtra("result", "Result16");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result17.class);
                intent.putExtra("result", "Result17");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result10.class);
                intent.putExtra("result", "Result17");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result10.class);
                intent.putExtra("result", "Result17");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result17.class);
                intent.putExtra("result", "Result17");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result 14");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result19.class);
                intent.putExtra("result", "Result19");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result19.class);
                intent.putExtra("result", "Result19");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result19.class);
                intent.putExtra("result", "Result19");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result19.class);
                intent.putExtra("result", "Result19");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result 11");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result20.class);
                intent.putExtra("result", "Result20");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result20.class);
                intent.putExtra("result", "Result20");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result21.class);
                intent.putExtra("result", "Result21");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result22.class);
                intent.putExtra("result", "Result22");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result22.class);
                intent.putExtra("result", "Result22");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result22.class);
                intent.putExtra("result", "Result22");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result23.class);
                intent.putExtra("result", "Result23");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result 24");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result26.class);
                intent.putExtra("result", "Result26");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result27.class);
                intent.putExtra("result", "Result 27");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result3F.class);
                intent.putExtra("result", "Result 3F");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result3F.class);
                intent.putExtra("result", "Result 3F");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result4.class);
                intent.putExtra("result", "Result4");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result6.class);
                intent.putExtra("result", "Result6");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result6.class);
                intent.putExtra("result", "Result6");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result7.class);
                intent.putExtra("result", "Result7");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result30.class);
                intent.putExtra("result", "Result30");
                startActivity(intent);

            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result30.class);
                intent.putExtra("result", "Result30");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result30.class);
                intent.putExtra("result", "Result30");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result30.class);
                intent.putExtra("result", "Result30");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result30.class);
                intent.putExtra("result", "Result30");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result30.class);
                intent.putExtra("result", "Result30");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result28.class);
                intent.putExtra("result", "Result28");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result28.class);
                intent.putExtra("result", "Result28");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result28.class);
                intent.putExtra("result", "Result28");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result 12");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result16.class);
                intent.putExtra("result", "Result16");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result16.class);
                intent.putExtra("result", "Result16");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result11");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result16.class);
                intent.putExtra("result", "Result16");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result26.class);
                intent.putExtra("result", "Result26");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result26.class);
                intent.putExtra("result", "Result26");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result26.class);
                intent.putExtra("result", "Result26");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result11.class);
                intent.putExtra("result", "Result 11");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result22.class);
                intent.putExtra("result", "Result22");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result9.class);
                intent.putExtra("result", "Result9");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result10.class);
                intent.putExtra("result", "Result10");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result23.class);
                intent.putExtra("result", "Result23");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result23.class);
                intent.putExtra("result", "Result23");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result23.class);
                intent.putExtra("result", "Result23");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result22.class);
                intent.putExtra("result", "Result 22");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result22.class);
                intent.putExtra("result", "Result22");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result13.class);
                intent.putExtra("result", "Result13");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result13.class);
                intent.putExtra("result", "Result13");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result23.class);
                intent.putExtra("result", "Result23");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result23.class);
                intent.putExtra("result", "Result23");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result20.class);
                intent.putExtra("result", "Result 20");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result20.class);
                intent.putExtra("result", "Result20");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result21.class);
                intent.putExtra("result", "Result21");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result21.class);
                intent.putExtra("result", "Result21");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            }  else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result32.class);
                intent.putExtra("result", "Result 32");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result32.class);
                intent.putExtra("result", "Result 32");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result3F.class);
                intent.putExtra("result", "Result 3F");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result28.class);
                intent.putExtra("result", "Result28");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result28.class);
                intent.putExtra("result", "Result28");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result28.class);
                intent.putExtra("result", "Result28");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);

            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result34.class);
                intent.putExtra("result", "Result34");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result34.class);
                intent.putExtra("result", "Result34");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result34.class);
                intent.putExtra("result", "Result34");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result35.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result35.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result 14");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result14.class);
                intent.putExtra("result", "Result14");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result15.class);
                intent.putExtra("result", "Result15");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result33.class);
                intent.putExtra("result", "Result33");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result18.class);
                intent.putExtra("result", "Result18");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result17.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result35.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result35.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result12.class);
                intent.putExtra("result", "Result12");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result35.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result35.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result35.class);
                intent.putExtra("result", "Result35");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result 24");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result24.class);
                intent.putExtra("result", "Result24");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result29.class);
                intent.putExtra("result", "Result29");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result29.class);
                intent.putExtra("result", "Result29");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result29.class);
                intent.putExtra("result", "Result29");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result29.class);
                intent.putExtra("result", "Result29");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result29.class);
                intent.putExtra("result", "Result29");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result29.class);
                intent.putExtra("result", "Result29");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result36.class);
                intent.putExtra("result", "Result36");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result36.class);
                intent.putExtra("result", "Result36");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result36.class);
                intent.putExtra("result", "Result36");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result37.class);
                intent.putExtra("result", "Result37");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result37.class);
                intent.putExtra("result", "Result37");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result37.class);
                intent.putExtra("result", "Result37");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result37.class);
                intent.putExtra("result", "Result37");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result38.class);
                intent.putExtra("result", "Result 38");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result38.class);
                intent.putExtra("result", "Result38");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result38.class);
                intent.putExtra("result", "Result38");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result38.class);
                intent.putExtra("result", "Result38");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result39.class);
                intent.putExtra("result", "Result39");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result39.class);
                intent.putExtra("result", "Result39");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result31.class);
                intent.putExtra("result", "Result31");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result39.class);
                intent.putExtra("result", "Result39");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result39.class);
                intent.putExtra("result", "Result39");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result40.class);
                intent.putExtra("result", "Result40");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result 41");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result40.class);
                intent.putExtra("result", "Result40");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result40.class);
                intent.putExtra("result", "Result40");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result40.class);
                intent.putExtra("result", "Result40");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result41.class);
                intent.putExtra("result", "Result41");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result25.class);
                intent.putExtra("result", "Result25");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Fever+Toxemia")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result40.class);
                intent.putExtra("result", "Result40");
                startActivity(intent);
            }  else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result42.class);
                intent.putExtra("result", "Result 42");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result43.class);
                intent.putExtra("result", "Result 43");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result43.class);
                intent.putExtra("result", "Result 43");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result43.class);
                intent.putExtra("result", "Result43");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result45.class);
                intent.putExtra("result", "Result45");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);

            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result45.class);
                intent.putExtra("result", "Result45");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result45.class);
                intent.putExtra("result", "Result45");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result47.class);
                intent.putExtra("result", "Result47");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result 44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result45.class);
                intent.putExtra("result", "Result45");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result45.class);
                intent.putExtra("result", "Result45");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result45.class);
                intent.putExtra("result", "Result45");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pinkish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result45.class);
                intent.putExtra("result", "Result45");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result44.class);
                intent.putExtra("result", "Result44");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result40.class);
                intent.putExtra("result", "Result40");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result47.class);
                intent.putExtra("result", "Result47");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Resul46");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result47.class);
                intent.putExtra("result", "Result47");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result47");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result47");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result46.class);
                intent.putExtra("result", "Result47");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Red")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result47.class);
                intent.putExtra("result", "Result47");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result48.class);
                intent.putExtra("result", "Result48");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result48.class);
                intent.putExtra("result", "Result48");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result48.class);
                intent.putExtra("result", "Result48");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result48.class);
                intent.putExtra("result", "Result48");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result50.class);
                intent.putExtra("result", "Result50");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result50.class);
                intent.putExtra("result", "Result50");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result50.class);
                intent.putExtra("result", "Result50");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Pure Blood")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result50.class);
                intent.putExtra("result", "Result50");
                startActivity(intent);
            }else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")){
                Intent intent = new Intent(NewActivity2.this, Result51.class);
                intent.putExtra("result", "Result51");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes") && selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Normal")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result52.class);
                intent.putExtra("result", "Result 52");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result52.class);
                intent.putExtra("result", "Result52");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result52.class);
                intent.putExtra("result", "Result52");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result53.class);
                intent.putExtra("result", "Result53");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent= new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Flakes")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result53.class);
                intent.putExtra("result", "Result53");
                startActivity(intent);
            }  else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Clots")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result53.class);
                intent.putExtra("result", "Result53");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Small Abscess")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);

            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Hard")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Fibrosis")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result49.class);
                intent.putExtra("result", "Result49");
                startActivity(intent);
            } else if (selectedOption1.equals("Watery")&& selectedOption2.equals("Gangrene")&& selectedOption3.equals("Brownish")&& selectedOption4.equals("Hypothermia/Downer")&& selectedOption5.equals("Normal")) {
                Intent intent = new Intent(NewActivity2.this, Result53.class);
                intent.putExtra("result", "Result53");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Ulceration")){
                Intent intent = new Intent(NewActivity2.this, Result54.class);
                intent.putExtra("result", "Result 54");
                startActivity(intent);
            } else if (selectedOption1.equals("Normal") && selectedOption2.equals("Normal")&& selectedOption3.equals("Normal")&& selectedOption4.equals("Normal")&& selectedOption5.equals("Vesicles")){
                Intent intent = new Intent(NewActivity2.this, Result54.class);
                intent.putExtra("result", "Result 54");
                startActivity(intent);


            } else {Intent intent = new Intent(NewActivity2.this, DefaultResult.class);
                startActivity(intent);
            }
        });
    }
}
