package com.google.android.material.color;

import androidx.annotation.h1;
import androidx.annotation.o0;
import d.a;
import k5.a;

/* JADX INFO: compiled from: HarmonizedColorAttributes.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f78756c = {a.b.I0, a.c.N1, a.c.I1, a.c.O1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f78757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @h1
    private final int f78758b;

    private q(@androidx.annotation.f @o0 int[] iArr, @h1 int i10) {
        if (i10 != 0 && iArr.length == 0) {
            throw new IllegalArgumentException("Theme overlay should be used with the accompanying int[] attributes.");
        }
        this.f78757a = iArr;
        this.f78758b = i10;
    }

    @o0
    public static q a(@androidx.annotation.f @o0 int[] iArr) {
        return new q(iArr, 0);
    }

    @o0
    public static q b(@androidx.annotation.f @o0 int[] iArr, @h1 int i10) {
        return new q(iArr, i10);
    }

    @o0
    public static q c() {
        return new q(f78756c, a.n.f106208r8);
    }

    @o0
    public int[] d() {
        return this.f78757a;
    }

    @h1
    public int e() {
        return this.f78758b;
    }
}