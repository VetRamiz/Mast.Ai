package com.example.mastai;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class NewActivity1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new1);
        ArrayList<String> spinnerOptions= new ArrayList<>(Arrays.asList("Normal", "Flakes", "Clots", "Watery"));
        ArrayList<String> spinner2Options= new ArrayList<>(Arrays.asList("Normal", "Small Abscess", "Hard", "Fibrosis", "Gangrene"));
        ArrayList<String> spinner3Options= new ArrayList<>(Arrays.asList("Normal", "Pinkish", "Red", "Pure Blood", "Brownish"));
        ArrayList<String> spinner4Options= new ArrayList<>(Arrays.asList("Normal", "Fever", "Fever+Toxemia", "Hypothermia/Downer"));
        ArrayList<String> spinner5Options= new ArrayList<>(Arrays.asList("Normal", "Ulceration", "Vesicles"));
        Spinner spinner= findViewById(R.id.spinner);
        Spinner spinner2= findViewById(R.id.spinner2);
        Spinner spinner3= findViewById(R.id.spinner3);
        Spinner spinner4= findViewById(R.id.spinner4);
        Spinner spinner5= findViewById(R.id.spinner5);
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, spinnerOptions);
        ArrayAdapter<String> spinner2Adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, spinner2Options);
        ArrayAdapter<String> spinner3Adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, spinner3Options);
        ArrayAdapter<String> spinner4Adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, spinner4Options);
        ArrayAdapter<String> spinner5Adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, spinner5Options);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner2Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner3Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner4Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner5Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);
        spinner2.setAdapter(spinner2Adapter);
        spinner3.setAdapter(spinner3Adapter);
        spinner4.setAdapter(spinner4Adapter);
        spinner5.setAdapter(spinner5Adapter);
        //Coding for Button named Go
        Button button= findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Spinner spinner = findViewById(R.id.spinner);
                Spinner spinner2 = findViewById(R.id.spinner2);
                Spinner spinner3 = findViewById(R.id.spinner3);
                Spinner spinner4 = findViewById(R.id.spinner4);
                Spinner spinner5 = findViewById(R.id.spinner5);

                String spinnerOptions= spinner.getSelectedItem().toString();
                String spinner2Options= spinner2.getSelectedItem().toString();
                String spinner3Options= spinner3.getSelectedItem().toString();
                String spinner4Options= spinner4.getSelectedItem().toString();
                String spinner5Options= spinner5.getSelectedItem().toString();

                Intent intent = new Intent(NewActivity1.this,Result1.class);
                switch (spinnerOptions+spinner2Options+spinner3Options+spinner4Options+spinner5Options){
                    case "NormalNormalNormalNormalNormal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "FlakesNormalNormalNormalNormal  ":
                        intent.putExtra("result", "Result2");
                        break;

                    case "ClotsNormalNormalNormalNormal  ":
                        intent.putExtra("result", "Result3");
                        break;
                    case "Watery Normal Normal Normal Normal  ":
                        intent.putExtra("result", "Result 4");
                        break;
                    case "Normal Small Abscess Normal Normal  ":
                        intent.putExtra("result", "Result 5");
                        break;
                    case "Normal Hard Normal Normal Normal  ":
                        intent.putExtra("result", "Result 6");
                        break;
                    case "Normal Fibrosis Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots  Hard Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene  Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Normal Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pinkish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Red Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pure Blood Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Brownish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Pinkish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Red Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Pure Blood Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Brownish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pinkish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Red Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pure Blood Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Brownish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pinkish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Red Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pure Blood Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Brownish Normal Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal  Small Abscess Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Normal Hyperthermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");

                        break;
                    case "Normal Fibrosis Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");

                        break;
                    case "Normal Gangrene Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene  Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots  Small Abscess Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Normal Hyperthermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");

                        break;
                    case "Clots Fibrosis Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");

                        break;
                    case "Clots Gangrene Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Normal Hyperthermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");

                        break;
                    case "Watery Fibrosis Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");

                        break;
                    case "Watery Gangrene Normal Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Normal Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Normal Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Pinkish Fever Normal  ":
                         intent.putExtra("result", "Result 1");
                         break;
                    case "Flakes Normal Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Pinkish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Pinkish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Pinkish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Red Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Red Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Red Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Pure Blood Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Pure Blood Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Pure Blood Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Brownish Fever Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Brownish Fever+Toxemia Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Brownish Hypothermia/Downer Normal  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Normal Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever+Toxemia Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever+Toxemia Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever+Toxemia Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever+Toxemia Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever+Toxemia Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever+Toxemia Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever+Toxemia Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever+Toxemia Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever+Toxemia Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever+Toxemia Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever+Toxemia Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever+Toxemia Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever+Toxemia Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever+Toxemia Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever+Toxemia Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever+Toxemia Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever+Toxemia Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Hypothermia/Downer Normal Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Hypothermia/Downer Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Hypothermia/Downer Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Hypothermia/Downer Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Hypothermia/Downer Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Hypothermia/Downer Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Hypothermia/Downer Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Hypothermia/Downer Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Hypothermia/Downer Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Hypothermia/Downer Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Hypothermia/Downer Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Hypothermia/Downer Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Hypothermia/Downer Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Hypothermia/Downer Pink Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Hypothermia/Downer Red Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Hypothermia/Downer Pure Blood Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Hypothermia/Downer Brownish Injury  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Normal Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Normal Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Normal Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Normal Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Normal Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever+Toxemia Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Fever+Toxemia Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Fever+Toxemia Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Fever+Toxemia Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Fever+Toxemia Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Fever+Toxemia Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Fever+Toxemia Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Fever+Toxemia Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Fever+Toxemia Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Fever+Toxemia Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Fever+Toxemia Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Fever+Toxemia Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Fever+Toxemia Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Fever+Toxemia Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Fever+Toxemia Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Fever+Toxemia Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Fever+Toxemia Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Hypothermia/Downer Normal Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Small Abscess Hypothermia/Downer Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Hard Hypothermia/Downer Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Fibrosis Hypothermia/Downer Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Normal Gangrene Hypothermia/Downer Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Small Abscess Hypothermia/Downer Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Hard Hypothermia/Downer Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Fibrosis Hypothermia/Downer Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Flakes Gangrene Hypothermia/Downer Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Small Abscess Hypothermia/Downer Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Hard Hypothermia/Downer Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Fibrosis Hypothermia/Downer Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Clots Gangrene Hypothermia/Downer Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Small Abscess Hypothermia/Downer Pink Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Hard Hypothermia/Downer Red Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Fibrosis Hypothermia/Downer Pure Blood Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;
                    case "Watery Gangrene Hypothermia/Downer Brownish Vesicles  ":
                        intent.putExtra("result", "Result 1");
                        break;

                }
                startActivity(intent);


            }
        });




    }
}