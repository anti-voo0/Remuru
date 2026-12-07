package com.google.android.material.transition.platform;

import androidx.annotation.x0;

/* JADX INFO: compiled from: FadeModeResult.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f81600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f81601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f81602c;

    private c(int i10, int i11, boolean z10) {
        this.f81600a = i10;
        this.f81601b = i11;
        this.f81602c = z10;
    }

    static c a(int i10, int i11) {
        return new c(i10, i11, true);
    }

    static c b(int i10, int i11) {
        return new c(i10, i11, false);
    }
}