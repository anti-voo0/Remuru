package net.time4j.format;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import net.time4j.engine.g0;

/* JADX INFO: compiled from: Attributes.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements net.time4j.engine.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final net.time4j.engine.c<String> f113520b = q.a("CALENDAR_TYPE", String.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final net.time4j.engine.c<Locale> f113521c = q.a("LANGUAGE", Locale.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final net.time4j.engine.c<net.time4j.tz.k> f113522d = q.a("TIMEZONE_ID", net.time4j.tz.k.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final net.time4j.engine.c<net.time4j.tz.o> f113523e = q.a("TRANSITION_STRATEGY", net.time4j.tz.o.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final net.time4j.engine.c<g> f113524f = q.a("LENIENCY", g.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final net.time4j.engine.c<x> f113525g = q.a("TEXT_WIDTH", x.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final net.time4j.engine.c<m> f113526h = q.a("OUTPUT_CONTEXT", m.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113527i = q.a("PARSE_CASE_INSENSITIVE", Boolean.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113528j = q.a("PARSE_PARTIAL_COMPARE", Boolean.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113529k = q.a("PARSE_MULTIPLE_CONTEXT", Boolean.class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final net.time4j.engine.c<j> f113530l = q.a("NUMBER_SYSTEM", j.class);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final net.time4j.engine.c<Character> f113531m = q.a("ZERO_DIGIT", Character.class);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113532n = q.a("NO_GMT_PREFIX", Boolean.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final net.time4j.engine.c<Character> f113533o = q.a("DECIMAL_SEPARATOR", Character.class);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final net.time4j.engine.c<Character> f113534p = q.a("PAD_CHAR", Character.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final net.time4j.engine.c<Integer> f113535q = q.a("PIVOT_YEAR", Integer.class);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113536r = q.a("TRAILING_CHARACTERS", Boolean.class);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final net.time4j.engine.c<Integer> f113537s = q.a("PROTECTED_CHARACTERS", Integer.class);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final net.time4j.engine.c<String> f113538t = q.a("CALENDAR_VARIANT", String.class);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final net.time4j.engine.c<g0> f113539u = q.a("START_OF_DAY", g0.class);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113540v = q.a("FOUR_DIGIT_YEAR", Boolean.class);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final net.time4j.engine.c<net.time4j.scale.f> f113541w = q.a("TIME_SCALE", net.time4j.scale.f.class);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final net.time4j.engine.c<String> f113542x = q.a("FORMAT_PATTERN", String.class);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final a f113543y = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f113544a;

    /* JADX INFO: renamed from: net.time4j.format.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Attributes.java */
    static /* synthetic */ class C1235a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113545a;

        static {
            int[] iArr = new int[g.values().length];
            f113545a = iArr;
            try {
                iArr[g.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113545a[g.SMART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113545a[g.LAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* synthetic */ a(Map map, C1235a c1235a) {
        this(map);
    }

    public static <A> net.time4j.engine.c<A> e(String str, Class<A> cls) {
        return q.a(str, cls);
    }

    public static a f() {
        return f113543y;
    }

    @Override // net.time4j.engine.d
    public <A> A a(net.time4j.engine.c<A> cVar) {
        Object obj = this.f113544a.get(cVar.name());
        if (obj != null) {
            return cVar.type().cast(obj);
        }
        throw new NoSuchElementException(cVar.name());
    }

    @Override // net.time4j.engine.d
    public <A> A b(net.time4j.engine.c<A> cVar, A a10) {
        Object obj = this.f113544a.get(cVar.name());
        return obj == null ? a10 : cVar.type().cast(obj);
    }

    @Override // net.time4j.engine.d
    public boolean c(net.time4j.engine.c<?> cVar) {
        return this.f113544a.containsKey(cVar.name());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f113544a.equals(((a) obj).f113544a);
        }
        return false;
    }

    public int hashCode() {
        return this.f113544a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.f113544a.size() * 32);
        sb2.append(a.class.getName());
        sb2.append('[');
        sb2.append(this.f113544a);
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX INFO: compiled from: Attributes.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, Object> f113546a = new HashMap();

        public b() {
        }

        private <A> void i(net.time4j.engine.c<A> cVar, A a10) {
            if (a10 != null) {
                this.f113546a.put(cVar.name(), a10);
            } else {
                throw new NullPointerException("Missing attribute value for key: " + cVar);
            }
        }

        public a a() {
            return new a(this.f113546a, null);
        }

        public b b(net.time4j.engine.c<?> cVar) {
            this.f113546a.remove(cVar.name());
            return this;
        }

        public b c(net.time4j.engine.c<Character> cVar, char c10) {
            this.f113546a.put(cVar.name(), Character.valueOf(c10));
            return this;
        }

        public b d(net.time4j.engine.c<Integer> cVar, int i10) {
            if (cVar == a.f113535q && i10 < 100) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Pivot year in far past not supported: ", i10));
            }
            this.f113546a.put(cVar.name(), Integer.valueOf(i10));
            return this;
        }

        public <A extends Enum<A>> b e(net.time4j.engine.c<A> cVar, A a10) {
            if (a10 == null) {
                throw new NullPointerException("Missing attribute value for key: " + cVar);
            }
            this.f113546a.put(cVar.name(), a10);
            if (cVar != a.f113524f) {
                if (cVar == a.f113530l) {
                    j jVar = (j) j.class.cast(a10);
                    if (jVar.l()) {
                        c(a.f113531m, jVar.j().charAt(0));
                    }
                }
                return this;
            }
            int i10 = C1235a.f113545a[((g) g.class.cast(a10)).ordinal()];
            if (i10 == 1) {
                f(a.f113527i, false);
                f(a.f113528j, false);
                f(a.f113536r, false);
                f(a.f113529k, false);
                return this;
            }
            if (i10 == 2) {
                f(a.f113527i, true);
                f(a.f113528j, false);
                f(a.f113536r, false);
                f(a.f113529k, true);
                return this;
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException(a10.name());
            }
            f(a.f113527i, true);
            f(a.f113528j, true);
            f(a.f113536r, true);
            f(a.f113529k, true);
            return this;
        }

        public b f(net.time4j.engine.c<Boolean> cVar, boolean z10) {
            this.f113546a.put(cVar.name(), Boolean.valueOf(z10));
            return this;
        }

        public b g(a aVar) {
            this.f113546a.putAll(aVar.f113544a);
            return this;
        }

        public b h(String str) {
            i(a.f113538t, str);
            return this;
        }

        public b j(Locale locale) {
            i(a.f113521c, locale);
            return this;
        }

        public b k() {
            i(a.f113522d, net.time4j.tz.l.e0().G());
            return this;
        }

        public b l(String str) {
            m(net.time4j.tz.l.Z(str).G());
            return this;
        }

        public b m(net.time4j.tz.k kVar) {
            i(a.f113522d, kVar);
            return this;
        }

        public b(net.time4j.engine.x<?> xVar) {
            i(a.f113520b, net.time4j.format.b.b(xVar));
        }
    }

    private a() {
        this.f113544a = Collections.EMPTY_MAP;
    }

    private a(Map<String, Object> map) {
        this.f113544a = Collections.unmodifiableMap(new HashMap(map));
    }
}