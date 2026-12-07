package net.time4j;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;

/* JADX INFO: compiled from: Moment.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("iso8601")
public final class d0 extends net.time4j.engine.m0<TimeUnit, d0> implements net.time4j.scale.g, net.time4j.engine.i0<net.time4j.scale.g> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f113406c = 252892809;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f113407d = 63072000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f113408e = 315964800;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f113409f = 441763200;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f113410g = 1000000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f113411h = 1000000000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f113412i = 1073741824;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f113413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f113414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final d0 f113415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final d0 f113416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final d0 f113417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Set<net.time4j.engine.q<?>> f113418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<net.time4j.engine.q<?>, Integer> f113419p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map<TimeUnit, Double> f113420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final net.time4j.engine.j0<TimeUnit, d0> f113421r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d0 f113422s;
    private static final long serialVersionUID = -3192884724477742274L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final net.time4j.engine.q<Long> f113423t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final net.time4j.engine.q<Integer> f113424u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final net.time4j.engine.q<TimeUnit> f113425v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final net.time4j.engine.v<d0> f113426w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient long f113427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f113428b;

    /* JADX INFO: compiled from: Moment.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f113430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f113431c;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f113431c = iArr;
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113431c[TimeUnit.HOURS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113431c[TimeUnit.MINUTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113431c[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113431c[TimeUnit.MILLISECONDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113431c[TimeUnit.MICROSECONDS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f113431c[TimeUnit.NANOSECONDS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[u0.values().length];
            f113430b = iArr2;
            try {
                iArr2[u0.SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f113430b[u0.NANOSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[net.time4j.scale.f.values().length];
            f113429a = iArr3;
            try {
                iArr3[net.time4j.scale.f.POSIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f113429a[net.time4j.scale.f.UTC.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f113429a[net.time4j.scale.f.TAI.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f113429a[net.time4j.scale.f.GPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f113429a[net.time4j.scale.f.TT.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f113429a[net.time4j.scale.f.UT.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* JADX INFO: compiled from: Moment.java */
    private static class b implements net.time4j.engine.k0<d0> {
        private b() {
        }

        private static boolean h(d0 d0Var) {
            return d0Var.f113427a > d0.f113407d && net.time4j.scale.d.v0().U0();
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d0 d0Var, d0 d0Var2) {
            return d0Var.L(d0Var2);
        }

        @Override // net.time4j.engine.k0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d0 r0(d0 d0Var) {
            try {
                return h(d0Var) ? d0Var.V0(1L, u0.NANOSECONDS) : d0Var.Q(1L, TimeUnit.NANOSECONDS);
            } catch (ArithmeticException unused) {
                return null;
            }
        }

        @Override // net.time4j.engine.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public d0 A0(d0 d0Var) {
            try {
                return h(d0Var) ? d0Var.d1(1L, u0.NANOSECONDS) : d0Var.S(1L, TimeUnit.NANOSECONDS);
            } catch (ArithmeticException unused) {
                return null;
            }
        }

        @Override // net.time4j.engine.k0
        public boolean o() {
            return false;
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: Moment.java */
    private enum c implements net.time4j.engine.q<Integer>, net.time4j.engine.a0<d0, Integer> {
        FRACTION;

        public net.time4j.engine.q<?> A(d0 d0Var) {
            return null;
        }

        public Integer C() {
            return 999999999;
        }

        public Integer D() {
            return 0;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
            return ((Integer) pVar.v(this)).compareTo((Integer) pVar2.v(this));
        }

        public Integer H(d0 d0Var) {
            return 999999999;
        }

        public Integer K(d0 d0Var) {
            return 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Integer p(d0 d0Var) {
            return Integer.valueOf(d0Var.a());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public boolean l(d0 d0Var, Integer num) {
            int iIntValue;
            return num != null && (iIntValue = num.intValue()) >= 0 && iIntValue < 1000000000;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public d0 o(d0 d0Var, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing fraction value.");
            }
            if (!net.time4j.scale.d.v0().U0()) {
                return d0.a1(d0Var.j(), num.intValue(), net.time4j.scale.f.POSIX);
            }
            net.time4j.scale.f fVar = net.time4j.scale.f.UTC;
            return d0.a1(d0Var.e(fVar), num.intValue(), fVar);
        }

        @Override // net.time4j.engine.q
        public String S(Locale locale) {
            return name();
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Integer Y0() {
            return 0;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(d0 d0Var) {
            return null;
        }

        @Override // net.time4j.engine.q
        public Class<Integer> getType() {
            return Integer.class;
        }

        @Override // net.time4j.engine.q
        public char l() {
            return (char) 0;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(d0 d0Var) {
            return null;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer u(d0 d0Var) {
            return 999999999;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(d0 d0Var) {
            return 0;
        }

        @Override // net.time4j.engine.q
        public boolean x() {
            return false;
        }

        public net.time4j.engine.q<?> y(d0 d0Var) {
            return null;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Integer y0() {
            return 999999999;
        }
    }

    /* JADX INFO: compiled from: Moment.java */
    private enum d implements net.time4j.engine.q<Long>, net.time4j.engine.a0<d0, Long> {
        POSIX_TIME;

        public net.time4j.engine.q<?> A(d0 d0Var) {
            return c.FRACTION;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Long y0() {
            return Long.valueOf(d0.f113414k);
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public Long Y0() {
            return Long.valueOf(d0.f113413j);
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: F0 */
        public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
            return ((Long) pVar.v(this)).compareTo((Long) pVar2.v(this));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public Long u(d0 d0Var) {
            return Long.valueOf(d0.f113414k);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Long v(d0 d0Var) {
            return Long.valueOf(d0.f113413j);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Long p(d0 d0Var) {
            return Long.valueOf(d0Var.j());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public boolean l(d0 d0Var, Long l10) {
            if (l10 == null) {
                return false;
            }
            long jLongValue = l10.longValue();
            return jLongValue >= d0.f113413j && jLongValue <= d0.f113414k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public d0 o(d0 d0Var, Long l10, boolean z10) {
            if (l10 != null) {
                return d0.a1(l10.longValue(), d0Var.a(), net.time4j.scale.f.POSIX);
            }
            throw new IllegalArgumentException("Missing elapsed seconds.");
        }

        @Override // net.time4j.engine.q
        public String S(Locale locale) {
            return name();
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        public net.time4j.engine.q a(d0 d0Var) {
            return c.FRACTION;
        }

        @Override // net.time4j.engine.q
        public Class<Long> getType() {
            return Long.class;
        }

        @Override // net.time4j.engine.q
        public char l() {
            return (char) 0;
        }

        @Override // net.time4j.engine.a0
        public net.time4j.engine.q r(d0 d0Var) {
            return c.FRACTION;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return false;
        }

        @Override // net.time4j.engine.q
        public boolean x() {
            return false;
        }

        public net.time4j.engine.q<?> y(d0 d0Var) {
            return c.FRACTION;
        }
    }

    /* JADX INFO: compiled from: Moment.java */
    private static class e implements net.time4j.engine.u<d0> {
        private e() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return n0.f0();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d0 k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            return d0.B0(eVar.a());
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d0 d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            net.time4j.tz.k kVarX;
            d0 d0VarQ0;
            net.time4j.scale.f fVar = (net.time4j.scale.f) dVar.b(net.time4j.format.a.f113541w, net.time4j.scale.f.UTC);
            if (rVar instanceof net.time4j.base.f) {
                return d0.B0((net.time4j.base.f) net.time4j.base.f.class.cast(rVar)).q1(fVar);
            }
            d dVar2 = d.POSIX_TIME;
            if (rVar.o(dVar2)) {
                long jLongValue = ((Long) rVar.v(dVar2)).longValue();
                c cVar = c.FRACTION;
                return d0.a1(jLongValue, rVar.o(cVar) ? ((Integer) rVar.v(cVar)).intValue() : 0, net.time4j.scale.f.POSIX).q1(fVar);
            }
            if (rVar.o(net.time4j.engine.c0.LEAP_SECOND)) {
                rVar.H(m0.B, 60);
                i = 1;
            }
            net.time4j.engine.q<?> qVarE0 = n0.f0().e0();
            n0 n0Var = rVar.o(qVarE0) ? (n0) rVar.v(qVarE0) : (n0) n0.f0().d(rVar, dVar, z10, z11);
            a aVar = null;
            if (n0Var != null) {
                if (rVar.f()) {
                    kVarX = rVar.x();
                } else {
                    net.time4j.engine.c<net.time4j.tz.k> cVar2 = net.time4j.format.a.f113522d;
                    kVarX = dVar.c(cVar2) ? (net.time4j.tz.k) dVar.a(cVar2) : null;
                }
                if (kVarX != null) {
                    net.time4j.engine.c0 c0Var = net.time4j.engine.c0.DAYLIGHT_SAVING;
                    if (rVar.o(c0Var)) {
                        d0VarQ0 = n0Var.q0(net.time4j.tz.l.c0(kVarX).h0(((net.time4j.tz.o) dVar.b(net.time4j.format.a.f113523e, net.time4j.tz.l.f114306d)).c(((Boolean) rVar.v(c0Var)).booleanValue() ? net.time4j.tz.g.EARLIER_OFFSET : net.time4j.tz.g.LATER_OFFSET)));
                    } else {
                        net.time4j.engine.c<net.time4j.tz.o> cVar3 = net.time4j.format.a.f113523e;
                        d0VarQ0 = dVar.c(cVar3) ? n0Var.q0(net.time4j.tz.l.c0(kVarX).h0((net.time4j.tz.o) dVar.a(cVar3))) : n0Var.t0(kVarX);
                    }
                } else {
                    d0VarQ0 = null;
                }
                if (d0VarQ0 != null) {
                    if (i != 0) {
                        net.time4j.tz.p pVarI = kVarX instanceof net.time4j.tz.p ? (net.time4j.tz.p) kVarX : net.time4j.tz.l.c0(kVarX).I(d0VarQ0);
                        if (pVarI.l() != 0 || pVarI.k() % 60 != 0) {
                            throw new IllegalArgumentException("Leap second is only allowed  with timezone-offset in full minutes: " + pVarI);
                        }
                        d0 d0VarD1 = d0VarQ0.D0().l() >= 1972 ? d0VarQ0.d1(1L, u0.SECONDS) : new d0(d0VarQ0.a(), d0VarQ0.j() + 1, aVar);
                        if (z10) {
                            d0VarQ0 = d0VarD1;
                        } else if (net.time4j.scale.d.v0().U0()) {
                            if (!d0VarD1.S0()) {
                                throw new IllegalArgumentException("SECOND_OF_MINUTE parsed as invalid leapsecond before " + d0VarD1);
                            }
                            d0VarQ0 = d0VarD1;
                        }
                    }
                    return d0VarQ0.q1(fVar);
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(d0 d0Var, net.time4j.engine.d dVar) {
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (!dVar.c(cVar)) {
                throw new IllegalArgumentException("Cannot print moment without timezone.");
            }
            return d0Var.s1((net.time4j.scale.f) dVar.b(net.time4j.format.a.f113541w, net.time4j.scale.f.UTC)).O0((net.time4j.tz.k) dVar.a(cVar));
        }

        @Override // net.time4j.engine.u
        public int g() {
            return l0.Y0().g();
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            net.time4j.format.e eVarB = net.time4j.format.e.b(zVar.a());
            return net.time4j.format.b.v(eVarB, eVarB, locale);
        }

        e(a aVar) {
        }
    }

    /* JADX INFO: compiled from: Moment.java */
    private static class f implements net.time4j.engine.v<d0> {
        private f() {
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(d0 d0Var) {
            net.time4j.scale.b bVarW0;
            net.time4j.scale.d dVarV0 = net.time4j.scale.d.v0();
            if (!dVarV0.U0() || (bVarW0 = dVarV0.w0(d0Var.e(net.time4j.scale.f.UTC))) == null) {
                return null;
            }
            n0 n0VarW0 = l0.d1(bVarW0.d()).W0(23, 59, 59);
            n0VarW0.getClass();
            return n0VarW0.b0(net.time4j.tz.p.f114398k).d1(bVarW0.a(), u0.SECONDS);
        }

        f(a aVar) {
        }
    }

    /* JADX INFO: compiled from: Moment.java */
    private static class h implements net.time4j.engine.a0<d0, TimeUnit> {
        private h() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(d0 d0Var) {
            return null;
        }

        public net.time4j.engine.q<?> b(d0 d0Var) {
            return null;
        }

        public net.time4j.engine.q<?> c(d0 d0Var) {
            return null;
        }

        public TimeUnit e(d0 d0Var) {
            return TimeUnit.NANOSECONDS;
        }

        public TimeUnit f(d0 d0Var) {
            return TimeUnit.DAYS;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public TimeUnit p(d0 d0Var) {
            int iA = d0Var.a();
            if (iA != 0) {
                return iA % 1000000 == 0 ? TimeUnit.MILLISECONDS : iA % 1000 == 0 ? TimeUnit.MICROSECONDS : TimeUnit.NANOSECONDS;
            }
            long j10 = d0Var.f113427a;
            return net.time4j.base.c.d(j10, 86400) == 0 ? TimeUnit.DAYS : net.time4j.base.c.d(j10, 3600) == 0 ? TimeUnit.HOURS : net.time4j.base.c.d(j10, 60) == 0 ? TimeUnit.MINUTES : TimeUnit.SECONDS;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(d0 d0Var, TimeUnit timeUnit) {
            return timeUnit != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public d0 o(d0 d0Var, TimeUnit timeUnit, boolean z10) {
            d0 d0VarA1;
            if (timeUnit == null) {
                throw new IllegalArgumentException("Missing precision.");
            }
            switch (a.f113431c[timeUnit.ordinal()]) {
                case 1:
                    return d0.a1(net.time4j.base.c.b(d0Var.f113427a, 86400) * 86400, 0, net.time4j.scale.f.POSIX);
                case 2:
                    return d0.a1(net.time4j.base.c.b(d0Var.f113427a, 3600) * 3600, 0, net.time4j.scale.f.POSIX);
                case 3:
                    return d0.a1(net.time4j.base.c.b(d0Var.f113427a, 60) * 60, 0, net.time4j.scale.f.POSIX);
                case 4:
                    d0VarA1 = d0.a1(d0Var.f113427a, 0, net.time4j.scale.f.POSIX);
                    break;
                case 5:
                    d0VarA1 = d0.a1(d0Var.f113427a, (d0Var.a() / 1000000) * 1000000, net.time4j.scale.f.POSIX);
                    break;
                case 6:
                    d0VarA1 = d0.a1(d0Var.f113427a, (d0Var.a() / 1000) * 1000, net.time4j.scale.f.POSIX);
                    break;
                case 7:
                    return d0Var;
                default:
                    throw new UnsupportedOperationException(timeUnit.name());
            }
            return (d0Var.k() && net.time4j.scale.d.v0().U0()) ? d0VarA1.d1(1L, u0.SECONDS) : d0VarA1;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(d0 d0Var) {
            return null;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ TimeUnit u(d0 d0Var) {
            e(d0Var);
            return TimeUnit.NANOSECONDS;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ TimeUnit v(d0 d0Var) {
            f(d0Var);
            return TimeUnit.DAYS;
        }

        h(a aVar) {
        }
    }

    /* JADX INFO: compiled from: Moment.java */
    private static class i implements net.time4j.engine.o0<d0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimeUnit f113436a;

        i(TimeUnit timeUnit) {
            this.f113436a = timeUnit;
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d0 b(d0 d0Var, long j10) {
            if (this.f113436a.compareTo(TimeUnit.SECONDS) >= 0) {
                return d0.a1(net.time4j.base.c.f(d0Var.j(), net.time4j.base.c.i(j10, this.f113436a.toSeconds(1L))), d0Var.a(), net.time4j.scale.f.POSIX);
            }
            long jF = net.time4j.base.c.f(d0Var.a(), net.time4j.base.c.i(j10, this.f113436a.toNanos(1L)));
            return d0.a1(net.time4j.base.c.f(d0Var.j(), net.time4j.base.c.b(jF, 1000000000)), net.time4j.base.c.d(jF, 1000000000), net.time4j.scale.f.POSIX);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(d0 d0Var, d0 d0Var2) {
            long jF;
            if (this.f113436a.compareTo(TimeUnit.SECONDS) >= 0) {
                jF = d0Var2.j() - d0Var.j();
                if (jF < 0) {
                    if (d0Var2.a() > d0Var.a()) {
                        jF++;
                    }
                } else if (jF > 0 && d0Var2.a() < d0Var.a()) {
                    jF--;
                }
            } else {
                jF = net.time4j.base.c.f(net.time4j.base.c.i(net.time4j.base.c.m(d0Var2.j(), d0Var.j()), androidx.media3.common.z.f49248k), d0Var2.a() - d0Var.a());
            }
            switch (a.f113431c[this.f113436a.ordinal()]) {
                case 1:
                    return jF / 86400;
                case 2:
                    return jF / 3600;
                case 3:
                    return jF / 60;
                case 4:
                case 7:
                    return jF;
                case 5:
                    return jF / 1000000;
                case 6:
                    return jF / 1000;
                default:
                    throw new UnsupportedOperationException(this.f113436a.name());
            }
        }
    }

    static {
        long j10 = net.time4j.base.b.j(-999999999, 1, 1);
        long j11 = net.time4j.base.b.j(999999999, 12, 31);
        net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UNIX;
        net.time4j.engine.b0 b0Var2 = net.time4j.engine.b0.MODIFIED_JULIAN_DATE;
        long jH = b0Var.h(j10, b0Var2) * 86400;
        f113413j = jH;
        long jH2 = (b0Var.h(j11, b0Var2) * 86400) + 86399;
        f113414k = jH2;
        net.time4j.scale.f fVar = net.time4j.scale.f.POSIX;
        d0 d0Var = new d0(jH, 0, fVar);
        f113415l = d0Var;
        d0 d0Var2 = new d0(jH2, 999999999, fVar);
        f113416m = d0Var2;
        f113417n = new d0(63158400L, 0, fVar);
        HashSet hashSet = new HashSet();
        hashSet.add(m0.f114118y);
        hashSet.add(m0.f114117x);
        hashSet.add(m0.f114116w);
        hashSet.add(m0.f114115v);
        hashSet.add(m0.f114114u);
        hashSet.add(m0.f114113t);
        hashSet.add(m0.f114119z);
        hashSet.add(m0.A);
        f113418o = Collections.unmodifiableSet(hashSet);
        HashMap map = new HashMap();
        map.put(m0.B, 1);
        map.put(m0.C, 1);
        map.put(m0.D, 1000);
        map.put(m0.G, 1000);
        map.put(m0.E, 1000000);
        map.put(m0.H, 1000000);
        map.put(m0.F, 1000000000);
        map.put(m0.I, 1000000000);
        f113419p = Collections.unmodifiableMap(map);
        EnumMap enumMap = new EnumMap(TimeUnit.class);
        enumMap.put(TimeUnit.DAYS, Double.valueOf(86400.0d));
        enumMap.put(TimeUnit.HOURS, Double.valueOf(3600.0d));
        enumMap.put(TimeUnit.MINUTES, Double.valueOf(60.0d));
        enumMap.put(TimeUnit.SECONDS, Double.valueOf(1.0d));
        enumMap.put(TimeUnit.MILLISECONDS, Double.valueOf(0.001d));
        enumMap.put(TimeUnit.MICROSECONDS, Double.valueOf(1.0E-6d));
        enumMap.put(TimeUnit.NANOSECONDS, Double.valueOf(1.0E-9d));
        f113420q = Collections.unmodifiableMap(enumMap);
        j0.c cVarN = j0.c.n(TimeUnit.class, d0.class, new e(), d0Var, d0Var2);
        for (TimeUnit timeUnit : TimeUnit.values()) {
            i iVar = new i(timeUnit);
            Map<TimeUnit, Double> map2 = f113420q;
            cVarN.j(timeUnit, iVar, map2.get(timeUnit).doubleValue(), map2.keySet());
        }
        d dVar = d.POSIX_TIME;
        cVarN.g(dVar, dVar, TimeUnit.SECONDS);
        c cVar = c.FRACTION;
        cVarN.g(cVar, cVar, TimeUnit.NANOSECONDS);
        net.time4j.engine.q<TimeUnit> qVar = o0.f114165e;
        cVarN.f(qVar, new h());
        cVarN.o(new b());
        f113421r = cVarN.c();
        f113422s = new d0(0L, 0, net.time4j.scale.f.POSIX);
        f113423t = dVar;
        f113424u = cVar;
        f113425v = qVar;
        f113426w = new f();
    }

    /* synthetic */ d0(int i10, long j10, a aVar) {
        this(i10, j10);
    }

    private static void A0(int i10, int i11, StringBuilder sb2) {
        int i12 = 1;
        for (int i13 = 0; i13 < i11 - 1; i13++) {
            i12 *= 10;
        }
        while (i10 < i12 && i12 >= 10) {
            sb2.append('0');
            i12 /= 10;
        }
        sb2.append(String.valueOf(i10));
    }

    public static d0 B0(net.time4j.base.f fVar) {
        if (fVar instanceof d0) {
            return (d0) d0.class.cast(fVar);
        }
        if (!(fVar instanceof net.time4j.scale.g) || !net.time4j.scale.d.v0().U0()) {
            return a1(fVar.j(), fVar.a(), net.time4j.scale.f.POSIX);
        }
        net.time4j.scale.g gVar = (net.time4j.scale.g) net.time4j.scale.g.class.cast(fVar);
        net.time4j.scale.f fVar2 = net.time4j.scale.f.UTC;
        return a1(gVar.e(fVar2), gVar.m(fVar2), fVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l0 D0() {
        return l0.C1(net.time4j.base.c.b(this.f113427a, 86400), net.time4j.engine.b0.UNIX);
    }

    private long E0() {
        if (!net.time4j.scale.d.v0().U0()) {
            return this.f113427a - f113407d;
        }
        long jE0 = net.time4j.scale.d.v0().e0(this.f113427a);
        return S0() ? jE0 + 1 : jE0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int F0(d0 d0Var) {
        int iH0 = H0(d0Var) / 60;
        if (iH0 / 60 != 23 || iH0 % 60 != 59) {
            return 59;
        }
        return net.time4j.scale.d.v0().N0(d0Var.D0()) + 59;
    }

    private double G0() {
        double dA = ((((double) a()) / 1.0E9d) + (E0() + 42.184d)) - net.time4j.scale.f.c(D0());
        return Double.compare(1.0E9d - ((dA - ((double) ((long) Math.floor(dA)))) * 1.0E9d), 1.0d) < 0 ? r0 + 1 : dA;
    }

    private static int H0(d0 d0Var) {
        return net.time4j.base.c.d(d0Var.f113427a, 86400);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m0 I0() {
        int iD = net.time4j.base.c.d(this.f113427a, 86400);
        int i10 = iD / 60;
        return m0.i1(i10 / 60, i10 % 60, iD % 60, a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n0 J0(net.time4j.tz.l lVar) {
        return n0.h0(this, lVar.I(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean R0() {
        net.time4j.scale.d dVarV0 = net.time4j.scale.d.v0();
        if (dVarV0.g1()) {
            long j10 = this.f113427a;
            if (dVarV0.f1(dVarV0.e0(j10)) > j10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S0() {
        return (this.f113428b >>> 30) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d0 X0(d0 d0Var) {
        l0 l0VarD0 = d0Var.D0();
        m0 m0VarI0 = d0Var.I0();
        return (net.time4j.scale.d.v0().N0(l0VarD0) == 1 && m0VarI0.b() == 23 && m0VarI0.c() == 59 && m0VarI0.q() == 59) ? d0Var.d1(1L, u0.SECONDS) : d0Var;
    }

    public static net.time4j.engine.v<d0> Y0() {
        return f113426w;
    }

    public static d0 Z0() {
        return w0.f114459g.a();
    }

    public static d0 a1(long j10, int i10, net.time4j.scale.f fVar) {
        return (j10 == 0 && i10 == 0 && fVar == net.time4j.scale.f.POSIX) ? f113422s : new d0(j10, i10, fVar);
    }

    public static d0 b1(long j10, net.time4j.scale.f fVar) {
        return a1(j10, 0, fVar);
    }

    public static d0 c1(String str, net.time4j.format.t<d0> tVar) {
        try {
            return tVar.j(str);
        } catch (ParseException e10) {
            throw new ChronoException(e10.getMessage(), (Throwable) e10);
        }
    }

    static d0 g1(DataInput dataInput, boolean z10, boolean z11) throws IOException {
        long j10 = dataInput.readLong();
        int i10 = z11 ? dataInput.readInt() : 0;
        if (j10 == 0) {
            if (z10) {
                throw new InvalidObjectException("UTC epoch is no leap second.");
            }
            if (i10 == 0) {
                return f113422s;
            }
        }
        if (j10 == f113413j && i10 == 0) {
            if (z10) {
                throw new InvalidObjectException("Minimum is no leap second.");
            }
            return f113415l;
        }
        if (j10 == f113414k && i10 == 999999999) {
            if (z10) {
                throw new InvalidObjectException("Maximum is no leap second.");
            }
            return f113416m;
        }
        v0(i10);
        if (z10) {
            net.time4j.scale.d dVarV0 = net.time4j.scale.d.v0();
            if (dVarV0.U0() && !dVarV0.b1(dVarV0.e0(j10) + 1)) {
                long jL = net.time4j.base.b.l(j10);
                int iH = net.time4j.base.b.h(jL);
                int i11 = (int) (255 & jL);
                StringBuilder sb2 = new StringBuilder("Not registered as leap second event: ");
                sb2.append((int) (jL >> 32));
                sb2.append("-");
                sb2.append(iH < 10 ? "0" : "");
                sb2.append(iH);
                sb2.append(i11 < 10 ? "0" : "");
                sb2.append(i11);
                sb2.append(" [Please check leap second configurations either of emitter vm or this target vm]");
                throw new InvalidObjectException(sb2.toString());
            }
            i10 |= 1073741824;
        }
        return new d0(i10, j10);
    }

    private static int k1(double d10, long j10) {
        try {
            return (int) ((d10 * 1.0E9d) - net.time4j.base.c.i(j10, androidx.media3.common.z.f49248k));
        } catch (ArithmeticException unused) {
            return (int) ((d10 - j10) * 1.0E9d);
        }
    }

    private String m1(boolean z10) {
        l0 l0VarD0 = D0();
        int iD = net.time4j.base.c.d(this.f113427a, 86400);
        int i10 = iD / 60;
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        int iM0 = net.time4j.scale.d.v0().M0(E0()) + (iD % 60);
        int iA = a();
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(l0VarD0);
        sb2.append('T');
        A0(i11, 2, sb2);
        if (z10 || (i12 | iM0 | iA) != 0) {
            sb2.append(':');
            A0(i12, 2, sb2);
            if (z10 || (iM0 | iA) != 0) {
                sb2.append(':');
                A0(iM0, 2, sb2);
                if (iA > 0) {
                    sb2.append(',');
                    A0(iA, 9, sb2);
                }
            }
        }
        sb2.append('Z');
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 q1(net.time4j.scale.f fVar) {
        if (fVar != net.time4j.scale.f.UTC) {
            if (k()) {
                throw new IllegalArgumentException("Leap seconds do not exist on continuous time scale: " + fVar);
            }
            int i10 = a.f113429a[fVar.ordinal()];
            if (i10 != 1) {
                if (i10 == 3) {
                    return new d0(net.time4j.base.c.m(this.f113427a, -378691200L), a(), fVar);
                }
                if (i10 == 4) {
                    return new d0(net.time4j.base.c.m(this.f113427a, f113408e), a(), fVar);
                }
                if (i10 == 5 || i10 == 6) {
                    return new d0(net.time4j.base.c.m(this.f113427a, f113407d), a(), fVar);
                }
                throw new UnsupportedOperationException(fVar.name());
            }
        }
        return this;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    public static <S> net.time4j.engine.x<S> s0(net.time4j.engine.y<S, d0> yVar) {
        return new net.time4j.engine.g(yVar, f113421r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 s1(net.time4j.scale.f fVar) {
        switch (a.f113429a[fVar.ordinal()]) {
            case 1:
                if (k()) {
                    return new d0(a(), this.f113427a);
                }
            case 2:
                return this;
            case 3:
                return new d0(m(fVar), net.time4j.base.c.f(e(fVar), -378691200L));
            case 4:
                return new d0(a(), net.time4j.base.c.f(e(net.time4j.scale.f.GPS), f113408e));
            case 5:
            case 6:
                return new d0(m(fVar), net.time4j.base.c.f(e(fVar), f113407d));
            default:
                throw new UnsupportedOperationException(fVar.name());
        }
    }

    public static net.time4j.engine.j0<TimeUnit, d0> t0() {
        return f113421r;
    }

    static void u0(d0 d0Var) {
        if (d0Var.f113427a < f113407d) {
            throw new UnsupportedOperationException("Cannot calculate SI-duration before 1972-01-01.");
        }
    }

    private static void v0(int i10) {
        if (i10 >= 1000000000 || i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Nanosecond out of range: ", i10));
        }
    }

    private Object writeReplace() {
        return new SPX(this, 4);
    }

    static void x0(long j10, n0 n0Var) {
        net.time4j.scale.d dVarV0 = net.time4j.scale.d.v0();
        if (!dVarV0.g1() || dVarV0.f1(dVarV0.e0(j10)) <= j10) {
            return;
        }
        throw new ChronoException("Illegal local timestamp due to negative leap second: " + n0Var);
    }

    private static void y0(long j10) {
        if (j10 > f113414k || j10 < f113413j) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("UNIX time (UT) out of supported range: ", j10));
        }
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    protected d0 C0() {
        return this;
    }

    public l1 K0() {
        return l1.h(this, net.time4j.tz.l.e0());
    }

    public l1 L0(String str) {
        return l1.h(this, net.time4j.tz.l.Z(str));
    }

    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    protected net.time4j.engine.j0<TimeUnit, d0> z() {
        return f113421r;
    }

    public l1 O0(net.time4j.tz.k kVar) {
        return l1.h(this, net.time4j.tz.l.c0(kVar));
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public boolean n(net.time4j.scale.g gVar) {
        return L(B0(gVar)) > 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public boolean h(net.time4j.scale.g gVar) {
        return L(B0(gVar)) < 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public boolean r(net.time4j.scale.g gVar) {
        return L(B0(gVar)) == 0;
    }

    public d0 V0(long j10, u0 u0Var) {
        return d1(net.time4j.base.c.k(j10), u0Var);
    }

    public d0 W0(b0<u0> b0Var) {
        return V0(b0Var.n(), u0.SECONDS).V0(b0Var.l(), u0.NANOSECONDS);
    }

    @Override // net.time4j.base.f
    public int a() {
        return this.f113428b & (-1073741825);
    }

    public d0 d1(long j10, u0 u0Var) {
        d0 d0Var;
        u0(this);
        if (j10 == 0) {
            return this;
        }
        try {
            int i10 = a.f113430b[u0Var.ordinal()];
            if (i10 == 1) {
                d0Var = net.time4j.scale.d.v0().U0() ? new d0(net.time4j.base.c.f(E0(), j10), a(), net.time4j.scale.f.UTC) : a1(net.time4j.base.c.f(this.f113427a, j10), a(), net.time4j.scale.f.POSIX);
            } else {
                if (i10 != 2) {
                    throw new UnsupportedOperationException();
                }
                long jF = net.time4j.base.c.f(a(), j10);
                int iD = net.time4j.base.c.d(jF, 1000000000);
                long jB = net.time4j.base.c.b(jF, 1000000000);
                d0Var = net.time4j.scale.d.v0().U0() ? new d0(net.time4j.base.c.f(E0(), jB), iD, net.time4j.scale.f.UTC) : a1(net.time4j.base.c.f(this.f113427a, jB), iD, net.time4j.scale.f.POSIX);
            }
            if (j10 < 0) {
                u0(d0Var);
            }
            return d0Var;
        } catch (IllegalArgumentException e10) {
            ArithmeticException arithmeticException = new ArithmeticException("Result beyond boundaries of time axis.");
            arithmeticException.initCause(e10);
            throw arithmeticException;
        }
    }

    @Override // net.time4j.scale.g
    public long e(net.time4j.scale.f fVar) {
        long jE0;
        int iK1;
        switch (a.f113429a[fVar.ordinal()]) {
            case 1:
                return this.f113427a;
            case 2:
                return E0();
            case 3:
                if (E0() < 0) {
                    double dA = (((double) a()) / 1.0E9d) + net.time4j.scale.f.c(D0()) + (this.f113427a - f113407d);
                    long jFloor = (long) Math.floor(dA);
                    if (Double.compare(1.0E9d - ((dA - jFloor) * 1.0E9d), 1.0d) < 0) {
                        jFloor++;
                        iK1 = 0;
                    } else {
                        iK1 = k1(dA, jFloor);
                    }
                    jE0 = jFloor - (-441763168);
                    if (iK1 - 184000000 < 0) {
                        jE0 = jFloor - (-441763167);
                    }
                } else {
                    jE0 = 441763210 + E0();
                }
                if (jE0 >= 0) {
                    return jE0;
                }
                throw new IllegalArgumentException("TAI not supported before 1958-01-01: " + this);
            case 4:
                long jE02 = E0();
                if (net.time4j.scale.d.v0().f1(jE02) >= f113408e) {
                    if (!net.time4j.scale.d.v0().U0()) {
                        jE02 += 9;
                    }
                    return jE02 - f113406c;
                }
                throw new IllegalArgumentException("GPS not supported before 1980-01-06: " + this);
            case 5:
                if (this.f113427a >= f113407d) {
                    long jE03 = E0();
                    return a() + 184000000 >= 1000000000 ? jE03 + 43 : 42 + jE03;
                }
                double dA2 = (((double) a()) / 1.0E9d) + net.time4j.scale.f.c(D0()) + (this.f113427a - f113407d);
                long jFloor2 = (long) Math.floor(dA2);
                return Double.compare(1.0E9d - ((dA2 - ((double) jFloor2)) * 1.0E9d), 1.0d) < 0 ? jFloor2 + 1 : jFloor2;
            case 6:
                long j10 = this.f113427a;
                return j10 < f113407d ? j10 - f113407d : (long) Math.floor(G0());
            default:
                throw new UnsupportedOperationException("Not yet implemented: " + fVar);
        }
    }

    public d0 e1(b0<u0> b0Var) {
        return d1(b0Var.n(), u0.SECONDS).d1(b0Var.l(), u0.NANOSECONDS);
    }

    @Override // net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            if (this.f113427a != d0Var.f113427a) {
                return false;
            }
            if (net.time4j.scale.d.v0().U0()) {
                return this.f113428b == d0Var.f113428b;
            }
            if (a() == d0Var.a()) {
                return true;
            }
        }
        return false;
    }

    public String f1(net.time4j.format.t<d0> tVar) {
        return tVar.b(this);
    }

    public <C extends net.time4j.engine.m<C>> u<C> h1(net.time4j.engine.k<C> kVar, String str, net.time4j.tz.k kVar2, net.time4j.engine.g0 g0Var) {
        n0 n0VarO1 = o1(kVar2);
        return u.e(n0VarO1.Q(g0Var.c(n0VarO1.i0(), kVar2), j.SECONDS).i0().h0(kVar.D(), str), n0VarO1.k0());
    }

    @Override // net.time4j.engine.m0
    public int hashCode() {
        long j10 = this.f113427a;
        return (a() * 37) + (((int) (j10 ^ (j10 >>> 32))) * 19);
    }

    public <C extends net.time4j.engine.n<?, C>> u<C> i1(net.time4j.engine.x<C> xVar, net.time4j.tz.k kVar, net.time4j.engine.g0 g0Var) {
        n0 n0VarO1 = o1(kVar);
        return u.g(n0VarO1.Q(g0Var.c(n0VarO1.i0(), kVar), j.SECONDS).i0().j0(xVar.D()), n0VarO1.k0());
    }

    @Override // net.time4j.base.f
    public long j() {
        return this.f113427a;
    }

    public n0 j1() {
        return J0(net.time4j.tz.l.e0());
    }

    @Override // net.time4j.scale.g
    public boolean k() {
        return S0() && net.time4j.scale.d.v0().U0();
    }

    public String l1(net.time4j.scale.f fVar) {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(fVar.name());
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        switch (a.f113429a[fVar.ordinal()]) {
            case 1:
                sb2.append(n0.h0(this, net.time4j.tz.p.f114398k));
                sb2.append('Z');
                break;
            case 2:
                sb2.append(m1(false));
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(n0.h0(s1(fVar), net.time4j.tz.p.f114398k));
                sb2.append('Z');
                break;
            default:
                throw new UnsupportedOperationException(fVar.name());
        }
        return sb2.toString();
    }

    @Override // net.time4j.scale.g
    public int m(net.time4j.scale.f fVar) {
        long jE0;
        int iA;
        int iK1 = 0;
        switch (a.f113429a[fVar.ordinal()]) {
            case 1:
            case 2:
                return a();
            case 3:
                if (E0() < 0) {
                    double dA = (((double) a()) / 1.0E9d) + net.time4j.scale.f.c(D0()) + (this.f113427a - f113407d);
                    long jFloor = (long) Math.floor(dA);
                    if (Double.compare(1.0E9d - ((dA - jFloor) * 1.0E9d), 1.0d) < 0) {
                        jFloor++;
                    } else {
                        iK1 = k1(dA, jFloor);
                    }
                    jE0 = jFloor - (-441763168);
                    iA = iK1 - 184000000;
                    if (iA < 0) {
                        jE0 = jFloor - (-441763167);
                        iA = iK1 - (-816000000);
                    }
                } else {
                    jE0 = E0() + f113409f;
                    iA = a();
                }
                if (jE0 >= 0) {
                    return iA;
                }
                throw new IllegalArgumentException("TAI not supported before 1958-01-01: " + this);
            case 4:
                if (net.time4j.scale.d.v0().f1(E0()) >= f113408e) {
                    return a();
                }
                throw new IllegalArgumentException("GPS not supported before 1980-01-06: " + this);
            case 5:
                if (this.f113427a >= f113407d) {
                    int iA2 = a();
                    int i10 = 184000000 + iA2;
                    return i10 >= 1000000000 ? iA2 - 816000000 : i10;
                }
                double dA2 = (((double) a()) / 1.0E9d) + net.time4j.scale.f.c(D0()) + (this.f113427a - f113407d);
                long jFloor2 = (long) Math.floor(dA2);
                if (Double.compare(1.0E9d - ((dA2 - jFloor2) * 1.0E9d), 1.0d) < 0) {
                    return 0;
                }
                return k1(dA2, jFloor2);
            case 6:
                if (this.f113427a < f113407d) {
                    return a();
                }
                double dG0 = G0();
                return k1(dG0, (long) Math.floor(dG0));
            default:
                throw new UnsupportedOperationException("Not yet implemented: " + fVar);
        }
    }

    public n0 n1(String str) {
        return J0(net.time4j.tz.l.Z(str));
    }

    public n0 o1(net.time4j.tz.k kVar) {
        return J0(net.time4j.tz.l.c0(kVar));
    }

    public BigDecimal p1(net.time4j.scale.f fVar) {
        return new BigDecimal(e(fVar)).setScale(9, RoundingMode.UNNECESSARY).add(new BigDecimal(m(fVar)).movePointLeft(9));
    }

    public long t1(d0 d0Var, u0 u0Var) {
        return u0Var.a(this, d0Var);
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        return m1(true);
    }

    void u1(DataOutput dataOutput) throws IOException {
        int i10 = S0() ? 65 : 64;
        int iA = a();
        if (iA > 0) {
            i10 |= 2;
        }
        dataOutput.writeByte(i10);
        dataOutput.writeLong(this.f113427a);
        if (iA > 0) {
            dataOutput.writeInt(iA);
        }
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f113421r;
    }

    @Override // net.time4j.engine.m0, java.lang.Comparable
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public int compareTo(d0 d0Var) {
        int iA;
        long jE0 = E0();
        long jE02 = d0Var.E0();
        if (jE0 < jE02) {
            return -1;
        }
        if (jE0 <= jE02 && (iA = a() - d0Var.a()) <= 0) {
            return iA < 0 ? -1 : 0;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private d0(long j10, int i10, net.time4j.scale.f fVar) {
        long j11;
        long jFloor;
        long jE0;
        long jM = j10;
        int iK1 = i10;
        if (fVar == net.time4j.scale.f.POSIX) {
            this.f113427a = jM;
            this.f113428b = iK1;
        } else {
            net.time4j.scale.d dVarV0 = net.time4j.scale.d.v0();
            if (!dVarV0.U0()) {
                throw new IllegalStateException("Leap seconds are not supported by configuration.");
            }
            if (fVar == net.time4j.scale.f.UTC) {
                j11 = 0;
            } else {
                j11 = 0;
                if (fVar == net.time4j.scale.f.TAI) {
                    if (jM < 0) {
                        throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("TAI not supported before 1958-01-01: ", jM));
                    }
                    if (jM < f113409f) {
                        long jF = net.time4j.base.c.f(jM, -441763168L);
                        int iE = net.time4j.base.c.e(iK1, 184000000);
                        if (iE >= 1000000000) {
                            jF = net.time4j.base.c.f(jF, 1L);
                            iE = net.time4j.base.c.l(iE, 1000000000);
                        }
                        double d10 = (((double) iE) / 1.0E9d) + jF;
                        double dC = d10 - net.time4j.scale.f.c(l0.C1(net.time4j.base.c.b((long) (d10 - 42.184d), 86400), net.time4j.engine.b0.UTC));
                        jFloor = (long) Math.floor(dC);
                        iK1 = k1(dC, jFloor);
                    } else {
                        jFloor = net.time4j.base.c.m(jM, 441763210L);
                    }
                } else if (fVar == net.time4j.scale.f.GPS) {
                    long jF2 = net.time4j.base.c.f(jM, f113406c);
                    if (jF2 < f113406c) {
                        throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("GPS not supported before 1980-01-06: ", jM));
                    }
                    jFloor = jF2;
                } else if (fVar == net.time4j.scale.f.TT) {
                    if (jM < 42 || (jM == 42 && iK1 < 184000000)) {
                        double d11 = (((double) iK1) / 1.0E9d) + jM;
                        double dC2 = d11 - net.time4j.scale.f.c(l0.C1(net.time4j.base.c.b((long) (d11 - 42.184d), 86400), net.time4j.engine.b0.UTC));
                        jFloor = (long) Math.floor(dC2);
                        iK1 = k1(dC2, jFloor);
                    } else {
                        jM = net.time4j.base.c.m(jM, 42L);
                        iK1 = net.time4j.base.c.l(iK1, 184000000);
                        if (iK1 < 0) {
                            jM = net.time4j.base.c.m(jM, 1L);
                            iK1 = net.time4j.base.c.e(iK1, 1000000000);
                        }
                    }
                } else {
                    if (fVar != net.time4j.scale.f.UT) {
                        throw new UnsupportedOperationException("Not yet implemented: " + fVar.name());
                    }
                    if (jM >= 0) {
                        double dC3 = (net.time4j.scale.f.c(l0.C1(net.time4j.base.c.b(jM, 86400), net.time4j.engine.b0.UTC)) + ((((double) iK1) / 1.0E9d) + jM)) - 42.184d;
                        jFloor = (long) Math.floor(dC3);
                        iK1 = k1(dC3, jFloor);
                    }
                }
                long jF1 = dVarV0.f1(jFloor);
                jE0 = jFloor - dVarV0.e0(jF1);
                this.f113427a = jF1;
                if (jE0 != j11 || jF1 == f113414k) {
                    this.f113428b = iK1;
                } else {
                    if (jE0 != 1) {
                        throw new IllegalStateException(androidx.compose.ui.input.pointer.v.a("Cannot handle leap shift of ", jM, "."));
                    }
                    this.f113428b = 1073741824 | iK1;
                }
            }
            jFloor = jM;
            long jF12 = dVarV0.f1(jFloor);
            jE0 = jFloor - dVarV0.e0(jF12);
            this.f113427a = jF12;
            if (jE0 != j11) {
                this.f113428b = iK1;
            }
        }
        y0(this.f113427a);
        v0(iK1);
    }

    /* JADX INFO: compiled from: Moment.java */
    static final class g implements net.time4j.engine.v<d0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.v<n0> f113432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final net.time4j.engine.q<?> f113433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f113434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final net.time4j.tz.l f113435d;

        g(net.time4j.engine.v<n0> vVar, net.time4j.engine.q<?> qVar, int i10) {
            this.f113432a = vVar;
            this.f113433b = qVar;
            this.f113434c = i10;
            this.f113435d = null;
        }

        private long b(d0 d0Var) {
            return ((Number) Number.class.cast(d0Var.I0().v(this.f113433b))).longValue();
        }

        private long c() {
            Object objA = ((b1) b1.class.cast(this.f113432a)).a();
            if (objA != null) {
                return ((Number) Number.class.cast(objA)).longValue();
            }
            throw new IllegalArgumentException("Missing new element value.");
        }

        private static boolean d(net.time4j.tz.l lVar, d0 d0Var) {
            net.time4j.tz.p pVarI = lVar.I(d0Var);
            return (pVarI.l() == 0 && pVarI.k() % 60 == 0) ? false : true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(d0 d0Var) {
            int i10;
            int i11;
            net.time4j.tz.l lVarE0 = this.f113435d;
            if (lVarE0 == null) {
                lVarE0 = net.time4j.tz.l.e0();
            }
            if (d0Var.k() && d(lVarE0, d0Var)) {
                throw new IllegalArgumentException("Leap second can only be adjusted  with timezone-offset in full minutes: " + lVarE0.I(d0Var));
            }
            long jM = 1;
            if (d0Var.n(d0.f113417n)) {
                if (this.f113433b == m0.B && this.f113434c == -1 && c() == 60) {
                    if (d0Var.k()) {
                        return d0Var;
                    }
                    if (d(lVarE0, d0Var)) {
                        throw new IllegalArgumentException("Leap second can only be set  with timezone-offset in full minutes: " + lVarE0.I(d0Var));
                    }
                    if (d0.F0(d0Var) == 60) {
                        return d0Var.d1(net.time4j.base.c.m(60L, b(d0Var)), u0.SECONDS);
                    }
                    throw new IllegalArgumentException("Leap second invalid in context: " + d0Var);
                }
                if (d0.f113419p.containsKey(this.f113433b) && ((i11 = this.f113434c) == 2 || i11 == 3 || i11 == 6)) {
                    int iIntValue = ((Integer) d0.f113419p.get(this.f113433b)).intValue();
                    int i12 = this.f113434c;
                    if (i12 == 2) {
                        jM = -1;
                    } else if (i12 == 6) {
                        jM = net.time4j.base.c.m(c(), b(d0Var));
                    }
                    if (iIntValue == 1) {
                        return d0Var.d1(jM, u0.SECONDS);
                    }
                    if (iIntValue == 1000) {
                        return d0Var.d1(net.time4j.base.c.i(1000000L, jM), u0.NANOSECONDS);
                    }
                    if (iIntValue == 1000000) {
                        return d0Var.d1(net.time4j.base.c.i(1000L, jM), u0.NANOSECONDS);
                    }
                    if (iIntValue == 1000000000) {
                        return d0Var.d1(jM, u0.NANOSECONDS);
                    }
                    throw new AssertionError();
                }
            }
            n0 n0Var = (n0) d0Var.J0(lVarE0).K(this.f113432a);
            d0 d0VarQ0 = n0Var.q0(lVarE0);
            if (this.f113434c == 4) {
                return d0VarQ0;
            }
            if (d0VarQ0.R0()) {
                if (this.f113435d.O() == net.time4j.tz.l.f114307e) {
                    throw new ChronoException("Illegal local timestamp due to negative leap second: " + n0Var);
                }
            } else if (!this.f113433b.s0() && !d0.f113418o.contains(this.f113433b)) {
                net.time4j.engine.q<?> qVar = this.f113433b;
                if (qVar == m0.B) {
                    int i13 = this.f113434c;
                    if (i13 == 1 || i13 == 5) {
                        return d0.X0(d0VarQ0);
                    }
                } else if ((qVar == m0.D || qVar == m0.E || qVar == m0.F) && (((i10 = this.f113434c) == -1 || i10 == 0 || i10 == 1 || i10 == 5) && d0Var.k())) {
                    return d0VarQ0.d1(1L, u0.SECONDS);
                }
            } else if (d0Var.k() || this.f113434c == 5) {
                return d0.X0(d0VarQ0);
            }
            return d0VarQ0;
        }

        g(net.time4j.engine.v<n0> vVar, net.time4j.engine.q<?> qVar, int i10, net.time4j.tz.l lVar) {
            this.f113432a = vVar;
            this.f113433b = qVar;
            this.f113434c = i10;
            this.f113435d = lVar;
        }
    }

    private d0(int i10, long j10) {
        y0(j10);
        this.f113427a = j10;
        this.f113428b = i10;
    }
}