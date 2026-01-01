package com.vetrameez.mastai;


import android.content.Context;
import android.content.SharedPreferences;

class AppDataManager {

    private static final String SHARED_PREFS_NAME= "MyAppPrefs";
    private final SharedPreferences sharedPreferences;
    private static AppDataManager instance;


    private AppDataManager(Context context) {
        sharedPreferences = context.getSharedPreferences(SHARED_PREFS_NAME, Context.MODE_PRIVATE);
    }
    public static AppDataManager getInstance(Context context){

        if (instance==null){
            instance = new AppDataManager(context);

        }
        return instance;

    }
    public String getSelectedOption1(){
        return sharedPreferences.getString("selectedOption1","Default Option 1");

    }
    public void  setSelectedOption1(String selectedOption1){

        sharedPreferences.edit().putString("selectedOption1",selectedOption1).apply();

    }
    public String getSelectedOption2(){
        return sharedPreferences.getString("selectedOption2","Default Option 2");

    }
    public void  setSelectedOption2(String selectedOption2){

        sharedPreferences.edit().putString("selectedOption2",selectedOption2).apply();

    }public String getSelectedOption3(){
        return sharedPreferences.getString("selectedOption3","Default Option 3");
    }
    public void  setSelectedOption3(String selectedOption3){

        sharedPreferences.edit().putString("selectedOption3",selectedOption3).apply();

    }public String getSelectedOption4(){
        return sharedPreferences.getString("selectedOption4","Default Option 4");
    }
    public void  setSelectedOption4(String selectedOption4){

        sharedPreferences.edit().putString("selectedOption4",selectedOption4).apply();

    }public String getSelectedOption5(){
        return sharedPreferences.getString("selectedOption5","Default Option 5");

    }
    public void  setSelectedOption5(String selectedOption5){

        sharedPreferences.edit().putString("selectedOption5",selectedOption5).apply();
    }

}
