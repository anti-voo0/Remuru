package org.jsoup.parser;

import java.util.Arrays;
import org.jsoup.nodes.f;
import org.jsoup.parser.j0;

/* JADX INFO: compiled from: Tokeniser.java */
/* JADX INFO: loaded from: classes7.dex */
final class n0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final char f117088u = 65533;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final char[] f117089v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f117090w = 128;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int[] f117091x = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, org.objectweb.asm.w.B2, 381, org.objectweb.asm.w.D2, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, org.objectweb.asm.w.R2, 382, 376};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ boolean f117092y = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f117093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f117094b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final f.a.EnumC1285a f117099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final j0.h f117100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final j0.g f117101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    j0.i f117102j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final j0.k f117106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f117107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f117108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f117109q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o0 f117095c = o0.Data;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j0 f117096d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f117097e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final k0 f117098f = new k0();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final j0.c f117103k = new j0.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final j0.e f117104l = new j0.e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final j0.d f117105m = new j0.d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f117110r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f117111s = new int[1];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f117112t = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f117089v = cArr;
        Arrays.sort(cArr);
    }

    n0(p0 p0Var) {
        this.f117099g = p0Var instanceof q0 ? f.a.EnumC1285a.xml : f.a.EnumC1285a.html;
        j0.h hVar = new j0.h(p0Var);
        this.f117100h = hVar;
        this.f117102j = hVar;
        this.f117101i = new j0.g(p0Var);
        this.f117106n = new j0.k(p0Var);
        this.f117093a = p0Var.f117120b;
        this.f117094b = p0Var.f117119a.c();
    }

    private void d(String str, Object... objArr) {
        if (this.f117094b.b()) {
            this.f117094b.add(new o(this.f117093a, String.format("Invalid character reference: " + str, objArr)));
        }
    }

    void a(o0 o0Var) {
        y(o0Var);
        this.f117093a.k();
    }

    String b() {
        return this.f117107o;
    }

    String c() {
        if (this.f117108p == null) {
            this.f117108p = "</" + this.f117107o;
        }
        return this.f117108p;
    }

    int[] e(Character ch, boolean z10) {
        int iIntValue;
        if (this.f117093a.a0()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.f117093a.W()) || this.f117093a.p0(f117089v)) {
            return null;
        }
        int[] iArr = this.f117111s;
        this.f117093a.g0();
        if (this.f117093a.k0("#")) {
            boolean zL0 = this.f117093a.l0("X");
            l lVar = this.f117093a;
            String strZ = zL0 ? lVar.z() : lVar.y();
            if (strZ.isEmpty()) {
                d("numeric reference with no numerals", new Object[0]);
                this.f117093a.S0();
                return null;
            }
            this.f117093a.b1();
            if (!this.f117093a.k0(";")) {
                d("missing semicolon on [&#%s]", strZ);
            }
            try {
                iIntValue = Integer.valueOf(strZ, zL0 ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || iIntValue > 1114111) {
                d("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                iArr[0] = 65533;
            } else {
                if (iIntValue >= 128) {
                    int[] iArr2 = f117091x;
                    if (iIntValue < iArr2.length + 128) {
                        d("character [%s] is not a valid unicode code point", Integer.valueOf(iIntValue));
                        iIntValue = iArr2[iIntValue - 128];
                    }
                }
                iArr[0] = iIntValue;
            }
            return iArr;
        }
        String strC = this.f117093a.C();
        boolean zM0 = this.f117093a.m0(';');
        if (!org.jsoup.nodes.q.r(strC) && (!org.jsoup.nodes.q.s(strC) || !zM0)) {
            this.f117093a.S0();
            if (zM0) {
                d("invalid named reference [%s]", strC);
            }
            if (z10) {
                return null;
            }
            strC = org.jsoup.nodes.q.p(strC);
            if (strC.isEmpty()) {
                return null;
            }
            this.f117093a.k0(strC);
        }
        if (z10 && (this.f117093a.q0() || this.f117093a.t0() || this.f117093a.o0(org.objectweb.asm.signature.b.f117579d, org.objectweb.asm.signature.b.f117578c, '_'))) {
            this.f117093a.S0();
            return null;
        }
        this.f117093a.b1();
        if (!this.f117093a.k0(";")) {
            d("missing semicolon on [&%s]", strC);
        }
        int i10 = org.jsoup.nodes.q.i(strC, this.f117112t);
        if (i10 == 1) {
            iArr[0] = this.f117112t[0];
            return iArr;
        }
        if (i10 == 2) {
            return this.f117112t;
        }
        org.jsoup.helper.k.f("Unexpected characters returned for ".concat(strC));
        throw null;
    }

    void f() {
        this.f117105m.p();
        this.f117105m.f116996f = true;
    }

    void g() {
        this.f117105m.p();
    }

    void h() {
        this.f117104l.p();
    }

    j0.i i(boolean z10) {
        j0.i iVar;
        if (z10) {
            j0.h hVar = this.f117100h;
            hVar.p();
            iVar = hVar;
        } else {
            j0.g gVar = this.f117101i;
            gVar.p();
            iVar = gVar;
        }
        this.f117102j = iVar;
        return iVar;
    }

    void j() {
        this.f117098f.f();
    }

    j0.k k(boolean z10) {
        j0.k kVar = this.f117106n;
        kVar.P();
        kVar.f117017t = z10;
        this.f117102j = kVar;
        return kVar;
    }

    void l(char c10) {
        this.f117103k.f116994e.a(c10);
        this.f117103k.r(this.f117110r);
        this.f117103k.h(this.f117093a.H0());
    }

    void m(String str) {
        this.f117103k.t(str);
        this.f117103k.r(this.f117110r);
        this.f117103k.h(this.f117093a.H0());
    }

    void n(j0 j0Var) {
        org.jsoup.helper.k.h(this.f117097e);
        this.f117096d = j0Var;
        this.f117097e = true;
        j0Var.r(this.f117109q);
        j0Var.h(this.f117093a.H0());
        this.f117110r = this.f117093a.H0();
        j0.j jVar = j0Var.f116991a;
        if (jVar == j0.j.StartTag) {
            this.f117107o = ((j0.h) j0Var).f117004e.h();
            this.f117108p = null;
        } else if (jVar == j0.j.EndTag) {
            j0.g gVar = (j0.g) j0Var;
            if (gVar.E()) {
                u("Attributes incorrectly present on end tag [/%s]", gVar.J());
            }
        }
    }

    void o(int[] iArr) {
        m(new String(iArr, 0, iArr.length));
    }

    void p() {
        n(this.f117105m);
    }

    void q() {
        n(this.f117104l);
    }

    void r() {
        this.f117102j.C();
        n(this.f117102j);
    }

    void s(o0 o0Var) {
        if (this.f117094b.b()) {
            this.f117094b.add(new o(this.f117093a, "Unexpectedly reached end of file (EOF) in input state [%s]", o0Var));
        }
    }

    void t(String str) {
        if (this.f117094b.b()) {
            this.f117094b.add(new o(this.f117093a, str));
        }
    }

    void u(String str, Object... objArr) {
        if (this.f117094b.b()) {
            this.f117094b.add(new o(this.f117093a, str, objArr));
        }
    }

    void v(o0 o0Var) {
        if (this.f117094b.b()) {
            p pVar = this.f117094b;
            l lVar = this.f117093a;
            pVar.add(new o(lVar, "Unexpected character '%s' in input state [%s]", Character.valueOf(lVar.W()), o0Var));
        }
    }

    boolean w() {
        return this.f117107o != null && this.f117102j.f117004e.h().equalsIgnoreCase(this.f117107o);
    }

    j0 x() {
        while (!this.f117097e) {
            this.f117095c.j(this, this.f117093a);
        }
        if (this.f117103k.f116994e.e()) {
            return this.f117103k;
        }
        this.f117097e = false;
        return this.f117096d;
    }

    void y(o0 o0Var) {
        if (o0Var == o0.TagOpen) {
            this.f117109q = this.f117093a.H0();
        }
        this.f117095c = o0Var;
    }

    String z(boolean z10) {
        StringBuilder sbE = org.jsoup.internal.w.e();
        while (!this.f117093a.a0()) {
            sbE.append(this.f117093a.N('&'));
            if (this.f117093a.m0('&')) {
                this.f117093a.u();
                int[] iArrE = e(null, z10);
                if (iArrE == null || iArrE.length == 0) {
                    sbE.append('&');
                } else {
                    sbE.appendCodePoint(iArrE[0]);
                    if (iArrE.length == 2) {
                        sbE.appendCodePoint(iArrE[1]);
                    }
                }
            }
        }
        return org.jsoup.internal.w.x(sbE);
    }
}