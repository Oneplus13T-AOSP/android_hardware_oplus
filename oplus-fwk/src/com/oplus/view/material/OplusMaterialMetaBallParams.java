package com.oplus.view.material;

/* AOSP replacement for the ColorOS metaball parameter holder. See OplusMaterialUtil. */
public class OplusMaterialMetaBallParams {
    private int mType;
    private int mColor;
    private int mDuration;
    private float mRadius;
    private float mWeight;

    public OplusMaterialMetaBallParams(int type, int color, int duration, float radius,
            float weight) {
        this.mType = type;
        this.mColor = color;
        this.mDuration = duration;
        this.mRadius = radius;
        this.mWeight = weight;
    }
}
