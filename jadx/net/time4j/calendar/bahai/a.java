package net.time4j.calendar.bahai;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.text.ParsePosition;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.time4j.calendar.astro.j;
import net.time4j.calendar.o0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.a0;
import net.time4j.engine.b0;
import net.time4j.engine.d0;
import net.time4j.engine.e0;
import net.time4j.engine.g0;
import net.time4j.engine.j0;
import net.time4j.engine.p0;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.z;
import net.time4j.format.u;
import net.time4j.format.v;
import net.time4j.format.x;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.w0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: BadiCalendar.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("bahai")
public final class a extends net.time4j.engine.n<n, a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final net.time4j.engine.c<net.time4j.calendar.bahai.f> f113112f = net.time4j.format.a.e("FORMATTED_CONTENT", net.time4j.calendar.bahai.f.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final net.time4j.calendar.astro.j f113113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f113114h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f113115i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f113116j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f113117k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f113118l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f113119m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f113120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @d0(dynamic = true, format = "G")
    public static final q<net.time4j.calendar.bahai.c> f113121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @d0(alt = "y", dynamic = true, format = "Y")
    public static final o0<Integer, a> f113122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @d0(alt = "k", dynamic = true, format = "K")
    public static final q<Integer> f113123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @d0(alt = "v", dynamic = true, format = "V")
    public static final o0<Integer, a> f113124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @d0(alt = "x", dynamic = true, format = "X")
    public static final v<Integer> f113125s;
    private static final long serialVersionUID = 7091925253640345123L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @d0(alt = "m", dynamic = true, format = "M")
    public static final o0<net.time4j.calendar.bahai.e, a> f113126t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @d0(dynamic = true, format = "A")
    public static final q<net.time4j.calendar.bahai.d> f113127u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @d0(alt = "d", dynamic = true, format = "D")
    public static final o0<Integer, a> f113128v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final o0<Integer, a> f113129w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @d0(dynamic = true, format = "E")
    public static final o0<g1, a> f113130x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final net.time4j.engine.l<a> f113131y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final j0<n, a> f113132z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f113133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f113134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f113135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f113136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f113137e;

    /* JADX INFO: renamed from: net.time4j.calendar.bahai.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadiCalendar.java */
    static class C1222a extends net.time4j.calendar.service.i<net.time4j.calendar.bahai.c, a> {
        C1222a(String str, Class cls, Class cls2, char c10) {
            super(str, cls, cls2, c10);
        }

        @Override // net.time4j.calendar.service.i
        protected u N(net.time4j.engine.d dVar, net.time4j.format.m mVar, boolean z10) {
            return net.time4j.calendar.bahai.c.a((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (x) dVar.b(net.time4j.format.a.f113525g, x.WIDE));
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    static class b extends net.time4j.calendar.service.j<a> {
        b(String str, Class cls, int i10, int i11, char c10) {
            super(str, cls, i10, i11, c10);
        }

        @Override // net.time4j.format.d, net.time4j.engine.e, net.time4j.engine.q
        public String S(Locale locale) {
            return net.time4j.format.b.d("bahai", locale).o().get("K");
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    static class c extends net.time4j.calendar.service.j<a> {
        c(String str, Class cls, int i10, int i11, char c10) {
            super(str, cls, i10, i11, c10);
        }

        @Override // net.time4j.format.d, net.time4j.engine.e, net.time4j.engine.q
        public String S(Locale locale) {
            return net.time4j.format.b.d("bahai", locale).o().get("V");
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113138a;

        static {
            int[] iArr = new int[n.values().length];
            f113138a = iArr;
            try {
                iArr[n.VAHID_CYCLES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113138a[n.YEARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113138a[n.MONTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113138a[n.WEEKS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113138a[n.DAYS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class e extends net.time4j.calendar.service.k<a> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final e f113139i = new e();
        private static final long serialVersionUID = -1733732651700208755L;

        private e() {
            super(a.class, a.L0());
        }

        private u n0(net.time4j.engine.d dVar) {
            return net.time4j.format.b.d("bahai", a.R0(dVar)).p("D", g1.class, a.P0(dVar).a());
        }

        @Override // net.time4j.calendar.service.i, net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
            appendable.append(n0(dVar).g(((g1) pVar.v(this)).i(2)));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        @Override // net.time4j.calendar.service.i, net.time4j.format.v
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public g1 z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            return ((g1) n0(dVar).d(charSequence, parsePosition, g1.class, dVar)).i(-2);
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class f implements a0<a, net.time4j.calendar.bahai.c> {
        private f() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(a aVar) {
            return a.f113122p;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(a aVar) {
            return a.f113122p;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.c u(a aVar) {
            return net.time4j.calendar.bahai.c.BAHAI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.c v(a aVar) {
            return net.time4j.calendar.bahai.c.BAHAI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.c p(a aVar) {
            return net.time4j.calendar.bahai.c.BAHAI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(a aVar, net.time4j.calendar.bahai.c cVar) {
            return cVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a o(a aVar, net.time4j.calendar.bahai.c cVar, boolean z10) {
            if (cVar != null) {
                return aVar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        f(C1222a c1222a) {
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class g implements net.time4j.engine.o0<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f113140a;

        g(n nVar) {
            this.f113140a = nVar;
        }

        private static int e(a aVar) {
            return ((f(aVar) * 19) + (aVar.b1() ? 18 : aVar.S0().d())) - 1;
        }

        private static int f(a aVar) {
            return ((((aVar.f113134b - 1) + ((aVar.f113133a - 1) * 19)) * 19) + aVar.f113135c) - 1;
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a b(a aVar, long j10) {
            int i10 = d.f113138a[this.f113140a.ordinal()];
            if (i10 == 1) {
                j10 = net.time4j.base.c.i(j10, 19L);
            } else if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        j10 = net.time4j.base.c.i(j10, 7L);
                    } else if (i10 != 5) {
                        throw new UnsupportedOperationException(this.f113140a.name());
                    }
                    return (a) a.f113131y.f(net.time4j.base.c.f(a.f113131y.a(aVar), j10));
                }
                long jF = net.time4j.base.c.f(e(aVar), j10);
                int iG = net.time4j.base.c.g(net.time4j.base.c.b(jF, 6859)) + 1;
                int iD = net.time4j.base.c.d(jF, 6859);
                int iA = net.time4j.base.c.a(iD, 361) + 1;
                int iC = net.time4j.base.c.c(iD, 361);
                return a.i1(iG, iA, net.time4j.base.c.a(iC, 19) + 1, net.time4j.calendar.bahai.e.e(net.time4j.base.c.c(iC, 19) + 1), aVar.b1() ? 19 : aVar.f113137e);
            }
            long jF2 = net.time4j.base.c.f(f(aVar), j10);
            int iG2 = net.time4j.base.c.g(net.time4j.base.c.b(jF2, 361)) + 1;
            int iD2 = net.time4j.base.c.d(jF2, 361);
            int iA2 = net.time4j.base.c.a(iD2, 19) + 1;
            int iC2 = net.time4j.base.c.c(iD2, 19) + 1;
            return a.i1(iG2, iA2, iC2, aVar.O0(), (aVar.f113137e != 5 || a.d1(iG2, iA2, iC2)) ? aVar.f113137e : 4);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(a aVar, a aVar2) {
            int i10 = d.f113138a[this.f113140a.ordinal()];
            if (i10 == 1) {
                n nVar = n.YEARS;
                nVar.getClass();
                return aVar.U(aVar2, nVar) / 19;
            }
            if (i10 == 2) {
                int iF = f(aVar2) - f(aVar);
                if (iF > 0 && aVar2.K0() < aVar.K0()) {
                    iF--;
                } else if (iF < 0 && aVar2.K0() > aVar.K0()) {
                    iF++;
                }
                return iF;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 == 5) {
                        return a.f113131y.a(aVar2) - a.f113131y.a(aVar);
                    }
                    throw new UnsupportedOperationException(this.f113140a.name());
                }
                n nVar2 = n.DAYS;
                nVar2.getClass();
                return aVar.U(aVar2, nVar2) / 7;
            }
            long jE = e(aVar2) - e(aVar);
            boolean zB1 = aVar.b1();
            int i11 = aVar.f113137e;
            if (zB1) {
                i11 += 19;
            }
            boolean zB12 = aVar2.b1();
            int i12 = aVar2.f113137e;
            if (zB12) {
                i12 += 19;
            }
            return (jE <= 0 || i12 >= i11) ? (jE >= 0 || i12 <= i11) ? jE : jE + 1 : jE - 1;
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class h implements e0<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113141a;

        h(int i10) {
            this.f113141a = i10;
        }

        private int f(a aVar) {
            int i10 = this.f113141a;
            if (i10 == 0) {
                return 3;
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return aVar.c1() ? 366 : 365;
                    }
                    if (i10 == 5) {
                        return 1083;
                    }
                    throw new UnsupportedOperationException("Unknown element index: " + this.f113141a);
                }
                if (aVar.b1()) {
                    return aVar.c1() ? 5 : 4;
                }
            }
            return 19;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(a aVar) {
            int i10 = this.f113141a;
            if (i10 == 0) {
                return a.f113124r;
            }
            if (i10 == 1) {
                return a.f113125s;
            }
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return null;
                }
                if (i10 != 5) {
                    throw new UnsupportedOperationException("Unknown element index: " + this.f113141a);
                }
            }
            return a.f113126t;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(a aVar) {
            int i10 = this.f113141a;
            if (i10 == 0) {
                return a.f113124r;
            }
            if (i10 == 1) {
                return a.f113125s;
            }
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return null;
                }
                if (i10 != 5) {
                    throw new UnsupportedOperationException("Unknown element index: " + this.f113141a);
                }
            }
            return a.f113126t;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(a aVar) {
            int i10 = this.f113141a;
            if (i10 == 0) {
                return aVar.f113133a;
            }
            if (i10 == 1) {
                return aVar.f113134b;
            }
            if (i10 == 2) {
                return aVar.f113135c;
            }
            if (i10 == 3) {
                return aVar.f113137e;
            }
            if (i10 == 4) {
                return aVar.K0();
            }
            if (i10 == 5) {
                return aVar.X0();
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113141a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(a aVar) {
            return Integer.valueOf(f(aVar));
        }

        public Integer j(a aVar) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer p(a aVar) {
            return Integer.valueOf(getInt(aVar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean k(a aVar, int i10) {
            return 1 <= i10 && f(aVar) >= i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean l(a aVar, Integer num) {
            return num != null && k(aVar, num.intValue());
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a d(a aVar, int i10, boolean z10) {
            if (!k(aVar, i10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
            }
            int i11 = aVar.f113137e;
            int i12 = this.f113141a;
            if (i12 == 0) {
                return new a(i10, aVar.f113134b, aVar.f113135c, aVar.f113136d, (i11 == 5 && aVar.b1() && !a.d1(i10, aVar.f113134b, aVar.f113135c)) ? 4 : i11, null);
            }
            if (i12 == 1) {
                return new a(aVar.f113133a, i10, aVar.f113135c, aVar.f113136d, (i11 == 5 && aVar.b1() && !a.d1(aVar.f113133a, i10, aVar.f113135c)) ? 4 : i11, null);
            }
            if (i12 == 2) {
                return new a(aVar.f113133a, aVar.f113134b, i10, aVar.f113136d, (i11 == 5 && aVar.b1() && !a.d1(aVar.f113133a, aVar.f113134b, i10)) ? 4 : i11, null);
            }
            if (i12 == 3) {
                return new a(aVar.f113133a, aVar.f113134b, aVar.f113135c, aVar.f113136d, i10, null);
            }
            if (i12 == 4) {
                return aVar.l1(i10);
            }
            if (i12 != 5) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f113141a);
            }
            int i13 = i10 - 1;
            int iA = net.time4j.base.c.a(i13, 361);
            int i14 = iA + 1;
            int iA2 = net.time4j.base.c.a((i10 - (iA * 361)) - 1, 19) + 1;
            int iC = net.time4j.base.c.c(i13, 19) + 1;
            if (i11 == 5 && aVar.b1() && !a.d1(i14, iA2, iC)) {
                i11 = 4;
            }
            return a.i1(i14, iA2, iC, aVar.O0(), i11);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a o(a aVar, Integer num, boolean z10) {
            if (num != null) {
                return d(aVar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing new value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            return 1;
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class i extends net.time4j.engine.e<net.time4j.calendar.bahai.d> implements v<net.time4j.calendar.bahai.d>, a0<a, net.time4j.calendar.bahai.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f113142a = new i();
        private static final long serialVersionUID = -772152174221291354L;

        private i() {
            super("AYYAM_I_HA");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private u L(Locale locale, net.time4j.engine.d dVar) {
            String str;
            net.time4j.calendar.bahai.f fVar = (net.time4j.calendar.bahai.f) dVar.b(a.f113112f, net.time4j.calendar.bahai.f.TRANSCRIPTION);
            net.time4j.format.b bVarD = net.time4j.format.b.d("bahai", locale);
            if (fVar == net.time4j.calendar.bahai.f.MEANING) {
                str = bVarD.o().containsKey("a") ? "a" : "A";
            }
            return bVarD.p(str, net.time4j.calendar.bahai.d.class, new String[0]);
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            appendable.append(L((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), dVar).g((net.time4j.calendar.bahai.d) pVar.v(this)));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public q<?> r(a aVar) {
            return a.f113128v;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public q<?> a(a aVar) {
            return a.f113128v;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.d y0() {
            return net.time4j.calendar.bahai.d.AYYAM_I_HA;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.d Y0() {
            return net.time4j.calendar.bahai.d.AYYAM_I_HA;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public String S(Locale locale) {
            return net.time4j.calendar.bahai.d.AYYAM_I_HA.a(locale);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.d u(a aVar) {
            return net.time4j.calendar.bahai.d.AYYAM_I_HA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.d v(a aVar) {
            return net.time4j.calendar.bahai.d.AYYAM_I_HA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.d p(a aVar) {
            if (aVar.b1()) {
                return net.time4j.calendar.bahai.d.AYYAM_I_HA;
            }
            throw new ChronoException("The actual calendar date is not an intercalary day: " + aVar);
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean l(a aVar, net.time4j.calendar.bahai.d dVar) {
            return dVar == net.time4j.calendar.bahai.d.AYYAM_I_HA;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.d z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            return (net.time4j.calendar.bahai.d) L((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), dVar).d(charSequence, parsePosition, net.time4j.calendar.bahai.d.class, dVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public a o(a aVar, net.time4j.calendar.bahai.d dVar, boolean z10) {
            if (dVar == net.time4j.calendar.bahai.d.AYYAM_I_HA) {
                return new a(aVar.f113133a, aVar.f113134b, aVar.f113135c, 0, Math.min(aVar.f113137e, aVar.c1() ? 5 : 4), null);
            }
            throw new IllegalArgumentException("Expected Ayyam-i-Ha: " + dVar);
        }

        @Override // net.time4j.engine.q
        public Class<net.time4j.calendar.bahai.d> getType() {
            return net.time4j.calendar.bahai.d.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'A';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class j implements net.time4j.engine.u<a> {
        private j() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.k kVarG;
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                kVarG = (net.time4j.tz.k) dVar.a(cVar);
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                kVarG = net.time4j.tz.l.e0().G();
            }
            return (a) net.time4j.d0.B0(eVar.a()).i1(a.f113132z, kVarG, (g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a d(r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            boolean z12;
            int iQ0;
            int i10;
            int i11;
            int i12;
            int iS = rVar.s(a.f113123q);
            if (iS == Integer.MIN_VALUE) {
                iS = 1;
            } else if (iS < 1 || iS > 3) {
                rVar.J(p0.ERROR_MESSAGE, "Major cycle out of range: " + iS);
                return null;
            }
            int iS2 = rVar.s(a.f113124r);
            if (iS2 == Integer.MIN_VALUE) {
                z12 = false;
            } else {
                if (iS2 < 1 || iS2 > 19) {
                    rVar.J(p0.ERROR_MESSAGE, "Vahid cycle out of range: " + iS2);
                    return null;
                }
                z12 = true;
            }
            int iS3 = rVar.s(a.f113125s);
            if (iS3 == Integer.MIN_VALUE) {
                o0<Integer, a> o0Var = a.f113122p;
                if (!rVar.o(o0Var)) {
                    rVar.J(p0.ERROR_MESSAGE, "Missing year-of-vahid.");
                    return null;
                }
                a aVar = (a) ((a) a.G0().n0()).H(o0Var, rVar.s(o0Var));
                iQ0 = aVar.Q0();
                int iW0 = aVar.W0();
                iS3 = aVar.Y0();
                i10 = 19;
                i11 = iW0;
            } else {
                if (!z12) {
                    rVar.J(p0.ERROR_MESSAGE, "Missing vahid cycle.");
                    return null;
                }
                if (iS3 < 1 || iS3 > 19) {
                    rVar.J(p0.ERROR_MESSAGE, "Badi year-of-vahid out of range: " + iS3);
                    return null;
                }
                iQ0 = iS;
                i10 = 19;
                i11 = iS2;
            }
            o0<net.time4j.calendar.bahai.e, a> o0Var2 = a.f113126t;
            if (rVar.o(o0Var2)) {
                int iD = ((net.time4j.calendar.bahai.e) rVar.v(o0Var2)).d();
                int iS4 = rVar.s(a.f113128v);
                if (iS4 >= 1 && iS4 <= i10) {
                    return new a(iQ0, i11, iS3, iD, iS4, null);
                }
                rVar.J(p0.ERROR_MESSAGE, "Invalid Badi date.");
                return null;
            }
            int i13 = 0;
            int i14 = iS3;
            if (rVar.o(a.f113127u)) {
                int iS5 = rVar.s(a.f113128v);
                if (iS5 >= 1) {
                    if (iS5 <= (a.d1(iQ0, i11, i14) ? 5 : 4)) {
                        return new a(iQ0, i11, i14, 0, iS5, null);
                    }
                }
                rVar.J(p0.ERROR_MESSAGE, "Invalid Badi date.");
                return null;
            }
            int iS6 = rVar.s(a.f113129w);
            boolean zD1 = a.d1(iQ0, i11, i14);
            if (iS6 != Integer.MIN_VALUE) {
                if (iS6 >= 1) {
                    if (iS6 <= (zD1 ? 366 : 365)) {
                        if (iS6 <= 342) {
                            int i15 = iS6 - 1;
                            int i16 = (i15 / 19) + 1;
                            i12 = (i15 % i10) + 1;
                            i13 = i16;
                        } else {
                            if (iS6 <= (zD1 ? 5 : 4) + 342) {
                                i12 = iS6 - 342;
                            } else {
                                i12 = (iS6 - (zD1 ? 5 : 4)) - 342;
                                i13 = i10;
                            }
                        }
                        return new a(iQ0, i11, i14, i13, i12, null);
                    }
                }
                rVar.J(p0.ERROR_MESSAGE, "Invalid Badi date.");
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(a aVar, net.time4j.engine.d dVar) {
            return aVar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return l0.Y0().g() - 1844;
        }

        @Override // net.time4j.engine.u
        public g0 p() {
            return g0.a(a.f113113g.L());
        }

        @Override // net.time4j.engine.u
        public String r(z zVar, Locale locale) {
            throw new UnsupportedOperationException("Localized format patterns are not available.");
        }

        j(C1222a c1222a) {
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class k extends net.time4j.calendar.service.i<net.time4j.calendar.bahai.e, a> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final k f113143h = new k();
        private static final long serialVersionUID = -5483090643555757806L;

        private k() {
            super("MONTH_OF_YEAR", a.class, net.time4j.calendar.bahai.e.class, 'M');
        }

        private u k0(net.time4j.engine.d dVar) {
            return net.time4j.format.b.d("bahai", a.R0(dVar)).p("M", net.time4j.calendar.bahai.e.class, a.P0(dVar).a());
        }

        @Override // net.time4j.calendar.service.i, net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
            appendable.append(k0(dVar).g((net.time4j.calendar.bahai.e) pVar.v(this)));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        @Override // net.time4j.calendar.service.i, net.time4j.format.v
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.e z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            return (net.time4j.calendar.bahai.e) k0(dVar).d(charSequence, parsePosition, net.time4j.calendar.bahai.e.class, dVar);
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class l implements a0<a, net.time4j.calendar.bahai.e> {
        private l() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(a aVar) {
            return a.f113128v;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(a aVar) {
            return a.f113128v;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.e u(a aVar) {
            return net.time4j.calendar.bahai.e.ALA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.e v(a aVar) {
            return net.time4j.calendar.bahai.e.BAHA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.bahai.e p(a aVar) {
            return aVar.S0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(a aVar, net.time4j.calendar.bahai.e eVar) {
            return eVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a o(a aVar, net.time4j.calendar.bahai.e eVar, boolean z10) {
            if (eVar != null) {
                return new a(aVar.f113133a, aVar.f113134b, aVar.f113135c, eVar.d(), aVar.b1() ? 19 : aVar.f113137e, null);
            }
            throw new IllegalArgumentException("Missing Badi month.");
        }

        l(C1222a c1222a) {
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class m implements net.time4j.engine.l<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f113144a = l0.x1(1844, 3, 21).d();

        private m() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(net.time4j.calendar.bahai.c.BAHAI);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return a.f113120n[a.f113120n.length - 1] - 1;
        }

        @Override // net.time4j.engine.l
        public long g() {
            return f113144a;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(a aVar) {
            int iT0 = aVar.T0();
            return iT0 < 2015 ? (l0.x1(iT0, 3, 21).d() + ((long) aVar.K0())) - 1 : (a.f113120n[iT0 - 2015] + r5) - 1;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a f(long j10) {
            if (j10 < f113144a) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Not defined before Bahai era: ", j10));
            }
            int i10 = 0;
            if (j10 < a.f113120n[0]) {
                l0 l0VarC1 = l0.C1(j10, b0.UTC);
                int iL = l0VarC1.l();
                int i11 = iL - 1843;
                int iU = l0VarC1.u();
                if (iU <= 2 || (iU == 3 && l0VarC1.w() < 21)) {
                    i11 = iL - 1844;
                }
                int i12 = i11 - 1;
                a aVar = new a(1, net.time4j.base.c.a(i12, 19) + 1, net.time4j.base.c.c(i12, 19) + 1, 1, 1, null);
                return aVar.l1(net.time4j.base.c.g((j10 - a(aVar)) + 1));
            }
            int length = a.f113120n.length - 2;
            while (i10 <= length) {
                int i13 = i10 + 1;
                if (j10 < a.f113120n[i13]) {
                    int iG = net.time4j.base.c.g((j10 - ((long) a.f113120n[i10])) + 1);
                    int i14 = i10 + 172;
                    int i15 = i10 + w.f117666f3;
                    return new a(net.time4j.base.c.a(i15, 361) + 1, net.time4j.base.c.a((i14 - (r5 * 361)) - 1, 19) + 1, net.time4j.base.c.c(i15, 19) + 1, 1, 1, null).l1(iG);
                }
                i10 = i13;
            }
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Out of range: ", j10));
        }

        m(C1222a c1222a) {
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    public enum n implements net.time4j.engine.w {
        VAHID_CYCLES(5.9958192384E8d),
        YEARS(3.155694336E7d),
        MONTHS(1641600.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        n(double d10) {
            this.length = d10;
        }

        public long a(a aVar, a aVar2) {
            return aVar.U(aVar2, this);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return this.length;
        }

        @Override // net.time4j.engine.w
        public boolean o() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class o implements a0<a, g1> {
        private o() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(a aVar) {
            return null;
        }

        public q<?> b(a aVar) {
            return null;
        }

        public q<?> c(a aVar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public g1 u(a aVar) {
            return (aVar.f113133a == 3 && aVar.f113134b == 19 && aVar.f113135c == 19 && aVar.f113136d == 19 && aVar.f113137e >= 14) ? g1.THURSDAY : g1.FRIDAY;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public g1 v(a aVar) {
            return (aVar.f113133a == 1 && aVar.f113134b == 1 && aVar.f113135c == 1 && aVar.f113136d == 1 && aVar.f113137e <= 2) ? g1.THURSDAY : g1.SATURDAY;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public g1 p(a aVar) {
            return aVar.J0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(a aVar, g1 g1Var) {
            if (g1Var == null) {
                return false;
            }
            i1 i1VarL0 = a.L0();
            int iE = g1Var.e(i1VarL0);
            return v(aVar).e(i1VarL0) <= iE && iE <= u(aVar).e(i1VarL0);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a o(a aVar, g1 g1Var, boolean z10) {
            if (g1Var == null) {
                throw new IllegalArgumentException("Missing weekday.");
            }
            i1 i1VarL0 = a.L0();
            return aVar.f0(net.time4j.engine.i.i(g1Var.e(i1VarL0) - aVar.J0().e(i1VarL0)));
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(a aVar) {
            return null;
        }

        o(C1222a c1222a) {
        }
    }

    /* JADX INFO: compiled from: BadiCalendar.java */
    private static class p extends net.time4j.format.d<Integer> implements v<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final p f113145b = new p();
        private static final long serialVersionUID = -8280579801733395557L;

        private p() {
            super("YEAR_OF_VAHID");
        }

        private u L(net.time4j.engine.d dVar) {
            return net.time4j.format.b.d("bahai", a.R0(dVar)).p("YOV", net.time4j.calendar.bahai.e.class, a.P0(dVar).a());
        }

        private static Class<net.time4j.calendar.bahai.e> N() {
            return net.time4j.calendar.bahai.e.class;
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            appendable.append(L(dVar).g(((net.time4j.calendar.bahai.e[]) net.time4j.calendar.bahai.e.class.getEnumConstants())[pVar.s(this) - 1]));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        public Integer P() {
            return 19;
        }

        public Integer Q() {
            return 1;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Integer z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            Enum enumD = L(dVar).d(charSequence, parsePosition, net.time4j.calendar.bahai.e.class, dVar);
            if (enumD == null) {
                return null;
            }
            return Integer.valueOf(enumD.ordinal() + 1);
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Object Y0() {
            return 1;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.q
        public Class<Integer> getType() {
            return Integer.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'X';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Object y0() {
            return 19;
        }
    }

    static {
        j.o oVarA = net.time4j.calendar.astro.j.A();
        oVarA.d(51, 25, 0.0d);
        oVarA.f(35, 42, 0.0d);
        oVarA.i(net.time4j.calendar.astro.k.TIME4J);
        f113113g = oVarA.b();
        f113120n = new int[]{15785, 16150, 16515, 16881, 17246, 17611, 17976, 18342, 18707, 19072, 19437, 19803, 20168, 20533, 20898, 21263, 21629, 21994, 22359, 22724, 23090, 23455, 23820, 24185, 24551, 24916, 25281, 25646, 26012, 26377, 26742, 27107, 27473, 27838, 28203, 28568, 28934, 29299, 29664, 30029, 30395, 30760, 31125, 31490, 31855, 32221, 32586, 32951, 33316, 33682, 34047, 34412, 34777, 35143, 35508, 35873, 36238, 36604, 36969, 37334, 37699, 38065, 38430, 38795, 39160, 39526, 39891, 40256, 40621, 40987, 41352, 41717, 42082, 42448, 42813, 43178, 43543, 43908, 44274, 44639, 45004, 45369, 45735, 46100, 46465, 46830, 47196, 47561, 47926, 48291, 48657, 49022, 49387, 49752, 50118, 50483, 50848, 51213, 51579, 51944, 52309, 52674, 53040, 53405, 53770, 54135, 54501, 54866, 55231, 55596, 55961, 56327, 56692, 57057, 57422, 57788, 58153, 58518, 58883, 59249, 59614, 59979, 60344, 60710, 61075, 61440, 61805, 62171, 62536, 62901, 63266, 63632, 63997, 64362, 64727, 65093, 65458, 65823, 66188, 66554, 66919, 67284, 67649, 68014, 68380, 68745, 69110, 69475, 69841, 70206, 70571, 70936, 71302, 71667, 72032, 72397, 72763, 73128, 73493, 73858, 74224, 74589, 74954, 75319, 75685, 76050, 76415, 76780, 77146, 77511, 77876, 78241, 78607, 78972, 79337, 79702, 80067, 80433, 80798, 81163, 81528, 81894, 82259, 82624, 82989, 83355, 83720, 84085, 84450, 84816, 85181, 85546, 85911, 86277, 86642, 87007, 87372, 87738, 88103, 88468, 88833, 89199, 89564, 89929, 90294, 90660, 91025, 91390, 91755, 92120, 92486, 92851, 93216, 93581, 93947, 94312, 94677, 95042, 95408, 95773, 96138, 96503, 96869, 97234, 97599, 97964, 98330, 98695, 99060, 99425, 99791, 100156, 100521, 100886, 101252, 101617, 101982, 102347, 102713, 103078, 103443, 103808, 104173, 104539, 104904, 105269, 105634, 106000, 106365, 106730, 107095, 107461, 107826, 108191, 108556, 108922, 109287, 109652, 110017, 110383, 110748, 111113, 111478, 111844, 112209, 112574, 112939, 113305, 113670, 114035, 114400, 114766, 115131, 115496, 115861, 116226, 116592, 116957, 117322, 117687, 118053, 118418, 118783, 119148, 119514, 119879, 120244, 120609, 120975, 121340, 121705, 122070, 122436, 122801, 123166, 123531, 123897, 124262, 124627, 124992, 125358, 125723, 126088, 126453, 126819, 127184, 127549, 127914, 128279, 128645, 129010, 129375, 129740, 130106, 130471, 130836, 131201, 131567, 131932, 132297, 132662, 133028, 133393, 133758, 134123, 134489, 134854, 135219, 135584, 135950, 136315, 136680, 137045, 137411, 137776, 138141, 138506, 138872, 139237, 139602, 139967, 140332, 140698, 141063, 141428, 141793, 142159, 142524, 142889, 143254, 143620, 143985, 144350, 144715, 145081, 145446, 145811, 146176, 146542, 146907, 147272, 147637, 148003, 148368, 148733, 149098, 149464, 149829, 150194, 150559, 150924, 151290, 151655, 152020, 152385, 152751, 153116, 153481, 153846, 154212, 154577, 154942, 155307, 155673, 156038, 156403, 156768, 157134, 157499, 157864, 158229, 158595, 158960, 159325, 159690, 160056, 160421, 160786, 161151, 161517, 161882, 162247, 162612, 162978, 163343, 163708, 164073, 164438, 164804, 165169, 165534, 165899, 166265, 166630, 166995, 167360, 167726, 168091, 168456, 168821, 169187, 169552, 169917, 170282, 170648, 171013, 171378, 171743, 172109, 172474, 172839, 173204, 173570, 173935, 174300, 174665, 175031, 175396, 175761, 176126, 176491, 176857, 177222, 177587, 177952, 178318, 178683, 179048, 179413, 179779, 180144, 180509, 180874, 181240, 181605, 181970, 182335, 182701, 183066, 183431, 183796, 184162, 184527, 184892, 185257, 185623, 185988, 186353, 186718, 187084, 187449, 187814, 188179, 188544, 188910, 189275, 189640, 190005, 190371, 190736, 191101, 191466, 191832, 192197, 192562, 192927, 193293, 193658, 194023, 194388, 194754, 195119, 195484, 195849, 196215, 196580, 196945, 197310, 197676, 198041, 198406, 198771, 199136, 199502, 199867, 200232, 200597, 200963, 201328, 201693, 202058, 202424, 202789, 203154, 203519, 203885, 204250, 204615, 204980, 205346, 205711, 206076, 206441, 206807, 207172, 207537, 207902, 208268, 208633, 208998, 209363, 209729, 210094, 210459, 210824, 211189, 211555, 211920, 212285, 212650, 213016, 213381, 213746, 214111, 214477, 214842, 215207, 215572, 215938, 216303, 216668, 217033, 217399, 217764, 218129, 218494, 218860, 219225, 219590, 219955, 220321, 220686, 221051, 221416, 221782, 222147, 222512, 222877, 223242, 223608, 223973, 224338, 224703, 225069, 225434, 225799, 226164, 226530, 226895, 227260, 227625, 227991, 228356, 228721, 229086, 229452, 229817, 230182, 230547, 230913, 231278, 231643, 232008, 232374, 232739, 233104, 233469, 233835, 234200, 234565, 234930, 235295, 235661, 236026, 236391, 236756, 237122, 237487, 237852, 238217, 238583, 238948, 239313, 239678, 240044, 240409, 240774, 241139, 241505, 241870, 242235, 242600, 242966, 243331, 243696, 244061, 244427, 244792, 245157, 245522, 245888, 246253, 246618, 246983, 247348, 247714, 248079, 248444, 248809, 249175, 249540, 249905, 250270, 250636, 251001, 251366, 251731, 252097, 252462, 252827, 253192, 253558, 253923, 254288, 254653, 255019, 255384, 255749, 256114, 256480, 256845, 257210, 257575, 257941, 258306, 258671, 259036, 259401, 259767, 260132, 260497, 260862, 261228, 261593, 261958, 262323, 262689, 263054, 263419, 263784, 264150, 264515, 264880, 265245, 265611, 265976, 266341, 266706, 267072, 267437, 267802, 268167, 268533, 268898, 269263, 269628, 269994, 270359, 270724, 271089, 271454, 271820, 272185, 272550, 272915, 273281, 273646, 274011, 274376, 274742, 275107, 275472, 275837, 276203, 276568, 276933, 277298, 277664, 278029, 278394, 278759, 279125, 279490, 279855, 280220, 280586, 280951, 281316, 281681, 282047, 282412, 282777, 283142, 283507, 283873, 284238, 284603, 284968, 285334, 285699, 286064, 286429, 286795, 287160, 287525, 287890, 288256, 288621, 288986, 289351, 289717, 290082, 290447, 290812, 291178, 291543, 291908, 292273, 292639, 293004, 293369, 293734, 294100, 294465, 294830, 295195, 295560, 295926, 296291, 296656, 297021, 297387, 297752, 298117, 298482, 298848, 299213, 299578, 299943, 300309, 300674, 301039, 301404, 301770, 302135, 302500, 302865, 303231, 303596, 303961, 304326, 304692, 305057, 305422, 305787, 306153, 306518, 306883, 307248, 307613, 307979, 308344, 308709, 309074, 309440, 309805, 310170, 310535, 310901, 311266, 311631, 311996, 312362, 312727, 313092, 313457, 313823, 314188, 314553, 314918, 315284, 315649, 316014, 316379, 316745, 317110, 317475, 317840, 318206, 318571, 318936, 319301, 319666, 320032, 320397, 320762, 321127, 321493, 321858, 322223, 322588, 322954, 323319, 323684, 324049, 324415, 324780, 325145, 325510, 325876, 326241, 326606, 326971, 327337, 327702, 328067, 328432, 328798, 329163, 329528, 329893, 330259, 330624, 330989, 331354, 331719, 332085, 332450, 332815, 333180, 333546, 333911, 334276, 334641, 335007, 335372, 335737, 336102, 336468, 336833, 337198, 337563, 337929, 338294, 338659, 339024, 339390, 339755, 340120, 340485, 340851, 341216, 341581, 341946, 342312, 342677, 343042, 343407, 343772, 344138, 344503, 344868, 345233, 345599, 345964, 346329, 346694, 347060, 347425, 347790, 348155, 348521, 348886};
        C1222a c1222a = new C1222a("ERA", a.class, net.time4j.calendar.bahai.c.class, 'G');
        f113121o = c1222a;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", a.class, 1, 1083, 'Y');
        f113122p = jVar;
        b bVar = new b("KULL_I_SHAI", a.class, 1, 3, 'K');
        f113123q = bVar;
        c cVar = new c("VAHID", a.class, 1, 19, 'V');
        f113124r = cVar;
        p pVar = p.f113145b;
        f113125s = pVar;
        k kVar = k.f113143h;
        f113126t = kVar;
        i iVar = i.f113142a;
        f113127u = iVar;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_DIVISION", a.class, 1, 19, 'D');
        f113128v = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", a.class, 1, 365, (char) 0);
        f113129w = jVar3;
        e eVar = e.f113139i;
        f113130x = eVar;
        m mVar = new m();
        f113131y = mVar;
        j0.c cVarM = j0.c.m(n.class, a.class, new j(), mVar);
        cVarM.f(c1222a, new f());
        h hVar = new h(5);
        n nVar = n.YEARS;
        cVarM.g(jVar, hVar, nVar);
        cVarM.f(bVar, new h(0));
        h hVar2 = new h(1);
        n nVar2 = n.VAHID_CYCLES;
        cVarM.g(cVar, hVar2, nVar2);
        cVarM.g(pVar, new h(2), nVar);
        l lVar = new l();
        n nVar3 = n.MONTHS;
        cVarM.g(kVar, lVar, nVar3);
        cVarM.f(iVar, iVar);
        h hVar3 = new h(3);
        n nVar4 = n.DAYS;
        cVarM.g(jVar2, hVar3, nVar4);
        cVarM.g(jVar3, new h(4), nVar4);
        cVarM.g(eVar, new o(), nVar4);
        cVarM.j(nVar2, new g(nVar2), nVar2.getLength(), Collections.singleton(nVar));
        cVarM.j(nVar, new g(nVar), nVar.getLength(), Collections.singleton(nVar2));
        cVarM.i(nVar3, new g(nVar3), nVar3.getLength());
        n nVar5 = n.WEEKS;
        cVarM.j(nVar5, new g(nVar5), nVar5.getLength(), Collections.singleton(nVar4));
        cVarM.j(nVar4, new g(nVar4), nVar4.getLength(), Collections.singleton(nVar5));
        f113132z = cVarM.c();
    }

    /* synthetic */ a(int i10, int i11, int i12, int i13, int i14, C1222a c1222a) {
        this(i10, i11, i12, i13, i14);
    }

    public static j0<n, a> G0() {
        return f113132z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i1 L0() {
        g1 g1Var = g1.SATURDAY;
        return i1.m(g1Var, 1, g1Var, g1.SUNDAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static net.time4j.calendar.bahai.f P0(net.time4j.engine.d dVar) {
        return (net.time4j.calendar.bahai.f) dVar.b(f113112f, net.time4j.calendar.bahai.f.TRANSCRIPTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Locale R0(net.time4j.engine.d dVar) {
        return (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int T0() {
        return V0(this.f113133a, this.f113134b, this.f113135c);
    }

    private static int V0(int i10, int i11, int i12) {
        return ((i11 - 1) * 19) + ((i10 - 1) * 361) + i12 + 1843;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <V> boolean a1(a aVar, q<V> qVar) {
        try {
            return aVar.F(qVar, aVar.v(qVar));
        } catch (ChronoException unused) {
            return false;
        }
    }

    public static boolean d1(int i10, int i11, int i12) {
        if (i10 < 1 || i10 > 3) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Major cycle (kull-i-shai) out of range 1-3: ", i10));
        }
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Vahid cycle out of range 1-19: ", i11));
        }
        if (i12 < 1 || i12 > 19) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Year out of range 1-19: ", i12));
        }
        int iV0 = V0(i10, i11, i12);
        if (iV0 < 2015) {
            return net.time4j.base.b.e(iV0 + 1);
        }
        int i13 = iV0 - 2015;
        int[] iArr = f113120n;
        return iArr[iV0 + (-2014)] - iArr[i13] == 366;
    }

    public static boolean e1(int i10, int i11, int i12, net.time4j.calendar.bahai.b bVar, int i13) {
        if (i10 >= 1 && i10 <= 3 && i11 >= 1 && i11 <= 19 && i12 >= 1 && i12 <= 19) {
            if (bVar instanceof net.time4j.calendar.bahai.e) {
                return i13 >= 1 && i13 <= 19;
            }
            if (bVar == net.time4j.calendar.bahai.d.AYYAM_I_HA && i13 >= 1) {
                if (i13 <= (d1(i10, i11, i12) ? 5 : 4)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static a f1() {
        return (a) w0.g().f(f113132z);
    }

    public static a g1(int i10, int i11, int i12, int i13) {
        return i1(1, i10, i11, net.time4j.calendar.bahai.e.e(i12), i13);
    }

    public static a h1(int i10, int i11, net.time4j.calendar.bahai.e eVar, int i12) {
        return i1(1, i10, i11, eVar, i12);
    }

    public static a i1(int i10, int i11, int i12, net.time4j.calendar.bahai.b bVar, int i13) {
        if (i10 < 1 || i10 > 3) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Major cycle (kull-i-shai) out of range 1-3: ", i10));
        }
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Vahid cycle out of range 1-19: ", i11));
        }
        if (i12 < 1 || i12 > 19) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Year of vahid out of range 1-19: ", i12));
        }
        if (bVar instanceof net.time4j.calendar.bahai.e) {
            if (i13 < 1 || i13 > 19) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Day out of range 1-19: ", i13));
            }
            return new a(i10, i11, i12, ((net.time4j.calendar.bahai.e) net.time4j.calendar.bahai.e.class.cast(bVar)).d(), i13);
        }
        if (bVar == net.time4j.calendar.bahai.d.AYYAM_I_HA) {
            int i14 = d1(i10, i11, i12) ? 5 : 4;
            if (i13 < 1 || i13 > i14) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Day out of range 1-", i14, ": ", i13));
            }
            return new a(i10, i11, i12, 0, i13);
        }
        if (bVar == null) {
            throw new NullPointerException("Missing Badi month or Ayyam-i-Ha.");
        }
        throw new IllegalArgumentException("Invalid implementation of Badi division: " + bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a j1(net.time4j.calendar.bahai.c cVar, int i10, net.time4j.calendar.bahai.b bVar, int i11) {
        if (cVar == null) {
            throw new NullPointerException("Missing Bahai era.");
        }
        if (i10 < 1 || i10 > 1083) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Year of era out of range 1-1083: ", i10));
        }
        a aVar = (a) ((a) f113132z.n0()).H(f113122p, i10);
        int i12 = aVar.f113133a;
        int i13 = aVar.f113134b;
        int i14 = aVar.f113135c;
        if (bVar instanceof net.time4j.calendar.bahai.e) {
            if (i11 < 1 || i11 > 19) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Day out of range 1-19: ", i11));
            }
            return new a(i12, i13, i14, ((net.time4j.calendar.bahai.e) net.time4j.calendar.bahai.e.class.cast(bVar)).d(), i11);
        }
        if (bVar == net.time4j.calendar.bahai.d.AYYAM_I_HA) {
            int i15 = d1(i12, i13, i14) ? 5 : 4;
            if (i11 < 1 || i11 > i15) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Day out of range 1-", i15, ": ", i11));
            }
            return new a(i12, i13, i14, 0, i11);
        }
        if (bVar == null) {
            throw new NullPointerException("Missing Badi month or Ayyam-i-Ha.");
        }
        throw new IllegalArgumentException("Invalid implementation of Badi division: " + bVar);
    }

    public static a k1(int i10, int i11, int i12) {
        return i1(1, i10, i11, net.time4j.calendar.bahai.d.AYYAM_I_HA, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a l1(int i10) {
        int i11;
        int i12;
        int i13;
        int i14 = 19;
        if (i10 <= 342) {
            int i15 = i10 - 1;
            i12 = (i15 % 19) + 1;
            i13 = (i15 / 19) + 1;
        } else {
            if (i10 <= (c1() ? 5 : 4) + 342) {
                i11 = i10 - 342;
                i14 = 0;
            } else {
                i11 = (i10 - (c1() ? 5 : 4)) - 342;
            }
            i12 = i11;
            i13 = i14;
        }
        return new a(this.f113133a, this.f113134b, this.f113135c, i13, i12);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 19);
    }

    @Override // net.time4j.engine.r
    protected r A() {
        return this;
    }

    public net.time4j.u<a> E0(m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    @Override // net.time4j.engine.r
    public <V> boolean F(q<V> qVar, V v10) {
        return (qVar == f113126t || qVar == f113127u || qVar == f113121o) ? v10 != null : super.F(qVar, v10);
    }

    public net.time4j.u<a> F0(int i10, int i11) {
        return net.time4j.u.g(this, m0.g1(i10, i11));
    }

    protected a H0() {
        return this;
    }

    public int I0() {
        return this.f113137e;
    }

    public g1 J0() {
        return g1.k(net.time4j.base.c.d(f113131y.a(this) + 5, 7) + 1);
    }

    public int K0() {
        int i10 = this.f113136d;
        if (i10 == 0) {
            return this.f113137e + 342;
        }
        if (i10 != 19) {
            return ((i10 - 1) * 19) + this.f113137e;
        }
        return (c1() ? 5 : 4) + 342 + this.f113137e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public j0<n, a> z() {
        return f113132z;
    }

    public net.time4j.calendar.bahai.b O0() {
        return b1() ? net.time4j.calendar.bahai.d.AYYAM_I_HA : S0();
    }

    public int Q0() {
        return this.f113133a;
    }

    public net.time4j.calendar.bahai.e S0() {
        int i10 = this.f113136d;
        if (i10 != 0) {
            return net.time4j.calendar.bahai.e.e(i10);
        }
        throw new ChronoException("Intercalary days (Ayyam-i-Ha) do not represent any month: " + toString());
    }

    public int W0() {
        return this.f113134b;
    }

    public int X0() {
        return T0() - 1843;
    }

    public int Y0() {
        return this.f113135c;
    }

    public boolean Z0() {
        return this.f113136d > 0;
    }

    public boolean b1() {
        return this.f113136d == 0;
    }

    public boolean c1() {
        return d1(this.f113133a, this.f113134b, this.f113135c);
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f113133a == aVar.f113133a && this.f113134b == aVar.f113134b && this.f113135c == aVar.f113135c && this.f113136d == aVar.f113136d && this.f113137e == aVar.f113137e) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f113136d * 19) + (((this.f113134b * 19) + (this.f113133a * 361) + this.f113135c) * 512) + this.f113137e;
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public boolean o(q<?> qVar) {
        if (qVar == f113126t) {
            return Z0();
        }
        if (qVar == f113127u) {
            return b1();
        }
        if (B().contains(qVar)) {
            return true;
        }
        return a1(this, qVar);
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "Bahai-");
        sbA.append(this.f113133a);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        sbA.append(this.f113134b);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        sbA.append(this.f113135c);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        int i10 = this.f113136d;
        if (i10 == 0) {
            sbA.append("Ayyam-i-Ha-");
        } else {
            sbA.append(i10);
            sbA.append(org.objectweb.asm.signature.b.f117578c);
        }
        sbA.append(this.f113137e);
        return sbA.toString();
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f113132z;
    }

    private a(int i10, int i11, int i12, int i13, int i14) {
        this.f113133a = i10;
        this.f113134b = i11;
        this.f113135c = i12;
        this.f113136d = i13;
        this.f113137e = i14;
    }
}