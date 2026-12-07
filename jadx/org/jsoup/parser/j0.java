package org.jsoup.parser;

import androidx.compose.material3.ob;
import org.jsoup.nodes.a0;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f116990d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f116991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f116992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f116993c;

    /* JADX INFO: compiled from: Token.java */
    static final class b extends c {
        b(String str) {
            u(str);
        }

        @Override // org.jsoup.parser.j0.c
        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("<![CDATA["), this.f116994e.h(), "]]>");
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class d extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final k0 f116995e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f116996f;

        d() {
            super(j.Comment);
            this.f116995e = new k0();
            this.f116996f = false;
        }

        @Override // org.jsoup.parser.j0
        j0 p() {
            super.p();
            this.f116995e.f();
            this.f116996f = false;
            return this;
        }

        d t(char c10) {
            this.f116995e.a(c10);
            return this;
        }

        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("<!--"), this.f116995e.h(), "-->");
        }

        d u(String str) {
            this.f116995e.b(str);
            return this;
        }

        String v() {
            return this.f116995e.h();
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class e extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final k0 f116997e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f116998f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final k0 f116999g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final k0 f117000h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f117001i;

        e() {
            super(j.Doctype);
            this.f116997e = new k0();
            this.f116998f = null;
            this.f116999g = new k0();
            this.f117000h = new k0();
            this.f117001i = false;
        }

        @Override // org.jsoup.parser.j0
        j0 p() {
            super.p();
            this.f116997e.f();
            this.f116998f = null;
            this.f116999g.f();
            this.f117000h.f();
            this.f117001i = false;
            return this;
        }

        String t() {
            return this.f116997e.h();
        }

        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("<!doctype "), this.f116997e.h(), ">");
        }

        String u() {
            return this.f116998f;
        }

        String v() {
            return this.f116999g.h();
        }

        public String w() {
            return this.f117000h.h();
        }

        public boolean x() {
            return this.f117001i;
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class f extends j0 {
        f() {
            super(j.EOF);
        }

        @Override // org.jsoup.parser.j0
        j0 p() {
            super.p();
            return this;
        }

        public String toString() {
            return "";
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class g extends i {
        g(p0 p0Var) {
            super(j.EndTag, p0Var);
        }

        @Override // org.jsoup.parser.j0.i
        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("</"), N(), ">");
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class h extends i {
        h(p0 p0Var) {
            super(j.StartTag, p0Var);
        }

        @Override // org.jsoup.parser.j0.i
        /* JADX INFO: renamed from: K */
        i p() {
            super.p();
            this.f117007h = null;
            return this;
        }

        h P(String str, org.jsoup.nodes.b bVar) {
            this.f117004e.g(str);
            this.f117007h = bVar;
            this.f117005f = org.jsoup.internal.g.b(str);
            return this;
        }

        @Override // org.jsoup.parser.j0.i, org.jsoup.parser.j0
        /* bridge */ /* synthetic */ j0 p() {
            p();
            return this;
        }

        @Override // org.jsoup.parser.j0.i
        public String toString() {
            String str = this.f117006g ? "/>" : ">";
            if (!E() || this.f117007h.size() <= 0) {
                return android.support.v4.media.c.a(new StringBuilder("<"), N(), str);
            }
            return "<" + N() + " " + this.f117007h.toString() + str;
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static abstract class i extends j0 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int f117002r = 512;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final /* synthetic */ boolean f117003s = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected k0 f117004e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected String f117005f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f117006g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        org.jsoup.nodes.b f117007h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final k0 f117008i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final k0 f117009j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f117010k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final p0 f117011l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final boolean f117012m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f117013n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f117014o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f117015p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f117016q;

        i(j jVar, p0 p0Var) {
            super(jVar);
            this.f117004e = new k0();
            this.f117006g = false;
            this.f117008i = new k0();
            this.f117009j = new k0();
            this.f117010k = false;
            this.f117011l = p0Var;
            this.f117012m = p0Var.f117131m;
        }

        private void A(int i10, int i11) {
            if (this.f117012m) {
                int i12 = this.f117013n;
                if (i12 > -1) {
                    i10 = i12;
                }
                this.f117013n = i10;
                this.f117014o = i11;
            }
        }

        private void B(int i10, int i11) {
            if (this.f117012m) {
                int i12 = this.f117015p;
                if (i12 > -1) {
                    i10 = i12;
                }
                this.f117015p = i10;
                this.f117016q = i11;
            }
        }

        private void L() {
            this.f117008i.f();
            this.f117009j.f();
            this.f117010k = false;
            if (this.f117012m) {
                this.f117016q = -1;
                this.f117015p = -1;
                this.f117014o = -1;
                this.f117013n = -1;
            }
        }

        private void O(String str) {
            if (this.f117012m && o()) {
                p0 p0Var = ((h) this).f117011l;
                l lVar = p0Var.f117120b;
                if (!p0Var.f117126h.e()) {
                    str = org.jsoup.internal.g.a(str);
                }
                if (this.f117007h.n0(str).a().e()) {
                    return;
                }
                if (!this.f117009j.e()) {
                    int i10 = this.f117014o;
                    this.f117016q = i10;
                    this.f117015p = i10;
                }
                int i11 = this.f117013n;
                a0.b bVar = new a0.b(i11, lVar.f0(i11), lVar.t(this.f117013n));
                int i12 = this.f117014o;
                org.jsoup.nodes.a0 a0Var = new org.jsoup.nodes.a0(bVar, new a0.b(i12, lVar.f0(i12), lVar.t(this.f117014o)));
                int i13 = this.f117015p;
                a0.b bVar2 = new a0.b(i13, lVar.f0(i13), lVar.t(this.f117015p));
                int i14 = this.f117016q;
                this.f117007h.m0(str, new a0.a(a0Var, new org.jsoup.nodes.a0(bVar2, new a0.b(i14, lVar.f0(i14), lVar.t(this.f117016q)))));
            }
        }

        final void C() {
            if (this.f117008i.e()) {
                I();
            }
        }

        final boolean D(String str) {
            org.jsoup.nodes.b bVar = this.f117007h;
            return bVar != null && bVar.O(str);
        }

        final boolean E() {
            return this.f117007h != null;
        }

        final boolean F() {
            return this.f117006g;
        }

        final String G() {
            return this.f117004e.h();
        }

        final i H(String str) {
            this.f117004e.g(str);
            this.f117005f = org.jsoup.internal.g.b(this.f117004e.h());
            return this;
        }

        final void I() {
            if (this.f117007h == null) {
                this.f117007h = new org.jsoup.nodes.b();
            }
            if (this.f117008i.e() && this.f117007h.size() < 512) {
                String strTrim = this.f117008i.h().trim();
                if (!strTrim.isEmpty()) {
                    this.f117007h.f(strTrim, this.f117009j.e() ? this.f117009j.h() : this.f117010k ? "" : null);
                    O(strTrim);
                }
            }
            L();
        }

        final String J() {
            String str = this.f117005f;
            org.jsoup.helper.k.h(str == null || str.isEmpty());
            return this.f117005f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.j0
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public i p() {
            super.p();
            this.f117004e.f();
            this.f117005f = null;
            this.f117006g = false;
            this.f117007h = null;
            L();
            return this;
        }

        final void M() {
            this.f117010k = true;
        }

        final String N() {
            String strH = this.f117004e.h();
            return strH.isEmpty() ? "[unset]" : strH;
        }

        final void t(char c10, int i10, int i11) {
            this.f117008i.a(c10);
            A(i10, i11);
        }

        public abstract String toString();

        final void u(String str, int i10, int i11) {
            this.f117008i.b(str.replace((char) 0, (char) 65533));
            A(i10, i11);
        }

        final void v(char c10, int i10, int i11) {
            this.f117009j.a(c10);
            B(i10, i11);
        }

        final void w(String str, int i10, int i11) {
            this.f117009j.b(str);
            B(i10, i11);
        }

        final void x(int[] iArr, int i10, int i11) {
            for (int i12 : iArr) {
                this.f117009j.c(i12);
            }
            B(i10, i11);
        }

        final void y(char c10) {
            z(String.valueOf(c10));
        }

        final void z(String str) {
            this.f117004e.b(str.replace((char) 0, (char) 65533));
            this.f117005f = org.jsoup.internal.g.b(this.f117004e.h());
        }
    }

    /* JADX INFO: compiled from: Token.java */
    public enum j {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        XmlDecl,
        EOF
    }

    /* JADX INFO: compiled from: Token.java */
    static final class k extends i {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f117017t;

        public k(p0 p0Var) {
            super(j.XmlDecl, p0Var);
            this.f117017t = true;
        }

        @Override // org.jsoup.parser.j0.i
        /* JADX INFO: renamed from: K */
        /* bridge */ /* synthetic */ i p() {
            P();
            return this;
        }

        k P() {
            super.p();
            this.f117017t = true;
            return this;
        }

        @Override // org.jsoup.parser.j0.i, org.jsoup.parser.j0
        /* bridge */ /* synthetic */ j0 p() {
            P();
            return this;
        }

        @Override // org.jsoup.parser.j0.i
        public String toString() {
            boolean z10 = this.f117017t;
            String str = z10 ? "<!" : "<?";
            String str2 = z10 ? ">" : "?>";
            if (!E() || this.f117007h.size() <= 0) {
                return android.support.v4.media.c.a(ob.a(str), N(), str2);
            }
            StringBuilder sbA = ob.a(str);
            sbA.append(N());
            sbA.append(" ");
            sbA.append(this.f117007h.toString());
            sbA.append(str2);
            return sbA.toString();
        }
    }

    final c a() {
        return (c) this;
    }

    final d b() {
        return (d) this;
    }

    final e c() {
        return (e) this;
    }

    final g d() {
        return (g) this;
    }

    final h e() {
        return (h) this;
    }

    final k f() {
        return (k) this;
    }

    int g() {
        return this.f116993c;
    }

    void h(int i10) {
        this.f116993c = i10;
    }

    final boolean i() {
        return this instanceof b;
    }

    final boolean j() {
        return this.f116991a == j.Character;
    }

    final boolean k() {
        return this.f116991a == j.Comment;
    }

    final boolean l() {
        return this.f116991a == j.Doctype;
    }

    final boolean m() {
        return this.f116991a == j.EOF;
    }

    final boolean n() {
        return this.f116991a == j.EndTag;
    }

    final boolean o() {
        return this.f116991a == j.StartTag;
    }

    j0 p() {
        this.f116992b = -1;
        this.f116993c = -1;
        return this;
    }

    int q() {
        return this.f116992b;
    }

    void r(int i10) {
        this.f116992b = i10;
    }

    String s() {
        return getClass().getSimpleName();
    }

    private j0(j jVar) {
        this.f116993c = -1;
        this.f116991a = jVar;
    }

    /* JADX INFO: compiled from: Token.java */
    static class c extends j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final k0 f116994e;

        c() {
            super(j.Character);
            this.f116994e = new k0();
        }

        @Override // org.jsoup.parser.j0
        j0 p() {
            super.p();
            this.f116994e.f();
            return this;
        }

        c t(String str) {
            this.f116994e.b(str);
            return this;
        }

        public String toString() {
            return v();
        }

        c u(String str) {
            this.f116994e.g(str);
            return this;
        }

        String v() {
            return this.f116994e.h();
        }

        c(c cVar) {
            super(j.Character);
            k0 k0Var = new k0();
            this.f116994e = k0Var;
            this.f116992b = cVar.f116992b;
            this.f116993c = cVar.f116993c;
            k0Var.g(cVar.f116994e.h());
        }
    }
}