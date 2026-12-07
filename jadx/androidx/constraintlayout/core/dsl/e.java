package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.dsl.h;

/* JADX INFO: compiled from: Guideline.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f38650i;

    e(String str) {
        super(str, new h.a(""));
        this.f38648g = Integer.MIN_VALUE;
        this.f38649h = Integer.MIN_VALUE;
        this.f38650i = Float.NaN;
    }

    public int g() {
        return this.f38649h;
    }

    public float h() {
        return this.f38650i;
    }

    public int i() {
        return this.f38648g;
    }

    public void j(int i10) {
        this.f38649h = i10;
        this.f38661d.put("end", String.valueOf(i10));
    }

    public void k(float f10) {
        this.f38650i = f10;
        this.f38661d.put("percent", String.valueOf(f10));
    }

    public void l(int i10) {
        this.f38648g = i10;
        this.f38661d.put("start", String.valueOf(i10));
    }
}