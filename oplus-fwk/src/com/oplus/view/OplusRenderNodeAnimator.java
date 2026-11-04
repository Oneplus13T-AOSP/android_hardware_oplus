package com.oplus.view;

import android.animation.Animator;
import android.util.Log;
import android.view.View;

/*
 * AOSP replacement for the ColorOS render-thread animator.
 *
 * The vendor version builds Animators backed by a RenderNode that the RT
 * pipeline advances in step with the display frame. AOSP has no such target
 * here, so createRtAnimator()/createRenderValueAnimator() return null and
 * getFrameNumber() reports -1 (the vendor uses -1 for "no frame yet").
 *
 * Returning null is the honest answer: the COUI and Gallery call sites already
 * null-check the result before calling cancel()/isRunning(), so their touch and
 * transition feedback falls back to the normal property animations instead of
 * being told a frame-accurate animator exists.
 */
public final class OplusRenderNodeAnimator {
    private static final String TAG = "OplusRenderNodeAnimator";

    private OplusRenderNodeAnimator() {}

    public static Animator createRtAnimator(IRtAnimationTarget target, View view) {
        Log.d(TAG, "render-thread animator unsupported, returning null");
        return null;
    }

    /* Gallery builds a render-value animator around an existing Animator. */
    public static Animator createRenderValueAnimator(Animator animator, View view) {
        Log.d(TAG, "render-value animator unsupported, returning null");
        return null;
    }

    public static void animateToFinalPosition(Animator animator, float position) {
        /* No frame-accurate target to drive; the caller's fallback runs anyway. */
    }

    public static long getFrameNumber(Animator animator) {
        /* -1 matches the vendor "frame not scheduled" sentinel. */
        return -1L;
    }
}
