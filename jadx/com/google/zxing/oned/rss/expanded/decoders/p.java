package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* JADX INFO: compiled from: DecodedNumeric.java */
/* JADX INFO: loaded from: classes5.dex */
final class p extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f90979d = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90981c;

    p(int i10, int i11, int i12) throws FormatException {
        super(i10);
        if (i11 < 0 || i11 > 10 || i12 < 0 || i12 > 10) {
            throw FormatException.a();
        }
        this.f90980b = i11;
        this.f90981c = i12;
    }

    int b() {
        return this.f90980b;
    }

    int c() {
        return this.f90981c;
    }

    int d() {
        return (this.f90980b * 10) + this.f90981c;
    }

    boolean e() {
        return this.f90980b == 10;
    }

    boolean f() {
        return this.f90981c == 10;
    }
}