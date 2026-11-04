package com.oplus.view.material;

/* AOSP replacement for the ColorOS edge parameter holder. See OplusMaterialUtil. */
public class OplusMaterialEdgeParams {
    private int mType;
    private float mLineWidth;
    private float mLineAngle;
    private float mLineAlpha;

    public OplusMaterialEdgeParams(int type, float lineWidth, float lineAngle, float lineAlpha) {
        this.mType = type;
        this.mLineWidth = lineWidth;
        this.mLineAngle = lineAngle;
        this.mLineAlpha = lineAlpha;
    }

    public void setType(int type) {
        this.mType = type;
    }

    public int getType() {
        return mType;
    }

    public void setLineWidth(float lineWidth) {
        this.mLineWidth = lineWidth;
    }

    public float getLineWidth() {
        return mLineWidth;
    }

    public void setLineAngle(float lineAngle) {
        this.mLineAngle = lineAngle;
    }

    public float getLineAngle() {
        return mLineAngle;
    }

    public void setLineAlpha(float lineAlpha) {
        this.mLineAlpha = lineAlpha;
    }

    public float getLineAlpha() {
        return mLineAlpha;
    }
}
