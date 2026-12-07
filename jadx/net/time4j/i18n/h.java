package net.time4j.i18n;

import androidx.camera.core.impl.utils.m;
import androidx.camera.core.k;
import androidx.compose.material3.ob;
import java.util.Locale;
import java.util.MissingResourceException;
import net.time4j.format.n;
import net.time4j.format.s;
import net.time4j.format.x;
import net.time4j.g1;

/* JADX INFO: compiled from: UnitPatternProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements s {

    /* JADX INFO: compiled from: UnitPatternProviderSPI.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114032a;

        static {
            int[] iArr = new int[x.values().length];
            f114032a = iArr;
            try {
                iArr[x.WIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114032a[x.ABBREVIATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114032a[x.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114032a[x.NARROW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static String F(char c10, x xVar, n nVar) {
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c10);
        int i10 = a.f114032a[xVar.ordinal()];
        if (i10 == 1) {
            sb2.append('w');
        } else if (i10 == 2 || i10 == 3) {
            sb2.append('s');
        } else {
            if (i10 != 4) {
                throw new UnsupportedOperationException(xVar.name());
            }
            sb2.append('n');
        }
        sb2.append(nVar.ordinal());
        return sb2.toString();
    }

    private static String G(char c10, boolean z10, n nVar) {
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c10);
        sb2.append(z10 ? '+' : org.objectweb.asm.signature.b.f117578c);
        sb2.append(nVar.ordinal());
        return sb2.toString();
    }

    private static String H(x xVar, String str) {
        StringBuilder sb2 = new StringBuilder("L");
        int i10 = a.f114032a[xVar.ordinal()];
        if (i10 == 1) {
            sb2.append('w');
        } else if (i10 == 2 || i10 == 3) {
            sb2.append('s');
        } else {
            if (i10 != 4) {
                throw new UnsupportedOperationException(xVar.name());
            }
            sb2.append('n');
        }
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(str);
        return sb2.toString();
    }

    private String I(Locale locale, String str) {
        boolean z10 = true;
        e eVar = null;
        for (Locale locale2 : e.d(locale)) {
            e eVarI = (!z10 || eVar == null) ? e.i("i18n/reltime/relpattern", locale2) : eVar;
            if (z10) {
                if (locale2.equals(eVarI.f())) {
                    z10 = false;
                } else {
                    eVar = eVarI;
                }
            }
            if (eVarI.e().contains(str)) {
                return eVarI.g(str);
            }
        }
        return "";
    }

    private String J(Locale locale, String str, String str2, String str3, n nVar) {
        boolean z10 = true;
        e eVar = null;
        for (Locale locale2 : e.d(locale)) {
            e eVarI = (!z10 || eVar == null) ? e.i("i18n/" + str, locale2) : eVar;
            if (z10) {
                if (locale2.equals(eVarI.f())) {
                    z10 = false;
                } else {
                    eVar = eVarI;
                }
            }
            if (eVarI.e().contains(str2)) {
                return eVarI.g(str2);
            }
            if (nVar != n.OTHER && eVarI.e().contains(str3)) {
                return eVarI.g(str3);
            }
        }
        throw new MissingResourceException(m.a("Can't find resource for bundle ", str, ".properties, key ", str2), k.a(str, ".properties"), str2);
    }

    private String K(Locale locale, char c10, boolean z10, n nVar) {
        return J(locale, "reltime/relpattern", G(c10, z10, nVar), G(c10, z10, n.OTHER), nVar);
    }

    private String L(Locale locale, char c10, x xVar, n nVar) {
        return J(locale, "units/upattern", F(c10, xVar, nVar), F(c10, xVar, n.OTHER), nVar);
    }

    private static String M(String str, char c10, int i10) {
        int length = str.length();
        int i11 = length - 2;
        for (int i12 = 0; i12 < i11; i12++) {
            if (str.charAt(i12) == '{') {
                int i13 = i12 + 1;
                if (str.charAt(i13) == c10) {
                    int i14 = i12 + 2;
                    if (str.charAt(i14) == '}') {
                        StringBuilder sb2 = new StringBuilder(length + 8);
                        sb2.append(str);
                        sb2.replace(i13, i14, String.valueOf(i10));
                        return sb2.toString();
                    }
                } else {
                    continue;
                }
            }
        }
        return str;
    }

    @Override // net.time4j.format.z
    public String A(Locale locale, x xVar, n nVar) {
        return L(locale, 'W', xVar, nVar);
    }

    @Override // net.time4j.format.s
    public String B(Locale locale, boolean z10, n nVar) {
        return K(locale, 'd', z10, nVar);
    }

    @Override // net.time4j.format.z
    public String C(Locale locale, boolean z10, n nVar) {
        return K(locale, 'Y', z10, nVar);
    }

    @Override // net.time4j.format.z
    public String D(Locale locale, boolean z10, n nVar) {
        return K(locale, 'N', z10, nVar);
    }

    @Override // net.time4j.format.s
    public String E(Locale locale, boolean z10, n nVar) {
        return K(locale, 'n', z10, nVar);
    }

    @Override // net.time4j.format.s
    public String a(Locale locale) {
        return J(locale, "reltime/relpattern", "yesterday", null, n.OTHER);
    }

    @Override // net.time4j.format.z
    public String b(Locale locale) {
        return J(locale, "reltime/relpattern", "now", null, n.OTHER);
    }

    @Override // net.time4j.format.z
    public String c(Locale locale, boolean z10, n nVar) {
        return K(locale, 'S', z10, nVar);
    }

    @Override // net.time4j.format.z
    public String d(Locale locale, x xVar, n nVar) {
        return L(locale, 'N', xVar, nVar);
    }

    @Override // net.time4j.format.z
    public String e(Locale locale, boolean z10, n nVar) {
        return K(locale, 'M', z10, nVar);
    }

    @Override // net.time4j.format.s
    public String f(Locale locale) {
        return J(locale, "reltime/relpattern", "tomorrow", null, n.OTHER);
    }

    @Override // net.time4j.format.s
    public String g(g1 g1Var, Locale locale) {
        return I(locale, g1Var.name().substring(0, 3).toLowerCase() + "-");
    }

    @Override // net.time4j.format.z
    public String h(Locale locale, x xVar, n nVar) {
        return L(locale, 'M', xVar, nVar);
    }

    @Override // net.time4j.format.z
    public String i(Locale locale, x xVar, n nVar) {
        return L(locale, '9', xVar, nVar);
    }

    @Override // net.time4j.format.s
    public String j(Locale locale) {
        return J(locale, "reltime/relpattern", "today", null, n.OTHER);
    }

    @Override // net.time4j.format.z
    public String k(Locale locale, x xVar, n nVar) {
        return L(locale, '3', xVar, nVar);
    }

    @Override // net.time4j.format.s
    public String l(Locale locale, boolean z10, n nVar) {
        return K(locale, 'y', z10, nVar);
    }

    @Override // net.time4j.format.z
    public String m(Locale locale, x xVar, int i10) {
        int i11;
        if (i10 < 2) {
            throw new IllegalArgumentException("Size must be greater than 1.");
        }
        e eVarI = e.i("i18n/units/upattern", locale);
        String strH = H(xVar, String.valueOf(i10));
        if (eVarI.c(strH)) {
            return eVarI.g(strH);
        }
        String strG = eVarI.g(H(xVar, "end"));
        if (i10 == 2) {
            return strG;
        }
        String strG2 = eVarI.g(H(xVar, "start"));
        String strG3 = eVarI.g(H(xVar, "middle"));
        String strM = M(M(strG, '1', i10 - 1), '0', i10 - 2);
        int i12 = i10 - 3;
        String strM2 = strM;
        while (i12 >= 0) {
            String str = i12 == 0 ? strG2 : strG3;
            int length = str.length();
            int i13 = length - 1;
            while (true) {
                if (i13 < 0) {
                    i11 = -1;
                    break;
                }
                if (i13 >= 2 && str.charAt(i13) == '}' && str.charAt(i13 - 1) == '1') {
                    i11 = i13 - 2;
                    if (str.charAt(i11) == '{') {
                        break;
                    }
                }
                i13--;
            }
            if (i11 > -1) {
                strM = str.substring(0, i11) + strM2;
                if (i11 < length - 3) {
                    StringBuilder sbA = ob.a(strM);
                    sbA.append(str.substring(i11 + 3));
                    strM = sbA.toString();
                }
            }
            if (i12 > 0) {
                strM2 = M(strM, '0', i12);
            }
            i12--;
        }
        return strM;
    }

    @Override // net.time4j.format.z
    public String n(Locale locale, boolean z10, n nVar) {
        return K(locale, 'D', z10, nVar);
    }

    @Override // net.time4j.format.s
    public String o(Locale locale, boolean z10, n nVar) {
        return K(locale, 'w', z10, nVar);
    }

    @Override // net.time4j.format.s
    public String p(Locale locale, boolean z10, n nVar) {
        return K(locale, 's', z10, nVar);
    }

    @Override // net.time4j.format.s
    public String q(g1 g1Var, Locale locale) {
        return I(locale, g1Var.name().substring(0, 3).toLowerCase() + "+");
    }

    @Override // net.time4j.format.z
    public String r(Locale locale, x xVar, n nVar) {
        return L(locale, '6', xVar, nVar);
    }

    @Override // net.time4j.format.s
    public String s(Locale locale, boolean z10, n nVar) {
        return K(locale, 'm', z10, nVar);
    }

    @Override // net.time4j.format.s
    public String t(Locale locale, boolean z10, n nVar) {
        return K(locale, 'h', z10, nVar);
    }

    @Override // net.time4j.format.z
    public String u(Locale locale, x xVar, n nVar) {
        return L(locale, 'H', xVar, nVar);
    }

    @Override // net.time4j.format.z
    public String v(Locale locale, boolean z10, n nVar) {
        return K(locale, 'W', z10, nVar);
    }

    @Override // net.time4j.format.z
    public String w(Locale locale, x xVar, n nVar) {
        return L(locale, 'Y', xVar, nVar);
    }

    @Override // net.time4j.format.z
    public String x(Locale locale, x xVar, n nVar) {
        return L(locale, 'S', xVar, nVar);
    }

    @Override // net.time4j.format.z
    public String y(Locale locale, boolean z10, n nVar) {
        return K(locale, 'H', z10, nVar);
    }

    @Override // net.time4j.format.z
    public String z(Locale locale, x xVar, n nVar) {
        return L(locale, 'D', xVar, nVar);
    }
}