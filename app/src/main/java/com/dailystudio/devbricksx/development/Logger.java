package com.dailystudio.devbricksx.development;

import android.util.Log;

public class Logger {
    private static final String DEFAULT_TAG = "DevBricksX";
    
    public static void debug(String message) {
        Log.d(DEFAULT_TAG, message);
    }
    
    public static void debug(String tag, String message) {
        Log.d(tag, message);
    }
    
    public static void info(String message) {
        Log.i(DEFAULT_TAG, message);
    }
    
    public static void info(String tag, String message) {
        Log.i(tag, message);
    }
    
    public static void warn(String message) {
        Log.w(DEFAULT_TAG, message);
    }
    
    public static void warn(String tag, String message) {
        Log.w(tag, message);
    }
    
    public static void error(String message) {
        Log.e(DEFAULT_TAG, message);
    }
    
    public static void error(String tag, String message) {
        Log.e(tag, message);
    }
    
    public static void error(String tag, String message, Throwable throwable) {
        Log.e(tag, message, throwable);
    }
}
