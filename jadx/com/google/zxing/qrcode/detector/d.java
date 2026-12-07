package com.google.zxing.qrcode.detector;

import com.google.zxing.p;

/* JADX INFO: compiled from: FinderPattern.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f91171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f91172d;

    d(float f10, float f11, float f12) {
        this(f10, f11, f12, 1);
    }

    boolean f(float f10, float f11, float f12) {
        if (Math.abs(f11 - d()) > f10 || Math.abs(f12 - c()) > f10) {
            return false;
        }
        float fAbs = Math.abs(f10 - this.f91171c);
        return fAbs <= 1.0f || fAbs <= this.f91171c;
    }

    d g(float f10, float f11, float f12) {
        int i10 = this.f91172d;
        int i11 = i10 + 1;
        float fC = (c() * i10) + f11;
        float f13 = i11;
        return new d(fC / f13, ((d() * this.f91172d) + f10) / f13, ((this.f91172d * this.f91171c) + f12) / f13, i11);
    }

    int h() {
        return this.f91172d;
    }

    public float i() {
        return this.f91171c;
    }

    private d(float f10, float f11, float f12, int i10) {
        super(f10, f11);
        this.f91171c = f12;
        this.f91172d = i10;
    }
}