package org.objectweb.asm;

import org.objectweb.asm.c;

/* JADX INFO: compiled from: FieldWriter.java */
/* JADX INFO: loaded from: classes7.dex */
final class n extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f117492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f117493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f117494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f117495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f117496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f117497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f117498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f117499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f117500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f117501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f117502m;

    n(a0 a0Var, int i10, String str, String str2, String str3, Object obj) {
        super(w.f117662f, null);
        this.f117492c = a0Var;
        this.f117493d = i10;
        this.f117494e = a0Var.D(str);
        this.f117495f = a0Var.D(str2);
        if (str3 != null) {
            this.f117496g = a0Var.D(str3);
        }
        if (obj != null) {
            this.f117497h = a0Var.d(obj).f117797a;
        }
    }

    @Override // org.objectweb.asm.m
    public a a(String str, boolean z10) {
        if (z10) {
            b bVarJ = b.j(this.f117492c, str, this.f117498i);
            this.f117498i = bVarJ;
            return bVarJ;
        }
        b bVarJ2 = b.j(this.f117492c, str, this.f117499j);
        this.f117499j = bVarJ2;
        return bVarJ2;
    }

    @Override // org.objectweb.asm.m
    public void b(c cVar) {
        cVar.f117334c = this.f117502m;
        this.f117502m = cVar;
    }

    @Override // org.objectweb.asm.m
    public void c() {
    }

    @Override // org.objectweb.asm.m
    public a d(int i10, c0 c0Var, String str, boolean z10) {
        if (z10) {
            b bVarI = b.i(this.f117492c, i10, c0Var, str, this.f117500k);
            this.f117500k = bVarI;
            return bVarI;
        }
        b bVarI2 = b.i(this.f117492c, i10, c0Var, str, this.f117501l);
        this.f117501l = bVarI2;
        return bVarI2;
    }

    final void e(c.a aVar) {
        aVar.b(this.f117502m);
    }

    int f() {
        int i10;
        if (this.f117497h != 0) {
            this.f117492c.D("ConstantValue");
            i10 = 16;
        } else {
            i10 = 8;
        }
        int iB = i10 + c.b(this.f117492c, this.f117493d, this.f117496g) + b.g(this.f117498i, this.f117499j, this.f117500k, this.f117501l);
        c cVar = this.f117502m;
        return cVar != null ? iB + cVar.a(this.f117492c) : iB;
    }

    void g(d dVar) {
        boolean z10 = this.f117492c.R() < 49;
        dVar.k((~(z10 ? 4096 : 0)) & this.f117493d).k(this.f117494e).k(this.f117495f);
        int iD = this.f117497h != 0 ? 1 : 0;
        int i10 = this.f117493d;
        if ((i10 & 4096) != 0 && z10) {
            iD++;
        }
        if (this.f117496g != 0) {
            iD++;
        }
        if ((131072 & i10) != 0) {
            iD++;
        }
        if (this.f117498i != null) {
            iD++;
        }
        if (this.f117499j != null) {
            iD++;
        }
        if (this.f117500k != null) {
            iD++;
        }
        if (this.f117501l != null) {
            iD++;
        }
        c cVar = this.f117502m;
        if (cVar != null) {
            iD += cVar.d();
        }
        dVar.k(iD);
        if (this.f117497h != 0) {
            dVar.k(this.f117492c.D("ConstantValue")).i(2).k(this.f117497h);
        }
        c.h(this.f117492c, this.f117493d, this.f117496g, dVar);
        b.l(this.f117492c, this.f117498i, this.f117499j, this.f117500k, this.f117501l, dVar);
        c cVar2 = this.f117502m;
        if (cVar2 != null) {
            cVar2.i(this.f117492c, dVar);
        }
    }
}