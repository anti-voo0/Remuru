package org.jsoup.select;

import androidx.camera.camera2.internal.q2;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.nodes.b0;
import org.jsoup.parser.m0;
import org.jsoup.select.Selector;
import org.jsoup.select.e;
import org.jsoup.select.k;
import org.jsoup.select.l;
import org.jsoup.select.y;

/* JADX INFO: compiled from: QueryParser.java */
/* JADX INFO: loaded from: classes7.dex */
public class t implements AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f117227d = {'>', '+', '~'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f117228e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f117229f = {',', ')'};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f117230g = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f117231h = Pattern.compile("([+-])?(\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0 f117232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f117233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f117234c;

    private t(String str) {
        org.jsoup.helper.k.n(str);
        String strTrim = str.trim();
        this.f117233b = strTrim;
        this.f117232a = new m0(strTrim);
    }

    public static k C(String str) {
        try {
            t tVar = new t(str);
            try {
                k kVarA = tVar.A();
                tVar.close();
                return kVarA;
            } finally {
            }
        } catch (IllegalArgumentException e10) {
            throw new Selector.SelectorParseException(e10.getMessage());
        }
    }

    private k D(Function<k, k> function, String str) {
        org.jsoup.helper.k.k(this.f117232a.H('('), str);
        k kVarN = N();
        org.jsoup.helper.k.k(this.f117232a.H(')'), str);
        return function.apply(kVarN);
    }

    private k H() {
        String strI;
        k cVar;
        strI = this.f117232a.i();
        this.f117234c = true;
        strI.getClass();
        switch (strI) {
            case "data":
                cVar = new l.c(org.jsoup.nodes.e.class, strI);
                break;
            case "node":
                cVar = new l.c(org.jsoup.nodes.v.class, strI);
                break;
            case "text":
                cVar = new l.c(b0.class, strI);
                break;
            case "cdata":
                cVar = new l.c(org.jsoup.nodes.c.class, strI);
                break;
            case "comment":
                cVar = new l.c(org.jsoup.nodes.d.class, strI);
                break;
            case "leafnode":
                cVar = new l.c(org.jsoup.nodes.u.class, strI);
                break;
            default:
                throw new Selector.SelectorParseException("Could not parse query '%s': unknown node type '::%s'", this.f117233b, strI);
        }
        while (true) {
            k kVarQ = Q();
            if (kVarQ == null) {
                this.f117234c = false;
                return cVar;
            }
            cVar = a(cVar, kVarQ);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private k K() {
        String strI = this.f117232a.i();
        strI.getClass();
        byte b10 = -1;
        switch (strI.hashCode()) {
            case -2141736343:
                if (strI.equals("containsData")) {
                    b10 = 0;
                }
                break;
            case -2136991809:
                if (strI.equals("first-child")) {
                    b10 = 1;
                }
                break;
            case -1939921007:
                if (strI.equals("matchesWholeText")) {
                    b10 = 2;
                }
                break;
            case -1754914063:
                if (strI.equals("nth-child")) {
                    b10 = 3;
                }
                break;
            case -1629748624:
                if (strI.equals("nth-last-child")) {
                    b10 = 4;
                }
                break;
            case -947996741:
                if (strI.equals("only-child")) {
                    b10 = 5;
                }
                break;
            case -897532411:
                if (strI.equals("nth-of-type")) {
                    b10 = 6;
                }
                break;
            case -872629820:
                if (strI.equals("nth-last-of-type")) {
                    b10 = 7;
                }
                break;
            case -567445985:
                if (strI.equals("contains")) {
                    b10 = 8;
                }
                break;
            case -55413797:
                if (strI.equals("containsWholeOwnText")) {
                    b10 = 9;
                }
                break;
            case 3244:
                if (strI.equals("eq")) {
                    b10 = 10;
                }
                break;
            case 3309:
                if (strI.equals("gt")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 3370:
                if (strI.equals("is")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 3464:
                if (strI.equals("lt")) {
                    b10 = 13;
                }
                break;
            case 103066:
                if (strI.equals("has")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 109267:
                if (strI.equals("not")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
            case 3506402:
                if (strI.equals("root")) {
                    b10 = com.google.common.base.c.f81827r;
                }
                break;
            case 93819220:
                if (strI.equals("blank")) {
                    b10 = 17;
                }
                break;
            case 96634189:
                if (strI.equals("empty")) {
                    b10 = com.google.common.base.c.f81830u;
                }
                break;
            case 208017639:
                if (strI.equals("containsOwn")) {
                    b10 = 19;
                }
                break;
            case 614017170:
                if (strI.equals("matchText")) {
                    b10 = com.google.common.base.c.f81833x;
                }
                break;
            case 835834661:
                if (strI.equals("last-child")) {
                    b10 = com.google.common.base.c.f81834y;
                }
                break;
            case 840862003:
                if (strI.equals("matches")) {
                    b10 = com.google.common.base.c.f81835z;
                }
                break;
            case 1255901423:
                if (strI.equals("matchesWholeOwnText")) {
                    b10 = com.google.common.base.c.A;
                }
                break;
            case 1292941139:
                if (strI.equals("first-of-type")) {
                    b10 = com.google.common.base.c.B;
                }
                break;
            case 1455900751:
                if (strI.equals("only-of-type")) {
                    b10 = com.google.common.base.c.C;
                }
                break;
            case 1870740819:
                if (strI.equals("matchesOwn")) {
                    b10 = 26;
                }
                break;
            case 2014184485:
                if (strI.equals("containsWholeText")) {
                    b10 = 27;
                }
                break;
            case 2025926969:
                if (strI.equals("last-of-type")) {
                    b10 = com.google.common.base.c.F;
                }
                break;
        }
        switch (b10) {
            case 0:
                return k();
            case 1:
                return new k.x();
            case 2:
                return x(false);
            case 3:
                return p(false, false);
            case 4:
                return p(true, false);
            case 5:
                return new k.f0();
            case 6:
                return p(false, true);
            case 7:
                return p(true, true);
            case 8:
                return i(false);
            case 9:
                return o(true);
            case 10:
                return new k.s(g());
            case 11:
                return new k.u(g());
            case 12:
                return u();
            case 13:
                return new k.v(g());
            case 14:
                return t();
            case 15:
                return y();
            case 16:
                return new k.h0();
            case 17:
                return new l.a();
            case 18:
                return new k.w();
            case 19:
                return i(true);
            case 20:
                return new k.i0();
            case 21:
                return new k.z();
            case 22:
                return v(false);
            case 23:
                return x(true);
            case 24:
                return new k.y();
            case 25:
                return new k.g0();
            case 26:
                return v(true);
            case 27:
                return o(false);
            case 28:
                return new k.a0();
            default:
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f117233b, this.f117232a.V());
        }
    }

    static k a(k kVar, k kVar2) {
        if (kVar == null) {
            return kVar2;
        }
        if (!(kVar instanceof e.a)) {
            return new e.a(kVar, kVar2);
        }
        ((e.a) kVar).k(kVar2);
        return kVar;
    }

    private k b() {
        m0 m0Var = new m0(this.f117232a.e('[', ']'));
        try {
            k kVarR = r(m0Var);
            m0Var.close();
            return kVarR;
        } catch (Throwable th) {
            try {
                m0Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private k c() {
        String strI = this.f117232a.i();
        org.jsoup.helper.k.n(strI);
        return new k.C1290k(strI.trim());
    }

    private k d() {
        String strI = this.f117232a.i();
        org.jsoup.helper.k.n(strI);
        return new k.r(strI);
    }

    private k e() {
        String strB = org.jsoup.internal.g.b(this.f117232a.k());
        org.jsoup.helper.k.n(strB);
        if (strB.startsWith("*|")) {
            String strSubstring = strB.substring(2);
            return new e.b(new k.n0(strSubstring), new k.o0(q2.a(":", strSubstring)));
        }
        if (!strB.endsWith("|*")) {
            if (strB.contains("|")) {
                strB = strB.replace("|", ":");
            }
            return new k.n0(strB);
        }
        return new k.p0(strB.substring(0, strB.length() - 2) + ":");
    }

    static k f(k kVar, char c10, k kVar2) {
        if (c10 == ' ') {
            return a(new y.a(kVar), kVar2);
        }
        if (c10 == '+') {
            return a(new y.d(kVar), kVar2);
        }
        if (c10 != '>') {
            if (c10 == '~') {
                return a(new y.g(kVar), kVar2);
            }
            throw new Selector.SelectorParseException("Unknown combinator '%s'", Character.valueOf(c10));
        }
        y.c cVar = kVar instanceof y.c ? (y.c) kVar : new y.c(kVar);
        cVar.n(kVar2);
        return cVar;
    }

    private int g() {
        String strTrim = h().trim();
        org.jsoup.helper.k.k(org.jsoup.internal.w.o(strTrim), "Index must be numeric");
        return Integer.parseInt(strTrim);
    }

    private String h() {
        return this.f117232a.e('(', ')');
    }

    private k i(boolean z10) {
        String str = z10 ? ":containsOwn" : ":contains";
        String strW = m0.W(h());
        org.jsoup.helper.k.o(strW, str.concat("(text) query must not be empty"));
        return this.f117234c ? new l.b(strW) : z10 ? new k.m(strW) : new k.n(strW);
    }

    private k k() {
        String strW = m0.W(h());
        org.jsoup.helper.k.o(strW, ":containsData(text) query must not be empty");
        return new k.l(strW);
    }

    private k o(boolean z10) {
        String str = z10 ? ":containsWholeOwnText" : ":containsWholeText";
        String strW = m0.W(h());
        org.jsoup.helper.k.o(strW, str.concat("(text) query must not be empty"));
        return z10 ? new k.o(strW) : new k.p(strW);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[PHI: r3
      0x001d: PHI (r3v7 int) = (r3v0 int), (r3v5 int) binds: [B:6:0x001b, B:18:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private k p(boolean z10, boolean z11) {
        String strB = org.jsoup.internal.g.b(h());
        int i10 = 2;
        if (!"odd".equals(strB)) {
            if ("even".equals(strB)) {
                i = 0;
            } else {
                Matcher matcher = f117230g.matcher(strB);
                if (matcher.matches()) {
                    if (matcher.group(3) != null) {
                        i10 = Integer.parseInt(matcher.group(1).replaceFirst("^\\+", ""));
                    } else {
                        i10 = "-".equals(matcher.group(2)) ? -1 : 1;
                    }
                    if (matcher.group(4) != null) {
                        i = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                    }
                } else {
                    Matcher matcher2 = f117231h.matcher(strB);
                    if (!matcher2.matches()) {
                        throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", strB);
                    }
                    i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                    i10 = 0;
                }
            }
        }
        return z11 ? z10 ? new k.d0(i10, i) : new k.e0(i10, i) : z10 ? new k.c0(i10, i) : new k.b0(i10, i);
    }

    private k r(m0 m0Var) {
        String strR = m0Var.r(f117228e);
        org.jsoup.helper.k.n(strR);
        m0Var.t();
        if (m0Var.x()) {
            return strR.startsWith("^") ? new k.d(strR.substring(1)) : strR.equals("*") ? new k.d("") : new k.b(strR);
        }
        if (m0Var.H(org.objectweb.asm.signature.b.f117579d)) {
            return new k.e(strR, m0Var.V(), true);
        }
        if (m0Var.K("!=")) {
            return new k.i(strR, m0Var.V(), true);
        }
        if (m0Var.K("^=")) {
            return new k.j(strR, m0Var.V(), false);
        }
        if (m0Var.K("$=")) {
            return new k.g(strR, m0Var.V(), false);
        }
        if (m0Var.K("*=")) {
            return new k.f(strR, m0Var.V(), true);
        }
        if (m0Var.K("~=")) {
            return new k.h(strR, Pattern.compile(m0Var.V()));
        }
        throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.f117233b, m0Var.V());
    }

    private k t() {
        return D(new s(), ":has() must have a selector");
    }

    private k u() {
        return D(new r(), ":is() must have a selector");
    }

    private k v(boolean z10) {
        String str = z10 ? ":matchesOwn" : ":matches";
        String strH = h();
        org.jsoup.helper.k.o(strH, str.concat("(regex) query must not be empty"));
        Pattern patternCompile = Pattern.compile(strH);
        return this.f117234c ? new l.d(patternCompile) : z10 ? new k.k0(patternCompile) : new k.j0(patternCompile);
    }

    private k x(boolean z10) {
        String str = z10 ? ":matchesWholeOwnText" : ":matchesWholeText";
        String strH = h();
        org.jsoup.helper.k.o(strH, str.concat("(regex) query must not be empty"));
        return z10 ? new k.l0(Pattern.compile(strH)) : new k.m0(Pattern.compile(strH));
    }

    private k y() {
        String strH = h();
        org.jsoup.helper.k.o(strH, ":not(selector) subselect must not be empty");
        return new y.f(C(strH));
    }

    static k z(k kVar, k kVar2) {
        if (!(kVar instanceof e.b)) {
            return new e.b(kVar, kVar2);
        }
        ((e.b) kVar).k(kVar2);
        return kVar;
    }

    k A() {
        k kVarN = N();
        this.f117232a.t();
        if (this.f117232a.x()) {
            return kVarN;
        }
        throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f117233b, this.f117232a.V());
    }

    k L() {
        this.f117232a.t();
        k hVar = this.f117232a.P(f117227d) ? new y.h() : P();
        while (true) {
            char cF = this.f117232a.t() ? ' ' : (char) 0;
            if (!this.f117232a.P(f117227d)) {
                if (!this.f117232a.P(f117229f)) {
                    break;
                    break;
                }
                break;
            }
            cF = this.f117232a.f();
            if (cF == 0) {
                break;
            }
            hVar = f(hVar, cF, P());
        }
        return hVar;
    }

    k N() {
        k kVarL = L();
        while (this.f117232a.H(',')) {
            kVarL = z(kVarL, L());
        }
        return kVarL;
    }

    k P() {
        this.f117232a.t();
        k kVarE = (this.f117232a.T() || this.f117232a.N("*|")) ? e() : this.f117232a.H('*') ? new k.a() : null;
        while (true) {
            k kVarQ = Q();
            if (kVarQ == null) {
                break;
            }
            kVarE = a(kVarE, kVarQ);
        }
        if (kVarE != null) {
            return kVarE;
        }
        throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f117233b, this.f117232a.V());
    }

    k Q() {
        if (this.f117232a.H('#')) {
            return d();
        }
        if (this.f117232a.H('.')) {
            return c();
        }
        if (this.f117232a.L('[')) {
            return b();
        }
        if (this.f117232a.K("::")) {
            return H();
        }
        if (this.f117232a.H(':')) {
            return K();
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f117232a.close();
    }

    public String toString() {
        return this.f117233b;
    }
}