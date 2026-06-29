package com.kelbytes.bookwise;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {
    private static final String PREF_NAME = "com.kelbytes.bookwise.prefs";
    private static SharedPreferences sharedPreferences;

    // Call this once in your Application class
    public static void init(Context context) {
        if (sharedPreferences == null) {
            sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        }
    }

    public static String getAccessToken() {
        if (sharedPreferences == null) return null;
        return sharedPreferences.getString(Constants.PREF_ACCESS_TOKEN, null);
    }

    public static void saveAccessToken(String token) {
        sharedPreferences.edit().putString(Constants.PREF_ACCESS_TOKEN, token).apply();
    }
}

