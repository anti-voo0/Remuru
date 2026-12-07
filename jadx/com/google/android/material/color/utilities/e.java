package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: ContrastCurve.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f78861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f78862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f78863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f78864d;

    public e(double d10, double d11, double d12, double d13) {
        this.f78861a = d10;
        this.f78862b = d11;
        this.f78863c = d12;
        this.f78864d = d13;
    }

    public double a(double d10) {
        return d10 <= -1.0d ? this.f78861a : d10 < 0.0d ? u5.d(this.f78861a, this.f78862b, (d10 - (-1.0d)) / 1.0d) : d10 < 0.5d ? u5.d(this.f78862b, this.f78863c, (d10 - 0.0d) / 0.5d) : d10 < 1.0d ? u5.d(this.f78863c, this.f78864d, (d10 - 0.5d) / 0.5d) : this.f78864d;
    }
}