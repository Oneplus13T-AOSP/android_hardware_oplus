package com.oplus.view.material;

/* AOSP replacement for the ColorOS corner parameter holder. See OplusMaterialUtil. */
public class OplusMaterialCornerParams {
    private float mRadius;
    private float mWeight;

    public OplusMaterialCornerParams(float radius, float weight) {
        this.mRadius = radius;
        this.mWeight = weight;
    }

    public void setRadius(float radius) {
        this.mRadius = radius;
    }

    public float getRadius() {
        return mRadius;
    }

    public void setWeight(float weight) {
        this.mWeight = weight;
    }

    public float getWeight() {
        return mWeight;
    }
}
