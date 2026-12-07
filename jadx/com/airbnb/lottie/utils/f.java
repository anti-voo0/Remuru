package com.airbnb.lottie.utils;

import androidx.core.os.q0;

/* JADX INFO: compiled from: LottieTrace.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f70783e = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f70784a = new String[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f70785b = new long[5];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f70786c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f70787d = 0;

    public void a(String str) {
        int i10 = this.f70786c;
        if (i10 == 5) {
            this.f70787d++;
            return;
        }
        this.f70784a[i10] = str;
        this.f70785b[i10] = System.nanoTime();
        q0.b(str);
        this.f70786c++;
    }

    public float b(String str) {
        int i10 = this.f70787d;
        if (i10 > 0) {
            this.f70787d = i10 - 1;
            return 0.0f;
        }
        int i11 = this.f70786c - 1;
        this.f70786c = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (!str.equals(this.f70784a[i11])) {
            throw new IllegalStateException(android.support.v4.media.c.a(androidx.appcompat.view.g.a("Unbalanced trace call ", str, ". Expected "), this.f70784a[this.f70786c], "."));
        }
        q0.d();
        return (System.nanoTime() - this.f70785b[this.f70786c]) / 1000000.0f;
    }
}