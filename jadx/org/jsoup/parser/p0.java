package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.nodes.a0;
import org.jsoup.parser.j0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: TreeBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected r f117119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l f117120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    n0 f117121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    org.jsoup.nodes.f f117122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<org.jsoup.nodes.o> f117123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f117124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    j0 f117125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    q f117126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    i0 f117127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    org.jsoup.select.o f117128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j0.h f117129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final j0.g f117130l = new j0.g(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f117131m;

    p0() {
    }

    t A(String str, String str2, String str3, q qVar) {
        return this.f117127i.w(str, str2, str3, qVar.f());
    }

    t B(j0.i iVar) {
        return this.f117127i.w(iVar.f117004e.h(), iVar.f117005f, f(), this.f117126h.f());
    }

    void C(org.jsoup.nodes.v vVar, boolean z10) {
        if (this.f117131m) {
            j0 j0Var = this.f117125g;
            int iQ = j0Var.q();
            int iG = j0Var.g();
            if (vVar instanceof org.jsoup.nodes.o) {
                org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) vVar;
                if (j0Var.m()) {
                    if (oVar.d2().e()) {
                        return;
                    } else {
                        iQ = this.f117120b.H0();
                    }
                } else if (!z10 ? !(oVar.W3().g() || oVar.W3().l() || (j0Var.n() && oVar.w0().equals(((j0.g) j0Var).f117005f))) : !(j0Var.o() && oVar.w0().equals(((j0.h) j0Var).f117005f))) {
                }
                iG = iQ;
            }
            vVar.n().q0(z10 ? "jsoup.start" : "jsoup.end", new org.jsoup.nodes.a0(new a0.b(iQ, this.f117120b.f0(iQ), this.f117120b.t(iQ)), new a0.b(iG, this.f117120b.f0(iG), this.f117120b.t(iG))));
        }
    }

    void a() {
        l lVar = this.f117120b;
        if (lVar == null) {
            return;
        }
        lVar.close();
        this.f117120b = null;
        this.f117121c = null;
        this.f117123e = null;
    }

    abstract List<org.jsoup.nodes.v> b();

    org.jsoup.nodes.o c() {
        int size = this.f117123e.size();
        return size > 0 ? this.f117123e.get(size - 1) : this.f117122d;
    }

    boolean d(String str) {
        org.jsoup.nodes.o oVarC;
        return this.f117123e.size() != 0 && (oVarC = c()) != null && oVarC.w0().equals(str) && oVarC.W3().p().equals("http://www.w3.org/1999/xhtml");
    }

    boolean e(String str, String str2) {
        org.jsoup.nodes.o oVarC;
        return this.f117123e.size() != 0 && (oVarC = c()) != null && oVarC.w0().equals(str) && oVarC.W3().p().equals(str2);
    }

    String f() {
        return "http://www.w3.org/1999/xhtml";
    }

    abstract q g();

    i0 h() {
        return i0.o();
    }

    void i(String str) {
        j(str, null);
    }

    void j(String str, Object... objArr) {
        p pVarC = this.f117119a.c();
        if (pVarC.b()) {
            pVarC.add(new o(this.f117120b, str, objArr));
        }
    }

    void k(Reader reader, String str, r rVar) {
        org.jsoup.helper.k.s(reader, "input");
        org.jsoup.helper.k.s(str, "baseUri");
        org.jsoup.helper.k.q(rVar);
        org.jsoup.nodes.f fVar = new org.jsoup.nodes.f(rVar.b(), str);
        this.f117122d = fVar;
        fVar.H4(rVar);
        this.f117119a = rVar;
        this.f117126h = rVar.t();
        this.f117120b = new l(reader);
        this.f117131m = rVar.g();
        this.f117120b.V0(rVar.f() || this.f117131m);
        if (rVar.f()) {
            rVar.c().clear();
        }
        this.f117121c = new n0(this);
        this.f117123e = new ArrayList<>(32);
        this.f117127i = rVar.w();
        j0.h hVar = new j0.h(this);
        this.f117129k = hVar;
        this.f117125g = hVar;
        this.f117124f = str;
        p(this.f117122d);
    }

    void l(org.jsoup.nodes.o oVar) {
    }

    abstract p0 m();

    void n(org.jsoup.select.o oVar) {
        this.f117128j = oVar;
    }

    void o(org.jsoup.nodes.v vVar) {
        C(vVar, false);
        org.jsoup.select.o oVar = this.f117128j;
        if (oVar != null) {
            oVar.a(vVar, this.f117123e.size());
        }
    }

    void p(org.jsoup.nodes.v vVar) {
        C(vVar, true);
        org.jsoup.select.o oVar = this.f117128j;
        if (oVar != null) {
            oVar.c(vVar, this.f117123e.size());
        }
    }

    org.jsoup.nodes.f q(Reader reader, String str, r rVar) {
        k(reader, str, rVar);
        y();
        return this.f117122d;
    }

    List<org.jsoup.nodes.v> r(Reader reader, org.jsoup.nodes.o oVar, String str, r rVar) {
        k(reader, str, rVar);
        l(oVar);
        y();
        return b();
    }

    org.jsoup.nodes.o s() {
        org.jsoup.nodes.o oVarRemove = this.f117123e.remove(this.f117123e.size() - 1);
        o(oVarRemove);
        return oVarRemove;
    }

    abstract boolean t(j0 j0Var);

    boolean u(String str) {
        j0 j0Var = this.f117125g;
        j0.g gVar = this.f117130l;
        if (j0Var == gVar) {
            j0.g gVar2 = new j0.g(this);
            gVar2.H(str);
            return t(gVar2);
        }
        gVar.p();
        gVar.H(str);
        return t(gVar);
    }

    boolean v(String str) {
        j0.h hVar = this.f117129k;
        if (this.f117125g == hVar) {
            j0.h hVar2 = new j0.h(this);
            hVar2.H(str);
            return t(hVar2);
        }
        hVar.p();
        hVar.H(str);
        return t(hVar);
    }

    boolean w(String str, org.jsoup.nodes.b bVar) {
        j0.h hVar = this.f117129k;
        if (this.f117125g == hVar) {
            j0.h hVar2 = new j0.h(this);
            hVar2.P(str, bVar);
            return t(hVar2);
        }
        hVar.p();
        hVar.P(str, bVar);
        return t(hVar);
    }

    final void x(org.jsoup.nodes.o oVar) {
        this.f117123e.add(oVar);
        p(oVar);
    }

    void y() {
        while (z()) {
        }
        a();
    }

    boolean z() {
        if (this.f117125g.f116991a != j0.j.EOF) {
            j0 j0VarX = this.f117121c.x();
            this.f117125g = j0VarX;
            t(j0VarX);
            j0VarX.p();
            return true;
        }
        ArrayList<org.jsoup.nodes.o> arrayList = this.f117123e;
        if (arrayList == null) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            s();
            return true;
        }
        o(this.f117122d);
        this.f117123e = null;
        return true;
    }
}