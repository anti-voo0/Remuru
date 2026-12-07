package net.time4j.i18n;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.time4j.format.j;

/* JADX INFO: compiled from: SymbolProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements net.time4j.format.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Locale[] f114026b = new Locale[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<String> f114027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f114028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, j> f114029e;

    static {
        String[] strArrSplit = e.i("i18n/numbers/symbol", Locale.ROOT).g("locales").split(" ");
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, strArrSplit);
        f114027c = Collections.unmodifiableSet(hashSet);
        f114028d = new f();
        HashMap map = new HashMap();
        for (j jVar : j.values()) {
            map.put(jVar.i(), jVar);
        }
        f114029e = Collections.unmodifiableMap(map);
    }

    private static e g(Locale locale) {
        if (f114027c.contains(d.a(locale))) {
            return e.i("i18n/numbers/symbol", locale);
        }
        return null;
    }

    private static char h(Locale locale, String str, char c10) {
        e eVarG = g(locale);
        return (eVarG == null || !eVarG.c(str)) ? c10 : eVarG.g(str).charAt(0);
    }

    private static String i(Locale locale, String str, String str2) {
        e eVarG = g(locale);
        return (eVarG == null || !eVarG.c(str)) ? str2 : eVarG.g(str);
    }

    @Override // net.time4j.format.i
    public Locale[] a() {
        return f114026b;
    }

    @Override // net.time4j.format.i
    public j b(Locale locale) {
        String strI = i(locale, "numsys", j.ARABIC.i());
        j jVar = f114029e.get(strI);
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalStateException("Unrecognized number system: " + strI + " (locale=" + locale + ')');
    }

    @Override // net.time4j.format.i
    public String c(Locale locale) {
        return i(locale, "minus", net.time4j.format.i.f113823a.c(locale));
    }

    @Override // net.time4j.format.i
    public char d(Locale locale) {
        return h(locale, "zero", net.time4j.format.i.f113823a.d(locale));
    }

    @Override // net.time4j.format.i
    public char e(Locale locale) {
        return h(locale, "separator", net.time4j.format.i.f113823a.e(locale));
    }

    @Override // net.time4j.format.i
    public String f(Locale locale) {
        return i(locale, "plus", net.time4j.format.i.f113823a.f(locale));
    }

    public String toString() {
        return "SymbolProviderSPI";
    }
}