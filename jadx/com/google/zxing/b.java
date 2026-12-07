package com.google.zxing;

/* JADX INFO: compiled from: Binarizer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f90493a;

    protected b(h hVar) {
        this.f90493a = hVar;
    }

    public abstract b a(h hVar);

    public abstract com.google.zxing.common.b b() throws NotFoundException;

    public abstract com.google.zxing.common.a c(int i10, com.google.zxing.common.a aVar) throws NotFoundException;

    public final int d() {
        return this.f90493a.b();
    }

    public final h e() {
        return this.f90493a;
    }

    public final int f() {
        return this.f90493a.e();
    }
}