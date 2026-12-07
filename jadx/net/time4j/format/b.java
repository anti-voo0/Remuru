package net.time4j.format;

import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: CalendarText.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Set<String> f113547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final f f113548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f113549n = "iso8601";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final w f113550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final w f113551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ConcurrentMap<String, b> f113552q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f113553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<x, Map<m, u>> f113554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<x, Map<m, u>> f113555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<x, Map<m, u>> f113556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<x, Map<m, u>> f113557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<x, Map<m, u>> f113558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<x, u> f113559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, String> f113560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f113561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Locale f113562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MissingResourceException f113563k;

    /* JADX INFO: compiled from: CalendarText.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f113565b;

        static {
            int[] iArr = new int[e.values().length];
            f113565b = iArr;
            try {
                iArr[e.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113565b[e.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113565b[e.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113565b[e.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[x.values().length];
            f113564a = iArr2;
            try {
                iArr2[x.WIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113564a[x.ABBREVIATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f113564a[x.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f113564a[x.NARROW.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: net.time4j.format.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarText.java */
    private static class C1236b implements w {
        private C1236b() {
        }

        @Override // net.time4j.format.w
        public Locale[] a() {
            throw new UnsupportedOperationException("Never called.");
        }

        @Override // net.time4j.format.w
        public String[] c(String str, Locale locale, x xVar, m mVar) {
            return new String[]{"1", "2", "3", "4", "5", "6", "7"};
        }

        @Override // net.time4j.format.w
        public boolean d(Locale locale) {
            return true;
        }

        @Override // net.time4j.format.w
        public String[] e(String str, Locale locale, x xVar, m mVar) {
            return xVar == x.NARROW ? new String[]{"1", "2", "3", "4"} : new String[]{"Q1", "Q2", "Q3", "Q4"};
        }

        @Override // net.time4j.format.w
        public String[] f(String str, Locale locale, x xVar, m mVar, boolean z10) {
            return xVar == x.WIDE ? new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13"} : new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13"};
        }

        @Override // net.time4j.format.w
        public String[] h(String str, Locale locale, x xVar) {
            return xVar == x.NARROW ? new String[]{"B", "A"} : new String[]{"BC", "AD"};
        }

        @Override // net.time4j.format.w
        public String[] i(String str, Locale locale, x xVar, m mVar) {
            return xVar == x.NARROW ? new String[]{"A", "P"} : new String[]{"AM", "PM"};
        }

        @Override // net.time4j.format.w
        public boolean k(String str) {
            return true;
        }

        @Override // net.time4j.format.w
        public String[] l() {
            throw new UnsupportedOperationException("Never called.");
        }

        public String toString() {
            return "FallbackProvider";
        }

        C1236b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: CalendarText.java */
    private static class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f113566a;

        c(f fVar) {
            this.f113566a = fVar;
        }

        private static String a(DateFormat dateFormat) {
            if (dateFormat instanceof SimpleDateFormat) {
                return ((SimpleDateFormat) SimpleDateFormat.class.cast(dateFormat)).toPattern();
            }
            throw new IllegalStateException("Cannot retrieve format pattern: " + dateFormat);
        }

        private static int c(e eVar) {
            int i10 = a.f113565b[eVar.ordinal()];
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 3) {
                return 2;
            }
            if (i10 == 4) {
                return 3;
            }
            throw new UnsupportedOperationException("Unknown: " + eVar);
        }

        @Override // net.time4j.format.f
        public String b(e eVar, Locale locale) {
            f fVar = this.f113566a;
            return ec.d.a(fVar == null ? a(DateFormat.getTimeInstance(c(eVar), locale)) : fVar instanceof ec.c ? ((ec.c) ec.c.class.cast(fVar)).j(eVar, locale, true) : fVar.b(eVar, locale));
        }

        @Override // net.time4j.format.f
        public String g(e eVar, Locale locale) {
            f fVar = this.f113566a;
            return fVar == null ? a(DateFormat.getDateInstance(c(eVar), locale)) : fVar.g(eVar, locale);
        }

        @Override // net.time4j.format.f
        public String m(Locale locale) {
            f fVar = this.f113566a;
            return fVar == null ? (locale.getLanguage().isEmpty() && locale.getCountry().isEmpty()) ? "{0}/{1}" : "{0} - {1}" : fVar.m(locale);
        }

        @Override // net.time4j.format.f
        public String n(e eVar, e eVar2, Locale locale) {
            f fVar = this.f113566a;
            if (fVar == null) {
                return a(DateFormat.getDateTimeInstance(c(eVar), c(eVar2), locale));
            }
            return this.f113566a.n(eVar, eVar2, locale).replace("{1}", this.f113566a.g(eVar, locale)).replace("{0}", fVar.b(eVar2, locale));
        }
    }

    /* JADX INFO: compiled from: CalendarText.java */
    private static class d implements w {
        private d() {
        }

        private static String[] b(String[] strArr, int i10) {
            String[] strArr2 = new String[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                if (strArr[i11].isEmpty()) {
                    strArr2[i11] = String.valueOf(i11 + 1);
                } else {
                    strArr2[i11] = g(strArr[i11]);
                }
            }
            return strArr2;
        }

        private static String g(String str) {
            char cCharAt = Normalizer.normalize(str, Normalizer.Form.NFD).charAt(0);
            return (cCharAt < 'A' || cCharAt > 'Z') ? (cCharAt < 'a' || cCharAt > 'z') ? (cCharAt < 1040 || cCharAt > 1071) ? (cCharAt < 1072 || cCharAt > 1103) ? str : String.valueOf((char) (cCharAt - ' ')) : String.valueOf(cCharAt) : String.valueOf((char) (cCharAt - ' ')) : String.valueOf(cCharAt);
        }

        @Override // net.time4j.format.w
        public Locale[] a() {
            return DateFormatSymbols.getAvailableLocales();
        }

        @Override // net.time4j.format.w
        public String[] c(String str, Locale locale, x xVar, m mVar) {
            String[] weekdays;
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            int i10 = a.f113564a[xVar.ordinal()];
            if (i10 == 1) {
                weekdays = dateFormatSymbols.getWeekdays();
            } else if (i10 == 2 || i10 == 3) {
                weekdays = dateFormatSymbols.getShortWeekdays();
            } else {
                if (i10 != 4) {
                    throw new UnsupportedOperationException("Unknown text width: " + xVar);
                }
                weekdays = b(c("", locale, x.SHORT, mVar), 7);
            }
            if (weekdays.length <= 7) {
                return weekdays;
            }
            String str2 = weekdays[1];
            String[] strArr = new String[7];
            System.arraycopy(weekdays, 2, strArr, 0, 6);
            strArr[6] = str2;
            return strArr;
        }

        @Override // net.time4j.format.w
        public boolean d(Locale locale) {
            String language = locale.getLanguage();
            for (Locale locale2 : DateFormatSymbols.getAvailableLocales()) {
                if (locale2.getLanguage().equals(language)) {
                    return true;
                }
            }
            return false;
        }

        @Override // net.time4j.format.w
        public String[] e(String str, Locale locale, x xVar, m mVar) {
            return new String[]{"Q1", "Q2", "Q3", "Q4"};
        }

        @Override // net.time4j.format.w
        public String[] f(String str, Locale locale, x xVar, m mVar, boolean z10) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            int i10 = a.f113564a[xVar.ordinal()];
            if (i10 == 1) {
                return dateFormatSymbols.getMonths();
            }
            if (i10 == 2 || i10 == 3) {
                return dateFormatSymbols.getShortMonths();
            }
            if (i10 == 4) {
                return b(dateFormatSymbols.getShortMonths(), 12);
            }
            throw new UnsupportedOperationException(xVar.name());
        }

        @Override // net.time4j.format.w
        public String[] h(String str, Locale locale, x xVar) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            if (xVar != x.NARROW) {
                return dateFormatSymbols.getEras();
            }
            String[] eras = dateFormatSymbols.getEras();
            String[] strArr = new String[eras.length];
            int length = eras.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (!eras[i10].isEmpty()) {
                    strArr[i10] = g(eras[i10]);
                } else if (i10 == 0 && eras.length == 2) {
                    strArr[i10] = "B";
                } else if (i10 == 1 && eras.length == 2) {
                    strArr[i10] = "A";
                } else {
                    strArr[i10] = String.valueOf(i10);
                }
            }
            return strArr;
        }

        @Override // net.time4j.format.w
        public String[] i(String str, Locale locale, x xVar, m mVar) {
            return xVar == x.NARROW ? new String[]{"A", "P"} : DateFormatSymbols.getInstance(locale).getAmPmStrings();
        }

        @Override // net.time4j.format.w
        public boolean k(String str) {
            return "iso8601".equals(str);
        }

        @Override // net.time4j.format.w
        public String[] l() {
            return new String[]{"iso8601"};
        }

        public String toString() {
            return "JDKTextProvider";
        }

        d(a aVar) {
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("ar");
        hashSet.add("dv");
        hashSet.add("fa");
        hashSet.add("ha");
        hashSet.add("he");
        hashSet.add("iw");
        hashSet.add("ji");
        hashSet.add("ps");
        hashSet.add("sd");
        hashSet.add("ug");
        hashSet.add("ur");
        hashSet.add("yi");
        f113547l = Collections.unmodifiableSet(hashSet);
        Iterator it = net.time4j.base.d.c().g(f.class).iterator();
        f113548m = new c(it.hasNext() ? (f) it.next() : new net.time4j.i18n.c());
        f113550o = new d();
        f113551p = new C1236b();
        f113552q = new ConcurrentHashMap();
    }

    private b(String str, Locale locale, w wVar) {
        this.f113553a = wVar.toString();
        int i10 = 0;
        Map<x, Map<m, u>> mapUnmodifiableMap = Collections.unmodifiableMap(k(str, locale, wVar, false));
        this.f113554b = mapUnmodifiableMap;
        Map<x, Map<m, u>> mapK = k(str, locale, wVar, true);
        if (mapK == null) {
            this.f113555c = mapUnmodifiableMap;
        } else {
            this.f113555c = Collections.unmodifiableMap(mapK);
        }
        EnumMap enumMap = new EnumMap(x.class);
        x[] xVarArrValues = x.values();
        int length = xVarArrValues.length;
        int i11 = 0;
        while (i11 < length) {
            x xVar = xVarArrValues[i11];
            EnumMap enumMap2 = new EnumMap(m.class);
            m[] mVarArrValues = m.values();
            int length2 = mVarArrValues.length;
            int i12 = i10;
            while (i12 < length2) {
                m mVar = mVarArrValues[i12];
                enumMap2.put(mVar, new u(wVar.e(str, locale, xVar, mVar)));
                i12++;
                xVarArrValues = xVarArrValues;
            }
            enumMap.put(xVar, enumMap2);
            i11++;
            i10 = 0;
        }
        this.f113556d = Collections.unmodifiableMap(enumMap);
        EnumMap enumMap3 = new EnumMap(x.class);
        x[] xVarArrValues2 = x.values();
        int length3 = xVarArrValues2.length;
        for (int i13 = 0; i13 < length3; i13++) {
            x xVar2 = xVarArrValues2[i13];
            EnumMap enumMap4 = new EnumMap(m.class);
            m[] mVarArrValues2 = m.values();
            int length4 = mVarArrValues2.length;
            int i14 = 0;
            while (i14 < length4) {
                m mVar2 = mVarArrValues2[i14];
                enumMap4.put(mVar2, new u(wVar.c(str, locale, xVar2, mVar2)));
                i14++;
                xVarArrValues2 = xVarArrValues2;
                length3 = length3;
            }
            enumMap3.put(xVar2, enumMap4);
        }
        this.f113557e = Collections.unmodifiableMap(enumMap3);
        EnumMap enumMap5 = new EnumMap(x.class);
        for (x xVar3 : x.values()) {
            enumMap5.put(xVar3, new u(wVar.h(str, locale, xVar3)));
        }
        this.f113559g = Collections.unmodifiableMap(enumMap5);
        EnumMap enumMap6 = new EnumMap(x.class);
        x[] xVarArrValues3 = x.values();
        int length5 = xVarArrValues3.length;
        for (int i15 = 0; i15 < length5; i15++) {
            x xVar4 = xVarArrValues3[i15];
            EnumMap enumMap7 = new EnumMap(m.class);
            m[] mVarArrValues3 = m.values();
            int length6 = mVarArrValues3.length;
            int i16 = 0;
            while (i16 < length6) {
                m mVar3 = mVarArrValues3[i16];
                enumMap7.put(mVar3, new u(wVar.i(str, locale, xVar4, mVar3)));
                i16++;
                xVarArrValues3 = xVarArrValues3;
            }
            enumMap6.put(xVar4, enumMap7);
        }
        this.f113558f = Collections.unmodifiableMap(enumMap6);
        HashMap map = new HashMap();
        try {
            net.time4j.i18n.e eVarI = net.time4j.i18n.e.i("calendar/names/" + str + "/" + str, locale);
            for (String str2 : eVarI.h()) {
                map.put(str2, eVarI.g(str2));
            }
            e = null;
        } catch (MissingResourceException e10) {
            e = e10;
        }
        this.f113560h = Collections.unmodifiableMap(map);
        this.f113561i = str;
        this.f113562j = locale;
        this.f113563k = e;
    }

    public static void a() {
        f113552q.clear();
    }

    static String b(net.time4j.engine.x<?> xVar) {
        while (xVar instanceof net.time4j.engine.g) {
            xVar = xVar.a();
        }
        net.time4j.format.c cVar = (net.time4j.format.c) xVar.D().getAnnotation(net.time4j.format.c.class);
        return cVar == null ? "iso8601" : cVar.value();
    }

    public static b d(String str, Locale locale) {
        w wVar;
        if (str == null) {
            throw new NullPointerException("Missing calendar type.");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(':');
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!country.isEmpty()) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
            sb2.append(country);
        }
        String string = sb2.toString();
        b bVar = f113552q.get(string);
        if (bVar != null) {
            return bVar;
        }
        if (locale.getLanguage().isEmpty() && str.equals("iso8601")) {
            wVar = f113551p;
        } else {
            Iterator it = net.time4j.base.d.c().g(w.class).iterator();
            while (true) {
                if (!it.hasNext()) {
                    wVar = null;
                    break;
                }
                w wVar2 = (w) it.next();
                if (wVar2.k(str) && wVar2.d(locale)) {
                    wVar = wVar2;
                    break;
                }
            }
            if (wVar == null) {
                w wVar3 = f113550o;
                if (wVar3.k(str) && wVar3.d(locale)) {
                    wVar = wVar3;
                }
                if (wVar == null) {
                    wVar = f113551p;
                }
            }
        }
        b bVar2 = new b(str, locale, wVar);
        b bVarPutIfAbsent = f113552q.putIfAbsent(string, bVar2);
        return bVarPutIfAbsent != null ? bVarPutIfAbsent : bVar2;
    }

    public static b e(net.time4j.engine.x<?> xVar, Locale locale) {
        return d(b(xVar), locale);
    }

    public static b f(Locale locale) {
        return d("iso8601", locale);
    }

    private String g(String str) {
        return (this.f113560h.containsKey("useShortKeys") && "true".equals(this.f113560h.get("useShortKeys"))) ? (str.equals("MONTH_OF_YEAR") || str.equals("DAY_OF_WEEK") || str.equals("QUARTER_OF_YEAR") || str.equals("ERA")) ? str.substring(0, 1) : str.equals("EVANGELIST") ? "EV" : str.equals("SANSCULOTTIDES") ? "S" : str.equals("DAY_OF_DECADE") ? "D" : str : str;
    }

    private static String h(String str, int i10, String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            if (i10 > 0) {
                return null;
            }
            return str;
        }
        if (strArr.length < i10) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str);
        boolean z10 = true;
        for (int i11 = 0; i11 < strArr.length - i10; i11++) {
            if (z10) {
                sb2.append('(');
                z10 = false;
            } else {
                sb2.append('|');
            }
            sb2.append(strArr[i11]);
        }
        if (!z10) {
            sb2.append(')');
        }
        return sb2.toString();
    }

    private static Map<x, Map<m, u>> k(String str, Locale locale, w wVar, boolean z10) {
        EnumMap enumMap = new EnumMap(x.class);
        boolean z11 = false;
        for (x xVar : x.values()) {
            EnumMap enumMap2 = new EnumMap(m.class);
            for (m mVar : m.values()) {
                String[] strArrF = wVar.f(str, locale, xVar, mVar, z10);
                if (z10 && !z11) {
                    z11 = !Arrays.equals(wVar.f(str, locale, xVar, mVar, false), strArrF);
                }
                enumMap2.put(mVar, new u(strArrF));
            }
            enumMap.put(xVar, enumMap2);
        }
        if (!z10 || z11) {
            return enumMap;
        }
        return null;
    }

    private u l(x xVar, m mVar, boolean z10) {
        return z10 ? this.f113555c.get(xVar).get(mVar) : this.f113554b.get(xVar).get(mVar);
    }

    public static boolean s(Locale locale) {
        return f113547l.contains(locale.getLanguage());
    }

    public static String t(e eVar, Locale locale) {
        return f113548m.g(eVar, locale);
    }

    public static String u(Locale locale) {
        return f113548m.m(locale);
    }

    public static String v(e eVar, e eVar2, Locale locale) {
        return f113548m.n(eVar, eVar2, locale);
    }

    public static String w(e eVar, Locale locale) {
        return f113548m.b(eVar, locale);
    }

    public static String x(e eVar, e eVar2, Locale locale) {
        return ec.d.a(f113548m.n(eVar, eVar2, locale));
    }

    private static String y(String str, int i10, int i11) {
        return str + '_' + (i10 + i11);
    }

    public u c(x xVar) {
        return this.f113559g.get(xVar);
    }

    public u i(x xVar, m mVar) {
        return l(xVar, mVar, true);
    }

    public u j(x xVar, m mVar) {
        return this.f113558f.get(xVar).get(mVar);
    }

    public u m(x xVar, m mVar) {
        return this.f113556d.get(xVar).get(mVar);
    }

    public u n(x xVar, m mVar) {
        return l(xVar, mVar, false);
    }

    public Map<String, String> o() {
        return this.f113560h;
    }

    public <V extends Enum<V>> u p(String str, Class<V> cls, String... strArr) {
        String strY;
        if (this.f113563k != null) {
            throw new MissingResourceException(this.f113563k.getMessage(), this.f113563k.getClassName(), this.f113563k.getKey());
        }
        V[] enumConstants = cls.getEnumConstants();
        int length = enumConstants.length;
        String[] strArr2 = new String[length];
        String strG = g(str);
        int i10 = !net.time4j.engine.j.class.isAssignableFrom(cls) ? 1 : 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = 0;
            while (true) {
                String strH = h(strG, i12, strArr);
                if (strH == null) {
                    strY = null;
                    break;
                }
                strY = y(strH, i11, i10);
                if (this.f113560h.containsKey(strY)) {
                    break;
                }
                i12++;
            }
            if (strY != null) {
                strArr2[i11] = this.f113560h.get(strY);
            } else if (this.f113560h.containsKey(str)) {
                strArr2[i11] = this.f113560h.get(str);
            } else {
                strArr2[i11] = enumConstants[i11].name();
            }
        }
        return new u(strArr2);
    }

    public <V extends Enum<V>> u q(net.time4j.engine.q<V> qVar, String... strArr) {
        return p(qVar.name(), qVar.getType(), strArr);
    }

    public u r(x xVar, m mVar) {
        return this.f113557e.get(xVar).get(mVar);
    }

    public String toString() {
        return this.f113553a + "(" + this.f113561i + "/" + this.f113562j + ")";
    }
}