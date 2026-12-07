package com.google.zxing.pdf417.decoder.ec;

/* JADX INFO: compiled from: ModulusGF.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f91063f = new b(l7.a.f111178a, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f91064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f91065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f91066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f91067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f91068e;

    private b(int i10, int i11) {
        this.f91068e = i10;
        this.f91064a = new int[i10];
        this.f91065b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f91064a[i13] = i12;
            i12 = (i12 * i11) % i10;
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f91065b[this.f91064a[i14]] = i14;
        }
        this.f91066c = new c(this, new int[]{0});
        this.f91067d = new c(this, new int[]{1});
    }

    int a(int i10, int i11) {
        return (i10 + i11) % this.f91068e;
    }

    c b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f91066c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new c(this, iArr);
    }

    int c(int i10) {
        return this.f91064a[i10];
    }

    c d() {
        return this.f91067d;
    }

    int e() {
        return this.f91068e;
    }

    c f() {
        return this.f91066c;
    }

    int g(int i10) {
        if (i10 != 0) {
            return this.f91064a[(this.f91068e - this.f91065b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    int h(int i10) {
        if (i10 != 0) {
            return this.f91065b[i10];
        }
        throw new IllegalArgumentException();
    }

    int i(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f91064a;
        int[] iArr2 = this.f91065b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f91068e - 1)];
    }

    int j(int i10, int i11) {
        int i12 = this.f91068e;
        return ((i10 + i12) - i11) % i12;
    }
}