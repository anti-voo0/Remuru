package net.time4j;

import androidx.camera.camera2.internal.q2;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: UnitPatterns.java */
/* JADX INFO: loaded from: classes7.dex */
final class a1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f112551n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f112552o = 7;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final ConcurrentMap<Locale, a1> f112553p = new ConcurrentHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final z[] f112554q = {h.YEARS, h.MONTHS, h.WEEKS, h.DAYS, j.HOURS, j.MINUTES, j.SECONDS, j.MILLIS, j.MICROS, j.NANOS};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final net.time4j.format.z f112555r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final net.time4j.format.z f112556s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Locale f112557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<z, Map<net.time4j.format.x, Map<net.time4j.format.n, String>>> f112558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<z, Map<net.time4j.format.n, String>> f112559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<z, Map<net.time4j.format.n, String>> f112560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<z, Map<net.time4j.format.n, String>> f112561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<z, Map<net.time4j.format.n, String>> f112562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, Map<net.time4j.format.x, String>> f112563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f112564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f112565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f112566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f112567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<g1, String> f112568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<g1, String> f112569m;

    /* JADX INFO: compiled from: UnitPatterns.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112570a;

        static {
            int[] iArr = new int[net.time4j.format.x.values().length];
            f112570a = iArr;
            try {
                iArr[net.time4j.format.x.WIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112570a[net.time4j.format.x.ABBREVIATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112570a[net.time4j.format.x.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112570a[net.time4j.format.x.NARROW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: UnitPatterns.java */
    private static class b implements net.time4j.format.z {
        private b() {
        }

        private static String F(String str, String str2, String str3, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            int i10 = a.f112570a[xVar.ordinal()];
            if (i10 == 1) {
                return G(str, nVar);
            }
            if (i10 == 2 || i10 == 3) {
                return G(str2, nVar);
            }
            if (i10 == 4) {
                return q2.a("{0}", str3);
            }
            throw new UnsupportedOperationException(xVar.name());
        }

        private static String G(String str, net.time4j.format.n nVar) {
            return android.support.v4.media.d.a("{0} ", str, nVar == net.time4j.format.n.ONE ? "" : "s");
        }

        private static String H(String str, boolean z10, net.time4j.format.n nVar) {
            String str2 = nVar == net.time4j.format.n.ONE ? "" : "s";
            return z10 ? android.support.v4.media.d.a("in {0} ", str, str2) : androidx.camera.core.impl.utils.m.a("{0} ", str, str2, " ago");
        }

        private static String I(String str, boolean z10) {
            return androidx.fragment.app.v0.a(new StringBuilder(), z10 ? "+" : "-", "{0} ", str);
        }

        private static String J(String str) {
            return q2.a("{0} ", str);
        }

        @Override // net.time4j.format.z
        public String A(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("week", "wk", "w", xVar, nVar) : J("w");
        }

        @Override // net.time4j.format.z
        public String C(Locale locale, boolean z10, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? H("year", z10, nVar) : I("y", z10);
        }

        @Override // net.time4j.format.z
        public String D(Locale locale, boolean z10, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? H("minute", z10, nVar) : I("min", z10);
        }

        @Override // net.time4j.format.z
        public String b(Locale locale) {
            return "now";
        }

        @Override // net.time4j.format.z
        public String c(Locale locale, boolean z10, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? H("second", z10, nVar) : I("s", z10);
        }

        @Override // net.time4j.format.z
        public String d(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("minute", "min", "m", xVar, nVar) : J("min");
        }

        @Override // net.time4j.format.z
        public String e(Locale locale, boolean z10, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? H("month", z10, nVar) : I("m", z10);
        }

        @Override // net.time4j.format.z
        public String h(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("month", "mth", "m", xVar, nVar) : J("m");
        }

        @Override // net.time4j.format.z
        public String i(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("nanosecond", "nsec", "ns", xVar, nVar) : J("ns");
        }

        @Override // net.time4j.format.z
        public String k(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("millisecond", "msec", "ms", xVar, nVar) : J("ms");
        }

        @Override // net.time4j.format.z
        public String m(Locale locale, net.time4j.format.x xVar, int i10) {
            if (i10 < 2) {
                throw new IllegalArgumentException("Size must be greater than 1.");
            }
            StringBuilder sb2 = new StringBuilder(i10 * 5);
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append('{');
                sb2.append(i11);
                sb2.append('}');
                if (i11 < i10 - 1) {
                    sb2.append(", ");
                }
            }
            return sb2.toString();
        }

        @Override // net.time4j.format.z
        public String n(Locale locale, boolean z10, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? H("day", z10, nVar) : I("d", z10);
        }

        @Override // net.time4j.format.z
        public String r(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("microsecond", "µsec", "µs", xVar, nVar) : J("µs");
        }

        @Override // net.time4j.format.z
        public String u(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("hour", "hr", "h", xVar, nVar) : J("h");
        }

        @Override // net.time4j.format.z
        public String v(Locale locale, boolean z10, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? H("week", z10, nVar) : I("w", z10);
        }

        @Override // net.time4j.format.z
        public String w(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("year", "yr", "y", xVar, nVar) : J("y");
        }

        @Override // net.time4j.format.z
        public String x(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("second", "sec", "s", xVar, nVar) : J("s");
        }

        @Override // net.time4j.format.z
        public String y(Locale locale, boolean z10, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? H("hour", z10, nVar) : I("h", z10);
        }

        @Override // net.time4j.format.z
        public String z(Locale locale, net.time4j.format.x xVar, net.time4j.format.n nVar) {
            return locale.getLanguage().equals("en") ? F("day", "day", "d", xVar, nVar) : J("d");
        }

        b(a aVar) {
        }
    }

    static {
        net.time4j.format.z bVar = new b();
        f112556s = bVar;
        Iterator it = net.time4j.base.d.c().g(net.time4j.format.z.class).iterator();
        net.time4j.format.z zVar = it.hasNext() ? (net.time4j.format.z) it.next() : null;
        if (zVar != null) {
            bVar = zVar;
        }
        f112555r = bVar;
    }

    private a1(Locale locale) {
        String strF;
        String str;
        String strJ;
        String str2;
        HashMap map;
        HashMap map2;
        this.f112557a = locale;
        HashMap map3 = new HashMap(10);
        HashMap map4 = new HashMap(10);
        HashMap map5 = new HashMap(10);
        HashMap map6 = new HashMap(10);
        HashMap map7 = new HashMap(10);
        HashMap map8 = new HashMap(10);
        z[] zVarArr = f112554q;
        int length = zVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            z zVar = zVarArr[i10];
            EnumMap enumMap = new EnumMap(net.time4j.format.x.class);
            net.time4j.format.x[] xVarArrValues = net.time4j.format.x.values();
            int length2 = xVarArrValues.length;
            z[] zVarArr2 = zVarArr;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = length;
                net.time4j.format.x xVar = xVarArrValues[i11];
                int i13 = i11;
                EnumMap enumMap2 = new EnumMap(net.time4j.format.n.class);
                net.time4j.format.n[] nVarArrValues = net.time4j.format.n.values();
                int i14 = i10;
                int i15 = 0;
                for (int length3 = nVarArrValues.length; i15 < length3; length3 = length3) {
                    int i16 = i15;
                    net.time4j.format.n nVar = nVarArrValues[i16];
                    enumMap2.put(nVar, n(locale, zVar, xVar, nVar));
                    i15 = i16 + 1;
                }
                enumMap.put(xVar, Collections.unmodifiableMap(enumMap2));
                i11 = i13 + 1;
                length = i12;
                i10 = i14;
            }
            int i17 = length;
            int i18 = i10;
            map3.put(zVar, Collections.unmodifiableMap(enumMap));
            if (Character.isDigit(zVar.l())) {
                map = map3;
                map2 = map4;
            } else {
                EnumMap enumMap3 = new EnumMap(net.time4j.format.n.class);
                net.time4j.format.n[] nVarArrValues2 = net.time4j.format.n.values();
                int length4 = nVarArrValues2.length;
                int i19 = 0;
                while (i19 < length4) {
                    net.time4j.format.n nVar2 = nVarArrValues2[i19];
                    enumMap3.put(nVar2, o(locale, zVar, false, false, nVar2));
                    i19++;
                    map3 = map3;
                }
                map = map3;
                map4.put(zVar, Collections.unmodifiableMap(enumMap3));
                EnumMap enumMap4 = new EnumMap(net.time4j.format.n.class);
                for (net.time4j.format.n nVar3 : net.time4j.format.n.values()) {
                    enumMap4.put(nVar3, o(locale, zVar, false, true, nVar3));
                }
                map6.put(zVar, Collections.unmodifiableMap(enumMap4));
                EnumMap enumMap5 = new EnumMap(net.time4j.format.n.class);
                net.time4j.format.n[] nVarArrValues3 = net.time4j.format.n.values();
                int length5 = nVarArrValues3.length;
                int i20 = 0;
                while (i20 < length5) {
                    net.time4j.format.n nVar4 = nVarArrValues3[i20];
                    enumMap5.put(nVar4, o(locale, zVar, true, false, nVar4));
                    i20++;
                    map4 = map4;
                }
                map2 = map4;
                map5.put(zVar, Collections.unmodifiableMap(enumMap5));
                EnumMap enumMap6 = new EnumMap(net.time4j.format.n.class);
                for (net.time4j.format.n nVar5 : net.time4j.format.n.values()) {
                    enumMap6.put(nVar5, o(locale, zVar, true, true, nVar5));
                }
                map7.put(zVar, Collections.unmodifiableMap(enumMap6));
            }
            i10 = i18 + 1;
            map4 = map2;
            zVarArr = zVarArr2;
            length = i17;
            map3 = map;
        }
        HashMap map9 = map3;
        HashMap map10 = map4;
        for (int i21 = 2; i21 <= 7; i21++) {
            Integer numValueOf = Integer.valueOf(i21);
            EnumMap enumMap7 = new EnumMap(net.time4j.format.x.class);
            for (net.time4j.format.x xVar2 : net.time4j.format.x.values()) {
                enumMap7.put(xVar2, p(locale, xVar2, i21));
            }
            map8.put(numValueOf, Collections.unmodifiableMap(enumMap7));
        }
        this.f112558b = Collections.unmodifiableMap(map9);
        this.f112559c = Collections.unmodifiableMap(map10);
        this.f112560d = Collections.unmodifiableMap(map5);
        this.f112561e = Collections.unmodifiableMap(map6);
        this.f112562f = Collections.unmodifiableMap(map7);
        this.f112563g = Collections.unmodifiableMap(map8);
        EnumMap enumMap8 = new EnumMap(g1.class);
        EnumMap enumMap9 = new EnumMap(g1.class);
        g1[] g1VarArrValues = g1.values();
        int length6 = g1VarArrValues.length;
        int i22 = 0;
        while (true) {
            strF = "";
            if (i22 < length6) {
                g1 g1Var = g1VarArrValues[i22];
                enumMap8.put(g1Var, "");
                enumMap9.put(g1Var, "");
                i22++;
            } else {
                try {
                    break;
                } catch (MissingResourceException unused) {
                    str = "";
                    strJ = str;
                }
            }
        }
        net.time4j.format.z zVar2 = f112555r;
        String strB = zVar2.b(locale);
        if (zVar2 instanceof net.time4j.format.s) {
            net.time4j.format.s sVar = (net.time4j.format.s) net.time4j.format.s.class.cast(zVar2);
            String strA = sVar.a(locale);
            try {
                strJ = sVar.j(locale);
                try {
                    strF = sVar.f(locale);
                    for (g1 g1Var2 : g1.values()) {
                        enumMap8.put(g1Var2, sVar.g(g1Var2, locale));
                        enumMap9.put(g1Var2, sVar.q(g1Var2, locale));
                    }
                    str2 = strF;
                    strF = strA;
                } catch (MissingResourceException unused2) {
                    str = strF;
                    strF = strA;
                    strB = f112556s.b(locale);
                    str2 = str;
                }
            } catch (MissingResourceException unused3) {
                str = "";
                strJ = str;
            }
        } else {
            str2 = "";
            strJ = str2;
        }
        this.f112564h = strB;
        this.f112565i = strF;
        this.f112566j = strJ;
        this.f112567k = str2;
        this.f112568l = Collections.unmodifiableMap(enumMap8);
        this.f112569m = Collections.unmodifiableMap(enumMap9);
    }

    private static void a(net.time4j.format.n nVar) {
        if (nVar == null) {
            throw new NullPointerException("Missing plural category.");
        }
    }

    private static void b(net.time4j.format.x xVar, net.time4j.format.n nVar) {
        if (xVar == null) {
            throw new NullPointerException("Missing text width.");
        }
        a(nVar);
    }

    private static char c(z zVar) {
        char cL = zVar.l();
        if (zVar == j.MINUTES) {
            return 'N';
        }
        return cL;
    }

    private static String n(Locale locale, z zVar, net.time4j.format.x xVar, net.time4j.format.n nVar) {
        try {
            return q(f112555r, locale, c(zVar), xVar, nVar);
        } catch (MissingResourceException unused) {
            return q(f112556s, locale, c(zVar), xVar, nVar);
        }
    }

    private static String o(Locale locale, z zVar, boolean z10, boolean z11, net.time4j.format.n nVar) {
        Locale locale2;
        boolean z12;
        boolean z13;
        net.time4j.format.n nVar2;
        try {
            locale2 = locale;
            z12 = z10;
            z13 = z11;
            nVar2 = nVar;
        } catch (MissingResourceException unused) {
            locale2 = locale;
            z12 = z10;
            z13 = z11;
            nVar2 = nVar;
        }
        try {
            return r(f112555r, locale2, c(zVar), z12, z13, nVar2);
        } catch (MissingResourceException unused2) {
            return r(f112556s, locale2, c(zVar), z12, z13, nVar2);
        }
    }

    private static String p(Locale locale, net.time4j.format.x xVar, int i10) {
        try {
            return f112555r.m(locale, xVar, i10);
        } catch (MissingResourceException unused) {
            return f112556s.m(locale, xVar, i10);
        }
    }

    private static String q(net.time4j.format.z zVar, Locale locale, char c10, net.time4j.format.x xVar, net.time4j.format.n nVar) {
        if (c10 == '3') {
            return zVar.k(locale, xVar, nVar);
        }
        if (c10 == '6') {
            return zVar.r(locale, xVar, nVar);
        }
        if (c10 == '9') {
            return zVar.i(locale, xVar, nVar);
        }
        if (c10 == 'D') {
            return zVar.z(locale, xVar, nVar);
        }
        if (c10 == 'H') {
            return zVar.u(locale, xVar, nVar);
        }
        if (c10 == 'S') {
            return zVar.x(locale, xVar, nVar);
        }
        if (c10 == 'W') {
            return zVar.A(locale, xVar, nVar);
        }
        if (c10 == 'Y') {
            return zVar.w(locale, xVar, nVar);
        }
        if (c10 == 'M') {
            return zVar.h(locale, xVar, nVar);
        }
        if (c10 == 'N') {
            return zVar.d(locale, xVar, nVar);
        }
        throw new UnsupportedOperationException(androidx.compose.runtime.tooling.f0.a("Unit-ID: ", c10));
    }

    private static String r(net.time4j.format.z zVar, Locale locale, char c10, boolean z10, boolean z11, net.time4j.format.n nVar) {
        if (!z11 || !(zVar instanceof net.time4j.format.s)) {
            if (c10 == 'D') {
                return zVar.n(locale, z10, nVar);
            }
            if (c10 == 'H') {
                return zVar.y(locale, z10, nVar);
            }
            if (c10 == 'S') {
                return zVar.c(locale, z10, nVar);
            }
            if (c10 == 'W') {
                return zVar.v(locale, z10, nVar);
            }
            if (c10 == 'Y') {
                return zVar.C(locale, z10, nVar);
            }
            if (c10 == 'M') {
                return zVar.e(locale, z10, nVar);
            }
            if (c10 == 'N') {
                return zVar.D(locale, z10, nVar);
            }
            throw new UnsupportedOperationException(androidx.compose.runtime.tooling.f0.a("Unit-ID: ", c10));
        }
        net.time4j.format.s sVar = (net.time4j.format.s) net.time4j.format.s.class.cast(zVar);
        if (c10 == 'D') {
            return sVar.B(locale, z10, nVar);
        }
        if (c10 == 'H') {
            return sVar.t(locale, z10, nVar);
        }
        if (c10 == 'S') {
            return sVar.p(locale, z10, nVar);
        }
        if (c10 == 'W') {
            return sVar.o(locale, z10, nVar);
        }
        if (c10 == 'Y') {
            return sVar.l(locale, z10, nVar);
        }
        if (c10 == 'M') {
            return sVar.s(locale, z10, nVar);
        }
        if (c10 == 'N') {
            return sVar.E(locale, z10, nVar);
        }
        throw new UnsupportedOperationException(androidx.compose.runtime.tooling.f0.a("Unit-ID: ", c10));
    }

    static a1 s(Locale locale) {
        a1 a1VarPutIfAbsent;
        if (locale == null) {
            throw new NullPointerException("Missing language.");
        }
        ConcurrentMap<Locale, a1> concurrentMap = f112553p;
        a1 a1Var = concurrentMap.get(locale);
        return (a1Var != null || (a1VarPutIfAbsent = concurrentMap.putIfAbsent(locale, (a1Var = new a1(locale)))) == null) ? a1Var : a1VarPutIfAbsent;
    }

    String d(net.time4j.format.x xVar, int i10) {
        if (xVar != null) {
            return (i10 < 2 || i10 > 7) ? p(this.f112557a, xVar, i10) : this.f112563g.get(Integer.valueOf(i10)).get(xVar);
        }
        throw new NullPointerException("Missing width.");
    }

    String e() {
        return this.f112564h;
    }

    String f(net.time4j.format.x xVar, net.time4j.format.n nVar, z zVar) {
        b(xVar, nVar);
        return this.f112558b.get(zVar).get(xVar).get(nVar);
    }

    String g(net.time4j.format.n nVar, boolean z10, z zVar) {
        a(nVar);
        return z10 ? this.f112562f.get(zVar).get(nVar) : this.f112560d.get(zVar).get(nVar);
    }

    String h(net.time4j.format.n nVar, boolean z10, z zVar) {
        a(nVar);
        return z10 ? this.f112561e.get(zVar).get(nVar) : this.f112559c.get(zVar).get(nVar);
    }

    String i() {
        return this.f112566j;
    }

    String j() {
        return this.f112567k;
    }

    String k() {
        return this.f112565i;
    }

    String l(g1 g1Var) {
        return this.f112568l.get(g1Var);
    }

    String m(g1 g1Var) {
        return this.f112569m.get(g1Var);
    }
}