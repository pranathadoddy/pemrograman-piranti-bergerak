package com.example.projectsharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefManager {



    private static   SharedPrefManager instance;
    private SharedPreferences sharedPreferences;
    private  SharedPreferences.Editor editor;
    private SharedPrefManager(Context context){
        sharedPreferences = context.getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public  static  synchronized  SharedPrefManager getInstance(Context context){
        if (instance == null){
            instance = new SharedPrefManager(context);
        }
        return  instance;
    }

    private  static  String KEY_USERNAME = "userName";
    private  static  String KEY_NAME = "name";
    private  static  String KEY_IS_LOGGEN_IN = "isLoggedInd";
    public  void saveLoginSession(String userName, String name){
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_USERNAME, userName);
        editor.putBoolean(KEY_IS_LOGGEN_IN, true);
        editor.apply();
    }
    public  String getName(){
        return  sharedPreferences.getString(KEY_NAME, "");
    }
    public  String getUserName(){
        return  sharedPreferences.getString(KEY_USERNAME, "");
    }
    public  boolean isLoggedIn(){
        return  sharedPreferences.getBoolean(KEY_IS_LOGGEN_IN, false);
    }

}
