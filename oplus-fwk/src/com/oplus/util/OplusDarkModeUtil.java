package com.oplus.util;

import android.content.Context;
import android.content.res.Configuration;

/* AOSP replacement for the ColorOS dark mode helper. */
public final class OplusDarkModeUtil {
    private OplusDarkModeUtil() {}

    public static boolean isNightMode(Context context) {
        if (context == null) {
            return false;
        }
        int mode = context.getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;
        return mode == Configuration.UI_MODE_NIGHT_YES;
    }
}
