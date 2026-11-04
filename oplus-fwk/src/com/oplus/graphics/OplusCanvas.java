package com.oplus.graphics;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/*
 * AOSP replacement for the ColorOS OplusCanvas wrapper.
 *
 * The vendor class adds continuous-curvature ("smooth") rounded rectangle
 * drawing on top of a wrapped Canvas. Smooth corner geometry is not available
 * here, so callers get an ordinary AOSP round rectangle with the same bounds
 * and radii. Nothing else is faked: the shape is still drawn, only the corner
 * continuity differs.
 */
public class OplusCanvas {
    private final Canvas mCanvas;

    public OplusCanvas(Canvas canvas) {
        this.mCanvas = canvas;
    }

    public void drawSmoothRoundRect(RectF rect, float rx, float ry, Paint paint, float weight) {
        mCanvas.drawRoundRect(rect, rx, ry, paint);
    }

    public void drawSmoothRoundRect(float left, float top, float right, float bottom,
            float rx, float ry, Paint paint, float weight) {
        mCanvas.drawRoundRect(left, top, right, bottom, rx, ry, paint);
    }
}
