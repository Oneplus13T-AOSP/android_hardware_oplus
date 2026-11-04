package com.oplus.view.material;

import android.util.Log;
import android.view.View;

import java.util.Set;

/*
 * AOSP replacement for the ColorOS material effect bridge.
 *
 * The vendor implementation forwards these calls to a SurfaceFlinger/RT effect
 * pipeline that does not exist on this ROM. Reporting success while drawing
 * nothing would make widgets believe an effect is active, so every setter
 * returns false: COUI then keeps its ordinary background, outline and shadow
 * drawing paths instead of waiting for an effect that never arrives.
 *
 * The parameter holders are still accepted so the surrounding Kotlin/Java code
 * constructs and mutates them exactly as before.
 */
public final class OplusMaterialUtil {
    private static final String TAG = "OplusMaterialUtil";

    private OplusMaterialUtil() {}

    public static boolean setBaseParams(View view, OplusMaterialBaseParams params) {
        return false;
    }

    public static boolean setCornerParams(View view, OplusMaterialCornerParams params) {
        return false;
    }

    public static boolean setEdgeParams(View view, OplusMaterialEdgeParams params) {
        return false;
    }

    public static boolean setShadowParams(View view, OplusMaterialShadowParams params) {
        return false;
    }

    public static boolean setMetaBallParams(View view, OplusMaterialMetaBallParams params) {
        return false;
    }

    public static boolean setMetaBallChain(Set<?> chain) {
        return false;
    }

    /* Gallery passes the target view as well as the chain. */
    public static boolean setMetaBallChain(View view, Set<?> chain) {
        return false;
    }

    public static boolean setOutlineCausticShadowParams(View view, float a, float b, float c,
            float d, float e, float f) {
        return false;
    }

    public static boolean setOutlineCausticShadowLayout(View view, int left, int top, int right,
            int bottom) {
        return false;
    }

    public static boolean setOutlineCausticShadowColor(View view, int color) {
        return false;
    }
}
