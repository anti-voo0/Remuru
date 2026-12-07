package com.loc;

/* JADX INFO: compiled from: UpdateStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cq {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    cq f91887c;

    public cq() {
    }

    public void a(int i10) {
        cq cqVar = this.f91887c;
        if (cqVar != null) {
            cqVar.a(i10);
        }
    }

    protected abstract boolean a();

    public int b() {
        cq cqVar = this.f91887c;
        return Math.min(Integer.MAX_VALUE, cqVar != null ? cqVar.b() : Integer.MAX_VALUE);
    }

    public final boolean c() {
        cq cqVar = this.f91887c;
        if (cqVar != null ? cqVar.c() : true) {
            return a();
        }
        return false;
    }

    public cq(cq cqVar) {
        this.f91887c = cqVar;
    }

    public void a(boolean z10) {
        cq cqVar = this.f91887c;
        if (cqVar != null) {
            cqVar.a(z10);
        }
    }
}