package com.google.zxing;

/* JADX INFO: compiled from: BinaryBitmap.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f90494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.zxing.common.b f90495b;

    public c(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f90494a = bVar;
    }

    public c a(int i10, int i11, int i12, int i13) {
        return new c(this.f90494a.a(this.f90494a.e().a(i10, i11, i12, i13)));
    }

    public com.google.zxing.common.b b() throws NotFoundException {
        if (this.f90495b == null) {
            this.f90495b = this.f90494a.b();
        }
        return this.f90495b;
    }

    public com.google.zxing.common.a c(int i10, com.google.zxing.common.a aVar) throws NotFoundException {
        return this.f90494a.c(i10, aVar);
    }

    public int d() {
        return this.f90494a.d();
    }

    public int e() {
        return this.f90494a.f();
    }

    public boolean f() {
        return this.f90494a.e().g();
    }

    public boolean g() {
        return this.f90494a.e().h();
    }

    public c h() {
        return new c(this.f90494a.a(this.f90494a.e().i()));
    }

    public c i() {
        return new c(this.f90494a.a(this.f90494a.e().j()));
    }

    public String toString() {
        try {
            return b().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}