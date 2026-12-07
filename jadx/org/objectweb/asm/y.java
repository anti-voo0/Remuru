package org.objectweb.asm;

import org.objectweb.asm.c;

/* JADX INFO: compiled from: RecordComponentWriter.java */
/* JADX INFO: loaded from: classes7.dex */
final class y extends x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f117769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f117770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f117771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f117772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f117773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f117774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f117775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f117776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f117777k;

    y(a0 a0Var, String str, String str2, String str3) {
        super(w.f117662f, null);
        this.f117769c = a0Var;
        this.f117770d = a0Var.D(str);
        this.f117771e = a0Var.D(str2);
        if (str3 != null) {
            this.f117772f = a0Var.D(str3);
        }
    }

    @Override // org.objectweb.asm.x
    public a b(String str, boolean z10) {
        if (z10) {
            b bVarJ = b.j(this.f117769c, str, this.f117773g);
            this.f117773g = bVarJ;
            return bVarJ;
        }
        b bVarJ2 = b.j(this.f117769c, str, this.f117774h);
        this.f117774h = bVarJ2;
        return bVarJ2;
    }

    @Override // org.objectweb.asm.x
    public void c(c cVar) {
        cVar.f117334c = this.f117777k;
        this.f117777k = cVar;
    }

    @Override // org.objectweb.asm.x
    public void d() {
    }

    @Override // org.objectweb.asm.x
    public a e(int i10, c0 c0Var, String str, boolean z10) {
        if (z10) {
            b bVarI = b.i(this.f117769c, i10, c0Var, str, this.f117775i);
            this.f117775i = bVarI;
            return bVarI;
        }
        b bVarI2 = b.i(this.f117769c, i10, c0Var, str, this.f117776j);
        this.f117776j = bVarI2;
        return bVarI2;
    }

    final void f(c.a aVar) {
        aVar.b(this.f117777k);
    }

    int g() {
        int iB = c.b(this.f117769c, 0, this.f117772f) + 6 + b.g(this.f117773g, this.f117774h, this.f117775i, this.f117776j);
        c cVar = this.f117777k;
        return cVar != null ? iB + cVar.a(this.f117769c) : iB;
    }

    void h(d dVar) {
        dVar.k(this.f117770d).k(this.f117771e);
        int iD = this.f117772f != 0 ? 1 : 0;
        if (this.f117773g != null) {
            iD++;
        }
        if (this.f117774h != null) {
            iD++;
        }
        if (this.f117775i != null) {
            iD++;
        }
        if (this.f117776j != null) {
            iD++;
        }
        c cVar = this.f117777k;
        if (cVar != null) {
            iD += cVar.d();
        }
        dVar.k(iD);
        c.h(this.f117769c, 0, this.f117772f, dVar);
        b.l(this.f117769c, this.f117773g, this.f117774h, this.f117775i, this.f117776j, dVar);
        c cVar2 = this.f117777k;
        if (cVar2 != null) {
            cVar2.i(this.f117769c, dVar);
        }
    }
}