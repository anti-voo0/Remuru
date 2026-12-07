package com.google.android.material.shape;

import androidx.annotation.o0;

/* JADX INFO: compiled from: TriangleEdgeTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f80514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f80515b;

    public d0(float f10, boolean z10) {
        this.f80514a = f10;
        this.f80515b = z10;
    }

    @Override // com.google.android.material.shape.h
    public void b(float f10, float f11, float f12, @o0 t tVar) {
        if (!this.f80515b) {
            float f13 = this.f80514a;
            tVar.o(f11 - (f13 * f12), 0.0f, f11, (-f13) * f12);
            tVar.o((this.f80514a * f12) + f11, 0.0f, f10, 0.0f);
        } else {
            tVar.n(f11 - (this.f80514a * f12), 0.0f);
            float f14 = this.f80514a;
            tVar.o(f11, f14 * f12, (f14 * f12) + f11, 0.0f);
            tVar.n(f10, 0.0f);
        }
    }
}