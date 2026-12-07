package net.time4j;

import androidx.camera.camera2.internal.q2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.time4j.engine.ChronoException;
import net.time4j.engine.n0;
import net.time4j.z;

/* JADX INFO: compiled from: Duration.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<U extends z> extends net.time4j.engine.a<U> implements Serializable {
    private static final int A = 2;
    static final /* synthetic */ boolean B = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char f114169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f114170e = 1000000000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f114171f = 1000000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p f114172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final e<net.time4j.h> f114173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final e<net.time4j.h> f114174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final e<net.time4j.h> f114175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final e<net.time4j.h> f114176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final e<j> f114177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final e<j> f114178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Comparator<n0.a<? extends net.time4j.engine.w>> f114179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static net.time4j.engine.f0<z> f114180o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static net.time4j.engine.f0<net.time4j.h> f114181p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static net.time4j.engine.f0<j> f114182q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f114183r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f114184s = 1;
    private static final long serialVersionUID = -6321211763598951499L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f114185t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final net.time4j.engine.l0<net.time4j.h, p<net.time4j.h>> f114186u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final net.time4j.engine.l0<j, p<j>> f114187v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final net.time4j.engine.l0<x, p<x>> f114188w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f114189x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f114190y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f114191z = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient List<n0.a<U>> f114192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient boolean f114193c;

    /* JADX INFO: compiled from: Duration.java */
    static class a implements Comparator<p<j>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(p<j> pVar, p<j> pVar2) {
            long jV = p.V(pVar);
            long jV2 = p.V(pVar2);
            if (jV < jV2) {
                return -1;
            }
            if (jV > jV2) {
                return 1;
            }
            j jVar = j.NANOS;
            long jE = pVar.e(jVar) % 1000000000;
            long jE2 = pVar2.e(jVar) % 1000000000;
            if (pVar.d()) {
                jE = net.time4j.base.c.k(jE);
            }
            if (pVar2.d()) {
                jE2 = net.time4j.base.c.k(jE2);
            }
            if (jE < jE2) {
                return -1;
            }
            return jE > jE2 ? 1 : 0;
        }
    }

    /* JADX INFO: compiled from: Duration.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f114195b;

        static {
            int[] iArr = new int[j.values().length];
            f114195b = iArr;
            try {
                iArr[j.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114195b[j.MINUTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114195b[j.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114195b[j.MILLIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114195b[j.MICROS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114195b[j.NANOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[net.time4j.h.values().length];
            f114194a = iArr2;
            try {
                iArr2[net.time4j.h.MILLENNIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f114194a[net.time4j.h.CENTURIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f114194a[net.time4j.h.DECADES.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f114194a[net.time4j.h.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f114194a[net.time4j.h.QUARTERS.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f114194a[net.time4j.h.MONTHS.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f114194a[net.time4j.h.WEEKS.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f114194a[net.time4j.h.DAYS.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: compiled from: Duration.java */
    public static class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f114200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f114201c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f114202d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f114203e = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<n0.a<z>> f114199a = new ArrayList(10);

        d(boolean z10) {
            this.f114200b = z10;
        }

        private void e() {
            if (!this.f114202d) {
                this.f114202d = true;
            } else {
                throw new IllegalStateException("Called twice for: " + j.MICROS.name());
            }
        }

        private void g() {
            if (!this.f114201c) {
                this.f114201c = true;
            } else {
                throw new IllegalStateException("Called twice for: " + j.MILLIS.name());
            }
        }

        private void k() {
            if (!this.f114203e) {
                this.f114203e = true;
            } else {
                throw new IllegalStateException("Called twice for: " + j.NANOS.name());
            }
        }

        private d m(long j10, z zVar) {
            int size = this.f114199a.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f114199a.get(i10).b() == zVar) {
                    throw new IllegalStateException("Already registered: " + zVar);
                }
            }
            if (j10 != 0) {
                this.f114199a.add(n0.a.c(j10, zVar));
            }
            return this;
        }

        private void n(long j10, long j11) {
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Illegal negative amount: ", j10));
            }
            j jVar = j.NANOS;
            for (int size = this.f114199a.size() - 1; size >= 0; size--) {
                n0.a<z> aVar = this.f114199a.get(size);
                if (aVar.b().equals(j.NANOS)) {
                    this.f114199a.set(size, n0.a.c(net.time4j.base.c.f(net.time4j.base.c.i(j10, j11), aVar.a()), jVar));
                    return;
                }
            }
            if (j10 != 0) {
                this.f114199a.add(n0.a.c(net.time4j.base.c.i(j10, j11), jVar));
            }
        }

        public p<z> a() {
            if (this.f114199a.isEmpty()) {
                throw new IllegalStateException("Not set any amount and unit.");
            }
            return new p<>(this.f114199a, this.f114200b);
        }

        public d b(int i10) {
            m(i10, net.time4j.h.DAYS);
            return this;
        }

        public d c(int i10) {
            m(i10, j.HOURS);
            return this;
        }

        public d d(int i10) {
            e();
            n(i10, 1000L);
            return this;
        }

        public d f(int i10) {
            g();
            n(i10, 1000000L);
            return this;
        }

        public d h(int i10) {
            m(i10, j.MINUTES);
            return this;
        }

        public d i(int i10) {
            m(i10, net.time4j.h.MONTHS);
            return this;
        }

        public d j(int i10) {
            k();
            n(i10, 1L);
            return this;
        }

        public d l(int i10) {
            m(i10, j.SECONDS);
            return this;
        }

        public d o(int i10) {
            m(i10, net.time4j.h.YEARS);
            return this;
        }
    }

    /* JADX INFO: compiled from: Duration.java */
    public static final class e<U extends z> extends net.time4j.format.y<U, p<U>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f114204e = "'P'[-#################Y'Y'][-#################M'M'][-#################W'W'][-#################D'D']['T'[-#################h'H'][-#################m'M'][-#################s'S'[.fffffffff]]]";

        private e(Class<U> cls, String str) {
            super(cls, str);
        }

        public static e<z> t() {
            return new e<>(z.class, "'P'[-#################Y'Y'][-#################M'M'][-#################W'W'][-#################D'D']['T'[-#################h'H'][-#################m'M'][-#################s'S'[.fffffffff]]]");
        }

        public static <U extends z> e<U> u(Class<U> cls, String str) {
            return new e<>(cls, str);
        }

        public static e<z> v(String str) {
            return new e<>(z.class, str);
        }

        @Override // net.time4j.format.y
        protected net.time4j.engine.n0 f(Map map, boolean z10) {
            return p.B(map, z10);
        }

        protected p<U> r(Map<U, Long> map, boolean z10) {
            return p.B(map, z10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // net.time4j.format.y
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public U k(char c10) {
            if (c10 == 'I') {
                return net.time4j.h.MILLENNIA;
            }
            if (c10 == 'M') {
                return net.time4j.h.MONTHS;
            }
            if (c10 == 'Q') {
                return net.time4j.h.QUARTERS;
            }
            if (c10 == 'W') {
                return net.time4j.h.WEEKS;
            }
            if (c10 == 'Y') {
                return net.time4j.h.YEARS;
            }
            if (c10 == 'f') {
                return j.NANOS;
            }
            if (c10 == 'h') {
                return j.HOURS;
            }
            if (c10 == 'm') {
                return j.MINUTES;
            }
            if (c10 == 's') {
                return j.SECONDS;
            }
            switch (c10) {
                case 'C':
                    return net.time4j.h.CENTURIES;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    return net.time4j.h.DAYS;
                case org.objectweb.asm.d0.f117361q /* 69 */:
                    return net.time4j.h.DECADES;
                default:
                    throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("Unsupported pattern symbol: ", c10));
            }
        }
    }

    /* JADX INFO: compiled from: Duration.java */
    private static class f<U extends z, T extends net.time4j.engine.m0<U, T>> implements Comparator<p<? extends U>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f114205a;

        /* synthetic */ f(net.time4j.engine.m0 m0Var, a aVar) {
            this(m0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(p<? extends U> pVar, p<? extends U> pVar2) {
            boolean zD = pVar.d();
            boolean zD2 = pVar2.d();
            if (zD && !zD2) {
                return -1;
            }
            if (!zD && zD2) {
                return 1;
            }
            if (pVar.isEmpty() && pVar2.isEmpty()) {
                return 0;
            }
            return this.f114205a.T(pVar).compareTo(this.f114205a.T(pVar2));
        }

        private f(T t10) {
            if (t10 == null) {
                throw new NullPointerException("Missing base time point.");
            }
            this.f114205a = t10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Duration.java */
    static class g<U extends z> extends net.time4j.engine.b<U, p<U>> {
        /* synthetic */ g(Collection collection, a aVar) {
            this(collection);
        }

        @Override // net.time4j.engine.b
        protected n0.a<U> L(n0.a<U> aVar) {
            U uB = aVar.b();
            return uB.equals(j.MILLIS) ? n0.a.c(net.time4j.base.c.i(aVar.a(), 1000000L), j.NANOS) : uB.equals(j.MICROS) ? n0.a.c(net.time4j.base.c.i(aVar.a(), 1000L), j.NANOS) : aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // net.time4j.engine.b
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public p<U> u() {
            return p.f0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // net.time4j.engine.b
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public p<U> v(List<n0.a<U>> list, boolean z10) {
            return new p<>(list, z10);
        }

        /* synthetic */ g(z[] zVarArr, a aVar) {
            this(zVarArr);
        }

        private g(U... uArr) {
            super(uArr.length > 1, uArr);
        }

        private g(Collection<? extends U> collection) {
            super(collection.size() > 1, collection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Duration.java */
    static class h implements net.time4j.engine.l0<z, p<z>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.tz.l f114206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final net.time4j.engine.l0<z, p<z>> f114207b;

        /* synthetic */ h(net.time4j.tz.l lVar, z[] zVarArr, a aVar) {
            this(lVar, zVarArr);
        }

        private int c(net.time4j.engine.r<?> rVar) {
            return this.f114206a.O().a((net.time4j.base.a) rVar.v(l0.f114066p), (net.time4j.base.g) rVar.v(m0.f114112s), this.f114206a).m();
        }

        @Override // net.time4j.engine.l0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <T extends net.time4j.engine.m0<? super z, T>> p<z> a(T t10, T t11) {
            boolean z10;
            if (t10.compareTo(t11) > 0) {
                z10 = true;
                t11 = t10;
                t10 = t11;
            } else {
                z10 = false;
            }
            p<z> pVarA = this.f114207b.a(t10, t11.S(c(t10) - c(t11), j.SECONDS));
            return z10 ? pVarA.X(-1) : pVarA;
        }

        @Override // net.time4j.engine.l0
        public net.time4j.engine.l0<z, p<z>> d() {
            throw new UnsupportedOperationException("Not reversible.");
        }

        private h(net.time4j.tz.l lVar, z... zVarArr) {
            if (lVar == null) {
                throw new NullPointerException("Missing timezone.");
            }
            this.f114206a = lVar;
            this.f114207b = new g(zVarArr, (a) null);
        }
    }

    static {
        f114169d = Boolean.getBoolean("net.time4j.format.iso.decimal.dot") ? org.apache.commons.io.j.f116242a : ',';
        f114172g = new p();
        f114173h = C(true, false);
        f114174i = C(true, true);
        f114175j = e.u(net.time4j.h.class, "YYYYMMDD");
        f114176k = C(false, true);
        f114177l = D(true);
        f114178m = e.u(j.class, "hh[mm[ss[,fffffffff]]]");
        f114179n = v0.a();
        f114180o = v0.u();
        f114181p = v0.p();
        f114182q = v0.r();
        net.time4j.h hVar = net.time4j.h.YEARS;
        net.time4j.h hVar2 = net.time4j.h.MONTHS;
        net.time4j.h hVar3 = net.time4j.h.DAYS;
        a aVar = null;
        f114186u = new g(new net.time4j.h[]{hVar, hVar2, hVar3}, aVar);
        f114187v = new g(new j[]{j.HOURS, j.MINUTES, j.SECONDS, j.NANOS}, aVar);
        f114188w = new g(new x[]{f1.f113519a, net.time4j.h.WEEKS, hVar3}, aVar);
    }

    private p() {
        this.f114192b = Collections.EMPTY_LIST;
        this.f114193c = false;
    }

    private int A() {
        return this.f114192b.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <U extends z> p<U> B(Map<U, Long> map, boolean z10) {
        if (map.isEmpty()) {
            return f114172g;
        }
        ArrayList arrayList = new ArrayList(map.size());
        long jF = 0;
        for (Map.Entry<U, Long> entry : map.entrySet()) {
            long jLongValue = entry.getValue().longValue();
            if (jLongValue != 0) {
                U key = entry.getKey();
                if (key == j.MILLIS) {
                    jF = net.time4j.base.c.f(jF, net.time4j.base.c.i(jLongValue, 1000000L));
                } else if (key == j.MICROS) {
                    jF = net.time4j.base.c.f(jF, net.time4j.base.c.i(jLongValue, 1000L));
                } else if (key == j.NANOS) {
                    jF = net.time4j.base.c.f(jF, jLongValue);
                } else {
                    arrayList.add(n0.a.c(jLongValue, key));
                }
            }
        }
        if (jF != 0) {
            arrayList.add(n0.a.c(jF, j.NANOS));
        } else if (arrayList.isEmpty()) {
            return f114172g;
        }
        return new p<>(arrayList, z10);
    }

    private static e<net.time4j.h> C(boolean z10, boolean z11) {
        return e.u(net.time4j.h.class, z10 ? z11 ? "YYYY-DDD" : "YYYY-MM-DD" : z11 ? "YYYYDDD" : "YYYYMMDD");
    }

    private static e<j> D(boolean z10) {
        return e.u(j.class, z10 ? "hh[:mm[:ss[,fffffffff]]]" : "hh[mm[ss[,fffffffff]]]");
    }

    public static <U extends z> e<U> E(Class<U> cls, String str) {
        return e.u(cls, str);
    }

    public static e<z> F(String str) {
        return e.v(str);
    }

    private static e<net.time4j.h> G(boolean z10, boolean z11) {
        return z10 ? z11 ? f114174i : f114173h : z11 ? f114176k : f114175j;
    }

    private static e<j> H(boolean z10) {
        return z10 ? f114177l : f114178m;
    }

    private int I(net.time4j.engine.w wVar) {
        return J(wVar, this.f114192b);
    }

    private static <U extends net.time4j.engine.w> int J(net.time4j.engine.w wVar, List<n0.a<U>> list) {
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int iD = v0.d(list.get(i11).b(), wVar);
            if (iD < 0) {
                i10 = i11 + 1;
            } else {
                if (iD <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -1;
    }

    private static boolean L(long j10, long j11) {
        if (j10 >= 0 || j11 <= 0) {
            return j10 > 0 && j11 < 0;
        }
        return true;
    }

    public static <U extends z> net.time4j.engine.l0<U, p<U>> M(Collection<? extends U> collection) {
        return new g(collection, (a) null);
    }

    public static net.time4j.engine.l0<z, p<z>> N(net.time4j.tz.l lVar, z... zVarArr) {
        return new h(lVar, zVarArr, null);
    }

    public static <U extends z> net.time4j.engine.l0<U, p<U>> O(U... uArr) {
        return new g(uArr, (a) null);
    }

    public static net.time4j.engine.l0<j, p<j>> P() {
        return f114187v;
    }

    public static net.time4j.engine.l0<x, p<x>> Q() {
        return f114188w;
    }

    public static net.time4j.engine.l0<net.time4j.h, p<net.time4j.h>> R() {
        return f114186u;
    }

    private static <U> boolean T(net.time4j.engine.n0<U> n0Var) {
        List<n0.a<U>> listF = n0Var.f();
        int size = listF.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listF.get(i10).a() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean U(z zVar) {
        char cL = zVar.l();
        return cL >= '1' && cL <= '9';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long V(p<j> pVar) {
        j jVar = j.HOURS;
        pVar.getClass();
        long jF = net.time4j.base.c.f(net.time4j.base.c.f(net.time4j.base.c.f(net.time4j.base.c.i(pVar.e(jVar), 3600L), net.time4j.base.c.i(pVar.e(j.MINUTES), 60L)), pVar.e(j.SECONDS)), pVar.e(j.NANOS) / 1000000000);
        return ((p) pVar).f114193c ? net.time4j.base.c.k(jF) : jF;
    }

    private static <U extends z> p<U> W(p<U> pVar, net.time4j.engine.n0<? extends U> n0Var) {
        int i10;
        if (pVar.isEmpty()) {
            if (T(n0Var)) {
                return pVar;
            }
            if (n0Var instanceof p) {
                return (p) n0Var;
            }
        }
        HashMap map = new HashMap();
        int size = ((p) pVar).f114192b.size();
        int i11 = 0;
        while (true) {
            int i12 = -1;
            if (i11 >= size) {
                break;
            }
            n0.a<U> aVar = ((p) pVar).f114192b.get(i11);
            U uB = aVar.b();
            long jA = aVar.a();
            if (!((p) pVar).f114193c) {
                i12 = 1;
            }
            map.put(uB, Long.valueOf(net.time4j.base.c.i(jA, i12)));
            i11++;
        }
        boolean zD = n0Var.d();
        int size2 = n0Var.f().size();
        int i13 = 0;
        while (i13 < size2) {
            n0.a<? extends U> aVar2 = n0Var.f().get(i13);
            U uB2 = aVar2.b();
            long jA2 = aVar2.a();
            n0.a aVarT0 = t0(jA2, uB2);
            if (aVarT0 != null) {
                jA2 = aVarT0.a();
                uB2 = (U) aVarT0.b();
            }
            if (map.containsKey(uB2)) {
                i10 = size2;
                map.put(uB2, Long.valueOf(net.time4j.base.c.f(((Long) map.get(uB2)).longValue(), net.time4j.base.c.i(jA2, zD ? -1 : 1))));
            } else {
                i10 = size2;
                map.put(uB2, Long.valueOf(net.time4j.base.c.i(jA2, zD ? -1 : 1)));
            }
            i13++;
            size2 = i10;
        }
        if (((p) pVar).f114193c != zD) {
            Iterator it = map.entrySet().iterator();
            boolean z10 = true;
            zD = false;
            while (it.hasNext()) {
                boolean z11 = ((Long) ((Map.Entry) it.next()).getValue()).longValue() < 0;
                if (z10) {
                    zD = z11;
                    z10 = false;
                } else if (zD != z11) {
                    return null;
                }
            }
        }
        if (zD) {
            for (Map.Entry entry : map.entrySet()) {
                long jLongValue = ((Long) entry.getValue()).longValue();
                Object key = entry.getKey();
                if (jLongValue < 0) {
                    jLongValue = net.time4j.base.c.k(jLongValue);
                }
                map.put(key, Long.valueOf(jLongValue));
            }
        }
        return B(map, zD);
    }

    public static <U extends z> p<U> Y(long j10, U u10) {
        if (j10 == 0) {
            return f114172g;
        }
        if (j10 < 0) {
            j10 = net.time4j.base.c.k(j10);
        }
        if (u10 instanceof j) {
            char cL = u10.l();
            if (cL == '3') {
                u10 = j.NANOS;
                j10 = net.time4j.base.c.i(j10, 1000000L);
            } else if (cL == '6') {
                u10 = j.NANOS;
                j10 = net.time4j.base.c.i(j10, 1000L);
            }
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(n0.a.c(j10, u10));
        return new p<>(arrayList, j10 < 0);
    }

    public static p<net.time4j.h> Z(int i10, int i11, int i12) {
        return a0(i10, i11, i12, false);
    }

    private static p<net.time4j.h> a0(long j10, long j11, long j12, boolean z10) {
        ArrayList arrayList = new ArrayList(3);
        if (j10 != 0) {
            arrayList.add(n0.a.c(j10, net.time4j.h.YEARS));
        }
        if (j11 != 0) {
            arrayList.add(n0.a.c(j11, net.time4j.h.MONTHS));
        }
        if (j12 != 0) {
            arrayList.add(n0.a.c(j12, net.time4j.h.DAYS));
        }
        return new p<>(arrayList, z10);
    }

    public static p<j> b0(int i10, int i11, int i12) {
        return c0(i10, i11, i12, 0L, false);
    }

    private static p<j> c0(long j10, long j11, long j12, long j13, boolean z10) {
        ArrayList arrayList = new ArrayList(4);
        if (j10 != 0) {
            arrayList.add(n0.a.c(j10, j.HOURS));
        }
        if (j11 != 0) {
            arrayList.add(n0.a.c(j11, j.MINUTES));
        }
        if (j12 != 0) {
            arrayList.add(n0.a.c(j12, j.SECONDS));
        }
        if (j13 != 0) {
            arrayList.add(n0.a.c(j13, j.NANOS));
        }
        return new p<>(arrayList, z10);
    }

    public static d d0() {
        return new d(true);
    }

    public static d e0() {
        return new d(false);
    }

    public static <U extends z> p<U> f0() {
        return f114172g;
    }

    private static <U extends net.time4j.engine.w> boolean g0(String str, int i10, int i11, int i12, List<n0.a<U>> list) throws ParseException {
        net.time4j.engine.w wVarO0;
        char cCharAt = str.charAt(i11 - 1);
        char c10 = '9';
        if (cCharAt >= '0' && cCharAt <= '9' && i12 != 2) {
            h0(str, i10, i11, i12 == 0, list);
            return true;
        }
        List<n0.a<U>> list2 = list;
        if (i10 == i11) {
            throw new ParseException(str, i10);
        }
        int i13 = i10;
        int i14 = i13;
        StringBuilder sb2 = null;
        net.time4j.engine.w wVar = null;
        boolean z10 = false;
        boolean z11 = false;
        while (i13 < i11) {
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < '0' || cCharAt2 > c10) {
                if (cCharAt2 == ',' || cCharAt2 == '.') {
                    StringBuilder sb3 = sb2;
                    net.time4j.engine.w wVar2 = wVar;
                    if (sb3 == null || i12 != 1) {
                        throw new ParseException("Decimal separator misplaced: ".concat(str), i13);
                    }
                    long jI0 = i0(str, sb3.toString(), i14);
                    j jVar = j.SECONDS;
                    o(jVar, wVar2, jI0, str, i13, list);
                    wVar = jVar;
                    z10 = true;
                    z11 = true;
                } else {
                    if (z10) {
                        throw new ParseException("Unexpected char '" + cCharAt2 + "' found: " + str, i13);
                    }
                    if (!z11) {
                        StringBuilder sb4 = sb2;
                        net.time4j.engine.w wVar3 = wVar;
                        long jI02 = i0(str, sb4 == null ? String.valueOf(cCharAt2) : sb4.toString(), i14);
                        wVarO0 = i12 == 1 ? o0(cCharAt2, str, i13) : i12 == 2 ? q0(cCharAt2, str, i13) : l0(cCharAt2, str, i13);
                        o(wVarO0, wVar3, jI02, str, i13, list);
                    } else {
                        if (cCharAt2 != 'S') {
                            throw new ParseException("Second symbol expected: ".concat(str), i13);
                        }
                        if (sb2 == null) {
                            throw new ParseException("Decimal separator misplaced: ".concat(str), i13 - 1);
                        }
                        if (sb2.length() > 9) {
                            sb2.delete(9, sb2.length());
                        }
                        for (int length = sb2.length(); length < 9; length++) {
                            sb2.append('0');
                        }
                        long jI03 = i0(str, sb2.toString(), i14);
                        wVarO0 = j.NANOS;
                        o(wVarO0, wVar, jI03, str, i13, list2);
                    }
                    wVar = wVarO0;
                    z10 = true;
                }
                sb2 = null;
            } else {
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                    i14 = i13;
                    z10 = false;
                }
                sb2.append(cCharAt2);
            }
            i13++;
            list2 = list;
            c10 = '9';
        }
        if (z10) {
            return false;
        }
        throw new ParseException("Unit symbol expected: ".concat(str), i11);
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    private static <U extends net.time4j.engine.w> void h0(String str, int i10, int i11, boolean z10, List<n0.a<U>> list) throws ParseException {
        long jE;
        long jE2;
        z = true;
        boolean z11 = true;
        if (z10) {
            int i12 = i10 + 4;
            ?? r10 = (i12 >= i11 || str.charAt(i12) != '-') ? 0 : 1;
            if (r10 == 0 ? i10 + 7 != i11 : i10 + 8 != i11) {
                z11 = false;
            }
            p pVarO = G(r10, z11).o(str, i10);
            net.time4j.h hVar = net.time4j.h.YEARS;
            long jE3 = pVarO.e(hVar);
            if (z11) {
                jE2 = pVarO.e(net.time4j.h.DAYS);
                jE = 0;
            } else {
                jE = pVarO.e(net.time4j.h.MONTHS);
                long jE4 = pVarO.e(net.time4j.h.DAYS);
                if (jE > 12) {
                    throw new ParseException("ISO-8601 prohibits months-part > 12: ".concat(str), i12 + r10);
                }
                if (jE4 > 30) {
                    throw new ParseException("ISO-8601 prohibits days-part > 30: ".concat(str), i10 + 6 + (r10 == 0 ? 0 : 2));
                }
                jE2 = jE4;
            }
            if (jE3 > 0) {
                list.add(n0.a.c(jE3, hVar));
            }
            if (jE > 0) {
                list.add(n0.a.c(jE, net.time4j.h.MONTHS));
            }
            if (jE2 > 0) {
                list.add(n0.a.c(jE2, net.time4j.h.DAYS));
                return;
            }
            return;
        }
        int i13 = i10 + 2;
        ?? r52 = (i13 >= i11 || str.charAt(i13) != ':') ? 0 : 1;
        p pVarO2 = H(r52).o(str, i10);
        j jVar = j.HOURS;
        long jE5 = pVarO2.e(jVar);
        if (jE5 > 0) {
            if (jE5 > 24) {
                throw new ParseException("ISO-8601 prohibits hours-part > 24: ".concat(str), i10);
            }
            list.add(n0.a.c(jE5, jVar));
        }
        j jVar2 = j.MINUTES;
        long jE6 = pVarO2.e(jVar2);
        if (jE6 > 0) {
            if (jE6 > 60) {
                throw new ParseException("ISO-8601 prohibits minutes-part > 60: ".concat(str), i13 + r52);
            }
            list.add(n0.a.c(jE6, jVar2));
        }
        j jVar3 = j.SECONDS;
        long jE7 = pVarO2.e(jVar3);
        if (jE7 > 0) {
            if (jE7 > 60) {
                throw new ParseException("ISO-8601 prohibits seconds-part > 60: ".concat(str), i10 + 4 + (r52 == 0 ? 0 : 2));
            }
            list.add(n0.a.c(jE7, jVar3));
        }
        j jVar4 = j.NANOS;
        long jE8 = pVarO2.e(jVar4);
        if (jE8 > 0) {
            list.add(n0.a.c(jE8, jVar4));
        }
    }

    private static long i0(String str, String str2, int i10) throws ParseException {
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException e10) {
            ParseException parseException = new ParseException(str, i10);
            parseException.initCause(e10);
            throw parseException;
        }
    }

    public static p<net.time4j.h> j0(String str) throws ParseException {
        return n0(str, net.time4j.h.class);
    }

    public static p<j> k0(String str) throws ParseException {
        return n0(str, j.class);
    }

    private static net.time4j.h l0(char c10, String str, int i10) throws ParseException {
        if (c10 == 'I') {
            return net.time4j.h.MILLENNIA;
        }
        if (c10 == 'M') {
            return net.time4j.h.MONTHS;
        }
        if (c10 == 'Q') {
            return net.time4j.h.QUARTERS;
        }
        if (c10 == 'W') {
            return net.time4j.h.WEEKS;
        }
        if (c10 == 'Y') {
            return net.time4j.h.YEARS;
        }
        switch (c10) {
            case 'C':
                return net.time4j.h.CENTURIES;
            case org.objectweb.asm.d0.f117360p /* 68 */:
                return net.time4j.h.DAYS;
            case org.objectweb.asm.d0.f117361q /* 69 */:
                return net.time4j.h.DECADES;
            default:
                throw new ParseException("Symbol '" + c10 + "' not supported: " + str, i10);
        }
    }

    public static p<z> m0(String str) throws ParseException {
        return n0(str, z.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <U extends z> p<U> n0(String str, Class<U> cls) throws ParseException {
        boolean zG0;
        int i10 = 0;
        if (str.length() == 0) {
            throw new ParseException("Empty period string.", 0);
        }
        int i11 = str.charAt(0) == '-' ? 1 : 0;
        boolean z10 = i11;
        try {
            if (str.charAt(i11) != 'P') {
                throw new ParseException("Format symbol 'P' expected: ".concat(str), i11);
            }
            int i12 = i11 + 1;
            ArrayList arrayList = new ArrayList();
            int iIndexOf = str.indexOf(84, i12);
            boolean z11 = iIndexOf == -1;
            int i13 = cls == net.time4j.h.class ? 0 : cls == j.class ? 1 : cls == x.class ? 2 : -1;
            if (!z11) {
                if (iIndexOf <= i12) {
                    zG0 = false;
                } else {
                    if (i13 == 1) {
                        throw new ParseException("Unexpected date component found: ".concat(str), i12);
                    }
                    zG0 = g0(str.substring(0, iIndexOf), i12, iIndexOf, 0, arrayList);
                }
                if (cls == net.time4j.h.class) {
                    throw new ParseException("Unexpected time component found: ".concat(str), iIndexOf);
                }
                if (zG0) {
                    h0(str, iIndexOf + 1, str.length(), false, arrayList);
                } else {
                    g0(str, iIndexOf + 1, str.length(), 1, arrayList);
                }
            } else {
                if (i13 == 1) {
                    throw new ParseException("Format symbol 'T' expected: ".concat(str), i12);
                }
                int length = str.length();
                if (i13 != -1) {
                    i10 = i13;
                }
                g0(str, i12, length, i10, arrayList);
            }
            return new p<>(arrayList, z10);
        } catch (IndexOutOfBoundsException e10) {
            ParseException parseException = new ParseException("Unexpected termination of period string: ".concat(str), i11);
            parseException.initCause(e10);
            throw parseException;
        }
    }

    private static <U extends net.time4j.engine.w> net.time4j.engine.w o(net.time4j.engine.w wVar, net.time4j.engine.w wVar2, long j10, String str, int i10, List<n0.a<U>> list) throws ParseException {
        if (wVar2 == null || Double.compare(wVar.getLength(), wVar2.getLength()) < 0) {
            if (j10 != 0) {
                list.add(n0.a.c(j10, wVar));
            }
            return wVar;
        }
        if (Double.compare(wVar.getLength(), wVar2.getLength()) == 0) {
            throw new ParseException(q2.a("Duplicate unit items: ", str), i10);
        }
        throw new ParseException(q2.a("Wrong order of unit items: ", str), i10);
    }

    private static j o0(char c10, String str, int i10) throws ParseException {
        if (c10 == 'H') {
            return j.HOURS;
        }
        if (c10 == 'M') {
            return j.MINUTES;
        }
        if (c10 == 'S') {
            return j.SECONDS;
        }
        throw new ParseException("Symbol '" + c10 + "' not supported: " + str, i10);
    }

    public static net.time4j.engine.f0<z> p(int i10) {
        return new c(i10, j.HOURS);
    }

    public static p<x> p0(String str) throws ParseException {
        return n0(str, x.class);
    }

    public static net.time4j.engine.f0<z> q() {
        return new c(false);
    }

    private static x q0(char c10, String str, int i10) throws ParseException {
        if (c10 == 'D') {
            return net.time4j.h.DAYS;
        }
        if (c10 == 'W') {
            return net.time4j.h.WEEKS;
        }
        if (c10 == 'Y') {
            return net.time4j.h.f();
        }
        throw new ParseException("Symbol '" + c10 + "' not supported: " + str, i10);
    }

    public static net.time4j.engine.f0<z> r() {
        return new c(true);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    public static net.time4j.engine.f0<z> s(int i10) {
        return new c(i10, j.MINUTES);
    }

    public static net.time4j.engine.f0<z> t(int i10) {
        return new c(i10, j.SECONDS);
    }

    private static <U extends z> n0.a<U> t0(long j10, U u10) {
        long jI;
        j jVar;
        if (u10.equals(j.MILLIS)) {
            jI = net.time4j.base.c.i(j10, 1000000L);
            jVar = j.NANOS;
        } else {
            if (!u10.equals(j.MICROS)) {
                return null;
            }
            jI = net.time4j.base.c.i(j10, 1000L);
            jVar = j.NANOS;
        }
        return n0.a.c(jI, jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T u(Object obj) {
        return obj;
    }

    private static <U extends z> boolean u0(net.time4j.engine.n0<? extends U> n0Var, long[] jArr) {
        boolean z10;
        long j10;
        long jF;
        long jF2;
        boolean z11 = false;
        long jF3 = jArr[0];
        long jF4 = jArr[1];
        char c10 = 2;
        long j11 = jArr[2];
        long jF5 = jArr[3];
        for (n0.a<? extends U> aVar : n0Var.f()) {
            U uB = aVar.b();
            long jA = aVar.a();
            if (n0Var.d()) {
                jA = net.time4j.base.c.k(jA);
            }
            char c11 = c10;
            long j12 = j11;
            long j13 = jA;
            if (uB instanceof net.time4j.h) {
                net.time4j.h hVar = (net.time4j.h) net.time4j.h.class.cast(uB);
                switch (b.f114194a[hVar.ordinal()]) {
                    case 1:
                        jF3 = net.time4j.base.c.f(jF3, net.time4j.base.c.i(j13, 12000L));
                        break;
                    case 2:
                        jF3 = net.time4j.base.c.f(jF3, net.time4j.base.c.i(j13, 1200L));
                        break;
                    case 3:
                        jF3 = net.time4j.base.c.f(jF3, net.time4j.base.c.i(j13, 120L));
                        break;
                    case 4:
                        jF3 = net.time4j.base.c.f(jF3, net.time4j.base.c.i(j13, 12L));
                        break;
                    case 5:
                        jF3 = net.time4j.base.c.f(jF3, net.time4j.base.c.i(j13, 3L));
                        break;
                    case 6:
                        jF3 = net.time4j.base.c.f(jF3, j13);
                        break;
                    case 7:
                        jF4 = net.time4j.base.c.f(jF4, net.time4j.base.c.i(j13, 7L));
                        break;
                    case 8:
                        jF4 = net.time4j.base.c.f(jF4, j13);
                        break;
                    default:
                        throw new UnsupportedOperationException(hVar.name());
                }
                z10 = z11;
            } else {
                if (!(uB instanceof j)) {
                    return z11;
                }
                j jVar = (j) j.class.cast(uB);
                switch (b.f114195b[jVar.ordinal()]) {
                    case 1:
                        z10 = z11;
                        j10 = jF3;
                        jF = net.time4j.base.c.f(j12, net.time4j.base.c.i(j13, 3600L));
                        j12 = jF;
                        jF3 = j10;
                        break;
                    case 2:
                        z10 = z11;
                        j10 = jF3;
                        jF = net.time4j.base.c.f(j12, net.time4j.base.c.i(j13, 60L));
                        j12 = jF;
                        jF3 = j10;
                        break;
                    case 3:
                        j10 = jF3;
                        jF2 = net.time4j.base.c.f(j12, j13);
                        z10 = z11;
                        jF = jF2;
                        j12 = jF;
                        jF3 = j10;
                        break;
                    case 4:
                        jF5 = net.time4j.base.c.f(jF5, net.time4j.base.c.i(j13, 1000000L));
                        z10 = z11;
                        jF2 = j12;
                        j10 = jF3;
                        jF = jF2;
                        j12 = jF;
                        jF3 = j10;
                        break;
                    case 5:
                        jF5 = net.time4j.base.c.f(jF5, net.time4j.base.c.i(j13, 1000L));
                        z10 = z11;
                        jF2 = j12;
                        j10 = jF3;
                        jF = jF2;
                        j12 = jF;
                        jF3 = j10;
                        break;
                    case 6:
                        jF5 = net.time4j.base.c.f(jF5, j13);
                        z10 = z11;
                        jF2 = j12;
                        j10 = jF3;
                        jF = jF2;
                        j12 = jF;
                        jF3 = j10;
                        break;
                    default:
                        throw new UnsupportedOperationException(jVar.name());
                }
            }
            z11 = z10;
            c10 = c11;
            j11 = j12;
        }
        long j14 = jF3;
        char c12 = c10;
        long jF6 = j11;
        boolean z12 = z11;
        if (jF5 != 0) {
            jF5 = net.time4j.base.c.f(net.time4j.base.c.f(jF5, net.time4j.base.c.i(jF4, 86400000000000L)), net.time4j.base.c.i(jF6, 1000000000L));
            jF4 = 0;
            jF6 = 0;
        } else if (jF6 != 0) {
            jF6 = net.time4j.base.c.f(jF6, net.time4j.base.c.i(jF4, 86400L));
            jF4 = 0;
        }
        jArr[z12 ? 1 : 0] = j14;
        jArr[1] = jF4;
        jArr[c12] = jF6;
        jArr[3] = jF5;
        return true;
    }

    public static <U extends z, T extends net.time4j.engine.m0<U, T>> Comparator<p<? extends U>> v(T t10) {
        return new f(t10, null);
    }

    public static Comparator<p<j>> w() {
        return new a();
    }

    private Object writeReplace() {
        return new SPX(this, 6);
    }

    public static p<z> x(p<net.time4j.h> pVar, p<j> pVar2) {
        return f114172g.s0(pVar).s0(pVar2);
    }

    private static <U extends z> p<U> z(net.time4j.engine.n0<U> n0Var) {
        return n0Var instanceof p ? (p) n0Var : f114172g.s0(n0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String z0(int i10) {
        boolean z10;
        if (i10 == 1 && this.f114193c) {
            throw new ChronoException("Negative sign not allowed in ISO-8601.");
        }
        if (isEmpty()) {
            return "PT0S";
        }
        boolean z11 = i10 == 2;
        StringBuilder sb2 = new StringBuilder();
        if (this.f114193c) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
        }
        sb2.append('P');
        int size = this.f114192b.size();
        long jI = 0;
        int i11 = 0;
        long j10 = 0;
        boolean z12 = false;
        long j11 = 0;
        boolean z13 = false;
        while (i11 < size) {
            n0.a<U> aVar = this.f114192b.get(i11);
            U uB = aVar.b();
            if (!z12 && !uB.o()) {
                sb2.append('T');
                z12 = true;
            }
            boolean z14 = z11;
            long jA = aVar.a();
            int i12 = i11;
            char cL = uB.l();
            long j12 = j10;
            if (uB == f1.f113519a) {
                z13 = true;
            }
            if (cL <= '0' || cL > '9') {
                if (cL == 'S') {
                    j11 = jA;
                } else if ((z14 || i10 == 1) && cL != 'H') {
                    if (cL == 'I') {
                        sb2.append(net.time4j.base.c.i(jA, 1000L));
                    } else if (cL == 'M') {
                        sb2.append(jA);
                        if (cL == 0) {
                            sb2.append('{');
                            sb2.append(uB);
                            sb2.append('}');
                        } else {
                            sb2.append(cL);
                        }
                    } else {
                        if (cL == 'Q') {
                            sb2.append(net.time4j.base.c.i(jA, 3L));
                            cL = 'M';
                        } else if (cL == 'W') {
                            if (size != 1) {
                                jI = net.time4j.base.c.i(jA, 7L);
                                if (!contains(net.time4j.h.DAYS)) {
                                    sb2.append(jI);
                                    jI = 0;
                                }
                            } else if (z14) {
                                sb2.append(net.time4j.base.c.i(jA, 7L));
                            } else {
                                sb2.append(jA);
                            }
                            cL = 'D';
                        } else if (cL != 'Y') {
                            switch (cL) {
                                case 'C':
                                    sb2.append(net.time4j.base.c.i(jA, 100L));
                                    break;
                                case org.objectweb.asm.d0.f117360p /* 68 */:
                                    if (jI != 0) {
                                        jA = net.time4j.base.c.f(jA, jI);
                                        jI = 0;
                                    }
                                    sb2.append(jA);
                                    break;
                                case org.objectweb.asm.d0.f117361q /* 69 */:
                                    sb2.append(net.time4j.base.c.i(jA, 10L));
                                    break;
                                default:
                                    StringBuilder sbA = androidx.appcompat.view.g.a("Special units cannot be output in ", z14 ? "XML" : "ISO", "-mode: ");
                                    sbA.append(z0(0));
                                    throw new ChronoException(sbA.toString());
                            }
                        }
                        if (cL == 0) {
                        }
                    }
                    cL = 'Y';
                    if (cL == 0) {
                    }
                }
                j10 = j12;
            } else {
                j10 = jA;
            }
            i11 = i12 + 1;
            z11 = z14;
        }
        boolean z15 = z11;
        long j13 = j10;
        if (j13 != 0) {
            sb2.append(net.time4j.base.c.f(j11, j13 / 1000000000));
            sb2.append(z15 ? org.apache.commons.io.j.f116242a : f114169d);
            String strValueOf = String.valueOf(j13 % 1000000000);
            int length = 9 - strValueOf.length();
            for (int i13 = 0; i13 < length; i13++) {
                sb2.append('0');
            }
            sb2.append(strValueOf);
            sb2.append('S');
        } else if (j11 != 0) {
            sb2.append(j11);
            sb2.append('S');
        }
        if (z13) {
            boolean z16 = !z12;
            if (z12) {
                z10 = z16;
                if (!z10) {
                }
            } else {
                int size2 = this.f114192b.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    U uB2 = this.f114192b.get(i14).b();
                    if (uB2 != f1.f113519a && uB2 != net.time4j.h.WEEKS && uB2 != net.time4j.h.DAYS) {
                        z10 = false;
                        if (!z10) {
                            int iIndexOf = sb2.indexOf("Y");
                            sb2.replace(iIndexOf, iIndexOf + 1, "{WEEK_BASED_YEARS}");
                        }
                    }
                }
                z10 = z16;
                if (!z10) {
                }
            }
        }
        return sb2.toString();
    }

    public String A0() {
        return z0(1);
    }

    public String B0() {
        return z0(2);
    }

    public p<U> C0(U u10) {
        if (isEmpty()) {
            return f114172g;
        }
        double length = u10.getLength();
        ArrayList arrayList = new ArrayList();
        for (n0.a<U> aVar : this.f114192b) {
            if (Double.compare(aVar.b().getLength(), length) < 0) {
                break;
            }
            arrayList.add(aVar);
        }
        return arrayList.isEmpty() ? f114172g : new p<>(arrayList, this.f114193c);
    }

    public List<p<U>> D0(net.time4j.engine.n0<? extends U> n0Var) {
        p pVarW = W(this, n0Var);
        if (pVarW != null) {
            return Collections.singletonList(pVarW);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        arrayList.add(f114172g.s0(n0Var));
        return Collections.unmodifiableList(arrayList);
    }

    public p<U> E0(long j10, U u10) {
        if (j10 < 0) {
            j10 = net.time4j.base.c.k(j10);
        }
        n0.a aVarT0 = t0(j10, u10);
        if (aVarT0 != null) {
            j10 = aVarT0.a();
            u10 = (U) aVarT0.b();
        }
        return r0(net.time4j.base.c.m(net.time4j.base.c.i(j10, j10 < 0 ? -1L : 1L), net.time4j.base.c.i(e(u10), this.f114193c ? -1L : 1L)), u10);
    }

    public p<U> F0(net.time4j.engine.f0<U> f0Var) {
        return z(f0Var.g(this));
    }

    @Override // net.time4j.engine.a
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public long j(z zVar) {
        if (zVar == null) {
            return 0L;
        }
        boolean zU = U(zVar);
        int size = this.f114192b.size();
        for (int i10 = 0; i10 < size; i10++) {
            n0.a<U> aVar = this.f114192b.get(i10);
            U uB = aVar.b();
            if (uB.equals(zVar)) {
                return aVar.a();
            }
            if (zU && U(uB)) {
                int iL = uB.l() - '0';
                int iL2 = zVar.l() - '0';
                int i11 = 1;
                for (int i12 = 0; i12 < Math.abs(iL - iL2); i12++) {
                    i11 *= 10;
                }
                return iL >= iL2 ? aVar.a() / ((long) i11) : aVar.a() * ((long) i11);
            }
        }
        return 0L;
    }

    public p<U> S() {
        return X(-1);
    }

    public p<U> X(int i10) {
        if (!isEmpty()) {
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 == 0) {
                    return f114172g;
                }
                if (i10 == -1) {
                    return new p<>((p) this, true);
                }
                ArrayList arrayList = new ArrayList(this.f114192b.size());
                int iAbs = Math.abs(i10);
                int size = this.f114192b.size();
                for (int i11 = 0; i11 < size; i11++) {
                    n0.a<U> aVar = this.f114192b.get(i11);
                    arrayList.add(n0.a.c(net.time4j.base.c.i(aVar.a(), iAbs), aVar.b()));
                }
                if (i10 >= 0) {
                    z10 = this.f114193c;
                } else if (this.f114193c) {
                    z10 = false;
                }
                return new p<>(arrayList, z10);
            }
        }
        return this;
    }

    @Override // net.time4j.engine.n0
    public boolean d() {
        return this.f114193c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) p.class.cast(obj);
            if (this.f114193c == pVar.f114193c && this.f114192b.equals(pVar.f114192b)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n0
    public List<n0.a<U>> f() {
        return this.f114192b;
    }

    public int hashCode() {
        int iHashCode = this.f114192b.hashCode();
        if (this.f114193c) {
            return 0;
        }
        return iHashCode;
    }

    @Override // net.time4j.engine.a
    public net.time4j.engine.a k() {
        return X(-1);
    }

    public p<U> l() {
        return this.f114193c ? X(-1) : this;
    }

    public p<U> r0(long j10, U u10) {
        long jA;
        boolean z10;
        z zVar;
        if (u10 == null) {
            throw new NullPointerException("Missing chronological unit.");
        }
        if (j10 == 0) {
            return this;
        }
        if (j10 < 0) {
            jA = net.time4j.base.c.k(j10);
            z10 = true;
        } else {
            jA = j10;
            z10 = false;
        }
        ArrayList arrayList = new ArrayList(this.f114192b);
        n0.a aVarT0 = t0(jA, u10);
        if (aVarT0 != null) {
            jA = aVarT0.a();
            zVar = (z) aVarT0.b();
        } else {
            zVar = u10;
        }
        if (isEmpty()) {
            if (aVarT0 == null) {
                aVarT0 = n0.a.c(jA, zVar);
            }
            arrayList.add(aVarT0);
            return new p<>(arrayList, z10);
        }
        int iJ = J(zVar, this.f114192b);
        boolean z11 = this.f114193c;
        if (iJ >= 0) {
            long jF = net.time4j.base.c.f(net.time4j.base.c.i(((n0.a) arrayList.get(iJ)).a(), this.f114193c ? -1 : 1), net.time4j.base.c.i(jA, z10 ? -1 : 1));
            if (jF == 0) {
                arrayList.remove(iJ);
            } else {
                if (this.f114192b.size() != 1) {
                    if (this.f114193c != (jF < 0)) {
                        return s0(Y(j10, u10));
                    }
                }
                if (jF < 0) {
                    jF = net.time4j.base.c.k(jF);
                }
                arrayList.set(iJ, n0.a.c(jF, zVar));
                z11 = jF < 0;
            }
        } else {
            if (z11 != z10) {
                return s0(Y(j10, u10));
            }
            arrayList.add(n0.a.c(jA, zVar));
        }
        return new p<>(arrayList, z11);
    }

    public p<U> s0(net.time4j.engine.n0<? extends U> n0Var) {
        long j10;
        long j11;
        p<U> pVarW = W(this, n0Var);
        if (pVarW != null) {
            return pVarW;
        }
        long[] jArr = {0, 0, 0, 0};
        if (u0(this, jArr) && u0(n0Var, jArr)) {
            long jK = jArr[0];
            long jK2 = jArr[1];
            long jK3 = jArr[2];
            long jK4 = jArr[3];
            if (jK4 != 0) {
                j10 = 0;
                j11 = jK4;
            } else if (jK3 != 0) {
                j10 = 0;
                j11 = jK3;
            } else {
                j10 = 0;
                j11 = jK2;
            }
            if (!L(jK, j11)) {
                boolean z10 = jK < j10 || j11 < j10;
                if (z10) {
                    jK = net.time4j.base.c.k(jK);
                    jK2 = net.time4j.base.c.k(jK2);
                    jK3 = net.time4j.base.c.k(jK3);
                    jK4 = net.time4j.base.c.k(jK4);
                }
                long j12 = jK / 12;
                long j13 = jK % 12;
                if (jK4 != j10) {
                    j10 = jK4 % 1000000000;
                    jK3 = jK4 / 1000000000;
                }
                long j14 = jK3 / 3600;
                long j15 = jK3 % 3600;
                HashMap map = new HashMap();
                map.put(net.time4j.h.YEARS, Long.valueOf(j12));
                map.put(net.time4j.h.MONTHS, Long.valueOf(j13));
                map.put(net.time4j.h.DAYS, Long.valueOf(jK2));
                map.put(j.HOURS, Long.valueOf(j14));
                map.put(j.MINUTES, Long.valueOf(j15 / 60));
                map.put(j.SECONDS, Long.valueOf(j15 % 60));
                map.put(j.NANOS, Long.valueOf(j10));
                return B(map, z10);
            }
        }
        throw new IllegalStateException("Mixed signs in result time span not allowed: " + this + " PLUS " + n0Var);
    }

    @Override // net.time4j.engine.a
    public String toString() {
        return z0(0);
    }

    public p<net.time4j.h> v0() {
        if (isEmpty()) {
            return f114172g;
        }
        ArrayList arrayList = new ArrayList();
        for (n0.a<U> aVar : this.f114192b) {
            if (aVar.b() instanceof net.time4j.h) {
                arrayList.add(n0.a.c(aVar.a(), net.time4j.h.class.cast(aVar.b())));
            }
        }
        return arrayList.isEmpty() ? f114172g : new p<>(arrayList, this.f114193c);
    }

    public p<j> x0() {
        if (isEmpty()) {
            return f114172g;
        }
        ArrayList arrayList = new ArrayList();
        for (n0.a<U> aVar : this.f114192b) {
            if (aVar.b() instanceof j) {
                arrayList.add(n0.a.c(aVar.a(), j.class.cast(aVar.b())));
            }
        }
        return arrayList.isEmpty() ? f114172g : new p<>(arrayList, this.f114193c);
    }

    @Override // net.time4j.engine.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public boolean h(z zVar) {
        if (zVar == null) {
            return false;
        }
        boolean zU = U(zVar);
        int size = this.f114192b.size();
        for (int i10 = 0; i10 < size; i10++) {
            n0.a<U> aVar = this.f114192b.get(i10);
            U uB = aVar.b();
            if (uB.equals(zVar) || (zU && U(uB))) {
                return aVar.a() > 0;
            }
        }
    }

    public p<j> y0() {
        if (isEmpty()) {
            return f114172g;
        }
        ArrayList arrayList = new ArrayList();
        long jI = 0;
        for (n0.a<U> aVar : this.f114192b) {
            if (aVar.b() instanceof j) {
                arrayList.add(n0.a.c(aVar.a(), j.class.cast(aVar.b())));
            } else if (aVar.b().equals(net.time4j.h.DAYS)) {
                jI = net.time4j.base.c.i(aVar.a(), 24L);
            }
        }
        if (jI != 0) {
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    arrayList.add(n0.a.c(jI, j.HOURS));
                    break;
                }
                n0.a aVar2 = (n0.a) arrayList.get(i10);
                Object objB = aVar2.b();
                j jVar = j.HOURS;
                if (objB == jVar) {
                    arrayList.set(i10, n0.a.c(net.time4j.base.c.f(aVar2.a(), jI), jVar));
                    break;
                }
                i10++;
            }
        } else if (arrayList.isEmpty()) {
            return f114172g;
        }
        return new p<>(arrayList, this.f114193c);
    }

    /* JADX INFO: compiled from: Duration.java */
    private static class c implements net.time4j.engine.f0<z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f114196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f114197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final j f114198c;

        c(boolean z10) {
            this.f114196a = z10;
            this.f114197b = 1;
            this.f114198c = null;
        }

        private static z a(double d10) {
            for (z zVar : Arrays.asList(net.time4j.h.YEARS, net.time4j.h.MONTHS, net.time4j.h.DAYS, j.HOURS, j.MINUTES)) {
                if (d10 >= zVar.getLength()) {
                    return zVar;
                }
            }
            return j.SECONDS;
        }

        private static int c(double d10) {
            if (d10 < -2.147483648E9d || d10 > 2.147483647E9d) {
                throw new ArithmeticException(androidx.compose.ui.graphics.colorspace.k0.a("Out of range: ", d10));
            }
            return (int) d10;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
        @Override // net.time4j.engine.f0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public p<z> g(net.time4j.engine.n0<? extends z> n0Var) {
            int iC;
            int i10;
            int i11;
            int size = n0Var.f().size();
            double length = 0.0d;
            boolean z10 = true;
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                n0.a<? extends z> aVar = n0Var.f().get(i13);
                length += aVar.b().getLength() * aVar.a();
                if (aVar.a() > 0) {
                    z10 = false;
                }
            }
            if (z10) {
                return p.f0();
            }
            net.time4j.engine.w wVarA = this.f114198c;
            if (wVarA == null) {
                wVarA = a(length);
            }
            double length2 = wVarA.getLength() * ((double) this.f114197b);
            int iFloor = (int) Math.floor(length2);
            double dB = net.time4j.base.c.b((long) ((length2 / 2.0d) + length), iFloor) * ((long) iFloor);
            net.time4j.h hVar = net.time4j.h.YEARS;
            int iC2 = c(dB / hVar.getLength());
            double length3 = (long) (dB - (hVar.getLength() * ((double) iC2)));
            net.time4j.h hVar2 = net.time4j.h.MONTHS;
            int iC3 = c(length3 / hVar2.getLength());
            double length4 = (long) (length3 - (hVar2.getLength() * ((double) iC3)));
            net.time4j.h hVar3 = net.time4j.h.WEEKS;
            int iC4 = c(length4 / hVar3.getLength());
            double length5 = (long) (length4 - (hVar3.getLength() * ((double) iC4)));
            net.time4j.h hVar4 = net.time4j.h.DAYS;
            int iC5 = c(length5 / hVar4.getLength());
            double length6 = (long) (length5 - (hVar4.getLength() * ((double) iC5)));
            j jVar = j.HOURS;
            int iC6 = c(length6 / jVar.getLength());
            if (jVar.equals(this.f114198c)) {
                int i14 = this.f114197b;
                iC6 = (iC6 / i14) * i14;
                i10 = 0;
                iC = 0;
            } else {
                double length7 = (long) (length6 - (jVar.getLength() * ((double) iC6)));
                j jVar2 = j.MINUTES;
                iC = c(length7 / jVar2.getLength());
                if (jVar2.equals(this.f114198c)) {
                    int i15 = this.f114197b;
                    iC = (iC / i15) * i15;
                    i10 = 0;
                } else {
                    int iC7 = c(((long) (length7 - (jVar2.getLength() * ((double) iC)))) / j.SECONDS.getLength());
                    int i16 = this.f114197b;
                    i10 = (iC7 / i16) * i16;
                }
            }
            int i17 = (iC4 * 7) + iC5;
            if (this.f114198c == null) {
                if (iC2 > 0) {
                    i10 = 0;
                    iC3 = 0;
                    i17 = 0;
                } else if (iC3 > 0) {
                    i10 = 0;
                    i17 = 0;
                } else {
                    if (i17 > 0) {
                        if (i17 < 7 || !this.f114196a) {
                            i11 = 0;
                        } else {
                            i11 = (int) ((((double) i17) + 3.5d) / 7.0d);
                            i17 = 0;
                        }
                        iC6 = 0;
                        iC = 0;
                        i12 = i11;
                        i10 = 0;
                    } else if (iC6 > 0) {
                        i10 = 0;
                        iC = 0;
                    } else if (iC > 0) {
                        i10 = 0;
                    }
                    if (i12 > 0) {
                        return p.Y(n0Var.d() ? -i12 : i12, hVar3);
                    }
                }
                iC6 = i17;
                iC = iC6;
                if (i12 > 0) {
                }
            }
            d dVarE0 = p.e0();
            dVarE0.o(iC2);
            dVarE0.i(iC3);
            dVarE0.b(i17);
            dVarE0.c(iC6);
            dVarE0.h(iC);
            dVarE0.l(i10);
            p<z> pVarA = dVarE0.a();
            return n0Var.d() ? pVarA.X(-1) : pVarA;
        }

        c(int i10, j jVar) {
            if (i10 >= 1) {
                if (jVar.compareTo(j.SECONDS) <= 0) {
                    this.f114196a = false;
                    this.f114197b = i10;
                    this.f114198c = jVar;
                    return;
                }
                throw new IllegalArgumentException("Unsupported unit.");
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Step width is not positive: ", i10));
        }
    }

    p(List<n0.a<U>> list, boolean z10) {
        boolean zIsEmpty = list.isEmpty();
        if (zIsEmpty) {
            this.f114192b = Collections.EMPTY_LIST;
        } else {
            Collections.sort(list, f114179n);
            this.f114192b = Collections.unmodifiableList(list);
        }
        this.f114193c = !zIsEmpty && z10;
    }

    private p(p<U> pVar, boolean z10) {
        this.f114192b = pVar.f114192b;
        boolean z11 = pVar.f114193c;
        this.f114193c = z10 ? !z11 : z11;
    }
}