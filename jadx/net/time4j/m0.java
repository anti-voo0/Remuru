package net.time4j;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;
import net.time4j.n;

/* JADX INFO: compiled from: PlainTime.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("iso8601")
public final class m0 extends net.time4j.engine.m0<y, m0> implements net.time4j.base.g, net.time4j.engine.i0<m0>, net.time4j.format.h {
    public static final q0<Integer, m0> A;

    @net.time4j.engine.d0(format = "s")
    public static final q0<Integer, m0> B;
    public static final q0<Integer, m0> C;
    public static final q0<Integer, m0> D;
    public static final q0<Integer, m0> E;

    @net.time4j.engine.d0(format = "S")
    public static final q0<Integer, m0> F;

    @net.time4j.engine.d0(format = "A")
    public static final q0<Integer, m0> G;
    public static final q0<Long, m0> H;
    public static final q0<Long, m0> I;
    public static final m1<BigDecimal> L;
    public static final m1<BigDecimal> M;
    public static final m1<BigDecimal> Q;
    private static final net.time4j.engine.j0<y, m0> Q1;
    public static final net.time4j.engine.q<j> X;
    private static final Map<String, Object> Y;
    private static final net.time4j.engine.a0<m0, BigDecimal> Z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final char f114096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f114097f = 1000000000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f114098g = 1000000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f114099h = 1000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final BigDecimal f114100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final BigDecimal f114101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final BigDecimal f114102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final BigDecimal f114103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final BigDecimal f114104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final BigDecimal f114105n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final m0[] f114106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final m0 f114107p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final net.time4j.engine.a0<m0, BigDecimal> f114108p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final net.time4j.engine.a0<m0, BigDecimal> f114109p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final m0 f114110q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final net.time4j.engine.q<m0> f114111r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final c1 f114112s;
    private static final long serialVersionUID = 2780881537313863339L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @net.time4j.engine.d0(format = "a")
    public static final m1<c0> f114113t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @net.time4j.engine.d0(format = "h")
    public static final net.time4j.c<Integer, m0> f114114u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @net.time4j.engine.d0(format = "k")
    public static final net.time4j.c<Integer, m0> f114115v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @net.time4j.engine.d0(format = "K")
    public static final q0<Integer, m0> f114116w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @net.time4j.engine.d0(format = "H")
    public static final q0<Integer, m0> f114117x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final q0<Integer, m0> f114118y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @net.time4j.engine.d0(format = "m")
    public static final q0<Integer, m0> f114119z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient byte f114120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient byte f114121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient byte f114122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f114123d;

    /* JADX INFO: compiled from: PlainTime.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114124a;

        static {
            int[] iArr = new int[j.values().length];
            f114124a = iArr;
            try {
                iArr[j.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114124a[j.MINUTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114124a[j.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114124a[j.MILLIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114124a[j.MICROS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114124a[j.NANOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: PlainTime.java */
    private static class b implements net.time4j.engine.a0<m0, BigDecimal> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<BigDecimal> f114125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BigDecimal f114126b;

        b(net.time4j.engine.q<BigDecimal> qVar, BigDecimal bigDecimal) {
            this.f114125a = qVar;
            this.f114126b = bigDecimal;
        }

        private static BigDecimal b(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
            return bigDecimal.divide(bigDecimal2, 16, RoundingMode.FLOOR);
        }

        private static int m(BigDecimal bigDecimal) {
            return Math.min(999999999, bigDecimal.movePointRight(9).setScale(0, RoundingMode.HALF_UP).intValue());
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> c(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> e(m0 m0Var) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public BigDecimal u(m0 m0Var) {
            net.time4j.engine.q<BigDecimal> qVar;
            return (m0Var.f114120a == 24 && ((qVar = this.f114125a) == m0.M || qVar == m0.Q)) ? BigDecimal.ZERO : this.f114126b;
        }

        public BigDecimal i(m0 m0Var) {
            return BigDecimal.ZERO;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BigDecimal p(m0 m0Var) {
            BigDecimal bigDecimalAdd;
            net.time4j.engine.q<BigDecimal> qVar = this.f114125a;
            if (qVar == m0.L) {
                if (m0Var.equals(m0.f114107p)) {
                    return BigDecimal.ZERO;
                }
                if (m0Var.f114120a == 24) {
                    return m0.f114103l;
                }
                bigDecimalAdd = BigDecimal.valueOf(m0Var.f114120a).add(b(BigDecimal.valueOf(m0Var.f114121b), m0.f114100i)).add(b(BigDecimal.valueOf(m0Var.f114122c), m0.f114101j)).add(b(BigDecimal.valueOf(m0Var.f114123d), m0.f114101j.multiply(m0.f114102k)));
            } else if (qVar == m0.M) {
                if (m0Var.X0()) {
                    return BigDecimal.ZERO;
                }
                bigDecimalAdd = BigDecimal.valueOf(m0Var.f114121b).add(b(BigDecimal.valueOf(m0Var.f114122c), m0.f114100i)).add(b(BigDecimal.valueOf(m0Var.f114123d), m0.f114100i.multiply(m0.f114102k)));
            } else {
                if (qVar != m0.Q) {
                    throw new UnsupportedOperationException(this.f114125a.name());
                }
                if (m0Var.Y0()) {
                    return BigDecimal.ZERO;
                }
                bigDecimalAdd = BigDecimal.valueOf(m0Var.f114122c).add(b(BigDecimal.valueOf(m0Var.f114123d), m0.f114102k));
            }
            return com.google.android.gms.internal.measurement.b.a(bigDecimalAdd.setScale(15, RoundingMode.FLOOR));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean l(m0 m0Var, BigDecimal bigDecimal) {
            net.time4j.engine.q<BigDecimal> qVar;
            if (bigDecimal == null) {
                return false;
            }
            return (m0Var.f114120a == 24 && ((qVar = this.f114125a) == m0.M || qVar == m0.Q)) ? BigDecimal.ZERO.compareTo(bigDecimal) == 0 : BigDecimal.ZERO.compareTo(bigDecimal) <= 0 && this.f114126b.compareTo(bigDecimal) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public m0 o(m0 m0Var, BigDecimal bigDecimal, boolean z10) {
            int iD;
            long jLongValueExact;
            int iIntValue;
            int iIntValue2;
            int iM;
            int iD2;
            int iD3;
            if (bigDecimal == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            net.time4j.engine.q<BigDecimal> qVar = this.f114125a;
            if (qVar == m0.L) {
                RoundingMode roundingMode = RoundingMode.FLOOR;
                BigDecimal scale = bigDecimal.setScale(0, roundingMode);
                BigDecimal bigDecimalMultiply = bigDecimal.subtract(scale).multiply(m0.f114100i);
                BigDecimal scale2 = bigDecimalMultiply.setScale(0, roundingMode);
                BigDecimal bigDecimalMultiply2 = bigDecimalMultiply.subtract(scale2).multiply(m0.f114100i);
                BigDecimal scale3 = bigDecimalMultiply2.setScale(0, roundingMode);
                jLongValueExact = scale.longValueExact();
                iIntValue2 = scale2.intValue();
                iIntValue = scale3.intValue();
                iM = m(bigDecimalMultiply2.subtract(scale3));
            } else if (qVar == m0.M) {
                RoundingMode roundingMode2 = RoundingMode.FLOOR;
                BigDecimal scale4 = bigDecimal.setScale(0, roundingMode2);
                BigDecimal bigDecimalMultiply3 = bigDecimal.subtract(scale4).multiply(m0.f114100i);
                BigDecimal scale5 = bigDecimalMultiply3.setScale(0, roundingMode2);
                iIntValue = scale5.intValue();
                int iM2 = m(bigDecimalMultiply3.subtract(scale5));
                long jLongValueExact2 = scale4.longValueExact();
                long j10 = m0Var.f114120a;
                if (z10) {
                    long jB = net.time4j.base.c.b(jLongValueExact2, 60) + j10;
                    iD2 = net.time4j.base.c.d(jLongValueExact2, 60);
                    jLongValueExact = jB;
                } else {
                    m0.D0(jLongValueExact2);
                    iD2 = (int) jLongValueExact2;
                    jLongValueExact = j10;
                }
                iIntValue2 = iD2;
                iM = iM2;
            } else {
                if (qVar != m0.Q) {
                    throw new UnsupportedOperationException(this.f114125a.name());
                }
                BigDecimal scale6 = bigDecimal.setScale(0, RoundingMode.FLOOR);
                int iM3 = m(bigDecimal.subtract(scale6));
                long jLongValueExact3 = scale6.longValueExact();
                long j11 = m0Var.f114120a;
                int iD4 = m0Var.f114121b;
                if (z10) {
                    iD = net.time4j.base.c.d(jLongValueExact3, 60);
                    long jB2 = net.time4j.base.c.b(jLongValueExact3, 60) + ((long) iD4);
                    long jB3 = net.time4j.base.c.b(jB2, 60) + j11;
                    iD4 = net.time4j.base.c.d(jB2, 60);
                    jLongValueExact = jB3;
                } else {
                    m0.F0(jLongValueExact3);
                    iD = (int) jLongValueExact3;
                    jLongValueExact = j11;
                }
                iIntValue = iD;
                iIntValue2 = iD4;
                iM = iM3;
            }
            if (z10) {
                iD3 = net.time4j.base.c.d(jLongValueExact, 24);
                if (jLongValueExact > 0 && (iD3 | iIntValue2 | iIntValue | iM) == 0) {
                    return m0.f114110q;
                }
            } else {
                if (jLongValueExact < 0 || jLongValueExact > 24) {
                    throw new IllegalArgumentException("Value out of range: " + bigDecimal);
                }
                iD3 = (int) jLongValueExact;
            }
            return m0.i1(iD3, iIntValue2, iIntValue, iM);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(m0 m0Var) {
            return null;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ BigDecimal v(m0 m0Var) {
            i(m0Var);
            return BigDecimal.ZERO;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PlainTime.java */
    static class c implements net.time4j.engine.o0<m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f114127a;

        /* synthetic */ c(j jVar, a aVar) {
            this(jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static m e(m0 m0Var, long j10, j jVar) {
            return (j10 != 0 || m0Var.f114120a >= 24) ? (m) g(m.class, jVar, m0Var, j10) : new m(0L, m0Var);
        }

        private static <R> R g(Class<R> cls, j jVar, m0 m0Var, long j10) {
            long jF;
            int iD = m0Var.f114121b;
            int iD2 = m0Var.f114122c;
            int i10 = m0Var.f114123d;
            switch (a.f114124a[jVar.ordinal()]) {
                case 1:
                    jF = net.time4j.base.c.f(m0Var.f114120a, j10);
                    break;
                case 2:
                    long jF2 = net.time4j.base.c.f(m0Var.f114121b, j10);
                    jF = net.time4j.base.c.f(m0Var.f114120a, net.time4j.base.c.b(jF2, 60));
                    iD = net.time4j.base.c.d(jF2, 60);
                    break;
                case 3:
                    long jF3 = net.time4j.base.c.f(m0Var.f114122c, j10);
                    long jF4 = net.time4j.base.c.f(m0Var.f114121b, net.time4j.base.c.b(jF3, 60));
                    jF = net.time4j.base.c.f(m0Var.f114120a, net.time4j.base.c.b(jF4, 60));
                    int iD3 = net.time4j.base.c.d(jF4, 60);
                    iD2 = net.time4j.base.c.d(jF3, 60);
                    iD = iD3;
                    break;
                case 4:
                    return (R) g(cls, j.NANOS, m0Var, net.time4j.base.c.i(j10, 1000000L));
                case 5:
                    return (R) g(cls, j.NANOS, m0Var, net.time4j.base.c.i(j10, 1000L));
                case 6:
                    long jF5 = net.time4j.base.c.f(m0Var.f114123d, j10);
                    long jF6 = net.time4j.base.c.f(m0Var.f114122c, net.time4j.base.c.b(jF5, 1000000000));
                    long jF7 = net.time4j.base.c.f(m0Var.f114121b, net.time4j.base.c.b(jF6, 60));
                    jF = net.time4j.base.c.f(m0Var.f114120a, net.time4j.base.c.b(jF7, 60));
                    int iD4 = net.time4j.base.c.d(jF7, 60);
                    int iD5 = net.time4j.base.c.d(jF6, 60);
                    int iD6 = net.time4j.base.c.d(jF5, 1000000000);
                    iD = iD4;
                    iD2 = iD5;
                    i10 = iD6;
                    break;
                default:
                    throw new UnsupportedOperationException(jVar.name());
            }
            int iD7 = net.time4j.base.c.d(jF, 24);
            m0 m0VarI1 = (((iD7 | iD) | iD2) | i10) == 0 ? (j10 <= 0 || cls != m0.class) ? m0.f114107p : m0.f114110q : m0.i1(iD7, iD, iD2, i10);
            return cls == m0.class ? cls.cast(m0VarI1) : cls.cast(new m(net.time4j.base.c.b(jF, 24), m0VarI1));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public m0 b(m0 m0Var, long j10) {
            return j10 == 0 ? m0Var : (m0) g(m0.class, this.f114127a, m0Var, j10);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public long a(m0 m0Var, m0 m0Var2) {
            long j10;
            long jS0 = m0Var2.S0() - m0Var.S0();
            switch (a.f114124a[this.f114127a.ordinal()]) {
                case 1:
                    j10 = 3600000000000L;
                    break;
                case 2:
                    j10 = 60000000000L;
                    break;
                case 3:
                    j10 = androidx.media3.common.z.f49248k;
                    break;
                case 4:
                    j10 = 1000000;
                    break;
                case 5:
                    j10 = 1000;
                    break;
                case 6:
                    j10 = 1;
                    break;
                default:
                    throw new UnsupportedOperationException(this.f114127a.name());
            }
            return jS0 / j10;
        }

        private c(j jVar) {
            this.f114127a = jVar;
        }
    }

    /* JADX INFO: compiled from: PlainTime.java */
    private static class d implements net.time4j.engine.a0<m0, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<Integer> f114128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f114129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f114130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f114131d;

        d(net.time4j.engine.q<Integer> qVar, int i10, int i11) {
            this.f114128a = qVar;
            if (qVar instanceof w) {
                this.f114129b = ((w) qVar).W();
            } else {
                this.f114129b = -1;
            }
            this.f114130c = i10;
            this.f114131d = i11;
        }

        private net.time4j.engine.q<?> b(m0 m0Var) {
            switch (this.f114129b) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    return m0.f114119z;
                case 6:
                case 7:
                    return m0.B;
                case 8:
                case 9:
                    return m0.F;
                default:
                    return null;
            }
        }

        private static boolean l(m0 m0Var) {
            return m0Var.f114120a < 12 || m0Var.f114120a == 24;
        }

        private m0 o(m0 m0Var, int i10) {
            net.time4j.engine.q<Integer> qVar = this.f114128a;
            if (qVar == m0.f114118y || qVar == m0.f114117x || qVar == m0.f114116w) {
                return m0Var.S(net.time4j.base.c.l(i10, ((Integer) m0Var.v(qVar)).intValue()), j.HOURS);
            }
            if (qVar == m0.f114119z) {
                return m0Var.S(net.time4j.base.c.l(i10, m0Var.f114121b), j.MINUTES);
            }
            if (qVar == m0.B) {
                return m0Var.S(net.time4j.base.c.l(i10, m0Var.f114122c), j.SECONDS);
            }
            if (qVar == m0.D) {
                return m0Var.S(net.time4j.base.c.l(i10, ((Integer) m0Var.v(r1)).intValue()), j.MILLIS);
            }
            if (qVar == m0.E) {
                return m0Var.S(net.time4j.base.c.l(i10, ((Integer) m0Var.v(r1)).intValue()), j.MICROS);
            }
            if (qVar == m0.F) {
                return m0Var.S(net.time4j.base.c.l(i10, m0Var.f114123d), j.NANOS);
            }
            if (qVar == m0.G) {
                int iC = net.time4j.base.c.c(i10, 86400000);
                int i11 = m0Var.f114123d % 1000000;
                return (iC == 0 && i11 == 0) ? i10 > 0 ? m0.f114110q : m0.f114107p : m0.I0(iC, i11);
            }
            if (qVar == m0.A) {
                int iC2 = net.time4j.base.c.c(i10, 1440);
                return (iC2 == 0 && m0Var.Y0()) ? i10 > 0 ? m0.f114110q : m0.f114107p : h(m0Var, Integer.valueOf(iC2), false);
            }
            if (qVar != m0.C) {
                throw new UnsupportedOperationException(this.f114128a.name());
            }
            int iC3 = net.time4j.base.c.c(i10, 86400);
            return (iC3 == 0 && m0Var.f114123d == 0) ? i10 > 0 ? m0.f114110q : m0.f114107p : h(m0Var, Integer.valueOf(iC3), false);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(m0 m0Var) {
            return b(m0Var);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(m0 m0Var) {
            return b(m0Var);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer u(m0 m0Var) {
            if (m0Var.f114120a == 24) {
                switch (this.f114129b) {
                    case 6:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                        return 0;
                }
            }
            return m0Var.T0(this.f114128a) ? Integer.valueOf(this.f114131d - 1) : Integer.valueOf(this.f114131d);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer v(m0 m0Var) {
            return Integer.valueOf(this.f114130c);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer p(m0 m0Var) {
            int iS0 = 12;
            switch (this.f114129b) {
                case 1:
                    int i10 = m0Var.f114120a % com.google.common.base.c.f81823n;
                    if (i10 != 0) {
                        iS0 = i10;
                    }
                    break;
                case 2:
                    iS0 = m0Var.f114120a % com.google.common.base.c.B;
                    if (iS0 == 0) {
                        iS0 = 24;
                    }
                    break;
                case 3:
                    iS0 = m0Var.f114120a % com.google.common.base.c.f81823n;
                    break;
                case 4:
                    iS0 = m0Var.f114120a % com.google.common.base.c.B;
                    break;
                case 5:
                    iS0 = m0Var.f114120a;
                    break;
                case 6:
                    iS0 = m0Var.f114121b;
                    break;
                case 7:
                    iS0 = (m0Var.f114120a * 60) + m0Var.f114121b;
                    break;
                case 8:
                    iS0 = m0Var.f114122c;
                    break;
                case 9:
                    iS0 = (m0Var.f114121b * 60) + (m0Var.f114120a * com.google.common.base.c.f81827r) + m0Var.f114122c;
                    break;
                case 10:
                    iS0 = m0Var.f114123d / 1000000;
                    break;
                case 11:
                    iS0 = m0Var.f114123d / 1000;
                    break;
                case 12:
                    iS0 = m0Var.f114123d;
                    break;
                case 13:
                    iS0 = (int) (m0Var.S0() / 1000000);
                    break;
                default:
                    throw new UnsupportedOperationException(this.f114128a.name());
            }
            return Integer.valueOf(iS0);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean l(m0 m0Var, Integer num) {
            int iIntValue;
            int i10;
            if (num == null || (iIntValue = num.intValue()) < this.f114130c || iIntValue > (i10 = this.f114131d)) {
                return false;
            }
            if (iIntValue == i10) {
                int i11 = this.f114129b;
                if (i11 == 5) {
                    return m0Var.X0();
                }
                if (i11 == 7) {
                    return m0Var.Y0();
                }
                if (i11 == 9) {
                    return m0Var.f114123d == 0;
                }
                if (i11 == 13) {
                    return m0Var.f114123d % 1000000 == 0;
                }
            }
            if (m0Var.f114120a == 24) {
                switch (this.f114129b) {
                    case 6:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                        return iIntValue == 0;
                }
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[PHI: r8
          0x006c: PHI (r8v8 int) = (r8v3 int), (r8v4 int), (r8v3 int), (r8v7 int), (r8v3 int) binds: [B:9:0x002d, B:34:0x0087, B:28:0x007a, B:26:0x0075, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0075 A[PHI: r8
          0x0075: PHI (r8v6 int) = (r8v4 int), (r8v3 int) binds: [B:34:0x0087, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public m0 o(m0 m0Var, Integer num, boolean z10) {
            int i10;
            int i11;
            if (num == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            if (z10) {
                return o(m0Var, num.intValue());
            }
            if (!g(m0Var, num)) {
                throw new IllegalArgumentException("Value out of range: " + num);
            }
            int i12 = m0Var.f114120a;
            int i13 = m0Var.f114121b;
            int i14 = m0Var.f114122c;
            int i15 = m0Var.f114123d;
            int iIntValue = num.intValue();
            switch (this.f114129b) {
                case 1:
                    if (iIntValue == 12) {
                        iIntValue = 0;
                    }
                    if (!l(m0Var)) {
                        iIntValue += 12;
                    }
                    return m0.i1(i12, i13, i14, i15);
                case 2:
                    i12 = iIntValue == 24 ? 0 : iIntValue;
                    return m0.i1(i12, i13, i14, i15);
                case 3:
                    if (!l(m0Var)) {
                    }
                    return m0.i1(i12, i13, i14, i15);
                case 4:
                case 5:
                    break;
                case 6:
                    i13 = iIntValue;
                    return m0.i1(i12, i13, i14, i15);
                case 7:
                    i12 = iIntValue / 60;
                    i13 = iIntValue % 60;
                    return m0.i1(i12, i13, i14, i15);
                case 8:
                    i14 = iIntValue;
                    return m0.i1(i12, i13, i14, i15);
                case 9:
                    i12 = iIntValue / 3600;
                    int i16 = iIntValue % 3600;
                    i13 = i16 / 60;
                    i14 = i16 % 60;
                    return m0.i1(i12, i13, i14, i15);
                case 10:
                    i10 = iIntValue * 1000000;
                    i11 = m0Var.f114123d % 1000000;
                    i15 = i11 + i10;
                    return m0.i1(i12, i13, i14, i15);
                case 11:
                    i10 = iIntValue * 1000;
                    i11 = m0Var.f114123d % 1000;
                    i15 = i11 + i10;
                    return m0.i1(i12, i13, i14, i15);
                case 12:
                    i15 = iIntValue;
                    return m0.i1(i12, i13, i14, i15);
                case 13:
                    return m0.I0(iIntValue, m0Var.f114123d % 1000000);
                default:
                    throw new UnsupportedOperationException(this.f114128a.name());
            }
        }
    }

    /* JADX INFO: compiled from: PlainTime.java */
    private static class e implements net.time4j.engine.a0<m0, Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<Long> f114132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f114133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f114134c;

        e(net.time4j.engine.q<Long> qVar, long j10, long j11) {
            this.f114132a = qVar;
            this.f114133b = j10;
            this.f114134c = j11;
        }

        private m0 m(m0 m0Var, long j10) {
            if (this.f114132a != m0.H) {
                long jO0 = m0.O0(j10, 86400000000000L);
                return (jO0 != 0 || j10 <= 0) ? m0.J0(jO0) : m0.f114110q;
            }
            long jO02 = m0.O0(j10, 86400000000L);
            int i10 = m0Var.f114123d % 1000;
            return (jO02 == 0 && i10 == 0 && j10 > 0) ? m0.f114110q : m0.H0(jO02, i10);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> b(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> c(m0 m0Var) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Long u(m0 m0Var) {
            return (this.f114132a != m0.H || m0Var.f114123d % 1000 == 0) ? Long.valueOf(this.f114134c) : Long.valueOf(this.f114134c - 1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Long v(m0 m0Var) {
            return Long.valueOf(this.f114133b);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Long p(m0 m0Var) {
            return Long.valueOf(this.f114132a == m0.H ? m0Var.S0() / 1000 : m0Var.S0());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(m0 m0Var, Long l10) {
            if (l10 == null) {
                return false;
            }
            return (this.f114132a == m0.H && l10.longValue() == this.f114134c) ? m0Var.f114123d % 1000 == 0 : this.f114133b <= l10.longValue() && l10.longValue() <= this.f114134c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public m0 o(m0 m0Var, Long l10, boolean z10) {
            if (l10 == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            if (z10) {
                return m(m0Var, l10.longValue());
            }
            if (g(m0Var, l10)) {
                long jLongValue = l10.longValue();
                return this.f114132a == m0.H ? m0.H0(jLongValue, m0Var.f114123d % 1000) : m0.J0(jLongValue);
            }
            throw new IllegalArgumentException("Value out of range: " + l10);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(m0 m0Var) {
            return null;
        }
    }

    /* JADX INFO: compiled from: PlainTime.java */
    private static class f implements net.time4j.engine.u<m0> {
        private f() {
        }

        private static void e(net.time4j.engine.r<?> rVar, String str) {
            net.time4j.engine.p0 p0Var = net.time4j.engine.p0.ERROR_MESSAGE;
            if (rVar.F(p0Var, str)) {
                rVar.J(p0Var, str);
            }
        }

        private static int i(net.time4j.engine.r<?> rVar) {
            int iS = rVar.s(m0.f114117x);
            if (iS != Integer.MIN_VALUE) {
                return iS;
            }
            int iS2 = rVar.s(m0.f114115v);
            if (iS2 == 0) {
                return -1;
            }
            if (iS2 == 24) {
                return 0;
            }
            if (iS2 != Integer.MIN_VALUE) {
                return iS2;
            }
            m1<c0> m1Var = m0.f114113t;
            if (rVar.o(m1Var)) {
                c0 c0Var = (c0) rVar.v(m1Var);
                int iS3 = rVar.s(m0.f114114u);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 == 0) {
                        return c0Var == c0.AM ? -1 : -2;
                    }
                    int i10 = iS3 != 12 ? iS3 : 0;
                    return c0Var == c0.AM ? i10 : i10 + 12;
                }
                int iS4 = rVar.s(m0.f114116w);
                if (iS4 != Integer.MIN_VALUE) {
                    return c0Var == c0.AM ? iS4 : iS4 + 12;
                }
            }
            return Integer.MIN_VALUE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static m0 j(net.time4j.engine.r<?> rVar) {
            int iIntValue;
            int iIntValue2;
            q0<Long, m0> q0Var = m0.I;
            if (rVar.o(q0Var)) {
                long jLongValue = ((Long) rVar.v(q0Var)).longValue();
                if (jLongValue >= 0 && jLongValue <= 86400000000000L) {
                    return m0.J0(jLongValue);
                }
                e(rVar, androidx.camera.camera2.internal.u.a("NANO_OF_DAY out of range: ", jLongValue));
                return null;
            }
            q0<Long, m0> q0Var2 = m0.H;
            if (rVar.o(q0Var2)) {
                q0<Integer, m0> q0Var3 = m0.F;
                return m0.H0(((Long) rVar.v(q0Var2)).longValue(), rVar.o(q0Var3) ? ((Integer) rVar.v(q0Var3)).intValue() % 1000 : 0);
            }
            q0<Integer, m0> q0Var4 = m0.G;
            if (rVar.o(q0Var4)) {
                q0<Integer, m0> q0Var5 = m0.F;
                if (rVar.o(q0Var5)) {
                    int iIntValue3 = ((Integer) rVar.v(q0Var5)).intValue();
                    if (iIntValue3 < 0 || iIntValue3 >= 1000000000) {
                        e(rVar, android.support.v4.media.a.a("NANO_OF_SECOND out of range: ", iIntValue3));
                        return null;
                    }
                    i = iIntValue3 % 1000000;
                } else {
                    q0<Integer, m0> q0Var6 = m0.E;
                    if (rVar.o(q0Var6)) {
                        int iIntValue4 = ((Integer) rVar.v(q0Var6)).intValue();
                        if (iIntValue4 < 0 || iIntValue4 >= 1000000) {
                            e(rVar, android.support.v4.media.a.a("MICRO_OF_SECOND out of range: ", iIntValue4));
                            return null;
                        }
                        i = iIntValue4 % 1000;
                    }
                }
                int iIntValue5 = ((Integer) rVar.v(q0Var4)).intValue();
                if (iIntValue5 >= 0 && iIntValue5 <= 86400000) {
                    return m0.I0(iIntValue5, i);
                }
                e(rVar, android.support.v4.media.a.a("MILLI_OF_DAY out of range: ", iIntValue5));
                return null;
            }
            q0<Integer, m0> q0Var7 = m0.C;
            if (rVar.o(q0Var7)) {
                q0<Integer, m0> q0Var8 = m0.F;
                if (rVar.o(q0Var8)) {
                    iIntValue2 = ((Integer) rVar.v(q0Var8)).intValue();
                } else {
                    q0<Integer, m0> q0Var9 = m0.E;
                    if (rVar.o(q0Var9)) {
                        iIntValue2 = ((Integer) rVar.v(q0Var9)).intValue() * 1000;
                    } else {
                        q0<Integer, m0> q0Var10 = m0.D;
                        iIntValue2 = rVar.o(q0Var10) ? ((Integer) rVar.v(q0Var10)).intValue() * 1000000 : 0;
                    }
                }
                return (m0) m0.i1(0, 0, 0, iIntValue2).J(q0Var7, rVar.v(q0Var7));
            }
            q0<Integer, m0> q0Var11 = m0.A;
            if (!rVar.o(q0Var11)) {
                return null;
            }
            q0<Integer, m0> q0Var12 = m0.F;
            if (rVar.o(q0Var12)) {
                iIntValue = ((Integer) rVar.v(q0Var12)).intValue();
            } else {
                q0<Integer, m0> q0Var13 = m0.E;
                if (rVar.o(q0Var13)) {
                    iIntValue = ((Integer) rVar.v(q0Var13)).intValue() * 1000;
                } else {
                    q0<Integer, m0> q0Var14 = m0.D;
                    iIntValue = rVar.o(q0Var14) ? ((Integer) rVar.v(q0Var14)).intValue() * 1000000 : 0;
                }
            }
            q0<Integer, m0> q0Var15 = m0.B;
            return (m0) m0.i1(0, 0, rVar.o(q0Var15) ? ((Integer) rVar.v(q0Var15)).intValue() : 0, iIntValue).J(q0Var11, rVar.v(q0Var11));
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m0 k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.l lVarE0;
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                lVarE0 = net.time4j.tz.l.c0((net.time4j.tz.k) dVar.a(cVar));
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                lVarE0 = net.time4j.tz.l.e0();
            }
            net.time4j.base.f fVarA = eVar.a();
            return m0.P0(fVarA, lVarE0.I(fVarA));
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m0 d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            if (rVar instanceof net.time4j.base.f) {
                return ((n0) n0.f0().d(rVar, dVar, z10, z11)).k0();
            }
            net.time4j.engine.q<?> qVar = m0.f114111r;
            if (rVar.o(qVar)) {
                return (m0) rVar.v(qVar);
            }
            m1<BigDecimal> m1Var = m0.L;
            if (rVar.o(m1Var)) {
                return m0.k1((BigDecimal) rVar.v(m1Var));
            }
            int iS = rVar.s(m0.f114118y);
            if (iS == Integer.MIN_VALUE) {
                iS = i(rVar);
                if (iS == Integer.MIN_VALUE) {
                    return j(rVar);
                }
                if (iS == -1 || iS == -2) {
                    if (!z10) {
                        e(rVar, "Clock hour cannot be zero.");
                        return null;
                    }
                    iS = iS == -1 ? 0 : 12;
                } else if (iS == 24 && !z10) {
                    e(rVar, "Time 24:00 not allowed, use lax mode or element HOUR_FROM_0_TO_24 instead.");
                    return null;
                }
            }
            m1<BigDecimal> m1Var2 = m0.M;
            if (rVar.o(m1Var2)) {
                return (m0) m0.f114108p0.o(m0.f1(iS), rVar.v(m1Var2), false);
            }
            int iS2 = rVar.s(m0.f114119z);
            if (iS2 == Integer.MIN_VALUE) {
                iS2 = 0;
            }
            m1<BigDecimal> m1Var3 = m0.Q;
            if (rVar.o(m1Var3)) {
                return (m0) m0.f114109p1.o(m0.g1(iS, iS2), rVar.v(m1Var3), false);
            }
            int iS3 = rVar.s(m0.B);
            if (iS3 == Integer.MIN_VALUE) {
                iS3 = 0;
            }
            int iS4 = rVar.s(m0.F);
            if (iS4 == Integer.MIN_VALUE) {
                int iS5 = rVar.s(m0.E);
                if (iS5 == Integer.MIN_VALUE) {
                    int iS6 = rVar.s(m0.D);
                    iS4 = iS6 == Integer.MIN_VALUE ? 0 : net.time4j.base.c.h(iS6, 1000000);
                } else {
                    iS4 = net.time4j.base.c.h(iS5, 1000);
                }
            }
            if (z10) {
                long jF = net.time4j.base.c.f(net.time4j.base.c.i(net.time4j.base.c.f(net.time4j.base.c.f(net.time4j.base.c.i(iS, 3600L), net.time4j.base.c.i(iS2, 60L)), iS3), androidx.media3.common.z.f49248k), iS4);
                long jO0 = m0.O0(jF, 86400000000000L);
                long jL0 = m0.L0(jF, 86400000000000L);
                if (jL0 != 0) {
                    net.time4j.engine.q<Long> qVar2 = a0.f112547g;
                    if (rVar.E(qVar2, jL0)) {
                        rVar.I(qVar2, jL0);
                    }
                }
                return (jO0 != 0 || jL0 <= 0) ? m0.J0(jO0) : m0.f114110q;
            }
            if ((iS >= 0 && iS2 >= 0 && iS3 >= 0 && iS4 >= 0 && iS == 24 && (iS2 | iS3 | iS4) == 0) || (iS < 24 && iS2 <= 59 && iS3 <= 59 && iS4 <= 1000000000)) {
                return m0.j1(iS, iS2, iS3, iS4, false);
            }
            e(rVar, "Time component out of range.");
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(m0 m0Var, net.time4j.engine.d dVar) {
            return m0Var;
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
            return net.time4j.format.b.w(net.time4j.format.e.b(zVar.a()), locale);
        }

        f(a aVar) {
        }
    }

    /* JADX INFO: compiled from: PlainTime.java */
    private static class g implements net.time4j.engine.a0<m0, c0> {
        private g() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(m0 m0Var) {
            return m0.f114116w;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(m0 m0Var) {
            return m0.f114116w;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public c0 u(m0 m0Var) {
            return c0.PM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public c0 v(m0 m0Var) {
            return c0.AM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public c0 p(m0 m0Var) {
            return c0.c(m0Var.f114120a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(m0 m0Var, c0 c0Var) {
            return c0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public m0 o(m0 m0Var, c0 c0Var, boolean z10) {
            int i10 = m0Var.f114120a == 24 ? 0 : m0Var.f114120a;
            if (c0Var == null) {
                throw new IllegalArgumentException("Missing am/pm-value.");
            }
            if (c0Var == c0.AM) {
                if (i10 >= 12) {
                    i10 -= 12;
                }
            } else if (c0Var == c0.PM && i10 < 12) {
                i10 += 12;
            }
            return m0.i1(i10, m0Var.f114121b, m0Var.f114122c, m0Var.f114123d);
        }

        g(a aVar) {
        }
    }

    /* JADX INFO: compiled from: PlainTime.java */
    private static class h implements net.time4j.engine.a0<m0, j> {
        private h() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> b(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> c(m0 m0Var) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public j u(m0 m0Var) {
            return j.NANOS;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public j v(m0 m0Var) {
            return j.HOURS;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public j p(m0 m0Var) {
            return m0Var.f114123d != 0 ? m0Var.f114123d % 1000000 == 0 ? j.MILLIS : m0Var.f114123d % 1000 == 0 ? j.MICROS : j.NANOS : m0Var.f114122c != 0 ? j.SECONDS : m0Var.f114121b != 0 ? j.MINUTES : j.HOURS;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(m0 m0Var, j jVar) {
            return jVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public m0 o(m0 m0Var, j jVar, boolean z10) {
            if (jVar == null) {
                throw new IllegalArgumentException("Missing precision value.");
            }
            if (jVar.ordinal() < p(m0Var).ordinal()) {
                switch (a.f114124a[jVar.ordinal()]) {
                    case 1:
                        return m0.f1(m0Var.f114120a);
                    case 2:
                        return m0.g1(m0Var.f114120a, m0Var.f114121b);
                    case 3:
                        return m0.h1(m0Var.f114120a, m0Var.f114121b, m0Var.f114122c);
                    case 4:
                        return m0.i1(m0Var.f114120a, m0Var.f114121b, m0Var.f114122c, (m0Var.f114123d / 1000000) * 1000000);
                    case 5:
                        return m0.i1(m0Var.f114120a, m0Var.f114121b, m0Var.f114122c, (m0Var.f114123d / 1000) * 1000);
                    case 6:
                        break;
                    default:
                        throw new UnsupportedOperationException(jVar.name());
                }
            }
            return m0Var;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(m0 m0Var) {
            return null;
        }

        h(a aVar) {
        }
    }

    /* JADX INFO: compiled from: PlainTime.java */
    private static class i implements net.time4j.engine.a0<m0, m0> {
        private i() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> b(m0 m0Var) {
            return null;
        }

        public net.time4j.engine.q<?> c(m0 m0Var) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public m0 u(m0 m0Var) {
            return m0.f114110q;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public m0 v(m0 m0Var) {
            return m0.f114107p;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public m0 p(m0 m0Var) {
            return m0Var;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(m0 m0Var, m0 m0Var2) {
            return m0Var2 != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public m0 o(m0 m0Var, m0 m0Var2, boolean z10) {
            if (m0Var2 != null) {
                return m0Var2;
            }
            throw new IllegalArgumentException("Missing time value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(m0 m0Var) {
            return null;
        }

        i(a aVar) {
        }
    }

    static {
        f114096e = Boolean.getBoolean("net.time4j.format.iso.decimal.dot") ? org.apache.commons.io.j.f116242a : ',';
        f114100i = new BigDecimal(60);
        f114101j = new BigDecimal(3600);
        f114102k = new BigDecimal(1000000000);
        f114103l = new BigDecimal("24");
        f114104m = new BigDecimal("23.999999999999999");
        f114105n = new BigDecimal("59.999999999999999");
        f114106o = new m0[25];
        for (int i10 = 0; i10 <= 24; i10++) {
            f114106o[i10] = new m0(i10, 0, 0, 0, false);
        }
        m0[] m0VarArr = f114106o;
        m0 m0Var = m0VarArr[0];
        f114107p = m0Var;
        m0 m0Var2 = m0VarArr[24];
        f114110q = m0Var2;
        y0 y0Var = y0.f114469a;
        f114111r = y0Var;
        f114112s = y0Var;
        net.time4j.d dVar = net.time4j.d.AM_PM_OF_DAY;
        f114113t = dVar;
        w wVarP = w.P("CLOCK_HOUR_OF_AMPM", false);
        f114114u = wVarP;
        w wVarP2 = w.P("CLOCK_HOUR_OF_DAY", true);
        f114115v = wVarP2;
        w wVarQ = w.Q("DIGITAL_HOUR_OF_AMPM", 3, 0, 11, 'K');
        f114116w = wVarQ;
        w wVarQ2 = w.Q("DIGITAL_HOUR_OF_DAY", 4, 0, 23, 'H');
        f114117x = wVarQ2;
        w wVarQ3 = w.Q("HOUR_FROM_0_TO_24", 5, 0, 23, 'H');
        f114118y = wVarQ3;
        w wVarQ4 = w.Q("MINUTE_OF_HOUR", 6, 0, 59, 'm');
        f114119z = wVarQ4;
        w wVarQ5 = w.Q("MINUTE_OF_DAY", 7, 0, 1439, (char) 0);
        A = wVarQ5;
        w wVarQ6 = w.Q("SECOND_OF_MINUTE", 8, 0, 59, 's');
        B = wVarQ6;
        w wVarQ7 = w.Q("SECOND_OF_DAY", 9, 0, 86399, (char) 0);
        C = wVarQ7;
        w wVarQ8 = w.Q("MILLI_OF_SECOND", 10, 0, 999, (char) 0);
        D = wVarQ8;
        w wVarQ9 = w.Q("MICRO_OF_SECOND", 11, 0, 999999, (char) 0);
        E = wVarQ9;
        w wVarQ10 = w.Q("NANO_OF_SECOND", 12, 0, 999999999, 'S');
        F = wVarQ10;
        w wVarQ11 = w.Q("MILLI_OF_DAY", 13, 0, 86399999, 'A');
        G = wVarQ11;
        a0 a0VarP = a0.P("MICRO_OF_DAY", 0L, 86399999999L);
        H = a0VarP;
        a0 a0VarP2 = a0.P("NANO_OF_DAY", 0L, 86399999999999L);
        I = a0VarP2;
        o oVar = new o("DECIMAL_HOUR", f114104m);
        L = oVar;
        BigDecimal bigDecimal = f114105n;
        o oVar2 = new o("DECIMAL_MINUTE", bigDecimal);
        M = oVar2;
        o oVar3 = new o("DECIMAL_SECOND", bigDecimal);
        Q = oVar3;
        net.time4j.engine.q<j> qVar = o0.f114164d;
        X = qVar;
        HashMap map = new HashMap();
        K0(map, y0Var);
        K0(map, dVar);
        map.put(wVarP.name(), wVarP);
        map.put(wVarP2.name(), wVarP2);
        map.put(wVarQ.name(), wVarQ);
        map.put(wVarQ2.name(), wVarQ2);
        map.put(wVarQ3.name(), wVarQ3);
        map.put(wVarQ4.name(), wVarQ4);
        map.put(wVarQ5.name(), wVarQ5);
        map.put(wVarQ6.name(), wVarQ6);
        map.put(wVarQ7.name(), wVarQ7);
        map.put(wVarQ8.name(), wVarQ8);
        map.put(wVarQ9.name(), wVarQ9);
        map.put(wVarQ10.name(), wVarQ10);
        map.put(wVarQ11.name(), wVarQ11);
        map.put(a0VarP.name(), a0VarP);
        map.put(a0VarP2.name(), a0VarP2);
        map.put(oVar.name(), oVar);
        map.put(oVar2.name(), oVar2);
        map.put(oVar3.name(), oVar3);
        Y = Collections.unmodifiableMap(map);
        b bVar = new b(oVar, f114103l);
        Z = bVar;
        b bVar2 = new b(oVar2, bigDecimal);
        f114108p0 = bVar2;
        b bVar3 = new b(oVar3, bigDecimal);
        f114109p1 = bVar3;
        j0.c cVarN = j0.c.n(y.class, m0.class, new f(), m0Var, m0Var2);
        cVarN.f(y0Var, new i());
        cVarN.f(dVar, new g());
        d dVar2 = new d(wVarP, 1, 12);
        j jVar = j.HOURS;
        cVarN.g(wVarP, dVar2, jVar);
        cVarN.g(wVarP2, new d(wVarP2, 1, 24), jVar);
        cVarN.g(wVarQ, new d(wVarQ, 0, 11), jVar);
        cVarN.g(wVarQ2, new d(wVarQ2, 0, 23), jVar);
        cVarN.g(wVarQ3, new d(wVarQ3, 0, 24), jVar);
        d dVar3 = new d(wVarQ4, 0, 59);
        j jVar2 = j.MINUTES;
        cVarN.g(wVarQ4, dVar3, jVar2);
        cVarN.g(wVarQ5, new d(wVarQ5, 0, 1440), jVar2);
        d dVar4 = new d(wVarQ6, 0, 59);
        j jVar3 = j.SECONDS;
        cVarN.g(wVarQ6, dVar4, jVar3);
        cVarN.g(wVarQ7, new d(wVarQ7, 0, 86400), jVar3);
        d dVar5 = new d(wVarQ8, 0, 999);
        j jVar4 = j.MILLIS;
        cVarN.g(wVarQ8, dVar5, jVar4);
        d dVar6 = new d(wVarQ9, 0, 999999);
        j jVar5 = j.MICROS;
        cVarN.g(wVarQ9, dVar6, jVar5);
        d dVar7 = new d(wVarQ10, 0, 999999999);
        j jVar6 = j.NANOS;
        cVarN.g(wVarQ10, dVar7, jVar6);
        cVarN.g(wVarQ11, new d(wVarQ11, 0, 86400000), jVar4);
        cVarN.g(a0VarP, new e(a0VarP, 0L, 86400000000L), jVar5);
        cVarN.g(a0VarP2, new e(a0VarP2, 0L, 86400000000000L), jVar6);
        cVarN.f(oVar, bVar);
        cVarN.f(oVar2, bVar2);
        cVarN.f(oVar3, bVar3);
        cVarN.f(qVar, new h());
        o1(cVarN);
        p1(cVarN);
        Q1 = cVarN.c();
    }

    private m0(int i10, int i11, int i12, int i13, boolean z10) {
        if (z10) {
            C0(i10);
            D0(i11);
            F0(i12);
            E0(i13);
            if (i10 == 24 && (i11 | i12 | i13) != 0) {
                throw new IllegalArgumentException("T24:00:00 exceeded.");
            }
        }
        this.f114120a = (byte) i10;
        this.f114121b = (byte) i11;
        this.f114122c = (byte) i12;
        this.f114123d = i13;
    }

    public static <S> net.time4j.engine.x<S> A0(net.time4j.engine.y<S, m0> yVar) {
        return new net.time4j.engine.g(yVar, Q1);
    }

    public static net.time4j.engine.j0<y, m0> B0() {
        return Q1;
    }

    private static void C0(long j10) {
        if (j10 < 0 || j10 > 24) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("HOUR_OF_DAY out of range: ", j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D0(long j10) {
        if (j10 < 0 || j10 > 59) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("MINUTE_OF_HOUR out of range: ", j10));
        }
    }

    private static void E0(int i10) {
        if (i10 < 0 || i10 >= 1000000000) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("NANO_OF_SECOND out of range: ", i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F0(long j10) {
        if (j10 < 0 || j10 > 59) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("SECOND_OF_MINUTE out of range: ", j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m0 H0(long j10, int i10) {
        int i11 = (((int) (j10 % 1000000)) * 1000) + i10;
        int i12 = (int) (j10 / 1000000);
        int i13 = i12 % 60;
        int i14 = i12 / 60;
        return j1(i14 / 60, i14 % 60, i13, i11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m0 I0(int i10, int i11) {
        int i12 = ((i10 % 1000) * 1000000) + i11;
        int i13 = i10 / 1000;
        int i14 = i13 % 60;
        int i15 = i13 / 60;
        return j1(i15 / 60, i15 % 60, i14, i12, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m0 J0(long j10) {
        int i10 = (int) (j10 % androidx.media3.common.z.f49248k);
        int i11 = (int) (j10 / androidx.media3.common.z.f49248k);
        int i12 = i11 % 60;
        int i13 = i11 / 60;
        return j1(i13 / 60, i13 % 60, i12, i10, true);
    }

    private static void K0(Map<String, Object> map, net.time4j.engine.q<?> qVar) {
        map.put(qVar.name(), qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long L0(long j10, long j11) {
        return j10 >= 0 ? j10 / j11 : ((j10 + 1) / j11) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long O0(long j10, long j11) {
        return j10 - (j11 * (j10 >= 0 ? j10 / j11 : ((j10 + 1) / j11) - 1));
    }

    static m0 P0(net.time4j.base.f fVar, net.time4j.tz.p pVar) {
        long j10 = fVar.j() + ((long) pVar.m());
        int iL = pVar.l() + fVar.a();
        if (iL < 0) {
            iL += 1000000000;
            j10--;
        } else if (iL >= 1000000000) {
            iL -= 1000000000;
            j10++;
        }
        int iD = net.time4j.base.c.d(j10, 86400);
        int i10 = iD % 60;
        int i11 = iD / 60;
        return j1(i11 / 60, i11 % 60, i10, iL, true);
    }

    public static m0 Q0(net.time4j.base.g gVar) {
        return gVar instanceof m0 ? (m0) gVar : gVar instanceof n0 ? ((n0) gVar).k0() : j1(gVar.b(), gVar.c(), gVar.q(), gVar.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long S0() {
        return (((long) this.f114120a) * 3600000000000L) + (((long) this.f114121b) * 60000000000L) + (((long) this.f114122c) * androidx.media3.common.z.f49248k) + ((long) this.f114123d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean X0() {
        return ((this.f114121b | this.f114122c) | this.f114123d) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y0() {
        return (this.f114122c | this.f114123d) == 0;
    }

    static Object b1(String str) {
        return Y.get(str);
    }

    public static m0 c1() {
        return f114110q;
    }

    public static m0 d1() {
        return f114107p;
    }

    public static m0 e1() {
        return k1.g().e().L0();
    }

    public static m0 f1(int i10) {
        C0(i10);
        return f114106o[i10];
    }

    public static m0 g1(int i10, int i11) {
        return i11 == 0 ? f1(i10) : new m0(i10, i11, 0, 0, true);
    }

    public static m0 h1(int i10, int i11, int i12) {
        return (i11 | i12) == 0 ? f1(i10) : new m0(i10, i11, i12, 0, true);
    }

    public static m0 i1(int i10, int i11, int i12, int i13) {
        return j1(i10, i11, i12, i13, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m0 j1(int i10, int i11, int i12, int i13, boolean z10) {
        return ((i11 | i12) | i13) == 0 ? z10 ? f1(i10) : f114106o[i10] : new m0(i10, i11, i12, i13, z10);
    }

    public static m0 k1(BigDecimal bigDecimal) {
        return Z.o(null, bigDecimal, false);
    }

    public static m0 l1(String str, net.time4j.format.t<m0> tVar) {
        try {
            return tVar.j(str);
        } catch (ParseException e10) {
            throw new ChronoException(e10.getMessage(), (Throwable) e10);
        }
    }

    static void n1(StringBuilder sb2, int i10) {
        sb2.append(f114096e);
        String string = Integer.toString(i10);
        int i11 = i10 % 1000000 == 0 ? 3 : i10 % 1000 == 0 ? 6 : 9;
        for (int length = string.length(); length < 9; length++) {
            sb2.append('0');
        }
        int length2 = (string.length() + i11) - 9;
        for (int i12 = 0; i12 < length2; i12++) {
            sb2.append(string.charAt(i12));
        }
    }

    private static void o1(j0.c<y, m0> cVar) {
        for (net.time4j.engine.s sVar : net.time4j.base.d.c().g(net.time4j.engine.s.class)) {
            if (sVar.c(m0.class)) {
                cVar.h(sVar);
            }
        }
        cVar.h(new n.c());
    }

    private static void p1(j0.c<y, m0> cVar) {
        Set<? extends y> setAllOf = EnumSet.allOf(j.class);
        for (j jVar : j.values()) {
            cVar.j(jVar, new c(jVar, null), jVar.getLength(), setAllOf);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 2);
    }

    private static void z0(int i10, StringBuilder sb2) {
        if (i10 < 10) {
            sb2.append('0');
        }
        sb2.append(i10);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    @Override // net.time4j.engine.m0, java.lang.Comparable
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public int compareTo(m0 m0Var) {
        int i10 = this.f114120a - m0Var.f114120a;
        if (i10 == 0 && (i10 = this.f114121b - m0Var.f114121b) == 0 && (i10 = this.f114122c - m0Var.f114122c) == 0) {
            i10 = this.f114123d - m0Var.f114123d;
        }
        if (i10 < 0) {
            return -1;
        }
        return i10 == 0 ? 0 : 1;
    }

    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    protected net.time4j.engine.j0<y, m0> z() {
        return Q1;
    }

    protected m0 R0() {
        return this;
    }

    boolean T0(net.time4j.engine.q<?> qVar) {
        if (qVar == G && this.f114123d % 1000000 != 0) {
            return true;
        }
        if (qVar == f114118y && !X0()) {
            return true;
        }
        if (qVar == A && !Y0()) {
            return true;
        }
        if (qVar != C || this.f114123d == 0) {
            return qVar == H && this.f114123d % 1000 != 0;
        }
        return true;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public boolean n(m0 m0Var) {
        return compareTo(m0Var) > 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public boolean h(m0 m0Var) {
        return compareTo(m0Var) < 0;
    }

    public boolean Z0() {
        return X0() && this.f114120a % com.google.common.base.c.B == 0;
    }

    @Override // net.time4j.base.g
    public int a() {
        return this.f114123d;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public boolean r(m0 m0Var) {
        return compareTo(m0Var) == 0;
    }

    @Override // net.time4j.base.g
    public int b() {
        return this.f114120a;
    }

    @Override // net.time4j.base.g
    public int c() {
        return this.f114121b;
    }

    @Override // net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (this.f114120a == m0Var.f114120a && this.f114121b == m0Var.f114121b && this.f114122c == m0Var.f114122c && this.f114123d == m0Var.f114123d) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.m0
    public int hashCode() {
        return (this.f114123d * 37) + (this.f114122c * com.google.common.base.c.f81827r) + (this.f114121b * 60) + this.f114120a;
    }

    public String m1(net.time4j.format.t<m0> tVar) {
        return tVar.b(this);
    }

    @Override // net.time4j.base.g
    public int q() {
        return this.f114122c;
    }

    public m q1(long j10, j jVar) {
        return c.e(this, j10, jVar);
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(19);
        sb2.append('T');
        z0(this.f114120a, sb2);
        if ((this.f114121b | this.f114122c | this.f114123d) != 0) {
            sb2.append(':');
            z0(this.f114121b, sb2);
            if ((this.f114122c | this.f114123d) != 0) {
                sb2.append(':');
                z0(this.f114122c, sb2);
                int i10 = this.f114123d;
                if (i10 != 0) {
                    n1(sb2, i10);
                }
            }
        }
        return sb2.toString();
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return Q1;
    }
}