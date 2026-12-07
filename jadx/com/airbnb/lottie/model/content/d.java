package com.airbnb.lottie.model.content;

import java.util.Arrays;

/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f70433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f70434b;

    public d(float[] fArr, int[] iArr) {
        this.f70433a = fArr;
        this.f70434b = iArr;
    }

    private int b(float f10) {
        int iBinarySearch = Arrays.binarySearch(this.f70433a, f10);
        if (iBinarySearch >= 0) {
            return this.f70434b[iBinarySearch];
        }
        int i10 = -(iBinarySearch + 1);
        if (i10 == 0) {
            return this.f70434b[0];
        }
        int[] iArr = this.f70434b;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f70433a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return com.airbnb.lottie.utils.b.c((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    public d a(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = b(fArr[i10]);
        }
        return new d(fArr, iArr);
    }

    public int[] c() {
        return this.f70434b;
    }

    public float[] d() {
        return this.f70433a;
    }

    public int e() {
        return this.f70434b.length;
    }

    public void f(d dVar, d dVar2, float f10) {
        if (dVar.f70434b.length != dVar2.f70434b.length) {
            StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb2.append(dVar.f70434b.length);
            sb2.append(" vs ");
            throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, dVar2.f70434b.length, ")"));
        }
        for (int i10 = 0; i10 < dVar.f70434b.length; i10++) {
            this.f70433a[i10] = com.airbnb.lottie.utils.i.k(dVar.f70433a[i10], dVar2.f70433a[i10], f10);
            this.f70434b[i10] = com.airbnb.lottie.utils.b.c(f10, dVar.f70434b[i10], dVar2.f70434b[i10]);
        }
    }
}