package com.oplus.util;

import android.util.Log;

/* AOSP replacement for the small ColorOS logging helper. */
public final class OplusLog {
    private OplusLog() {}

    public static void i(String tag, String message) {
        Log.i(tag, message);
    }

    public static void e(String tag, String message) {
        Log.e(tag, message);
    }

    public static void d(String tag, String message) {
        Log.d(tag, message);
    }

    public static void w(String tag, String message) {
        Log.w(tag, message);
    }

    public static void v(String tag, String message) {
        Log.v(tag, message);
    }
}
