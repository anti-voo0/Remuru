package net.time4j.format;

import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: PluralRules.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f113824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p f113825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p f113826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p f113827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, p> f113828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, p> f113829f;

    /* JADX INFO: compiled from: PluralRules.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113830a;

        static {
            int[] iArr = new int[k.values().length];
            f113830a = iArr;
            try {
                iArr[k.CARDINALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113830a[k.ORDINALS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: PluralRules.java */
    private static class b implements o {
        private b() {
        }

        @Override // net.time4j.format.o
        public p a(Locale locale, k kVar) {
            boolean zEquals = locale.getLanguage().equals("en");
            int i10 = a.f113830a[kVar.ordinal()];
            if (i10 == 1) {
                return zEquals ? p.f113824a : p.f113825b;
            }
            if (i10 == 2) {
                return zEquals ? p.f113826c : p.f113827d;
            }
            throw new UnsupportedOperationException(kVar.name());
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: PluralRules.java */
    private static class c extends p {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final k f113831g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f113832h;

        /* synthetic */ c(k kVar, boolean z10, a aVar) {
            this(kVar, z10);
        }

        @Override // net.time4j.format.p
        public n e(long j10) {
            int i10 = a.f113830a[this.f113831g.ordinal()];
            if (i10 == 1) {
                return j10 == 1 ? n.ONE : n.OTHER;
            }
            if (i10 != 2) {
                throw new UnsupportedOperationException(this.f113831g.name());
            }
            if (this.f113832h) {
                long j11 = j10 % 10;
                long j12 = j10 % 100;
                if (j11 == 1 && j12 != 11) {
                    return n.ONE;
                }
                if (j11 == 2 && j12 != 12) {
                    return n.TWO;
                }
                if (j11 == 3 && j12 != 13) {
                    return n.FEW;
                }
            }
            return n.OTHER;
        }

        @Override // net.time4j.format.p
        public k f() {
            return this.f113831g;
        }

        private c(k kVar, boolean z10) {
            this.f113831g = kVar;
            this.f113832h = z10;
        }
    }

    /* JADX INFO: compiled from: PluralRules.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final o f113833a;

        static {
            Iterator it = net.time4j.base.d.c().g(o.class).iterator();
            o bVar = it.hasNext() ? (o) it.next() : null;
            if (bVar == null) {
                bVar = new b();
            }
            f113833a = bVar;
        }

        private d() {
        }
    }

    static {
        k kVar = k.CARDINALS;
        boolean z10 = true;
        a aVar = null;
        f113824a = new c(kVar, z10, aVar);
        boolean z11 = false;
        f113825b = new c(kVar, z11, aVar);
        k kVar2 = k.ORDINALS;
        f113826c = new c(kVar2, z10, aVar);
        f113827d = new c(kVar2, z11, aVar);
        f113828e = new ConcurrentHashMap();
        f113829f = new ConcurrentHashMap();
    }

    private static Map<String, p> g(k kVar) {
        int i10 = a.f113830a[kVar.ordinal()];
        if (i10 == 1) {
            return f113828e;
        }
        if (i10 == 2) {
            return f113829f;
        }
        throw new UnsupportedOperationException(kVar.name());
    }

    public static p h(Locale locale, k kVar) {
        Map<String, p> mapG = g(kVar);
        if (!mapG.isEmpty()) {
            pVar = locale.getCountry().equals("") ? null : mapG.get(j(locale));
            if (pVar == null) {
                pVar = mapG.get(locale.getLanguage());
            }
        }
        return pVar == null ? d.f113833a.a(locale, kVar) : pVar;
    }

    public static void i(Locale locale, p pVar) {
        Map<String, p> mapG = g(pVar.f());
        String language = locale.getLanguage();
        if (!locale.getCountry().equals("")) {
            language = j(locale);
        }
        mapG.put(language, pVar);
    }

    private static String j(Locale locale) {
        return locale.getLanguage() + '_' + locale.getCountry();
    }

    public abstract n e(long j10);

    public abstract k f();
}