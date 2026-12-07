package org.jsoup.parser;

/* JADX INFO: compiled from: TokenQueue.java */
/* JADX INFO: loaded from: classes7.dex */
public class m0 implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f117054b = '\\';

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char f117055c = '-';

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char f117056d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f117057e = 65533;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f117058f = {'*', '|', '_', '-'};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final char[] f117059g = {'-', '_'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f117060a;

    public m0(String str) {
        this.f117060a = new l(str);
    }

    private static boolean A(char c10) {
        return c10 == '\n' || c10 == '\r' || c10 == '\f';
    }

    private static boolean C(char c10) {
        return c10 >= 128;
    }

    private static boolean D(int i10) {
        return (i10 == 0 || !Character.isValidCodePoint(i10) || Character.isSurrogate((char) i10)) ? false : true;
    }

    private boolean Q(char... cArr) {
        return T() || this.f117060a.o0(cArr);
    }

    public static String W(String str) {
        if (str.indexOf(92) == -1) {
            return str;
        }
        StringBuilder sbE = org.jsoup.internal.w.e();
        char c10 = 0;
        for (char c11 : str.toCharArray()) {
            if (c11 == '\\') {
                if (c10 == '\\') {
                    sbE.append(c11);
                    c10 = 0;
                }
            } else {
                sbE.append(c11);
            }
            c10 = c11;
        }
        return org.jsoup.internal.w.x(sbE);
    }

    private static void c(StringBuilder sb2, char c10) {
        sb2.append(f117054b);
        sb2.append(c10);
    }

    private static void d(StringBuilder sb2, char c10) {
        sb2.append(f117054b);
        sb2.append(Integer.toHexString(c10));
        sb2.append(' ');
    }

    private void h(StringBuilder sb2) {
        if (x()) {
            sb2.append(f117057e);
            return;
        }
        char cF = f();
        if (!org.jsoup.internal.w.m(cF)) {
            sb2.append(cF);
            return;
        }
        this.f117060a.W0();
        String strH = this.f117060a.H(new k(), 6);
        try {
            int i10 = Integer.parseInt(strH, 16);
            if (D(i10)) {
                sb2.appendCodePoint(i10);
            } else {
                sb2.append(f117057e);
            }
            if (x()) {
                return;
            }
            char cU = u();
            if (cU == '\r') {
                b();
                if (x() || u() != '\n') {
                    return;
                }
                b();
                return;
            }
            if (cU == ' ' || cU == '\t' || A(cU)) {
                b();
            }
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Invalid escape sequence: ".concat(strH), e10);
        }
    }

    private String o(char... cArr) {
        StringBuilder sbE = org.jsoup.internal.w.e();
        while (!x()) {
            char cU = u();
            if (cU != '\\') {
                if (!Q(cArr)) {
                    break;
                }
                sbE.append(cU);
                b();
            } else {
                b();
                if (x()) {
                    break;
                }
                sbE.append(f());
            }
        }
        return org.jsoup.internal.w.x(sbE);
    }

    public static String v(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sbE = org.jsoup.internal.w.e();
        m0 m0Var = new m0(str);
        char cW = m0Var.f117060a.W();
        if (cW == '-') {
            m0Var.b();
            if (m0Var.f117060a.a0()) {
                c(sbE, '-');
            } else {
                sbE.append('-');
                if (org.jsoup.internal.w.l(m0Var.f117060a.W())) {
                    d(sbE, m0Var.f117060a.u());
                }
            }
        } else if (org.jsoup.internal.w.l(cW)) {
            d(sbE, m0Var.f117060a.u());
        }
        while (!m0Var.f117060a.a0()) {
            char cU = m0Var.f117060a.u();
            if (cU == 0) {
                sbE.append(f117057e);
            } else if (cU <= 31 || cU == 127) {
                d(sbE, cU);
            } else if (y(cU)) {
                sbE.append(cU);
            } else {
                c(sbE, cU);
            }
        }
        m0Var.close();
        return org.jsoup.internal.w.x(sbE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean y(char c10) {
        return c10 == '-' || org.jsoup.internal.w.l(c10) || z(c10);
    }

    private static boolean z(char c10) {
        return c10 == '_' || org.jsoup.internal.w.j(c10) || C(c10);
    }

    public boolean H(char c10) {
        if (!this.f117060a.m0(c10)) {
            return false;
        }
        f();
        return true;
    }

    public boolean K(String str) {
        return this.f117060a.l0(str);
    }

    public boolean L(char c10) {
        return this.f117060a.m0(c10);
    }

    public boolean N(String str) {
        return this.f117060a.v0(str);
    }

    public boolean P(char... cArr) {
        return this.f117060a.o0(cArr);
    }

    public boolean R() {
        return org.jsoup.internal.w.p(this.f117060a.W());
    }

    public boolean T() {
        return Character.isLetterOrDigit(this.f117060a.W());
    }

    public String V() {
        return this.f117060a.T();
    }

    public void b() {
        if (x()) {
            return;
        }
        this.f117060a.k();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f117060a.close();
    }

    public String e(char c10, char c11) {
        StringBuilder sbE = org.jsoup.internal.w.e();
        this.f117060a.g0();
        char c12 = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i10 = 0;
        boolean z12 = false;
        while (!x()) {
            char cF = f();
            if (c12 == '\\') {
                if (cF == 'Q') {
                    z12 = true;
                } else if (cF == 'E') {
                    z12 = false;
                }
                sbE.append(cF);
            } else {
                if (cF == '\'' && cF != c10 && !z10) {
                    z11 = !z11;
                } else if (cF == '\"' && cF != c10 && !z11) {
                    z10 = !z10;
                }
                if (z11 || z10 || z12) {
                    sbE.append(cF);
                } else if (cF == c10) {
                    i10++;
                    if (i10 > 1) {
                        sbE.append(cF);
                    }
                } else if (cF != c11 || i10 - 1 > 0) {
                    sbE.append(cF);
                }
            }
            if (i10 <= 0) {
                break;
            }
            c12 = cF;
        }
        String strX = org.jsoup.internal.w.x(sbE);
        if (i10 <= 0) {
            return strX;
        }
        this.f117060a.S0();
        org.jsoup.helper.k.f("Did not find balanced marker at '" + strX + "'");
        throw null;
    }

    public char f() {
        return this.f117060a.u();
    }

    public void g(String str) {
        if (!this.f117060a.l0(str)) {
            throw new IllegalStateException("Queue did not match expected sequence");
        }
    }

    public String i() {
        if (x()) {
            throw new IllegalArgumentException("CSS identifier expected, but end of input found");
        }
        String strH = this.f117060a.H(new l0(), -1);
        char cU = u();
        if (cU != '\\' && cU != 0) {
            return strH;
        }
        StringBuilder sbE = org.jsoup.internal.w.e();
        if (!strH.isEmpty()) {
            sbE.append(strH);
        }
        while (true) {
            if (!x()) {
                char cU2 = u();
                if (!y(cU2)) {
                    if (cU2 != 0) {
                        if (cU2 != '\\') {
                            break;
                        }
                        b();
                        if (!x() && A(u())) {
                            this.f117060a.W0();
                            break;
                        }
                        h(sbE);
                    } else {
                        b();
                        sbE.append(f117057e);
                    }
                } else {
                    sbE.append(f());
                }
            } else {
                break;
            }
        }
        return org.jsoup.internal.w.x(sbE);
    }

    public String k() {
        return o(f117058f);
    }

    public String p(String str) {
        return this.f117060a.P(str);
    }

    public String r(String... strArr) {
        StringBuilder sbE = org.jsoup.internal.w.e();
        loop0: while (!x()) {
            for (String str : strArr) {
                if (this.f117060a.v0(str)) {
                    break loop0;
                }
            }
            sbE.append(f());
        }
        return org.jsoup.internal.w.x(sbE);
    }

    public boolean t() {
        boolean z10 = false;
        while (R()) {
            b();
            z10 = true;
        }
        return z10;
    }

    public String toString() {
        return this.f117060a.toString();
    }

    char u() {
        return this.f117060a.W();
    }

    public boolean x() {
        return this.f117060a.a0();
    }
}