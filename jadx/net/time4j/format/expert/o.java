package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: LiteralProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class o implements i<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f113744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f113745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f113746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final net.time4j.engine.c<Character> f113747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f113748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f113749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f113750g;

    o(String str) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Missing literal.");
        }
        char cCharAt = str.charAt(0);
        this.f113744a = cCharAt;
        this.f113745b = cCharAt;
        this.f113747d = null;
        this.f113746c = str;
        if (cCharAt < ' ') {
            throw new IllegalArgumentException("Literal must not start with non-printable char.");
        }
        this.f113748e = true;
        this.f113749f = str.length() == 1 && j(cCharAt);
        this.f113750g = false;
    }

    private static boolean g(char c10, char c11) {
        return c10 == c11 || Character.toUpperCase(c10) == Character.toUpperCase(c11) || Character.toLowerCase(c10) == Character.toLowerCase(c11);
    }

    private static boolean i(char c10) {
        return c10 == 8206 || c10 == 8207 || c10 == 1564;
    }

    private static boolean j(char c10) {
        return (Character.isLetter(c10) || Character.isDigit(c10) || i(c10)) ? false : true;
    }

    private void k(CharSequence charSequence, w wVar) {
        int iF = wVar.f();
        wVar.l(iF, "Cannot parse: \"" + charSequence + "\" (expected: [" + this.f113746c + "], found: [" + charSequence.subSequence(iF, Math.min(this.f113746c.length() + iF, charSequence.length())) + "])");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void l(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, boolean z10) {
        char cCharAt;
        int iF = wVar.f();
        char cCharValue = this.f113744a;
        net.time4j.engine.c cVar = this.f113747d;
        boolean z11 = false;
        if (cVar != null) {
            cCharValue = ((Character) dVar.b(cVar, (char) 0)).charValue();
        }
        if (iF >= charSequence.length() || cCharValue == 0 || Character.isDigit(cCharValue)) {
            cCharAt = 0;
            z11 = true;
        } else {
            cCharAt = charSequence.charAt(iF);
            char c10 = this.f113745b;
            if (this.f113747d != null && net.time4j.format.a.f113533o.name().equals(this.f113747d.name())) {
                Locale locale = Locale.ROOT;
                if (locale.equals(dVar.b(net.time4j.format.a.f113521c, locale))) {
                    c10 = org.apache.commons.io.j.f116242a;
                    if (cCharValue != ',') {
                        c10 = cCharValue == '.' ? ',' : cCharValue;
                    }
                }
            }
            boolean z12 = (cCharAt == cCharValue || cCharAt == c10) ? false : true;
            if (z12) {
                if (!(z10 ? this.f113748e : ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue()) || (!g(cCharAt, cCharValue) && !g(cCharAt, c10))) {
                }
            } else {
                z11 = z12;
            }
        }
        if (!z11) {
            wVar.m(iF + 1);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Cannot parse: \"");
        sb2.append(charSequence);
        sb2.append("\" (expected: [");
        sb2.append(cCharValue);
        sb2.append("], found: [");
        if (cCharAt != 0) {
            sb2.append(cCharAt);
        }
        sb2.append("])");
        wVar.l(iF, sb2.toString());
    }

    private void m(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, boolean z10) {
        int iF = wVar.f();
        int iN = n(charSequence, iF, this.f113746c, z10 ? this.f113748e : ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue(), z10 ? this.f113750g : net.time4j.format.b.s((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)));
        if (iN == -1) {
            k(charSequence, wVar);
        } else {
            wVar.m(iF + iN);
        }
    }

    static int n(CharSequence charSequence, int i10, CharSequence charSequence2, boolean z10, boolean z11) {
        char cCharAt;
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length2; i12++) {
            char cCharAt2 = charSequence2.charAt(i12);
            if (!i(cCharAt2)) {
                if (z11) {
                    cCharAt = 0;
                    while (true) {
                        int i13 = i11 + i10;
                        if (i13 >= length) {
                            break;
                        }
                        cCharAt = charSequence.charAt(i13);
                        if (!i(cCharAt)) {
                            break;
                        }
                        i11++;
                    }
                } else {
                    int i14 = i11 + i10;
                    cCharAt = i14 < length ? charSequence.charAt(i14) : (char) 0;
                }
                if (i11 + i10 >= length) {
                    return -1;
                }
                i11++;
                if (z10) {
                    if (!g(cCharAt, cCharAt2)) {
                        return -1;
                    }
                } else if (cCharAt != cCharAt2) {
                    return -1;
                }
            }
        }
        if (z11) {
            while (true) {
                int i15 = i11 + i10;
                if (i15 >= length || !i(charSequence.charAt(i15))) {
                    break;
                }
                i11++;
            }
        }
        return i11;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<Void> a() {
        return null;
    }

    @Override // net.time4j.format.expert.i
    public i<Void> b(net.time4j.engine.q<Void> qVar) {
        return this;
    }

    @Override // net.time4j.format.expert.i
    public i<Void> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        boolean zS = net.time4j.format.b.s((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT));
        return new o(this.f113744a, this.f113745b, this.f113746c, this.f113747d, ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue(), this.f113749f && !zS, zS);
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        if (!z10 || !this.f113749f) {
            if (this.f113746c == null) {
                l(charSequence, wVar, dVar, z10);
                return;
            } else {
                m(charSequence, wVar, dVar, z10);
                return;
            }
        }
        int iF = wVar.f();
        if (iF < charSequence.length() && charSequence.charAt(iF) == this.f113744a) {
            wVar.m(iF + 1);
        } else {
            if (this.f113744a == '.' && ((Boolean) dVar.b(net.time4j.format.a.f113529k, Boolean.TRUE)).booleanValue()) {
                return;
            }
            k(charSequence, wVar);
        }
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return this.f113746c != null && h() == this.f113746c.length();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            net.time4j.engine.c<Character> cVar = this.f113747d;
            if (cVar != null) {
                return cVar.equals(oVar.f113747d);
            }
            String str = this.f113746c;
            if (str == null) {
                return oVar.f113746c == null && this.f113744a == oVar.f113744a && this.f113745b == oVar.f113745b;
            }
            if (str.equals(oVar.f113746c) && this.f113749f == oVar.f113749f) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        net.time4j.engine.c<Character> cVar = this.f113747d;
        if (cVar != null) {
            appendable.append(((Character) dVar.b(cVar, null)).charValue());
            return 1;
        }
        String str = this.f113746c;
        if (str == null) {
            appendable.append(this.f113744a);
            return 1;
        }
        appendable.append(str);
        return this.f113746c.length();
    }

    int h() {
        String str = this.f113746c;
        if (str == null) {
            return 0;
        }
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length && Character.isDigit(this.f113746c.charAt(i11)); i11++) {
            i10++;
        }
        return i10;
    }

    public int hashCode() {
        String strName;
        net.time4j.engine.c<Character> cVar = this.f113747d;
        if (cVar == null) {
            strName = this.f113746c;
            if (strName == null) {
                strName = "";
            }
        } else {
            strName = cVar.name();
        }
        return strName.hashCode() ^ this.f113744a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        m2.a(o.class, sb2, "[literal=");
        if (this.f113747d != null) {
            sb2.append('{');
            sb2.append(this.f113747d);
            sb2.append('}');
        } else {
            String str = this.f113746c;
            if (str == null) {
                sb2.append(this.f113744a);
                if (this.f113745b != this.f113744a) {
                    sb2.append(", alternative=");
                    sb2.append(this.f113745b);
                }
            } else {
                sb2.append(str);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    o(char c10, char c11) {
        this.f113744a = c10;
        this.f113745b = c11;
        this.f113747d = null;
        this.f113746c = null;
        if (c10 >= ' ' && c11 >= ' ') {
            if (!Character.isDigit(c10) && !Character.isDigit(c11)) {
                this.f113748e = true;
                this.f113749f = false;
                this.f113750g = false;
                return;
            }
            throw new IllegalArgumentException("Literal must not be a decimal digit.");
        }
        throw new IllegalArgumentException("Literal must not start with non-printable char.");
    }

    o(net.time4j.engine.c<Character> cVar) {
        if (cVar != null) {
            this.f113744a = (char) 0;
            this.f113745b = (char) 0;
            this.f113747d = cVar;
            this.f113746c = null;
            this.f113748e = true;
            this.f113749f = false;
            this.f113750g = false;
            return;
        }
        throw new NullPointerException("Missing format attribute.");
    }

    private o(char c10, char c11, String str, net.time4j.engine.c<Character> cVar, boolean z10, boolean z11, boolean z12) {
        this.f113744a = c10;
        this.f113745b = c11;
        this.f113746c = str;
        this.f113747d = cVar;
        this.f113748e = z10;
        this.f113749f = z11;
        this.f113750g = z12;
    }
}