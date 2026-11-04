package com.oplus.view;

import android.view.Window;

/* AOSP replacement for the ColorOS window attribute helper. */
public final class OplusWindowAttributesManager {
    private OplusWindowAttributesManager() {}

    public static void setBackGestureRestriction(Window window, int restriction) {
        /* AOSP has no per-window back gesture exclusion beyond the platform API. */
    }
}
