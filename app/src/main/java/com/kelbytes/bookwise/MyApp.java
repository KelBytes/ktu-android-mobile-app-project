package com.kelbytes.bookwise;

import android.app.Application;

public class MyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();

        // This guarantees storage is ready before any activity or network call runs
        PreferenceManager.init(getApplicationContext());
    }
}

