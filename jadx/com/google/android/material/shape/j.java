package com.google.android.material.shape;

import androidx.annotation.o0;

/* JADX INFO: compiled from: MarkerEdgeTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f80524a;

    public j(float f10) {
        this.f80524a = f10 - 0.001f;
    }

    @Override // com.google.android.material.shape.h
    public void b(float f10, float f11, float f12, @o0 t tVar) {
        float fSqrt = (float) ((Math.sqrt(2.0d) * ((double) this.f80524a)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.f80524a, 2.0d) - Math.pow(fSqrt, 2.0d));
        tVar.q(f11 - fSqrt, ((float) (-((Math.sqrt(2.0d) * ((double) this.f80524a)) - ((double) this.f80524a)))) + fSqrt2);
        tVar.n(f11, (float) (-((Math.sqrt(2.0d) * ((double) this.f80524a)) - ((double) this.f80524a))));
        tVar.n(f11 + fSqrt, ((float) (-((Math.sqrt(2.0d) * ((double) this.f80524a)) - ((double) this.f80524a)))) + fSqrt2);
    }
}