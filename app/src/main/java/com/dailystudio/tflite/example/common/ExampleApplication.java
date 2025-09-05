package com.dailystudio.tflite.example.common;

import android.app.Application;

public class ExampleApplication extends Application {
    
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize any application-wide components here
    }
    
    @Override
    public void onTerminate() {
        super.onTerminate();
        // Clean up any application-wide components here  
    }
}
