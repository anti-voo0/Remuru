package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: compiled from: DecodedChar.java */
/* JADX INFO: loaded from: classes5.dex */
final class n extends q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final char f90974c = '$';

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f90975b;

    n(int i10, char c10) {
        super(i10);
        this.f90975b = c10;
    }

    char b() {
        return this.f90975b;
    }

    boolean c() {
        return this.f90975b == '$';
    }
}