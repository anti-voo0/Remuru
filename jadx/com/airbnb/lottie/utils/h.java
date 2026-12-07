package com.airbnb.lottie.utils;

/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f70799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f70800b;

    public void a(float f10) {
        float f11 = this.f70799a + f10;
        this.f70799a = f11;
        int i10 = this.f70800b + 1;
        this.f70800b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f70799a = f11 / 2.0f;
            this.f70800b = i10 / 2;
        }
    }

    public float b() {
        int i10 = this.f70800b;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f70799a / i10;
    }
}