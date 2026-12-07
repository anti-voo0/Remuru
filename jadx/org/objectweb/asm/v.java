package org.objectweb.asm;

/* JADX INFO: compiled from: ModuleWriter.java */
/* JADX INFO: loaded from: classes7.dex */
final class v extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f117620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f117621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f117622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f117623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f117624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f117625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f117626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f117627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f117628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f117629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f117630m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d f117631n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f117632o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f117633p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f117634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f117635r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f117636s;

    v(a0 a0Var, int i10, int i11, int i12) {
        super(w.f117662f, null);
        this.f117620c = a0Var;
        this.f117621d = i10;
        this.f117622e = i11;
        this.f117623f = i12;
        this.f117625h = new d();
        this.f117627j = new d();
        this.f117629l = new d();
        this.f117631n = new d();
        this.f117633p = new d();
        this.f117635r = new d();
    }

    @Override // org.objectweb.asm.u
    public void a() {
    }

    @Override // org.objectweb.asm.u
    public void b(String str, int i10, String... strArr) {
        this.f117627j.k(this.f117620c.B(str).f117797a).k(i10);
        if (strArr == null) {
            this.f117627j.k(0);
        } else {
            this.f117627j.k(strArr.length);
            for (String str2 : strArr) {
                this.f117627j.k(this.f117620c.y(str2).f117797a);
            }
        }
        this.f117626i++;
    }

    @Override // org.objectweb.asm.u
    public void c(String str) {
        this.f117636s = this.f117620c.e(str).f117797a;
    }

    @Override // org.objectweb.asm.u
    public void d(String str, int i10, String... strArr) {
        this.f117629l.k(this.f117620c.B(str).f117797a).k(i10);
        if (strArr == null) {
            this.f117629l.k(0);
        } else {
            this.f117629l.k(strArr.length);
            for (String str2 : strArr) {
                this.f117629l.k(this.f117620c.y(str2).f117797a);
            }
        }
        this.f117628k++;
    }

    @Override // org.objectweb.asm.u
    public void e(String str) {
        this.f117635r.k(this.f117620c.B(str).f117797a);
        this.f117634q++;
    }

    @Override // org.objectweb.asm.u
    public void f(String str, String... strArr) {
        this.f117633p.k(this.f117620c.e(str).f117797a);
        this.f117633p.k(strArr.length);
        for (String str2 : strArr) {
            this.f117633p.k(this.f117620c.e(str2).f117797a);
        }
        this.f117632o++;
    }

    @Override // org.objectweb.asm.u
    public void g(String str, int i10, String str2) {
        this.f117625h.k(this.f117620c.y(str).f117797a).k(i10).k(str2 == null ? 0 : this.f117620c.D(str2));
        this.f117624g++;
    }

    @Override // org.objectweb.asm.u
    public void h(String str) {
        this.f117631n.k(this.f117620c.e(str).f117797a);
        this.f117630m++;
    }

    int i() {
        this.f117620c.D("Module");
        int i10 = this.f117625h.f117345b + 22 + this.f117627j.f117345b + this.f117629l.f117345b + this.f117631n.f117345b + this.f117633p.f117345b;
        if (this.f117634q > 0) {
            this.f117620c.D("ModulePackages");
            i10 += this.f117635r.f117345b + 8;
        }
        if (this.f117636s <= 0) {
            return i10;
        }
        this.f117620c.D("ModuleMainClass");
        return i10 + 8;
    }

    int j() {
        return (this.f117634q > 0 ? 1 : 0) + 1 + (this.f117636s > 0 ? 1 : 0);
    }

    void k(d dVar) {
        d dVarK = dVar.k(this.f117620c.D("Module")).i(this.f117625h.f117345b + 16 + this.f117627j.f117345b + this.f117629l.f117345b + this.f117631n.f117345b + this.f117633p.f117345b).k(this.f117621d).k(this.f117622e).k(this.f117623f).k(this.f117624g);
        d dVar2 = this.f117625h;
        d dVarK2 = dVarK.h(dVar2.f117344a, 0, dVar2.f117345b).k(this.f117626i);
        d dVar3 = this.f117627j;
        d dVarK3 = dVarK2.h(dVar3.f117344a, 0, dVar3.f117345b).k(this.f117628k);
        d dVar4 = this.f117629l;
        d dVarK4 = dVarK3.h(dVar4.f117344a, 0, dVar4.f117345b).k(this.f117630m);
        d dVar5 = this.f117631n;
        d dVarK5 = dVarK4.h(dVar5.f117344a, 0, dVar5.f117345b).k(this.f117632o);
        d dVar6 = this.f117633p;
        dVarK5.h(dVar6.f117344a, 0, dVar6.f117345b);
        if (this.f117634q > 0) {
            d dVarK6 = dVar.k(this.f117620c.D("ModulePackages")).i(this.f117635r.f117345b + 2).k(this.f117634q);
            d dVar7 = this.f117635r;
            dVarK6.h(dVar7.f117344a, 0, dVar7.f117345b);
        }
        if (this.f117636s > 0) {
            dVar.k(this.f117620c.D("ModuleMainClass")).i(2).k(this.f117636s);
        }
    }
}