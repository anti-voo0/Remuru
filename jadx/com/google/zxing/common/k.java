package com.google.zxing.common;

import androidx.compose.material3.bb;

/* JADX INFO: compiled from: PerspectiveTransform.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f90643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f90644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f90645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f90646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f90647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f90648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f90649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f90650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f90651i;

    private k(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f90643a = f10;
        this.f90644b = f13;
        this.f90645c = f16;
        this.f90646d = f11;
        this.f90647e = f14;
        this.f90648f = f17;
        this.f90649g = f12;
        this.f90650h = f15;
        this.f90651i = f18;
    }

    public static k b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        return d(f18, f19, f20, f21, f22, f23, f24, f25).e(c(f10, f11, f12, f13, f14, f15, f16, f17));
    }

    public static k c(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return d(f10, f11, f12, f13, f14, f15, f16, f17).a();
    }

    public static k d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = ((f10 - f12) + f14) - f16;
        float f19 = ((f11 - f13) + f15) - f17;
        if (f18 == 0.0f && f19 == 0.0f) {
            return new k(f12 - f10, f14 - f12, f10, f13 - f11, f15 - f13, f11, 0.0f, 0.0f, 1.0f);
        }
        float f20 = f12 - f14;
        float f21 = f16 - f14;
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = (f20 * f23) - (f21 * f22);
        float fA = bb.a(f21, f19, f23 * f18, f24);
        float fA2 = bb.a(f18, f22, f20 * f19, f24);
        return new k((fA * f12) + (f12 - f10), (fA2 * f16) + (f16 - f10), f10, (fA * f13) + (f13 - f11), (fA2 * f17) + (f17 - f11), f11, fA, fA2, 1.0f);
    }

    k a() {
        float f10 = this.f90647e;
        float f11 = this.f90651i;
        float f12 = this.f90648f;
        float f13 = this.f90650h;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = this.f90649g;
        float f16 = this.f90646d;
        float f17 = (f12 * f15) - (f16 * f11);
        float f18 = (f16 * f13) - (f10 * f15);
        float f19 = this.f90645c;
        float f20 = this.f90644b;
        float f21 = (f19 * f13) - (f20 * f11);
        float f22 = this.f90643a;
        return new k(f14, f17, f18, f21, (f11 * f22) - (f19 * f15), (f15 * f20) - (f13 * f22), (f20 * f12) - (f19 * f10), (f19 * f16) - (f12 * f22), (f22 * f10) - (f20 * f16));
    }

    k e(k kVar) {
        float f10 = this.f90643a;
        float f11 = kVar.f90643a;
        float f12 = this.f90646d;
        float f13 = kVar.f90644b;
        float f14 = this.f90649g;
        float f15 = kVar.f90645c;
        float f16 = (f14 * f15) + (f12 * f13) + (f10 * f11);
        float f17 = kVar.f90646d;
        float f18 = kVar.f90647e;
        float f19 = kVar.f90648f;
        float f20 = (f14 * f19) + (f12 * f18) + (f10 * f17);
        float f21 = kVar.f90649g;
        float f22 = kVar.f90650h;
        float f23 = kVar.f90651i;
        float f24 = f14 * f23;
        float f25 = f24 + (f12 * f22) + (f10 * f21);
        float f26 = this.f90644b;
        float f27 = this.f90647e;
        float f28 = this.f90650h;
        float f29 = (f28 * f15) + (f27 * f13) + (f26 * f11);
        float f30 = (f28 * f19) + (f27 * f18) + (f26 * f17);
        float f31 = f28 * f23;
        float f32 = f31 + (f27 * f22) + (f26 * f21);
        float f33 = this.f90645c;
        float f34 = this.f90648f;
        float f35 = (f13 * f34) + (f11 * f33);
        float f36 = this.f90651i;
        return new k(f16, f20, f25, f29, f30, f32, (f15 * f36) + f35, (f19 * f36) + (f18 * f34) + (f17 * f33), (f36 * f23) + (f34 * f22) + (f33 * f21));
    }

    public void f(float[] fArr) {
        float f10 = this.f90643a;
        float f11 = this.f90644b;
        float f12 = this.f90645c;
        float f13 = this.f90646d;
        float f14 = this.f90647e;
        float f15 = this.f90648f;
        float f16 = this.f90649g;
        float f17 = this.f90650h;
        float f18 = this.f90651i;
        int length = fArr.length - 1;
        for (int i10 = 0; i10 < length; i10 += 2) {
            float f19 = fArr[i10];
            int i11 = i10 + 1;
            float f20 = fArr[i11];
            float f21 = (f15 * f20) + (f12 * f19) + f18;
            fArr[i10] = (((f13 * f20) + (f10 * f19)) + f16) / f21;
            fArr[i11] = (((f20 * f14) + (f19 * f11)) + f17) / f21;
        }
    }

    public void g(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f10 = fArr[i10];
            float f11 = fArr2[i10];
            float f12 = (this.f90648f * f11) + (this.f90645c * f10) + this.f90651i;
            fArr[i10] = (((this.f90646d * f11) + (this.f90643a * f10)) + this.f90649g) / f12;
            fArr2[i10] = (((this.f90647e * f11) + (this.f90644b * f10)) + this.f90650h) / f12;
        }
    }
}