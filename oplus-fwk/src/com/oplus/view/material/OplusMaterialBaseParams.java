package com.oplus.view.material;

import android.graphics.Rect;

/*
 * AOSP replacement for the ColorOS material parameter holders.
 *
 * These are plain value objects that the COUI widget code builds and then hands
 * to OplusMaterialUtil. On this ROM the material effects are not rendered, so
 * the holders keep the values for API compatibility without drawing anything.
 */
public class OplusMaterialBaseParams {
    private Rect mInnerBounds;

    public OplusMaterialBaseParams(int type, Rect bounds) {
        this.mInnerBounds = bounds;
    }

    public void setInnerBounds(Rect bounds) {
        this.mInnerBounds = bounds;
    }

    public Rect getInnerBounds() {
        return mInnerBounds;
    }
}
