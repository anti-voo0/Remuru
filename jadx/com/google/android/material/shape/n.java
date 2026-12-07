package com.google.android.material.shape;

import androidx.annotation.o0;

/* JADX INFO: compiled from: OffsetEdgeTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f80604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f80605b;

    public n(@o0 h hVar, float f10) {
        this.f80604a = hVar;
        this.f80605b = f10;
    }

    @Override // com.google.android.material.shape.h
    boolean a() {
        return this.f80604a.a();
    }

    @Override // com.google.android.material.shape.h
    public void b(float f10, float f11, float f12, @o0 t tVar) {
        this.f80604a.b(f10, f11 - this.f80605b, f12, tVar);
    }
}