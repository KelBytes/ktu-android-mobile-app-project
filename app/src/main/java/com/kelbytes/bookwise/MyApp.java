package com.kelbytes.bookwise;

import android.app.Application;
import android.content.Context;

import com.kelbytes.bookwise.PreferenceManager;

public class MyApp extends Application {
    private static Context appContext;

    @Override
    public void onCreate() {
        super.onCreate();
        appContext = getApplicationContext();
        PreferenceManager.init(appContext);
    }

    public static Context getAppContext() {
        return appContext;
    }
}