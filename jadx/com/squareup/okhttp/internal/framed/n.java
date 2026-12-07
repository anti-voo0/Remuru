package com.squareup.okhttp.internal.framed;

import java.util.Arrays;

/* JADX INFO: compiled from: Settings.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f94962e = 65536;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f94963f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f94964g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f94965h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f94966i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f94967j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f94968k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f94969l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f94970m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f94971n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f94972o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f94973p = 5;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f94974q = 6;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f94975r = 6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f94976s = 7;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f94977t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f94978u = 10;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f94979v = 10;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f94980w = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f94981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f94982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f94983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f94984d = new int[10];

    void a() {
        this.f94983c = 0;
        this.f94982b = 0;
        this.f94981a = 0;
        Arrays.fill(this.f94984d, 0);
    }

    int b(int i10) {
        int i11 = q(i10) ? 2 : 0;
        return t(i10) ? i11 | 1 : i11;
    }

    int c(int i10) {
        return this.f94984d[i10];
    }

    int d(int i10) {
        return (this.f94981a & 256) != 0 ? this.f94984d[8] : i10;
    }

    int e(int i10) {
        return (this.f94981a & 32) != 0 ? this.f94984d[5] : i10;
    }

    int f(int i10) {
        return (this.f94981a & 4) != 0 ? this.f94984d[2] : i10;
    }

    int g(int i10) {
        return (this.f94981a & 64) != 0 ? this.f94984d[6] : i10;
    }

    boolean h(boolean z10) {
        return ((this.f94981a & 4) != 0 ? this.f94984d[2] : z10 ? 1 : 0) == 1;
    }

    int i() {
        if ((this.f94981a & 2) != 0) {
            return this.f94984d[1];
        }
        return -1;
    }

    int j(int i10) {
        return (this.f94981a & 128) != 0 ? this.f94984d[7] : i10;
    }

    int k(int i10) {
        return (this.f94981a & 16) != 0 ? this.f94984d[4] : i10;
    }

    int l(int i10) {
        return (this.f94981a & 32) != 0 ? this.f94984d[5] : i10;
    }

    int m(int i10) {
        return (this.f94981a & 64) != 0 ? this.f94984d[6] : i10;
    }

    int n(int i10) {
        return (this.f94981a & 8) != 0 ? this.f94984d[3] : i10;
    }

    int o(int i10) {
        return (this.f94981a & 2) != 0 ? this.f94984d[1] : i10;
    }

    boolean p() {
        return (((this.f94981a & 1024) != 0 ? this.f94984d[10] : 0) & 1) != 0;
    }

    boolean q(int i10) {
        return ((1 << i10) & this.f94983c) != 0;
    }

    boolean r(int i10) {
        return ((1 << i10) & this.f94981a) != 0;
    }

    void s(n nVar) {
        for (int i10 = 0; i10 < 10; i10++) {
            if (nVar.r(i10)) {
                u(i10, nVar.b(i10), nVar.f94984d[i10]);
            }
        }
    }

    boolean t(int i10) {
        return ((1 << i10) & this.f94982b) != 0;
    }

    n u(int i10, int i11, int i12) {
        int[] iArr = this.f94984d;
        if (i10 >= iArr.length) {
            return this;
        }
        int i13 = 1 << i10;
        this.f94981a |= i13;
        if ((i11 & 1) != 0) {
            this.f94982b |= i13;
        } else {
            this.f94982b &= ~i13;
        }
        if ((i11 & 2) != 0) {
            this.f94983c |= i13;
        } else {
            this.f94983c &= ~i13;
        }
        iArr[i10] = i12;
        return this;
    }

    int v() {
        return Integer.bitCount(this.f94981a);
    }
}