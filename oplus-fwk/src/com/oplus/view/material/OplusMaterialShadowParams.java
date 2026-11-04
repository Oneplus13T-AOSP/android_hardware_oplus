package com.oplus.view.material;

/* AOSP replacement for the ColorOS shadow parameter holder. See OplusMaterialUtil. */
public class OplusMaterialShadowParams {
    private int mType;
    private float mFadeWidthScale;
    private float mFadeInAlpha;
    private float mFadeOutAlpha;

    public OplusMaterialShadowParams(int type, float fadeWidthScale, float fadeInAlpha,
            float fadeOutAlpha) {
        this.mType = type;
        this.mFadeWidthScale = fadeWidthScale;
        this.mFadeInAlpha = fadeInAlpha;
        this.mFadeOutAlpha = fadeOutAlpha;
    }

    public void setType(int type) {
        this.mType = type;
    }

    public int getType() {
        return mType;
    }

    public void setFadeWidthScale(float fadeWidthScale) {
        this.mFadeWidthScale = fadeWidthScale;
    }

    public float getFadeWidthScale() {
        return mFadeWidthScale;
    }

    public void setFadeInAlpha(float fadeInAlpha) {
        this.mFadeInAlpha = fadeInAlpha;
    }

    public float getFadeInAlpha() {
        return mFadeInAlpha;
    }

    public void setFadeOutAlpha(float fadeOutAlpha) {
        this.mFadeOutAlpha = fadeOutAlpha;
    }

    public float getFadeOutAlpha() {
        return mFadeOutAlpha;
    }
}
