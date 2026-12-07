package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: CorePalette.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r6 f78866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r6 f78867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r6 f78868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r6 f78869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r6 f78870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r6 f78871f;

    private f(int i10, boolean z10) {
        l lVarB = l.b(i10);
        double d10 = lVarB.d();
        double dC = lVarB.c();
        if (z10) {
            this.f78866a = r6.b(d10, dC);
            this.f78867b = r6.b(d10, dC / 3.0d);
            this.f78868c = r6.b(60.0d + d10, dC / 2.0d);
            this.f78869d = r6.b(d10, Math.min(dC / 12.0d, 4.0d));
            this.f78870e = r6.b(d10, Math.min(dC / 6.0d, 8.0d));
        } else {
            this.f78866a = r6.b(d10, Math.max(48.0d, dC));
            this.f78867b = r6.b(d10, 16.0d);
            this.f78868c = r6.b(60.0d + d10, 24.0d);
            this.f78869d = r6.b(d10, 4.0d);
            this.f78870e = r6.b(d10, 8.0d);
        }
        this.f78871f = r6.b(25.0d, 84.0d);
    }

    public static f a(int i10) {
        return new f(i10, true);
    }

    public static f b(int i10) {
        return new f(i10, false);
    }
}