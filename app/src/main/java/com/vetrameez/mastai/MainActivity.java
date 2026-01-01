package com.vetrameez.mastai;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button1 = findViewById(R.id.button1);
        Button button2 = findViewById(R.id.button2);
        Button button3 = findViewById(R.id.button3);
        ImageButton button4 = findViewById(R.id.button4); // Add this line

        button1.setOnClickListener(buttonView1 -> {
            Intent intent = new Intent(MainActivity.this, NewActivity1.class);
            startActivity(intent);
        });

        button2.setOnClickListener(buttonView2 -> {
            Intent intent = new Intent(MainActivity.this, DrugInteractions.class);
            startActivity(intent);
        });

        button3.setOnClickListener(buttonView3 -> {
            Intent intent = new Intent(MainActivity.this, DoseCalculation.class);
            startActivity(intent);
        });

        button4.setOnClickListener(buttonView4 -> {
            // Show language selection dialog
            showLanguageSelectionDialog();
        });
    }

    private void setLocale() {
        String selectedLanguage = PreferenceManager.getDefaultSharedPreferences(this)
                .getString("selected_language", "");
        Locale locale;
        if (selectedLanguage.isEmpty()) {
            locale = Locale.getDefault();
        } else {
            locale = new Locale(selectedLanguage);
        }
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale = locale;
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }


    private void showLanguageSelectionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Language")
                .setItems(R.array.language_options, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        String[] languages = getResources().getStringArray(R.array.language_values);
                        String selectedLanguage = languages[which];

                        // Handle returning to default language
                        if (selectedLanguage.equals("default")) {
                            PreferenceManager.getDefaultSharedPreferences(MainActivity.this)
                                    .edit()
                                    .remove("selected_language")
                                    .apply();
                        } else {
                            // Save selected language preference
                            PreferenceManager.getDefaultSharedPreferences(MainActivity.this)
                                    .edit()
                                    .putString("selected_language", selectedLanguage)
                                    .apply();
                        }
                        setLocale();

                        // Restart MainActivity to apply language changes
                        Intent intent = getIntent();
                        finish();
                        startActivity(intent);
                    }
                });
        builder.create().show();
    }
}
