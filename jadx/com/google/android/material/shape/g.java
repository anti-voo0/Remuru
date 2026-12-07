package com.google.android.material.shape;

import androidx.annotation.o0;

/* JADX INFO: compiled from: CutCornerTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public class g extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f80516a;

    public g() {
        this.f80516a = -1.0f;
    }

    @Override // com.google.android.material.shape.f
    public void b(@o0 t tVar, float f10, float f11, float f12) {
        float f13 = f12 * f11;
        tVar.r(0.0f, f13, 180.0f, 180.0f - f10);
        double d10 = f13;
        tVar.n((float) (Math.sin(Math.toRadians(f10)) * d10), (float) (Math.sin(Math.toRadians(90.0f - f10)) * d10));
    }

    @Deprecated
    public g(float f10) {
        this.f80516a = f10;
    }
}