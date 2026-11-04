package com.oplus.view;

import android.animation.Animator;
import android.util.Log;
import android.view.View;

/*
 * AOSP replacement for the ColorOS render-thread animator.
 *
 * The vendor version builds Animators backed by a RenderNode that the RT
 * pipeline advances in step with the display frame. AOSP has no such target.
 *
 * Two different contracts are involved:
 *
 *   createRtAnimator(target, view) builds an Animator from scratch, so there is
 *   nothing to fall back to. It returns null, and every COUI call site
 *   null-checks the result before cancel()/isRunning(), so touch feedback
 *   degrades to the ordinary property animators.
 *
 *   createRenderValueAnimator(animator, view) is handed an Animator that the
 *   caller already configured (duration, interpolator, listeners). It returns
 *   that same Animator, so the animation still runs on the UI thread instead of
 *   being silently dropped.
 *
 *   getFrameNumber() reports -1, the vendor "no frame scheduled" sentinel.
 */
public final class OplusRenderNodeAnimator {
    private static final String TAG = "OplusRenderNodeAnimator";

    private OplusRenderNodeAnimator() {}

    public static Animator createRtAnimator(IRtAnimationTarget target, View view) {
        Log.d(TAG, "render-thread animator unsupported, returning null");
        return null;
    }

    /*
     * Gallery builds a fully configured Animator and only wraps it for
     * render-thread delivery. Returning null would silently drop the whole
     * animation, so hand back the original Animator instead: it runs on the UI
     * thread with the same duration/interpolator/listeners the caller set up.
     */
    public static Animator createRenderValueAnimator(Animator animator, View view) {
        return animator;
    }

    public static void animateToFinalPosition(Animator animator, float position) {
        /* No frame-accurate target to drive; the caller's fallback runs anyway. */
    }

    public static long getFrameNumber(Animator animator) {
        /* -1 matches the vendor "frame not scheduled" sentinel. */
        return -1L;
    }
}
