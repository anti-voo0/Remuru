package com.google.android.material.transition;

/* JADX INFO: compiled from: FadeModeResult.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f81499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f81500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f81501c;

    private c(int i10, int i11, boolean z10) {
        this.f81499a = i10;
        this.f81500b = i11;
        this.f81501c = z10;
    }

    static c a(int i10, int i11) {
        return new c(i10, i11, true);
    }

    static c b(int i10, int i11) {
        return new c(i10, i11, false);
    }
}