package com.google.zxing.oned.rss;

import com.google.zxing.p;

/* JADX INFO: compiled from: FinderPattern.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f90918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p[] f90919c;

    public c(int i10, int[] iArr, int i11, int i12, int i13) {
        this.f90917a = i10;
        this.f90918b = iArr;
        float f10 = i11;
        float f11 = i13;
        this.f90919c = new p[]{new p(f10, f11), new p(i12, f11)};
    }

    public p[] a() {
        return this.f90919c;
    }

    public int[] b() {
        return this.f90918b;
    }

    public int c() {
        return this.f90917a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f90917a == ((c) obj).f90917a;
    }

    public int hashCode() {
        return this.f90917a;
    }
}