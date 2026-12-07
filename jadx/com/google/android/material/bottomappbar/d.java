package com.google.android.material.bottomappbar;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.x;
import com.google.android.material.shape.h;
import com.google.android.material.shape.t;

/* JADX INFO: compiled from: BottomAppBarTopEdgeTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends h implements Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f78156g = 90;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f78157h = 180;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f78158i = 270;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f78159j = 180;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f78160k = 1.75f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f78161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f78162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f78163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f78164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f78165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f78166f = -1.0f;

    public d(float f10, float f11, float f12) {
        this.f78162b = f10;
        this.f78161a = f11;
        j(f12);
        this.f78165e = 0.0f;
    }

    @Override // com.google.android.material.shape.h
    public void b(float f10, float f11, float f12, @o0 t tVar) {
        float f13;
        float f14;
        float f15 = this.f78163c;
        if (f15 == 0.0f) {
            tVar.n(f10, 0.0f);
            return;
        }
        float f16 = ((this.f78162b * 2.0f) + f15) / 2.0f;
        float f17 = f12 * this.f78161a;
        float f18 = f11 + this.f78165e;
        float fA = androidx.appcompat.graphics.drawable.d.a(1.0f, f12, f16, this.f78164d * f12);
        if (fA / f16 >= 1.0f) {
            tVar.n(f10, 0.0f);
            return;
        }
        float f19 = this.f78166f;
        float f20 = f19 * f12;
        boolean z10 = f19 == -1.0f || Math.abs((f19 * 2.0f) - f15) < 0.1f;
        if (z10) {
            f13 = fA;
            f14 = 0.0f;
        } else {
            f14 = f78160k;
            f13 = 0.0f;
        }
        float f21 = f16 + f17;
        float f22 = f13 + f17;
        float fSqrt = (float) Math.sqrt((f21 * f21) - (f22 * f22));
        float f23 = f18 - fSqrt;
        float f24 = f18 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f22));
        float f25 = (90.0f - degrees) + f14;
        tVar.n(f23, 0.0f);
        float f26 = f23 - f17;
        float f27 = f23 + f17;
        float f28 = f17 * 2.0f;
        tVar.a(f26, 0.0f, f27, f28, 270.0f, degrees);
        if (z10) {
            tVar.a(f18 - f16, (-f16) - f13, f18 + f16, f16 - f13, 180.0f - f25, (f25 * 2.0f) - 180.0f);
        } else {
            float f29 = this.f78162b;
            float f30 = f20 * 2.0f;
            float f31 = f29 + f30;
            float f32 = f18 - f16;
            tVar.a(f32, -(f20 + f29), f31 + f32, f29 + f20, 180.0f - f25, ((f25 * 2.0f) - 180.0f) / 2.0f);
            float f33 = f18 + f16;
            float f34 = this.f78162b;
            tVar.n(f33 - ((f34 / 2.0f) + f20), f34 + f20);
            float f35 = this.f78162b;
            tVar.a(f33 - (f30 + f35), -(f20 + f35), f33, f35 + f20, 90.0f, f25 - 90.0f);
        }
        tVar.a(f24 - f17, 0.0f, f24 + f17, f28, 270.0f - degrees, degrees);
        tVar.n(f10, 0.0f);
    }

    float d() {
        return this.f78164d;
    }

    public float e() {
        return this.f78166f;
    }

    float f() {
        return this.f78162b;
    }

    float g() {
        return this.f78161a;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public float h() {
        return this.f78163c;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public float i() {
        return this.f78165e;
    }

    void j(@x(from = 0.0d) float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f78164d = f10;
    }

    public void k(float f10) {
        this.f78166f = f10;
    }

    void l(float f10) {
        this.f78162b = f10;
    }

    void m(float f10) {
        this.f78161a = f10;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void n(float f10) {
        this.f78163c = f10;
    }

    void o(float f10) {
        this.f78165e = f10;
    }
}