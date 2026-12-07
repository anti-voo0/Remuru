package org.jsoup.parser;

import androidx.compose.runtime.l2;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.parser.j0;
import org.jsoup.parser.n;

/* JADX INFO: compiled from: HtmlTreeBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public class m extends p0 {
    static final String[] B = {"applet", "caption", "html", "marquee", "object", "table", "td", "template", "th"};
    static final String[] C = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};
    static final String[] D = {"desc", "foreignObject", "title"};
    static final String[] E = {"ol", "ul"};
    static final String[] F = {"button"};
    static final String[] G = {"html", "table"};
    static final String[] H = {"optgroup", "option"};
    static final String[] I = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};
    static final String[] J = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
    static final String[] K = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "keygen", "li", "link", "listing", "main", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "search", "section", "select", "source", "style", "summary", "table", "tbody", "td", "template", "textarea", "tfoot", "th", "thead", "title", "tr", "track", "ul", "wbr", "xmp"};
    static String[] L = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};
    static final String[] M = {"mi", "mn", "mo", "ms", "mtext"};
    static final String[] N = {"desc", "foreignObject", "title"};
    static final String[] O = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
    public static final int P = 100;
    private static final int Q = 256;
    private static final int R = 12;
    static final /* synthetic */ boolean S = false;
    private final String[] A = {null};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n f117041n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private n f117042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f117043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private org.jsoup.nodes.o f117044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private org.jsoup.nodes.t f117045r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private org.jsoup.nodes.o f117046s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ArrayList<org.jsoup.nodes.o> f117047t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<n> f117048u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<j0.c> f117049v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private j0.g f117050w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f117051x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f117052y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f117053z;

    static boolean A0(org.jsoup.nodes.o oVar) {
        return "http://www.w3.org/1998/Math/MathML".equals(oVar.W3().p()) && org.jsoup.internal.w.g(oVar.w0(), M);
    }

    private static boolean B0(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        return oVar.w0().equals(oVar2.w0()) && oVar.n().equals(oVar2.n());
    }

    static boolean C0(org.jsoup.nodes.o oVar) {
        String strW0;
        String strP = oVar.W3().p();
        strW0 = oVar.w0();
        strP.getClass();
        switch (strP) {
            case "http://www.w3.org/1999/xhtml":
                return org.jsoup.internal.w.g(strW0, K);
            case "http://www.w3.org/2000/svg":
                return org.jsoup.internal.w.g(strW0, N);
            case "http://www.w3.org/1998/Math/MathML":
                return org.jsoup.internal.w.g(strW0, L);
            default:
                return false;
        }
    }

    private void H(String... strArr) {
        for (int size = this.f117123e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.o oVar = this.f117123e.get(size);
            if ("http://www.w3.org/1999/xhtml".equals(oVar.W3().p()) && (org.jsoup.internal.w.f(oVar.w0(), strArr) || oVar.o0("html"))) {
                return;
            }
            s();
        }
    }

    private static boolean I0(ArrayList<org.jsoup.nodes.o> arrayList, org.jsoup.nodes.o oVar) {
        int size = arrayList.size();
        int i10 = size - 1;
        int i11 = i10 >= 256 ? size - 257 : 0;
        while (i10 >= i11) {
            if (arrayList.get(i10) == oVar) {
                return true;
            }
            i10--;
        }
        return false;
    }

    private void O(org.jsoup.nodes.o oVar) {
        if (this.f117045r != null && oVar.W3().f117171a.equals("http://www.w3.org/1999/xhtml") && org.jsoup.internal.w.g(oVar.w0(), O)) {
            this.f117045r.m4(oVar);
        }
        if (this.f117119a.c().b() && oVar.e0("xmlns") && !oVar.l("xmlns").equals(oVar.W3().p())) {
            j("Invalid xmlns attribute [%s] on tag [%s]", oVar.l("xmlns"), oVar.X3());
        }
        if (w0() && org.jsoup.internal.w.g(c().w0(), n.z.A)) {
            t0(oVar);
        } else {
            c().o1(oVar);
        }
        x(oVar);
    }

    private static void a1(ArrayList<org.jsoup.nodes.o> arrayList, org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        int iLastIndexOf = arrayList.lastIndexOf(oVar);
        org.jsoup.helper.k.j(iLastIndexOf != -1);
        arrayList.set(iLastIndexOf, oVar2);
    }

    private boolean j0(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.A;
        strArr3[0] = str;
        return k0(strArr3, strArr, strArr2);
    }

    private boolean k0(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.f117123e.size();
        int i10 = size - 1;
        int i11 = i10 > 100 ? size + com.androidquery.callback.c.f72810x : 0;
        while (i10 >= i11) {
            org.jsoup.nodes.o oVar = this.f117123e.get(i10);
            String strW0 = oVar.w0();
            String strP = oVar.W3().p();
            if (!strP.equals("http://www.w3.org/1999/xhtml")) {
                if (strArr2 == B && ((strP.equals("http://www.w3.org/1998/Math/MathML") && org.jsoup.internal.w.g(strW0, C)) || (strP.equals("http://www.w3.org/2000/svg") && org.jsoup.internal.w.g(strW0, D)))) {
                    break;
                }
                i10--;
            } else if (!org.jsoup.internal.w.g(strW0, strArr)) {
                if (org.jsoup.internal.w.g(strW0, strArr2) || (strArr3 != null && org.jsoup.internal.w.g(strW0, strArr3))) {
                    break;
                }
                i10--;
            } else {
                return true;
            }
        }
        return false;
    }

    static boolean y0(org.jsoup.nodes.o oVar) {
        if ("http://www.w3.org/1998/Math/MathML".equals(oVar.W3().p()) && oVar.o0("annotation-xml")) {
            String strB = org.jsoup.internal.g.b(oVar.l("encoding"));
            if (strB.equals("text/html") || strB.equals("application/xhtml+xml")) {
                return true;
            }
        }
        return "http://www.w3.org/2000/svg".equals(oVar.W3().p()) && org.jsoup.internal.w.f(oVar.X3(), N);
    }

    org.jsoup.nodes.o D(org.jsoup.nodes.o oVar) {
        for (int size = this.f117123e.size() - 1; size >= 0; size--) {
            if (this.f117123e.get(size) == oVar) {
                return this.f117123e.get(size - 1);
            }
        }
        return null;
    }

    org.jsoup.nodes.o D0() {
        if (this.f117047t.size() > 0) {
            return (org.jsoup.nodes.o) l2.a(this.f117047t, 1);
        }
        return null;
    }

    void E(j0.c cVar) {
        this.f117049v.add(new j0.c(cVar));
    }

    void E0() {
        this.f117042o = this.f117041n;
    }

    void F(org.jsoup.nodes.o oVar) {
        int size = this.f117047t.size();
        int i10 = size - 13;
        int i11 = 0;
        if (i10 < 0) {
            i10 = 0;
        }
        for (int i12 = size - 1; i12 >= i10; i12--) {
            org.jsoup.nodes.o oVar2 = this.f117047t.get(i12);
            if (oVar2 == null) {
                return;
            }
            if (B0(oVar, oVar2)) {
                i11++;
            }
            if (i11 == 3) {
                this.f117047t.remove(i12);
                return;
            }
        }
    }

    void F0(org.jsoup.nodes.o oVar) {
        if (this.f117043p) {
            return;
        }
        String strB = oVar.b("href");
        if (strB.length() != 0) {
            this.f117124f = strB;
            this.f117043p = true;
            this.f117122d.T0(strB);
        }
    }

    void G() {
        while (!this.f117047t.isEmpty() && Y0() != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.parser.p0
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public m m() {
        return new m();
    }

    boolean H0(String str) {
        return Z(str) != null;
    }

    void I() {
        H("tbody", "tfoot", "thead", "template");
    }

    void J() {
        H("table", "template");
    }

    boolean J0(org.jsoup.nodes.o oVar) {
        return I0(this.f117123e, oVar);
    }

    void K() {
        H("tr", "template");
    }

    boolean K0(String[] strArr) {
        int size = this.f117123e.size();
        int i10 = size - 1;
        int i11 = i10 > 100 ? size + com.androidquery.callback.c.f72810x : 0;
        while (i10 >= i11) {
            if (!org.jsoup.internal.w.g(this.f117123e.get(i10).w0(), strArr)) {
                return true;
            }
            i10--;
        }
        return false;
    }

    void L(String str) {
        T(str);
        if (!str.equals(c().w0())) {
            P(i1());
        }
        M0(str);
    }

    n L0() {
        return this.f117042o;
    }

    org.jsoup.nodes.o M(j0.h hVar, String str, boolean z10) {
        org.jsoup.nodes.b bVarC = hVar.f117007h;
        if (!z10) {
            bVarC = this.f117126h.c(bVarC);
        }
        if (bVarC != null && !bVarC.isEmpty() && bVarC.w(this.f117126h) > 0) {
            j("Dropped duplicate attribute(s) in tag [%s]", hVar.f117005f);
        }
        t tVarA = A(hVar.f117004e.h(), hVar.f117005f, str, z10 ? q.f117133d : this.f117126h);
        return tVarA.r().equals("form") ? new org.jsoup.nodes.t(tVarA, null, bVarC) : new org.jsoup.nodes.o(tVarA, null, bVarC);
    }

    org.jsoup.nodes.o M0(String str) {
        for (int size = this.f117123e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.o oVarS = s();
            if (oVarS.Z1(str, "http://www.w3.org/1999/xhtml")) {
                return oVarS;
            }
        }
        return null;
    }

    n N() {
        if (this.f117048u.size() > 0) {
            return (n) l2.a(this.f117048u, 1);
        }
        return null;
    }

    void N0(String... strArr) {
        for (int size = this.f117123e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.o oVarS = s();
            if (org.jsoup.internal.w.g(oVarS.w0(), strArr) && "http://www.w3.org/1999/xhtml".equals(oVarS.W3().p())) {
                return;
            }
        }
    }

    org.jsoup.nodes.o O0(String str) {
        for (int size = this.f117123e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.o oVarS = s();
            if (oVarS.o0(str)) {
                return oVarS;
            }
        }
        return null;
    }

    void P(n nVar) {
        if (this.f117119a.c().b()) {
            this.f117119a.c().add(new o(this.f117120b, "Unexpected %s token [%s] when in state [%s]", this.f117125g.s(), this.f117125g, nVar));
        }
    }

    n P0() {
        if (this.f117048u.size() <= 0) {
            return null;
        }
        return this.f117048u.remove(r0.size() - 1);
    }

    void Q(boolean z10) {
        this.f117051x = z10;
    }

    int Q0(org.jsoup.nodes.o oVar) {
        for (int i10 = 0; i10 < this.f117047t.size(); i10++) {
            if (oVar == this.f117047t.get(i10)) {
                return i10;
            }
        }
        return -1;
    }

    boolean R() {
        return this.f117051x;
    }

    boolean R0(j0 j0Var, n nVar) {
        return nVar.i(j0Var, this);
    }

    void S() {
        U(false);
    }

    void S0(org.jsoup.nodes.o oVar) {
        F(oVar);
        this.f117047t.add(oVar);
    }

    void T(String str) {
        while (org.jsoup.internal.w.g(c().w0(), I)) {
            if (str != null && d(str)) {
                return;
            } else {
                s();
            }
        }
    }

    void T0(n nVar) {
        this.f117048u.add(nVar);
    }

    void U(boolean z10) {
        String[] strArr = z10 ? J : I;
        while ("http://www.w3.org/1999/xhtml".equals(c().W3().p()) && org.jsoup.internal.w.g(c().w0(), strArr)) {
            s();
        }
    }

    void U0(org.jsoup.nodes.o oVar, int i10) {
        F(oVar);
        try {
            this.f117047t.add(i10, oVar);
        } catch (IndexOutOfBoundsException unused) {
            this.f117047t.add(oVar);
        }
    }

    org.jsoup.nodes.o V(String str) {
        for (int size = this.f117047t.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.o oVar = this.f117047t.get(size);
            if (oVar == null) {
                return null;
            }
            if (oVar.o0(str)) {
                return oVar;
            }
        }
        return null;
    }

    void V0() {
        org.jsoup.nodes.o oVarD0;
        if (this.f117123e.size() > 256 || (oVarD0 = D0()) == null || J0(oVarD0)) {
            return;
        }
        int size = this.f117047t.size();
        int i10 = size - 12;
        if (i10 < 0) {
            i10 = 0;
        }
        boolean z10 = true;
        int i11 = size - 1;
        int i12 = i11;
        while (i12 != i10) {
            i12--;
            oVarD0 = this.f117047t.get(i12);
            if (oVarD0 == null || J0(oVarD0)) {
                z10 = false;
                break;
            }
        }
        while (true) {
            if (!z10) {
                i12++;
                oVarD0 = this.f117047t.get(i12);
            }
            org.jsoup.helper.k.q(oVarD0);
            org.jsoup.nodes.o oVar = new org.jsoup.nodes.o(A(oVarD0.r0(), oVarD0.w0(), f(), this.f117126h), null, oVarD0.n().clone());
            O(oVar);
            this.f117047t.set(i12, oVar);
            if (i12 == i11) {
                return;
            } else {
                z10 = false;
            }
        }
    }

    String W() {
        return this.f117124f;
    }

    void W0(org.jsoup.nodes.o oVar) {
        for (int size = this.f117047t.size() - 1; size >= 0; size--) {
            if (this.f117047t.get(size) == oVar) {
                this.f117047t.remove(size);
                return;
            }
        }
    }

    org.jsoup.nodes.f X() {
        return this.f117122d;
    }

    boolean X0(org.jsoup.nodes.o oVar) {
        for (int size = this.f117123e.size() - 1; size >= 0; size--) {
            if (this.f117123e.get(size) == oVar) {
                this.f117123e.remove(size);
                o(oVar);
                return true;
            }
        }
        return false;
    }

    org.jsoup.nodes.t Y() {
        return this.f117045r;
    }

    org.jsoup.nodes.o Y0() {
        int size = this.f117047t.size();
        if (size > 0) {
            return this.f117047t.remove(size - 1);
        }
        return null;
    }

    org.jsoup.nodes.o Z(String str) {
        int size = this.f117123e.size();
        int i10 = size - 1;
        int i11 = i10 >= 256 ? size - 257 : 0;
        while (i10 >= i11) {
            org.jsoup.nodes.o oVar = this.f117123e.get(i10);
            if (oVar.Z1(str, "http://www.w3.org/1999/xhtml")) {
                return oVar;
            }
            i10--;
        }
        return null;
    }

    void Z0(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        a1(this.f117047t, oVar, oVar2);
    }

    org.jsoup.nodes.o a0() {
        return this.f117044q;
    }

    @Override // org.jsoup.parser.p0
    List<org.jsoup.nodes.v> b() {
        org.jsoup.nodes.o oVar = this.f117046s;
        if (oVar == null) {
            return this.f117122d.B();
        }
        List<org.jsoup.nodes.v> listZ0 = oVar.Z0();
        if (!listZ0.isEmpty()) {
            this.f117046s.T2(-1, listZ0);
        }
        return this.f117046s.B();
    }

    List<j0.c> b0() {
        return this.f117049v;
    }

    void b1(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        a1(this.f117123e, oVar, oVar2);
    }

    ArrayList<org.jsoup.nodes.o> c0() {
        return this.f117123e;
    }

    void c1() {
        if (!H0("body")) {
            this.f117123e.add(this.f117122d.m4());
        }
        k1(n.InBody);
    }

    boolean d0(String str) {
        return g0(str, F);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:86:0x0115. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean d1() {
        byte b10;
        int size = this.f117123e.size();
        int i10 = size - 1;
        int i11 = i10 >= 256 ? size - 257 : 0;
        n nVar = this.f117041n;
        if (this.f117123e.size() == 0) {
            k1(n.InBody);
        }
        boolean z10 = false;
        while (true) {
            if (i10 >= i11) {
                org.jsoup.nodes.o oVar = this.f117123e.get(i10);
                if (i10 == i11) {
                    if (this.f117053z) {
                        oVar = this.f117046s;
                    }
                    z10 = true;
                }
                String strW0 = oVar != null ? oVar.w0() : "";
                if ("http://www.w3.org/1999/xhtml".equals(oVar.W3().p())) {
                    strW0.getClass();
                    switch (strW0.hashCode()) {
                        case -1644953643:
                            b10 = !strW0.equals("frameset") ? (byte) -1 : (byte) 0;
                            break;
                        case -1321546630:
                            b10 = !strW0.equals("template") ? (byte) -1 : (byte) 1;
                            break;
                        case -906021636:
                            b10 = !strW0.equals("select") ? (byte) -1 : (byte) 2;
                            break;
                        case -636197633:
                            b10 = !strW0.equals("colgroup") ? (byte) -1 : (byte) 3;
                            break;
                        case 3696:
                            b10 = !strW0.equals("td") ? (byte) -1 : (byte) 4;
                            break;
                        case 3700:
                            b10 = !strW0.equals("th") ? (byte) -1 : (byte) 5;
                            break;
                        case 3710:
                            b10 = !strW0.equals("tr") ? (byte) -1 : (byte) 6;
                            break;
                        case 3029410:
                            b10 = !strW0.equals("body") ? (byte) -1 : (byte) 7;
                            break;
                        case 3198432:
                            b10 = !strW0.equals("head") ? (byte) -1 : (byte) 8;
                            break;
                        case 3213227:
                            b10 = !strW0.equals("html") ? (byte) -1 : (byte) 9;
                            break;
                        case 110115790:
                            b10 = !strW0.equals("table") ? (byte) -1 : (byte) 10;
                            break;
                        case 110157846:
                            b10 = !strW0.equals("tbody") ? (byte) -1 : com.google.common.base.c.f81822m;
                            break;
                        case 110277346:
                            b10 = !strW0.equals("tfoot") ? (byte) -1 : com.google.common.base.c.f81823n;
                            break;
                        case 110326868:
                            b10 = !strW0.equals("thead") ? (byte) -1 : (byte) 13;
                            break;
                        case 552573414:
                            b10 = !strW0.equals("caption") ? (byte) -1 : com.google.common.base.c.f81825p;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            k1(n.InFrameset);
                            break;
                        case 1:
                            n nVarN = N();
                            org.jsoup.helper.k.r(nVarN, "Bug: no template insertion mode on stack!");
                            k1(nVarN);
                            break;
                        case 2:
                            k1(n.InSelect);
                            break;
                        case 3:
                            k1(n.InColumnGroup);
                            break;
                        case 4:
                        case 5:
                            if (!z10) {
                                k1(n.InCell);
                            } else if (z10) {
                                k1(n.InBody);
                            }
                            break;
                        case 6:
                            k1(n.InRow);
                            break;
                        case 7:
                            k1(n.InBody);
                            break;
                        case 8:
                            if (!z10) {
                                k1(n.InHead);
                                break;
                            }
                            break;
                        case 9:
                            k1(this.f117044q == null ? n.BeforeHead : n.AfterHead);
                            break;
                        case 10:
                            k1(n.InTable);
                            break;
                        case 11:
                        case 12:
                        case 13:
                            k1(n.InTableBody);
                            break;
                        case 14:
                            k1(n.InCaption);
                            break;
                    }
                }
                i10--;
            }
        }
        return this.f117041n != nVar;
    }

    boolean e0(String str) {
        return g0(str, E);
    }

    void e1() {
        this.f117049v.clear();
    }

    boolean f0(String str) {
        return g0(str, null);
    }

    void f1(org.jsoup.nodes.t tVar) {
        this.f117045r = tVar;
    }

    @Override // org.jsoup.parser.p0
    q g() {
        return q.f117132c;
    }

    boolean g0(String str, String[] strArr) {
        return j0(str, B, strArr);
    }

    void g1(boolean z10) {
        this.f117052y = z10;
    }

    boolean h0(String[] strArr) {
        return k0(strArr, B, null);
    }

    void h1(org.jsoup.nodes.o oVar) {
        this.f117044q = oVar;
    }

    boolean i0(String str) {
        for (int size = this.f117123e.size() - 1; size >= 0; size--) {
            String strW0 = this.f117123e.get(size).w0();
            if (strW0.equals(str)) {
                return true;
            }
            if (!org.jsoup.internal.w.g(strW0, H)) {
                return false;
            }
        }
        org.jsoup.helper.k.f("Should not be reachable");
        throw null;
    }

    n i1() {
        return this.f117041n;
    }

    int j1() {
        return this.f117048u.size();
    }

    @Override // org.jsoup.parser.p0
    protected void k(Reader reader, String str, r rVar) {
        super.k(reader, str, rVar);
        this.f117041n = n.Initial;
        this.f117042o = null;
        this.f117043p = false;
        this.f117044q = null;
        this.f117045r = null;
        this.f117046s = null;
        this.f117047t = new ArrayList<>();
        this.f117048u = new ArrayList<>();
        this.f117049v = new ArrayList();
        this.f117050w = new j0.g(this);
        this.f117051x = true;
        this.f117052y = false;
        this.f117053z = false;
    }

    void k1(n nVar) {
        this.f117041n = nVar;
    }

    @Override // org.jsoup.parser.p0
    void l(org.jsoup.nodes.o oVar) {
        this.f117041n = n.Initial;
        this.f117053z = true;
        if (oVar != null) {
            String strW0 = oVar.w0();
            this.f117046s = new org.jsoup.nodes.o(A(strW0, strW0, f(), this.f117126h), this.f117124f, null);
            if (oVar.C0() != null) {
                this.f117122d.L4(oVar.C0().K4());
            }
            strW0.getClass();
            switch (strW0) {
                case "template":
                    this.f117121c.y(o0.Data);
                    T0(n.InTemplate);
                    break;
                case "script":
                    this.f117121c.y(o0.ScriptData);
                    break;
                case "plaintext":
                    this.f117121c.y(o0.PLAINTEXT);
                    break;
                default:
                    o0 o0VarW = this.f117046s.W3().w();
                    if (o0VarW == null) {
                        this.f117121c.y(o0.Data);
                        break;
                    } else {
                        this.f117121c.y(o0VarW);
                        break;
                    }
                    break;
            }
            this.f117122d.o1(this.f117046s);
            x(this.f117046s);
            d1();
            while (oVar != null) {
                if (oVar instanceof org.jsoup.nodes.t) {
                    this.f117045r = (org.jsoup.nodes.t) oVar;
                    return;
                }
                oVar = oVar.h3();
            }
        }
    }

    boolean l0(String str) {
        return j0(str, G, null);
    }

    boolean l1(j0 j0Var) {
        if (this.f117123e.isEmpty()) {
            return true;
        }
        org.jsoup.nodes.o oVarC = c();
        String strP = oVarC.W3().p();
        if ("http://www.w3.org/1999/xhtml".equals(strP)) {
            return true;
        }
        if (A0(oVarC)) {
            if (j0Var.o()) {
                j0.h hVar = (j0.h) j0Var;
                if (!"mglyph".equals(hVar.f117005f) && !"malignmark".equals(hVar.f117005f)) {
                    return true;
                }
            }
            if (j0Var.j()) {
                return true;
            }
        }
        if ("http://www.w3.org/1998/Math/MathML".equals(strP) && oVarC.o0("annotation-xml") && j0Var.o() && "svg".equals(((j0.h) j0Var).f117005f)) {
            return true;
        }
        if (y0(oVarC) && (j0Var.o() || j0Var.j())) {
            return true;
        }
        return j0Var.m();
    }

    void m0(j0.c cVar) {
        n0(cVar, c());
    }

    void n0(j0.c cVar, org.jsoup.nodes.o oVar) {
        String strV = cVar.v();
        org.jsoup.nodes.v cVar2 = cVar instanceof j0.b ? new org.jsoup.nodes.c(strV) : oVar.W3().e(t.f117169m) ? new org.jsoup.nodes.e(strV) : new org.jsoup.nodes.b0(strV);
        oVar.o1(cVar2);
        p(cVar2);
    }

    void o0(j0.d dVar) {
        org.jsoup.nodes.d dVar2 = new org.jsoup.nodes.d(dVar.v());
        c().o1(dVar2);
        p(dVar2);
    }

    org.jsoup.nodes.o p0(j0.h hVar) {
        org.jsoup.nodes.o oVarM = M(hVar, "http://www.w3.org/1999/xhtml", false);
        O(oVarM);
        if (hVar.f117006g) {
            t tVarW3 = oVarM.W3();
            tVarW3.v();
            if (tVarW3.j() && (tVarW3.g() || tVarW3.l())) {
                this.f117121c.y(o0.Data);
                n0 n0Var = this.f117121c;
                j0.g gVar = this.f117050w;
                gVar.p();
                gVar.H(oVarM.X3());
                n0Var.n(gVar);
                return oVarM;
            }
            this.f117121c.u("Tag [%s] cannot be self-closing; not a void tag", tVarW3.r());
        }
        return oVarM;
    }

    org.jsoup.nodes.o q0(j0.h hVar) {
        org.jsoup.nodes.o oVarM = M(hVar, "http://www.w3.org/1999/xhtml", false);
        O(oVarM);
        s();
        return oVarM;
    }

    org.jsoup.nodes.o r0(j0.h hVar, String str) {
        org.jsoup.nodes.o oVarM = M(hVar, str, true);
        O(oVarM);
        if (hVar.f117006g) {
            oVarM.W3().v();
            s();
        }
        return oVarM;
    }

    org.jsoup.nodes.t s0(j0.h hVar, boolean z10, boolean z11) {
        org.jsoup.nodes.t tVar = (org.jsoup.nodes.t) M(hVar, "http://www.w3.org/1999/xhtml", false);
        if (!z11 || !H0("template")) {
            f1(tVar);
        }
        O(tVar);
        if (!z10) {
            s();
        }
        return tVar;
    }

    @Override // org.jsoup.parser.p0
    protected boolean t(j0 j0Var) {
        return (l1(j0Var) ? this.f117041n : n.ForeignContent).i(j0Var, this);
    }

    void t0(org.jsoup.nodes.v vVar) {
        org.jsoup.nodes.o oVarD;
        org.jsoup.nodes.o oVarZ = Z("table");
        boolean z10 = false;
        if (oVarZ == null) {
            oVarD = this.f117123e.get(0);
        } else if (oVarZ.h3() != null) {
            oVarD = oVarZ.h3();
            z10 = true;
        } else {
            oVarD = D(oVarZ);
        }
        if (!z10) {
            oVarD.o1(vVar);
        } else {
            org.jsoup.helper.k.q(oVarZ);
            oVarZ.t(vVar);
        }
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f117125g + ", state=" + this.f117041n + ", currentElement=" + c() + '}';
    }

    void u0() {
        this.f117047t.add(null);
    }

    void v0(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        int iLastIndexOf = this.f117123e.lastIndexOf(oVar);
        org.jsoup.helper.k.j(iLastIndexOf != -1);
        this.f117123e.add(iLastIndexOf + 1, oVar2);
    }

    boolean w0() {
        return this.f117052y;
    }

    boolean x0() {
        return this.f117053z;
    }

    boolean z0(org.jsoup.nodes.o oVar) {
        return I0(this.f117047t, oVar);
    }
}