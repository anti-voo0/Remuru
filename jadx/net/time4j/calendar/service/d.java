package net.time4j.calendar.service;

import androidx.camera.camera2.internal.q2;
import androidx.camera.core.impl.utils.m;
import androidx.compose.material3.ob;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Set;
import net.time4j.format.w;
import net.time4j.format.x;

/* JADX INFO: compiled from: GenericTextProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f113378a = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f113379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f113380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<Locale> f113381d;

    static {
        String[] strArrSplit = net.time4j.i18n.e.i("calendar/names/generic/generic", Locale.ROOT).g("languages").split(" ");
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, strArrSplit);
        hashSet.add("");
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        f113380c = setUnmodifiableSet;
        HashSet hashSet2 = new HashSet();
        for (String str : setUnmodifiableSet) {
            if (str.isEmpty()) {
                hashSet2.add(Locale.ROOT);
            } else {
                hashSet2.add(new Locale(str));
            }
        }
        f113381d = Collections.unmodifiableSet(hashSet2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add("buddhist");
        hashSet3.add("chinese");
        hashSet3.add("coptic");
        hashSet3.add("dangi");
        hashSet3.add("ethiopic");
        hashSet3.add("frenchrev");
        hashSet3.add("hindu");
        hashSet3.add("generic");
        hashSet3.add("hebrew");
        hashSet3.add("indian");
        hashSet3.add("islamic");
        hashSet3.add("japanese");
        hashSet3.add("juche");
        hashSet3.add("persian");
        hashSet3.add("roc");
        hashSet3.add("vietnam");
        f113379b = Collections.unmodifiableSet(hashSet3);
    }

    private static int b(String str) {
        if (str.equals("hindu")) {
            return 6;
        }
        return (str.equals("ethiopic") || str.equals("generic") || str.equals("roc") || str.equals("buddhist") || str.equals("korean")) ? 2 : 1;
    }

    private static int g(String str) {
        return (str.equals("coptic") || str.equals("ethiopic") || str.equals("generic") || str.equals("hebrew")) ? 13 : 12;
    }

    static net.time4j.i18n.e j(String str, Locale locale) {
        String strA = m.a("calendar/names/", str, "/", str);
        if (!f113380c.contains(net.time4j.i18n.d.a(locale))) {
            locale = Locale.ROOT;
        }
        return net.time4j.i18n.e.i(strA, locale);
    }

    private static ClassLoader m() {
        return d.class.getClassLoader();
    }

    private static String n(net.time4j.i18n.e eVar, String str) {
        return (eVar.c("useShortKeys") && "true".equals(eVar.g("useShortKeys"))) ? str.substring(0, 1) : str;
    }

    private static String[] o(net.time4j.i18n.e eVar, String str, String str2, int i10, String str3, x xVar, net.time4j.format.m mVar, boolean z10, int i11) {
        String[] strArr = new String[i10];
        boolean z11 = str3.length() == 1;
        for (int i12 = 0; i12 < i10; i12++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('(');
            if (z11) {
                char cCharAt = xVar.name().charAt(0);
                if (mVar != net.time4j.format.m.STANDALONE) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                sb2.append(cCharAt);
            } else {
                sb2.append(xVar.name());
                if (mVar == net.time4j.format.m.STANDALONE) {
                    sb2.append('|');
                    sb2.append(mVar.name());
                }
                if (z10) {
                    sb2.append("|LEAP");
                }
            }
            sb2.append(")_");
            sb2.append(i12 + i11);
            if (z10 && i12 == 6 && str.equals("hebrew")) {
                sb2.append('L');
            }
            String string = sb2.toString();
            if (!eVar.c(string)) {
                return null;
            }
            String strG = eVar.g(string);
            if (z10 && str.equals("chinese")) {
                strG = p(strG, str2, xVar, mVar);
            }
            strArr[i12] = strG;
        }
        return strArr;
    }

    private static String p(String str, String str2, x xVar, net.time4j.format.m mVar) {
        if (str2.equals("en")) {
            return xVar == x.NARROW ? q2.a("i", str) : q2.a("(leap) ", str);
        }
        if (str2.equals("de") || str2.equals("es") || str2.equals("fr") || str2.equals("it") || str2.equals("pt") || str2.equals("ro")) {
            return xVar == x.NARROW ? q2.a("i", str) : q2.a("(i) ", str);
        }
        if (str2.equals("ja")) {
            return q2.a("閏", str);
        }
        if (str2.equals("ko")) {
            return q2.a("윤", str);
        }
        if (str2.equals("zh")) {
            return q2.a("閏", str);
        }
        if (!str2.equals("vi")) {
            return q2.a("*", str);
        }
        if (xVar == x.NARROW) {
            return androidx.camera.core.k.a(str, "n");
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(mVar == net.time4j.format.m.STANDALONE ? " Nhuận" : " nhuận");
        return sbA.toString();
    }

    @Override // net.time4j.format.w
    public Locale[] a() {
        Set<Locale> set = f113381d;
        return (Locale[]) set.toArray(new Locale[set.size()]);
    }

    @Override // net.time4j.format.w
    public String[] c(String str, Locale locale, x xVar, net.time4j.format.m mVar) {
        return f113378a;
    }

    @Override // net.time4j.format.w
    public boolean d(Locale locale) {
        return true;
    }

    @Override // net.time4j.format.w
    public String[] e(String str, Locale locale, x xVar, net.time4j.format.m mVar) {
        return f113378a;
    }

    @Override // net.time4j.format.w
    public String[] f(String str, Locale locale, x xVar, net.time4j.format.m mVar, boolean z10) {
        String str2 = str;
        x xVar2 = xVar;
        if (str2.equals("roc") || str2.equals("buddhist")) {
            List<String> listB = net.time4j.format.b.f(locale).n(xVar2, mVar).b();
            return (String[]) listB.toArray(new String[listB.size()]);
        }
        if (str2.equals("japanese")) {
            return new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13"};
        }
        if (str2.equals("dangi") || str2.equals("vietnam")) {
            str2 = "chinese";
        } else if (str2.equals("hindu")) {
            str2 = "indian";
        } else if (str2.equals("juche")) {
            return (String[]) net.time4j.format.b.f(locale).n(xVar2, mVar).b().toArray(new String[12]);
        }
        String str3 = str2;
        net.time4j.i18n.e eVarJ = j(str3, locale);
        if (xVar2 == x.SHORT) {
            xVar2 = x.ABBREVIATED;
        }
        x xVar3 = xVar2;
        String[] strArrO = o(eVarJ, str3, locale.getLanguage(), g(str3), n(eVarJ, "MONTH_OF_YEAR"), xVar3, mVar, z10, 1);
        if (strArrO == null) {
            net.time4j.format.m mVar2 = net.time4j.format.m.STANDALONE;
            if (mVar == mVar2) {
                if (xVar3 != x.NARROW) {
                    strArrO = f(str3, locale, xVar3, net.time4j.format.m.FORMAT, z10);
                }
            } else if (xVar3 == x.ABBREVIATED) {
                strArrO = f(str3, locale, x.WIDE, net.time4j.format.m.FORMAT, z10);
            } else if (xVar3 == x.NARROW) {
                strArrO = f(str3, locale, xVar3, mVar2, z10);
            }
        }
        if (strArrO != null) {
            return strArrO;
        }
        throw new MissingResourceException("Cannot find calendar month.", d.class.getName(), locale.toString());
    }

    @Override // net.time4j.format.w
    public String[] h(String str, Locale locale, x xVar) {
        x xVar2;
        if (str.equals("chinese") || str.equals("vietnam")) {
            return f113378a;
        }
        if (str.equals("japanese")) {
            return xVar == x.NARROW ? new String[]{"M", "T", "S", "H"} : new String[]{"Meiji", "Taishō", "Shōwa", "Heisei"};
        }
        if (str.equals("dangi") || str.equals("juche")) {
            String[] strArrH = h("korean", locale, xVar);
            return new String[]{str.equals("dangi") ? strArrH[0] : strArrH[1]};
        }
        net.time4j.i18n.e eVarJ = j(str, locale);
        if (xVar == x.SHORT) {
            xVar = x.ABBREVIATED;
        }
        x xVar3 = xVar;
        String[] strArrO = o(eVarJ, str, locale.getLanguage(), b(str), n(eVarJ, "ERA"), xVar3, net.time4j.format.m.FORMAT, false, 0);
        if (strArrO == null && xVar3 != (xVar2 = x.ABBREVIATED)) {
            strArrO = h(str, locale, xVar2);
        }
        if (strArrO != null) {
            return strArrO;
        }
        throw new MissingResourceException("Cannot find calendar resource for era.", d.class.getName(), locale.toString());
    }

    @Override // net.time4j.format.w
    public String[] i(String str, Locale locale, x xVar, net.time4j.format.m mVar) {
        return f113378a;
    }

    @Override // net.time4j.format.w
    public boolean k(String str) {
        return f113379b.contains(str);
    }

    @Override // net.time4j.format.w
    public String[] l() {
        Set<String> set = f113379b;
        return (String[]) set.toArray(new String[set.size()]);
    }

    public String toString() {
        return "GenericTextProviderSPI";
    }
}