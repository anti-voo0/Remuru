package com.google.android.material.carousel;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: Arrangement.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f78460i = 0.1f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f78461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f78462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f78463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f78464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f78465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f78466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f78467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f78468h;

    public a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f78461a = i10;
        this.f78462b = o1.a.d(f10, f11, f12);
        this.f78463c = i11;
        this.f78465e = f13;
        this.f78464d = i12;
        this.f78466f = f14;
        this.f78467g = i13;
        d(f15, f11, f12, f14);
        this.f78468h = b(f14);
    }

    private float a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    private float b(float f10) {
        if (g()) {
            return Math.abs(f10 - this.f78466f) * this.f78461a;
        }
        return Float.MAX_VALUE;
    }

    @q0
    public static a c(float f10, float f11, float f12, float f13, @o0 int[] iArr, float f14, @o0 int[] iArr2, float f15, @o0 int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    a aVar2 = new a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f78468h < aVar.f78468h) {
                        if (aVar2.f78468h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return aVar;
    }

    private void d(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f();
        int i10 = this.f78463c;
        if (i10 > 0 && f14 > 0.0f) {
            float f15 = this.f78462b;
            this.f78462b = Math.min(f14 / i10, f12 - f15) + f15;
        } else if (i10 > 0 && f14 < 0.0f) {
            float f16 = this.f78462b;
            this.f78462b = Math.max(f14 / i10, f11 - f16) + f16;
        }
        int i11 = this.f78463c;
        float f17 = i11 > 0 ? this.f78462b : 0.0f;
        this.f78462b = f17;
        float fA = a(f10, i11, f17, this.f78464d, this.f78467g);
        this.f78466f = fA;
        float f18 = (this.f78462b + fA) / 2.0f;
        this.f78465e = f18;
        int i12 = this.f78464d;
        if (i12 <= 0 || fA == f13) {
            return;
        }
        float f19 = (f13 - fA) * this.f78467g;
        float fMin = Math.min(Math.abs(f19), f18 * 0.1f * i12);
        if (f19 > 0.0f) {
            this.f78465e -= fMin / this.f78464d;
            this.f78466f = (fMin / this.f78467g) + this.f78466f;
        } else {
            this.f78465e = (fMin / this.f78464d) + this.f78465e;
            this.f78466f -= fMin / this.f78467g;
        }
    }

    private float f() {
        return (this.f78462b * this.f78463c) + (this.f78465e * this.f78464d) + (this.f78466f * this.f78467g);
    }

    private boolean g() {
        int i10 = this.f78467g;
        if (i10 <= 0 || this.f78463c <= 0 || this.f78464d <= 0) {
            return i10 <= 0 || this.f78463c <= 0 || this.f78466f > this.f78462b;
        }
        float f10 = this.f78466f;
        float f11 = this.f78465e;
        return f10 > f11 && f11 > this.f78462b;
    }

    int e() {
        return this.f78463c + this.f78464d + this.f78467g;
    }

    @o0
    public String toString() {
        return "Arrangement [priority=" + this.f78461a + ", smallCount=" + this.f78463c + ", smallSize=" + this.f78462b + ", mediumCount=" + this.f78464d + ", mediumSize=" + this.f78465e + ", largeCount=" + this.f78467g + ", largeSize=" + this.f78466f + ", cost=" + this.f78468h + "]";
    }
}