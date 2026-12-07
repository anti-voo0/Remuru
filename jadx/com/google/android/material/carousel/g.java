package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.x;

/* JADX INFO: compiled from: CarouselStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f78480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f78481b;

    /* JADX INFO: compiled from: CarouselStrategy.java */
    enum a {
        CONTAINED,
        UNCONTAINED
    }

    static int[] a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = iArr[i10] * 2;
        }
        return iArr2;
    }

    @x(from = 0.0d, to = 1.0d)
    public static float b(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    public float c() {
        return this.f78481b;
    }

    public float d() {
        return this.f78480a;
    }

    a e() {
        return a.CONTAINED;
    }

    void f(Context context) {
        float fH = this.f78480a;
        if (fH <= 0.0f) {
            fH = h.h(context);
        }
        this.f78480a = fH;
        float fG = this.f78481b;
        if (fG <= 0.0f) {
            fG = h.g(context);
        }
        this.f78481b = fG;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public abstract k g(@o0 b bVar, @o0 View view);

    public void h(float f10) {
        this.f78481b = f10;
    }

    public void i(float f10) {
        this.f78480a = f10;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean j(@o0 b bVar, int i10) {
        return false;
    }
}