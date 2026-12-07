package com.amap.api.col.s;

/* JADX INFO: compiled from: UpdateStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    x2 f71557a;

    public x2() {
    }

    public void a(int i10) {
        x2 x2Var = this.f71557a;
        if (x2Var != null) {
            x2Var.a(i10);
        }
    }

    public void b(boolean z10) {
        x2 x2Var = this.f71557a;
        if (x2Var != null) {
            x2Var.b(z10);
        }
    }

    protected abstract boolean c();

    public int d() {
        x2 x2Var = this.f71557a;
        return Math.min(Integer.MAX_VALUE, x2Var != null ? x2Var.d() : Integer.MAX_VALUE);
    }

    public final boolean e() {
        x2 x2Var = this.f71557a;
        if (x2Var != null ? x2Var.e() : true) {
            return c();
        }
        return false;
    }

    public x2(x2 x2Var) {
        this.f71557a = x2Var;
    }
}