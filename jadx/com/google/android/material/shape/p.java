package com.google.android.material.shape;

import androidx.annotation.o0;

/* JADX INFO: compiled from: RoundedCornerTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public class p extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f80607a;

    public p() {
        this.f80607a = -1.0f;
    }

    @Override // com.google.android.material.shape.f
    public void b(@o0 t tVar, float f10, float f11, float f12) {
        float f13 = f12 * f11;
        tVar.r(0.0f, f13, 180.0f, 180.0f - f10);
        float f14 = f13 * 2.0f;
        tVar.a(0.0f, 0.0f, f14, f14, 180.0f, f10);
    }

    @Deprecated
    public p(float f10) {
        this.f80607a = f10;
    }
}