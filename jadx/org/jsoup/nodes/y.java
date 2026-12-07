package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Printer.java */
/* JADX INFO: loaded from: classes7.dex */
class y implements org.jsoup.select.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f116978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.jsoup.internal.h f116979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f.a f116980c;

    /* JADX INFO: compiled from: Printer.java */
    static class a extends b {
        a(v vVar, org.jsoup.internal.h hVar, f.a aVar) {
            super(vVar, hVar, aVar);
        }

        @Override // org.jsoup.nodes.y.b
        boolean m(v vVar) {
            return vVar != null;
        }

        @Override // org.jsoup.nodes.y.b
        boolean p(v vVar) {
            if (vVar == null || vVar == this.f116978a || this.f116982d || b.l(vVar)) {
                return false;
            }
            return ((vVar instanceof b0) && vVar.K0() == null && vVar.q0() == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: Printer.java */
    static class b extends y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f116981e = 5;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f116982d;

        b(v vVar, org.jsoup.internal.h hVar, f.a aVar) {
            super(vVar, hVar, aVar);
            this.f116982d = false;
            while (vVar != null) {
                if (q(org.jsoup.parser.t.f117167k, vVar)) {
                    this.f116982d = true;
                    return;
                }
                vVar = vVar.f116970a;
            }
        }

        static boolean j(o oVar) {
            o oVarI2 = oVar.i2();
            for (int i10 = 0; i10 < 5 && oVarI2 != null; i10++) {
                if (oVarI2.a3() || !oVarI2.f116942f.j()) {
                    return true;
                }
                oVarI2 = oVarI2.p0();
            }
            return false;
        }

        static boolean k(o oVar) {
            v vVarX = oVar.X();
            for (int i10 = 0; i10 < 5 && vVarX != null; i10++) {
                if (!(vVarX instanceof b0)) {
                    return true;
                }
                vVarX = vVarX.q0();
            }
            return false;
        }

        static boolean l(v vVar) {
            return (vVar instanceof b0) && ((b0) vVar).o1();
        }

        static v n(v vVar) {
            while (l(vVar)) {
                vVar = vVar.q0();
            }
            return vVar;
        }

        static v o(v vVar) {
            v vVarK0 = vVar.K0();
            while (l(vVarK0)) {
                vVarK0 = vVarK0.K0();
            }
            return vVarK0;
        }

        static boolean q(int i10, v vVar) {
            return (vVar instanceof o) && ((o) vVar).f116942f.e(i10);
        }

        @Override // org.jsoup.nodes.y
        void d(o oVar, int i10) {
            if (p(oVar)) {
                h(i10);
            }
            super.d(oVar, i10);
            if (q(org.jsoup.parser.t.f117167k, oVar)) {
                this.f116982d = true;
            }
        }

        @Override // org.jsoup.nodes.y
        void e(u uVar, int i10) {
            if (p(uVar)) {
                h(i10);
            }
            super.e(uVar, i10);
        }

        @Override // org.jsoup.nodes.y
        void f(o oVar, int i10) {
            if (p(n(oVar.X()))) {
                h(i10);
            }
            oVar.B0(this.f116979b, this.f116980c);
            if (this.f116982d && oVar.f116942f.e(org.jsoup.parser.t.f117167k)) {
                do {
                    oVar = oVar.f116970a;
                    if (oVar == null) {
                        this.f116982d = false;
                        return;
                    }
                } while (!oVar.W3().t());
            }
        }

        @Override // org.jsoup.nodes.y
        void g(b0 b0Var, int i10, int i11) {
            if (!this.f116982d) {
                i10 = r(b0Var, i10 | 4);
                if (!b0Var.o1() && m(b0Var.f116970a) && p(b0Var)) {
                    h(i11);
                }
            }
            super.g(b0Var, i10, i11);
        }

        boolean m(v vVar) {
            if (vVar == null || !(vVar instanceof o)) {
                return false;
            }
            o oVar = (o) vVar;
            if (oVar.a3()) {
                return true;
            }
            if (oVar.f116942f.j()) {
                return false;
            }
            return (oVar.f116970a instanceof f) || j(oVar);
        }

        boolean p(v vVar) {
            if (vVar == null || vVar == this.f116978a || this.f116982d || l(vVar)) {
                return false;
            }
            if (m(vVar)) {
                return true;
            }
            v vVarO = o(vVar);
            if (m(vVarO)) {
                return true;
            }
            o oVar = vVar.f116970a;
            if (!m(oVar) || oVar.W3().e(org.jsoup.parser.t.f117164h) || !k(oVar)) {
                return false;
            }
            if (vVarO == null) {
                return true;
            }
            if (vVarO instanceof b0) {
                return false;
            }
            return m(vVarO) || !(vVarO instanceof o);
        }

        int r(b0 b0Var, int i10) {
            if (!m(b0Var.f116970a)) {
                return i10;
            }
            v vVarK0 = b0Var.K0();
            v vVarQ0 = b0Var.q0();
            if ((!(vVarK0 instanceof o) || m(vVarK0)) && (vVarK0 == null || (!(vVarK0 instanceof b0) && p(vVarK0)))) {
                i10 |= 8;
            }
            return (vVarQ0 == null || (!(vVarQ0 instanceof b0) && p(vVarQ0))) ? i10 | 16 : i10;
        }
    }

    y(v vVar, org.jsoup.internal.h hVar, f.a aVar) {
        this.f116978a = vVar;
        this.f116979b = hVar;
        this.f116980c = aVar;
    }

    static y i(v vVar, org.jsoup.internal.h hVar) {
        f.a aVarA = x.a(vVar);
        return aVarA.l() ? new a(vVar, hVar, aVarA) : aVarA.n() ? new b(vVar, hVar, aVarA) : new y(vVar, hVar, aVarA);
    }

    @Override // org.jsoup.select.o
    public void a(v vVar, int i10) {
        if (vVar instanceof o) {
            f((o) vVar, i10);
        }
    }

    @Override // org.jsoup.select.o
    public void c(v vVar, int i10) {
        if (vVar.getClass() == b0.class) {
            g((b0) vVar, 0, i10);
        } else if (vVar instanceof o) {
            d((o) vVar, i10);
        } else {
            e((u) vVar, i10);
        }
    }

    void d(o oVar, int i10) {
        oVar.A0(this.f116979b, this.f116980c);
    }

    void e(u uVar, int i10) {
        uVar.A0(this.f116979b, this.f116980c);
    }

    void f(o oVar, int i10) {
        oVar.B0(this.f116979b, this.f116980c);
    }

    void g(b0 b0Var, int i10, int i11) {
        q.n(this.f116979b, b0Var.e1(), this.f116980c, i10 | 1);
    }

    void h(int i10) {
        this.f116979b.a('\n').b(org.jsoup.internal.w.w(this.f116980c.g() * i10, this.f116980c.i()));
    }
}