package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: compiled from: DecodedInformation.java */
/* JADX INFO: loaded from: classes5.dex */
final class o extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f90978d;

    o(int i10, String str) {
        super(i10);
        this.f90976b = str;
        this.f90978d = false;
        this.f90977c = 0;
    }

    String b() {
        return this.f90976b;
    }

    int c() {
        return this.f90977c;
    }

    boolean d() {
        return this.f90978d;
    }

    o(int i10, String str, int i11) {
        super(i10);
        this.f90978d = true;
        this.f90977c = i11;
        this.f90976b = str;
    }
}