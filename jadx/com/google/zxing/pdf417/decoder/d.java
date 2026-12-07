package com.google.zxing.pdf417.decoder;

/* JADX INFO: compiled from: Codeword.java */
/* JADX INFO: loaded from: classes5.dex */
final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f91029f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f91030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f91031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f91032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f91033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f91034e = -1;

    d(int i10, int i11, int i12, int i13) {
        this.f91030a = i10;
        this.f91031b = i11;
        this.f91032c = i12;
        this.f91033d = i13;
    }

    int a() {
        return this.f91032c;
    }

    int b() {
        return this.f91031b;
    }

    int c() {
        return this.f91034e;
    }

    int d() {
        return this.f91030a;
    }

    int e() {
        return this.f91033d;
    }

    int f() {
        return this.f91031b - this.f91030a;
    }

    boolean g() {
        return h(this.f91034e);
    }

    boolean h(int i10) {
        return i10 != -1 && this.f91032c == (i10 % 3) * 3;
    }

    void i(int i10) {
        this.f91034e = i10;
    }

    void j() {
        this.f91034e = (this.f91032c / 3) + ((this.f91033d / 30) * 3);
    }

    public String toString() {
        return this.f91034e + "|" + this.f91033d;
    }
}