package com.nostra13.universalimageloader.core.assist;

import org.objectweb.asm.w;

/* JADX INFO: compiled from: ImageSize.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f93134c = 9;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f93135d = "x";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f93136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93137b;

    public e(int i10, int i11) {
        this.f93136a = i10;
        this.f93137b = i11;
    }

    public int a() {
        return this.f93137b;
    }

    public int b() {
        return this.f93136a;
    }

    public e c(float f10) {
        return new e((int) (this.f93136a * f10), (int) (this.f93137b * f10));
    }

    public e d(int i10) {
        return new e(this.f93136a / i10, this.f93137b / i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(9);
        sb2.append(this.f93136a);
        sb2.append("x");
        sb2.append(this.f93137b);
        return sb2.toString();
    }

    public e(int i10, int i11, int i12) {
        if (i12 % w.f117711o3 == 0) {
            this.f93136a = i10;
            this.f93137b = i11;
        } else {
            this.f93136a = i11;
            this.f93137b = i10;
        }
    }
}