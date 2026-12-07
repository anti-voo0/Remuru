package com.google.common.cache;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.base.o0;
import com.google.common.base.r0;
import com.google.common.cache.m;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheBuilderSpec.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.cache.h
public final class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final o0 f82101o = o0.h(StringUtil.COMMA).q();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final o0 f82102p = o0.h(org.objectweb.asm.signature.b.f117579d).q();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final m6<String, m> f82103q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    Integer f82104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    Long f82105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    Long f82106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    Integer f82107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    m.t f82108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    m.t f82109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    Boolean f82110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.google.common.annotations.e
    long f82111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    TimeUnit f82112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @com.google.common.annotations.e
    long f82113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    TimeUnit f82114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @com.google.common.annotations.e
    long f82115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    TimeUnit f82116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f82117n;

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82118a;

        static {
            int[] iArr = new int[m.t.values().length];
            f82118a = iArr;
            try {
                iArr[m.t.WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82118a[m.t.SOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class b extends d {
        b() {
        }

        @Override // com.google.common.cache.e.d
        protected void b(e spec, long duration, TimeUnit unit) {
            j0.e(spec.f82114k == null, "expireAfterAccess already set");
            spec.f82113j = duration;
            spec.f82114k = unit;
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class c extends f {
        c() {
        }

        @Override // com.google.common.cache.e.f
        protected void b(e spec, int value) {
            Integer num = spec.f82107d;
            j0.u(num == null, "concurrency level was already set to %s", num);
            spec.f82107d = Integer.valueOf(value);
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static abstract class d implements m {
        d() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e spec, String key, @tb.a String value) {
            TimeUnit timeUnit;
            if (r0.d(value)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("value of key ", key, " omitted"));
            }
            try {
                char cCharAt = value.charAt(value.length() - 1);
                if (cCharAt == 'd') {
                    timeUnit = TimeUnit.DAYS;
                } else if (cCharAt == 'h') {
                    timeUnit = TimeUnit.HOURS;
                } else if (cCharAt == 'm') {
                    timeUnit = TimeUnit.MINUTES;
                } else {
                    if (cCharAt != 's') {
                        throw new IllegalArgumentException(e.a("key %s invalid unit: was %s, must end with one of [dhms]", new Object[]{key, value}));
                    }
                    timeUnit = TimeUnit.SECONDS;
                }
                b(spec, Long.parseLong(value.substring(0, value.length() - 1)), timeUnit);
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(e.a("key %s value set to %s, must be integer", new Object[]{key, value}));
            }
        }

        protected abstract void b(e spec, long duration, TimeUnit unit);
    }

    /* JADX INFO: renamed from: com.google.common.cache.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class C0856e extends f {
        C0856e() {
        }

        @Override // com.google.common.cache.e.f
        protected void b(e spec, int value) {
            Integer num = spec.f82104a;
            j0.u(num == null, "initial capacity was already set to %s", num);
            spec.f82104a = Integer.valueOf(value);
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static abstract class f implements m {
        f() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e spec, String key, String value) {
            if (r0.d(value)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("value of key ", key, " omitted"));
            }
            try {
                b(spec, Integer.parseInt(value));
            } catch (NumberFormatException e10) {
                throw new IllegalArgumentException(e.a("key %s value set to %s, must be integer", new Object[]{key, value}), e10);
            }
        }

        protected abstract void b(e spec, int value);
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class g implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m.t f82119a;

        public g(m.t strength) {
            this.f82119a = strength;
        }

        @Override // com.google.common.cache.e.m
        public void a(e spec, String key, @tb.a String value) {
            j0.u(value == null, "key %s does not take values", key);
            m.t tVar = spec.f82108e;
            j0.y(tVar == null, "%s was already set to %s", key, tVar);
            spec.f82108e = this.f82119a;
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static abstract class h implements m {
        h() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e spec, String key, String value) {
            if (r0.d(value)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("value of key ", key, " omitted"));
            }
            try {
                b(spec, Long.parseLong(value));
            } catch (NumberFormatException e10) {
                throw new IllegalArgumentException(e.a("key %s value set to %s, must be integer", new Object[]{key, value}), e10);
            }
        }

        protected abstract void b(e spec, long value);
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class i extends h {
        i() {
        }

        @Override // com.google.common.cache.e.h
        protected void b(e spec, long value) {
            Long l10 = spec.f82105b;
            j0.u(l10 == null, "maximum size was already set to %s", l10);
            Long l11 = spec.f82106c;
            j0.u(l11 == null, "maximum weight was already set to %s", l11);
            spec.f82105b = Long.valueOf(value);
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class j extends h {
        j() {
        }

        @Override // com.google.common.cache.e.h
        protected void b(e spec, long value) {
            Long l10 = spec.f82106c;
            j0.u(l10 == null, "maximum weight was already set to %s", l10);
            Long l11 = spec.f82105b;
            j0.u(l11 == null, "maximum size was already set to %s", l11);
            spec.f82106c = Long.valueOf(value);
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class k implements m {
        k() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e spec, String key, @tb.a String value) {
            j0.e(value == null, "recordStats does not take values");
            j0.e(spec.f82110g == null, "recordStats already set");
            spec.f82110g = Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class l extends d {
        l() {
        }

        @Override // com.google.common.cache.e.d
        protected void b(e spec, long duration, TimeUnit unit) {
            j0.e(spec.f82116m == null, "refreshAfterWrite already set");
            spec.f82115l = duration;
            spec.f82116m = unit;
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    private interface m {
        void a(e spec, String key, @tb.a String value);
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class n implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m.t f82120a;

        public n(m.t strength) {
            this.f82120a = strength;
        }

        @Override // com.google.common.cache.e.m
        public void a(e spec, String key, @tb.a String value) {
            j0.u(value == null, "key %s does not take values", key);
            m.t tVar = spec.f82109f;
            j0.y(tVar == null, "%s was already set to %s", key, tVar);
            spec.f82109f = this.f82120a;
        }
    }

    /* JADX INFO: compiled from: CacheBuilderSpec.java */
    static class o extends d {
        o() {
        }

        @Override // com.google.common.cache.e.d
        protected void b(e spec, long duration, TimeUnit unit) {
            j0.e(spec.f82112i == null, "expireAfterWrite already set");
            spec.f82111h = duration;
            spec.f82112i = unit;
        }
    }

    static {
        m6.b bVar = new m6.b();
        bVar.i("initialCapacity", new C0856e());
        bVar.i("maximumSize", new i());
        bVar.i("maximumWeight", new j());
        bVar.i("concurrencyLevel", new c());
        m.t tVar = m.t.WEAK;
        bVar.i("weakKeys", new g(tVar));
        bVar.i("softValues", new n(m.t.SOFT));
        bVar.i("weakValues", new n(tVar));
        bVar.i("recordStats", new k());
        bVar.i("expireAfterAccess", new b());
        bVar.i("expireAfterWrite", new o());
        bVar.i("refreshAfterWrite", new l());
        bVar.i("refreshInterval", new l());
        f82103q = bVar.d();
    }

    private e(String specification) {
        this.f82117n = specification;
    }

    static String a(String str, Object[] objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public static e b() {
        return e("maximumSize=0");
    }

    @tb.a
    private static Long c(long duration, @tb.a TimeUnit unit) {
        if (unit == null) {
            return null;
        }
        return Long.valueOf(unit.toNanos(duration));
    }

    private static String d(String format, Object... args) {
        return String.format(Locale.ROOT, format, args);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e e(String cacheBuilderSpecification) {
        e eVar = new e(cacheBuilderSpecification);
        if (!cacheBuilderSpecification.isEmpty()) {
            for (String str : f82101o.n(cacheBuilderSpecification)) {
                k6 k6VarX = k6.x(f82102p.n(str));
                j0.e(!k6VarX.isEmpty(), "blank key-value pair");
                j0.u(k6VarX.size() <= 2, "key-value pair %s with more than one equals sign", str);
                String str2 = (String) k6VarX.get(0);
                m mVar = f82103q.get(str2);
                j0.u(mVar != null, "unknown key %s", str2);
                mVar.a(eVar, str2, k6VarX.size() == 1 ? null : (String) k6VarX.get(1));
            }
        }
        return eVar;
    }

    public boolean equals(@tb.a Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return d0.a(this.f82104a, eVar.f82104a) && d0.a(this.f82105b, eVar.f82105b) && d0.a(this.f82106c, eVar.f82106c) && d0.a(this.f82107d, eVar.f82107d) && d0.a(this.f82108e, eVar.f82108e) && d0.a(this.f82109f, eVar.f82109f) && d0.a(this.f82110g, eVar.f82110g) && d0.a(c(this.f82111h, this.f82112i), c(eVar.f82111h, eVar.f82112i)) && d0.a(c(this.f82113j, this.f82114k), c(eVar.f82113j, eVar.f82114k)) && d0.a(c(this.f82115l, this.f82116m), c(eVar.f82115l, eVar.f82116m));
    }

    com.google.common.cache.d<Object, Object> f() {
        com.google.common.cache.d<Object, Object> dVarF = com.google.common.cache.d.F();
        Integer num = this.f82104a;
        if (num != null) {
            dVarF.z(num.intValue());
        }
        Long l10 = this.f82105b;
        if (l10 != null) {
            dVarF.D(l10.longValue());
        }
        Long l11 = this.f82106c;
        if (l11 != null) {
            dVarF.E(l11.longValue());
        }
        Integer num2 = this.f82107d;
        if (num2 != null) {
            dVarF.e(num2.intValue());
        }
        m.t tVar = this.f82108e;
        if (tVar != null) {
            if (a.f82118a[tVar.ordinal()] != 1) {
                throw new AssertionError();
            }
            dVarF.Q();
        }
        m.t tVar2 = this.f82109f;
        if (tVar2 != null) {
            int i10 = a.f82118a[tVar2.ordinal()];
            if (i10 == 1) {
                dVarF.R();
            } else {
                if (i10 != 2) {
                    throw new AssertionError();
                }
                dVarF.M();
            }
        }
        Boolean bool = this.f82110g;
        if (bool != null && bool.booleanValue()) {
            dVarF.f82099p = com.google.common.cache.d.f82081w;
        }
        TimeUnit timeUnit = this.f82112i;
        if (timeUnit != null) {
            dVarF.h(this.f82111h, timeUnit);
        }
        TimeUnit timeUnit2 = this.f82114k;
        if (timeUnit2 != null) {
            dVarF.f(this.f82113j, timeUnit2);
        }
        TimeUnit timeUnit3 = this.f82116m;
        if (timeUnit3 != null) {
            dVarF.H(this.f82115l, timeUnit3);
        }
        return dVarF;
    }

    public String g() {
        return this.f82117n;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f82104a, this.f82105b, this.f82106c, this.f82107d, this.f82108e, this.f82109f, this.f82110g, c(this.f82111h, this.f82112i), c(this.f82113j, this.f82114k), c(this.f82115l, this.f82116m)});
    }

    public String toString() {
        b0.b bVarC = com.google.common.base.b0.c(this);
        bVarC.s(this.f82117n);
        return bVarC.toString();
    }
}