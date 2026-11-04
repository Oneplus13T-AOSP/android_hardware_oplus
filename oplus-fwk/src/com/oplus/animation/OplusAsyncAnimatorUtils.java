package com.oplus.animation;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewOutlineProvider;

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

    /*
     * Gallery rounds an outline on the render thread before running a clip
     * transition. The caller checks getClipToOutline() first and later calls
     * resetOutlineToNone(), which only does setOutlineProvider(null) and
     * setClipToOutline(false).
     *
     * Setting View.setClipBounds() here would survive that reset and leave the
     * photo cropped after the transition, so this goes through the outline
     * lifecycle instead: a ViewOutlineProvider describing the requested round
     * rect, with clipToOutline enabled so the shape actually clips.
     * resetOutlineToNone() then clears both, restoring the full view.
     *
     * The rect is copied because callers reuse and mutate their own Rect.
     */
    public static boolean setOutlineRoundRect(View view, Rect rect, float radius,
            float weight) {
        if (view == null || rect == null) {
            return false;
        }
        final Rect bounds = new Rect(rect);
        final float cornerRadius = Math.max(0f, radius);
        view.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View v, Outline outline) {
                if (cornerRadius > 0f) {
                    outline.setRoundRect(bounds, cornerRadius);
                } else {
                    outline.setRect(bounds);
                }
            }
        });
        /* The provider changed; make the outline take effect immediately. */
        view.invalidateOutline();
        view.setClipToOutline(true);
        return true;
    }
}
