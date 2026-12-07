package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: compiled from: CurrentParsingState.java */
/* JADX INFO: loaded from: classes5.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f90972a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f90973b = a.NUMERIC;

    /* JADX INFO: compiled from: CurrentParsingState.java */
    private enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    m() {
    }

    int a() {
        return this.f90972a;
    }

    void b(int i10) {
        this.f90972a += i10;
    }

    boolean c() {
        return this.f90973b == a.ALPHA;
    }

    boolean d() {
        return this.f90973b == a.ISO_IEC_646;
    }

    boolean e() {
        return this.f90973b == a.NUMERIC;
    }

    void f() {
        this.f90973b = a.ALPHA;
    }

    void g() {
        this.f90973b = a.ISO_IEC_646;
    }

    void h() {
        this.f90973b = a.NUMERIC;
    }

    void i(int i10) {
        this.f90972a = i10;
    }
}