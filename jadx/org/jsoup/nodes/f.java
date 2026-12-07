package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.util.List;
import org.jsoup.nodes.o;
import org.jsoup.nodes.q;
import org.jsoup.select.k;

/* JADX INFO: compiled from: Document.java */
/* JADX INFO: loaded from: classes7.dex */
public class f extends o {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final org.jsoup.select.k f116913t = new k.n0("title");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private org.jsoup.a f116914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f116915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private org.jsoup.parser.r f116916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f116917r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f116918s;

    /* JADX INFO: compiled from: Document.java */
    public static class a implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q.c f116919a = q.c.base;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Charset f116920b = org.jsoup.helper.c.f116728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f116921c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f116922d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f116923e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f116924f = 30;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private EnumC1285a f116925g = EnumC1285a.html;

        /* JADX INFO: renamed from: org.jsoup.nodes.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Document.java */
        public enum EnumC1285a {
            html,
            xml
        }

        public Charset a() {
            return this.f116920b;
        }

        public a b(String str) {
            c(Charset.forName(str));
            return this;
        }

        public a c(Charset charset) {
            this.f116920b = charset;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a clone() {
            try {
                a aVar = (a) super.clone();
                aVar.b(this.f116920b.name());
                aVar.f116919a = q.c.valueOf(this.f116919a.name());
                return aVar;
            } catch (CloneNotSupportedException e10) {
                throw new RuntimeException(e10);
            }
        }

        public a e(q.c cVar) {
            this.f116919a = cVar;
            return this;
        }

        public q.c f() {
            return this.f116919a;
        }

        public int g() {
            return this.f116923e;
        }

        public a h(int i10) {
            org.jsoup.helper.k.j(i10 >= 0);
            this.f116923e = i10;
            return this;
        }

        public int i() {
            return this.f116924f;
        }

        public a j(int i10) {
            org.jsoup.helper.k.j(i10 >= -1);
            this.f116924f = i10;
            return this;
        }

        public a k(boolean z10) {
            this.f116922d = z10;
            return this;
        }

        public boolean l() {
            return this.f116922d;
        }

        public a m(boolean z10) {
            this.f116921c = z10;
            return this;
        }

        public boolean n() {
            return this.f116921c;
        }

        public EnumC1285a o() {
            return this.f116925g;
        }

        public a p(EnumC1285a enumC1285a) {
            this.f116925g = enumC1285a;
            if (enumC1285a == EnumC1285a.xml) {
                e(q.c.xhtml);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Document.java */
    public enum b {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public f(String str, String str2) {
        this(str, str2, org.jsoup.parser.r.e());
    }

    private o C4() {
        for (o oVarI2 = i2(); oVarI2 != null; oVarI2 = oVarI2.p0()) {
            if (oVarI2.o0("html")) {
                return oVarI2;
            }
        }
        return q1("html");
    }

    public static f v4(String str) {
        org.jsoup.helper.k.q(str);
        f fVar = new f(str);
        o oVarQ1 = fVar.q1("html");
        oVarQ1.q1("head");
        oVarQ1.q1("body");
        return fVar;
    }

    private void x4() {
        a.EnumC1285a enumC1285aO = E4().o();
        if (enumC1285aO == a.EnumC1285a.html) {
            o oVarB3 = B3("meta[charset]");
            if (oVarB3 != null) {
                oVarB3.m("charset", n4().displayName());
            } else {
                B4().q1("meta").m("charset", n4().displayName());
            }
            z3("meta[name=charset]").s();
            return;
        }
        if (enumC1285aO == a.EnumC1285a.xml) {
            c0 c0VarY4 = y4();
            c0VarY4.m("version", "1.0");
            c0VarY4.m("encoding", n4().displayName());
        }
    }

    private c0 y4() {
        v vVarX = X();
        if (vVarX instanceof c0) {
            c0 c0Var = (c0) vVarX;
            if (c0Var.o1().equals("xml")) {
                return c0Var;
            }
        }
        c0 c0Var2 = new c0("xml", false);
        k3(c0Var2);
        return c0Var2;
    }

    public List<t> A4() {
        return z3("form").i0();
    }

    public o B4() {
        o oVarC4 = C4();
        for (o oVarI2 = oVarC4.i2(); oVarI2 != null; oVarI2 = oVarI2.p0()) {
            if (oVarI2.o0("head")) {
                return oVarI2;
            }
        }
        return oVarC4.m3("head");
    }

    public String D4() {
        return this.f116918s;
    }

    public a E4() {
        return this.f116915p;
    }

    public f G4(a aVar) {
        org.jsoup.helper.k.q(aVar);
        this.f116915p = aVar;
        return this;
    }

    public f H4(org.jsoup.parser.r rVar) {
        this.f116916q = rVar;
        return this;
    }

    public org.jsoup.parser.r J4() {
        return this.f116916q;
    }

    public b K4() {
        return this.f116917r;
    }

    public f L4(b bVar) {
        this.f116917r = bVar;
        return this;
    }

    @Override // org.jsoup.nodes.o, org.jsoup.nodes.v
    /* JADX INFO: renamed from: M4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f X0() {
        f fVar = new f(W3().p(), q(), this.f116916q);
        org.jsoup.nodes.b bVar = this.f116944h;
        if (bVar != null) {
            fVar.f116944h = bVar.clone();
        }
        fVar.f116915p = this.f116915p.clone();
        return fVar;
    }

    public String N4() {
        o oVarC3 = B4().C3(f116913t);
        return oVarC3 != null ? org.jsoup.internal.w.u(oVarC3.a4()).trim() : "";
    }

    public void O4(String str) {
        org.jsoup.helper.k.q(str);
        o oVarC3 = B4().C3(f116913t);
        if (oVarC3 == null) {
            oVarC3 = B4().q1("title");
        }
        oVarC3.b4(str);
    }

    @Override // org.jsoup.nodes.o
    public o b4(String str) {
        m4().b4(str);
        return this;
    }

    public o m4() {
        o oVarC4 = C4();
        for (o oVarI2 = oVarC4.i2(); oVarI2 != null; oVarI2 = oVarI2.p0()) {
            if (oVarI2.o0("body") || oVarI2.o0("frameset")) {
                return oVarI2;
            }
        }
        return oVarC4.q1("body");
    }

    public Charset n4() {
        return this.f116915p.a();
    }

    public void p4(Charset charset) {
        this.f116915p.c(charset);
        x4();
    }

    @Override // org.jsoup.nodes.o, org.jsoup.nodes.v
    /* JADX INFO: renamed from: q4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f clone() {
        f fVar = (f) super.N1();
        org.jsoup.nodes.b bVar = this.f116944h;
        if (bVar != null) {
            fVar.f116944h = bVar.clone();
        }
        fVar.f116915p = this.f116915p.clone();
        return fVar;
    }

    @Override // org.jsoup.nodes.o, org.jsoup.nodes.v
    public String r0() {
        return "#document";
    }

    public org.jsoup.a r4() {
        org.jsoup.a aVar = this.f116914o;
        return aVar == null ? new org.jsoup.helper.d() : aVar;
    }

    public f s4(org.jsoup.a aVar) {
        org.jsoup.helper.k.q(aVar);
        this.f116914o = aVar;
        return this;
    }

    public o u4(String str) {
        return new o(this.f116916q.w().x(str, this.f116916q.b(), org.jsoup.parser.q.f117133d), q(), null);
    }

    public g w4() {
        o.a aVar = this.f116943g;
        int size = aVar.size();
        int i10 = 0;
        while (i10 < size) {
            v vVar = aVar.get(i10);
            i10++;
            v vVar2 = vVar;
            if (vVar2 instanceof g) {
                return (g) vVar2;
            }
            if (!(vVar2 instanceof u)) {
                return null;
            }
        }
        return null;
    }

    @Override // org.jsoup.nodes.v
    public String x0() {
        return super.N2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t z4(String str) {
        org.jsoup.select.h hVarZ3 = z3(str);
        int size = hVarZ3.size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = hVarZ3.get(i10);
            i10++;
            o oVar = (o) t10;
            if (oVar instanceof t) {
                return (t) oVar;
            }
        }
        org.jsoup.helper.k.g("No form elements matched the query '%s' in the document.", str);
        throw null;
    }

    private f(String str, String str2, org.jsoup.parser.r rVar) {
        super(new org.jsoup.parser.t("#root", str), str2, null);
        this.f116915p = new a();
        this.f116917r = b.noQuirks;
        this.f116918s = str2;
        this.f116916q = rVar;
    }

    public f(String str) {
        this("http://www.w3.org/1999/xhtml", str);
    }
}