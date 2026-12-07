package net.time4j.i18n;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Set;
import net.time4j.format.m;
import net.time4j.format.w;
import net.time4j.format.x;

/* JADX INFO: compiled from: IsoTextProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements w, ec.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f114014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<Locale> f114015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f114016c = "calendar/names/iso8601/iso8601";

    static {
        String[] strArrSplit = e.i("calendar/names/iso8601/iso8601", Locale.ROOT).g("languages").split(" ");
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, strArrSplit);
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        f114014a = setUnmodifiableSet;
        HashSet hashSet2 = new HashSet();
        Iterator<String> it = setUnmodifiableSet.iterator();
        while (it.hasNext()) {
            hashSet2.add(new Locale(it.next()));
        }
        for (d dVar : d.values()) {
            hashSet2.add(new Locale(dVar.name()));
        }
        f114015b = Collections.unmodifiableSet(hashSet2);
    }

    private static String[] o(Locale locale, x xVar) throws MissingResourceException {
        x xVar2;
        e eVarI = e.i("calendar/names/iso8601/iso8601", locale);
        String[] strArrS = null;
        if (eVarI != null) {
            if (xVar == x.SHORT) {
                xVar = x.ABBREVIATED;
            }
            x xVar3 = xVar;
            strArrS = s(eVarI, 5, q(eVarI, "ERA"), xVar3, xVar3 == x.NARROW ? x.ABBREVIATED : null, m.FORMAT, 0);
            if (strArrS == null && xVar3 != (xVar2 = x.ABBREVIATED)) {
                strArrS = o(locale, xVar2);
            }
        }
        if (strArrS != null) {
            return strArrS;
        }
        throw new MissingResourceException("Cannot find ISO-8601-resource for era and locale: " + locale, c.class.getName(), locale.toString());
    }

    private static e p(Locale locale) throws MissingResourceException {
        return e.i("calendar/names/iso8601/iso8601", locale);
    }

    private static String q(e eVar, String str) {
        return (eVar.c("useShortKeys") && "true".equals(eVar.g("useShortKeys"))) ? str.substring(0, 1) : str;
    }

    static Set<String> r() {
        return f114014a;
    }

    private static String[] s(e eVar, int i10, String str, x xVar, x xVar2, m mVar, int i11) {
        String[] strArrS;
        m mVar2 = mVar;
        String[] strArr = new String[i10];
        boolean z10 = str.length() == 1;
        int i12 = 0;
        while (i12 < i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append('(');
            if (z10) {
                char cCharAt = xVar.name().charAt(0);
                if (mVar2 != m.STANDALONE) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                sb2.append(cCharAt);
            } else {
                sb2.append(xVar.name());
                if (mVar2 == m.STANDALONE) {
                    sb2.append('|');
                    sb2.append(mVar2.name());
                }
            }
            sb2.append(")_");
            sb2.append(i12 + i11);
            String string = sb2.toString();
            if (eVar.c(string)) {
                strArr[i12] = eVar.g(string);
            } else {
                if (xVar2 == null || (strArrS = s(eVar, i10, str, xVar2, null, mVar2, i11)) == null) {
                    return null;
                }
                strArr[i12] = strArrS[i12];
            }
            i12++;
            mVar2 = mVar;
        }
        return strArr;
    }

    private static String t(String str, x xVar, m mVar) {
        char cCharAt = xVar.name().charAt(0);
        if (mVar == m.FORMAT) {
            cCharAt = Character.toLowerCase(cCharAt);
        }
        return "P(" + String.valueOf(cCharAt) + ")_" + str;
    }

    private static String[] u(Locale locale, x xVar, m mVar) throws MissingResourceException {
        e eVarI = e.i("calendar/names/iso8601/iso8601", locale);
        if (eVarI != null) {
            if (xVar == x.SHORT) {
                xVar = x.ABBREVIATED;
            }
            String strT = t("am", xVar, mVar);
            String strT2 = t("pm", xVar, mVar);
            if (eVarI.c(strT) && eVarI.c(strT2)) {
                return new String[]{eVarI.g(strT), eVarI.g(strT2)};
            }
            if (mVar == m.STANDALONE) {
                x xVar2 = x.ABBREVIATED;
                return xVar == xVar2 ? u(locale, xVar, m.FORMAT) : u(locale, xVar2, mVar);
            }
            x xVar3 = x.ABBREVIATED;
            if (xVar != xVar3) {
                return u(locale, xVar3, mVar);
            }
        }
        throw new MissingResourceException("Cannot find ISO-8601-resource for am/pm and locale: " + locale, c.class.getName(), locale.toString());
    }

    private static String[] v(Locale locale, x xVar, m mVar) throws MissingResourceException {
        String[] strArrS;
        e eVarI = e.i("calendar/names/iso8601/iso8601", locale);
        if (eVarI != null) {
            if (xVar == x.SHORT) {
                xVar = x.ABBREVIATED;
            }
            x xVar2 = xVar;
            strArrS = s(eVarI, 12, q(eVarI, "MONTH_OF_YEAR"), xVar2, null, mVar, 1);
            if (strArrS == null) {
                m mVar2 = m.STANDALONE;
                if (mVar == mVar2) {
                    if (xVar2 != x.NARROW) {
                        strArrS = v(locale, xVar2, m.FORMAT);
                    }
                } else if (xVar2 == x.ABBREVIATED) {
                    strArrS = v(locale, x.WIDE, m.FORMAT);
                } else if (xVar2 == x.NARROW) {
                    strArrS = v(locale, xVar2, mVar2);
                }
            }
        } else {
            strArrS = null;
        }
        if (strArrS != null) {
            return strArrS;
        }
        throw new MissingResourceException("Cannot find ISO-8601-month for locale: " + locale, c.class.getName(), locale.toString());
    }

    private static String[] w(Locale locale, x xVar, m mVar) throws MissingResourceException {
        String[] strArrS;
        e eVarI = e.i("calendar/names/iso8601/iso8601", locale);
        if (eVarI != null) {
            if (xVar == x.SHORT) {
                xVar = x.ABBREVIATED;
            }
            x xVar2 = xVar;
            strArrS = s(eVarI, 4, q(eVarI, "QUARTER_OF_YEAR"), xVar2, null, mVar, 1);
            if (strArrS == null) {
                m mVar2 = m.STANDALONE;
                if (mVar == mVar2) {
                    if (xVar2 != x.NARROW) {
                        strArrS = w(locale, xVar2, m.FORMAT);
                    }
                } else if (xVar2 == x.ABBREVIATED) {
                    strArrS = w(locale, x.WIDE, m.FORMAT);
                } else if (xVar2 == x.NARROW) {
                    strArrS = w(locale, xVar2, mVar2);
                }
            }
        } else {
            strArrS = null;
        }
        if (strArrS != null) {
            return strArrS;
        }
        throw new MissingResourceException("Cannot find ISO-8601-quarter-of-year for locale: " + locale, c.class.getName(), locale.toString());
    }

    private static char x(net.time4j.format.e eVar) {
        return Character.toLowerCase(eVar.name().charAt(0));
    }

    private static String[] y(Locale locale, x xVar, m mVar) throws MissingResourceException {
        String[] strArrS;
        e eVarI = e.i("calendar/names/iso8601/iso8601", locale);
        if (eVarI != null) {
            strArrS = s(eVarI, 7, q(eVarI, "DAY_OF_WEEK"), xVar, null, mVar, 1);
            if (strArrS == null) {
                m mVar2 = m.STANDALONE;
                if (mVar != mVar2) {
                    x xVar2 = x.ABBREVIATED;
                    if (xVar == xVar2) {
                        strArrS = y(locale, x.WIDE, m.FORMAT);
                    } else if (xVar == x.SHORT) {
                        strArrS = y(locale, xVar2, m.FORMAT);
                    } else if (xVar == x.NARROW) {
                        strArrS = y(locale, xVar, mVar2);
                    }
                } else if (xVar != x.NARROW) {
                    strArrS = y(locale, xVar, m.FORMAT);
                }
            }
        } else {
            strArrS = null;
        }
        if (strArrS != null) {
            return strArrS;
        }
        throw new MissingResourceException("Cannot find ISO-8601-day-of-week for locale: " + locale, c.class.getName(), locale.toString());
    }

    @Override // net.time4j.format.w
    public Locale[] a() {
        Set<Locale> set = f114015b;
        return (Locale[]) set.toArray(new Locale[set.size()]);
    }

    @Override // net.time4j.format.f
    public String b(net.time4j.format.e eVar, Locale locale) {
        return j(eVar, locale, false);
    }

    @Override // net.time4j.format.w
    public String[] c(String str, Locale locale, x xVar, m mVar) {
        return y(locale, xVar, mVar);
    }

    @Override // net.time4j.format.w
    public boolean d(Locale locale) {
        return f114014a.contains(d.a(locale));
    }

    @Override // net.time4j.format.w
    public String[] e(String str, Locale locale, x xVar, m mVar) {
        return w(locale, xVar, mVar);
    }

    @Override // net.time4j.format.w
    public String[] f(String str, Locale locale, x xVar, m mVar, boolean z10) {
        return v(locale, xVar, mVar);
    }

    @Override // net.time4j.format.f
    public String g(net.time4j.format.e eVar, Locale locale) {
        return e.i("calendar/names/iso8601/iso8601", locale).g("F(" + x(eVar) + ")_d");
    }

    @Override // net.time4j.format.w
    public String[] h(String str, Locale locale, x xVar) {
        return o(locale, xVar);
    }

    @Override // net.time4j.format.w
    public String[] i(String str, Locale locale, x xVar, m mVar) {
        return u(locale, xVar, mVar);
    }

    @Override // ec.c
    public String j(net.time4j.format.e eVar, Locale locale, boolean z10) {
        String str;
        if (z10 && eVar == net.time4j.format.e.FULL) {
            str = "F(alt)";
        } else {
            str = "F(" + x(eVar) + ")_t";
        }
        return e.i("calendar/names/iso8601/iso8601", locale).g(str);
    }

    @Override // net.time4j.format.w
    public boolean k(String str) {
        return "iso8601".equals(str);
    }

    @Override // net.time4j.format.w
    public String[] l() {
        return new String[]{"iso8601"};
    }

    @Override // net.time4j.format.f
    public String m(Locale locale) {
        return e.i("calendar/names/iso8601/iso8601", locale).g("I");
    }

    @Override // net.time4j.format.f
    public String n(net.time4j.format.e eVar, net.time4j.format.e eVar2, Locale locale) {
        if (eVar.compareTo(eVar2) < 0) {
            eVar = eVar2;
        }
        return e.i("calendar/names/iso8601/iso8601", locale).g("F(" + x(eVar) + ")_dt");
    }

    public String toString() {
        return "IsoTextProviderSPI";
    }
}