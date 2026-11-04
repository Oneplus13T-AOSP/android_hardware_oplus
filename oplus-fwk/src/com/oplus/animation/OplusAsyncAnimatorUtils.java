package com.oplus.animation;

import android.graphics.Rect;
import android.graphics.RenderNode;
import android.view.View;

/*
 * AOSP replacement for the ColorOS render-thread property animator.
 *
 * The vendor helper drives View/RenderNode properties on the render thread so
 * the change lands in the same frame as the RenderNode update. AOSP can only
 * mutate them on the UI thread, which is what these calls do instead.
 *
 * Returning true reports "the value was applied directly", matching the vendor
 * contract; callers use it to skip an extra startAnimation/commit step.
 */
public final class OplusAsyncAnimatorUtils {
    private OplusAsyncAnimatorUtils() {}

    public static boolean setAlpha(View view, float alpha) {
        view.setAlpha(alpha);
        return true;
    }

    /*
     * RenderNode overload used by Gallery. AOSP's RenderNode does expose
     * setAlpha, so the value is applied to the supplied node.
     */
    public static boolean setAlpha(RenderNode node, float alpha) {
        if (node == null) {
            return false;
        }
        node.setAlpha(alpha);
        return true;
    }

    public static boolean setTranslationX(View view, float value) {
        view.setTranslationX(value);
        return true;
    }

    public static boolean setTranslationY(View view, float value) {
        view.setTranslationY(value);
        return true;
    }

    public static boolean setTranslationZ(View view, float value) {
        view.setTranslationZ(value);
        return true;
    }

    public static boolean setScaleX(View view, float value) {
        view.setScaleX(value);
        return true;
    }

    public static boolean setScaleY(View view, float value) {
        view.setScaleY(value);
        return true;
    }

    public static boolean setRotation(View view, float value) {
        view.setRotation(value);
        return true;
    }

    public static boolean setRotationX(View view, float value) {
        view.setRotationX(value);
        return true;
    }

    public static boolean setRotationY(View view, float value) {
        view.setRotationY(value);
        return true;
    }

    /* Gallery rounds an outline on the render thread; AOSP clips the View. */
    public static boolean setOutlineRoundRect(View view, Rect rect, float radius,
            float weight) {
        if (view == null) {
            return false;
        }
        view.setClipBounds(rect);
        return true;
    }
}
