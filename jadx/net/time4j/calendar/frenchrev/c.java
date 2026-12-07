package net.time4j.calendar.frenchrev;

import androidx.compose.foundation.text.u4;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.text.ParsePosition;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.time4j.calendar.o0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.a0;
import net.time4j.engine.b0;
import net.time4j.engine.d0;
import net.time4j.engine.e0;
import net.time4j.engine.g0;
import net.time4j.engine.j0;
import net.time4j.engine.n;
import net.time4j.engine.p;
import net.time4j.engine.p0;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.w;
import net.time4j.engine.z;
import net.time4j.format.u;
import net.time4j.format.v;
import net.time4j.format.x;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.w0;

/* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("frenchrev")
public final class c extends n<k, c> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f113196c = 1202;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f113197d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f113198e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f113199f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f113200g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @d0(dynamic = true, format = "G")
    public static final q<net.time4j.calendar.frenchrev.d> f113201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @d0(alt = "y", dynamic = true, format = "Y")
    public static final o0<Integer, c> f113202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final i f113203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C1226c f113204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @d0(alt = "s", dynamic = true, format = "S")
    public static final q<net.time4j.calendar.frenchrev.f> f113205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @d0(alt = "m", dynamic = true, format = "M")
    public static final o0<net.time4j.calendar.frenchrev.e, c> f113206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final o0<Integer, c> f113207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @d0(alt = "c", dynamic = true, format = "C")
    public static final q<net.time4j.calendar.frenchrev.a> f113208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @d0(alt = "d", dynamic = true, format = "D")
    public static final o0<Integer, c> f113209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final o0<Integer, c> f113210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @d0(dynamic = true, format = "E")
    public static final o0<g1, c> f113211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final net.time4j.engine.l<c> f113212s;
    private static final long serialVersionUID = -6054794927532842783L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final j0<k, c> f113213t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final net.time4j.calendar.frenchrev.b f113214u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f113215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f113216b;

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113217a;

        static {
            int[] iArr = new int[k.values().length];
            f113217a = iArr;
            try {
                iArr[k.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113217a[k.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113217a[k.DECADES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113217a[k.WEEKS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113217a[k.DAYS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    public static final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f113218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final net.time4j.calendar.frenchrev.b f113219b;

        /* synthetic */ b(c cVar, net.time4j.calendar.frenchrev.b bVar, a aVar) {
            this(cVar, bVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f113219b != bVar.f113219b) {
                return false;
            }
            return this.f113218a.equals(bVar.f113218a);
        }

        @Override // net.time4j.engine.p
        public boolean f() {
            return false;
        }

        public int hashCode() {
            return (this.f113219b.hashCode() * 31) + (this.f113218a.hashCode() * 7);
        }

        @Override // net.time4j.engine.p
        public <V> V i(q<V> qVar) {
            if (c.f113213t.R(qVar)) {
                return (V) this.f113218a.i(qVar);
            }
            throw new ChronoException("French republican dates only support registered elements.");
        }

        @Override // net.time4j.engine.p
        public boolean o(q<?> qVar) {
            return c.f113213t.R(qVar);
        }

        @Override // net.time4j.engine.p
        public <V> V p(q<V> qVar) {
            if (c.f113213t.R(qVar)) {
                return (V) this.f113218a.p(qVar);
            }
            throw new ChronoException("French republican dates only support registered elements.");
        }

        @Override // net.time4j.engine.p
        public int s(q<Integer> qVar) {
            if (c.f113213t.R(qVar)) {
                return this.f113218a.s(qVar);
            }
            return Integer.MIN_VALUE;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f113218a);
            sb2.append('[');
            sb2.append(this.f113219b);
            sb2.append(']');
            return sb2.toString();
        }

        @Override // net.time4j.engine.p
        public <V> V v(q<V> qVar) {
            if (qVar == c.f113211r) {
                return qVar.getType().cast(g1.k(net.time4j.base.c.d(this.f113219b.h(this.f113218a) + 5, 7) + 1));
            }
            if (!(qVar instanceof b0)) {
                if (c.f113213t.R(qVar)) {
                    return (V) this.f113218a.v(qVar);
                }
                throw new ChronoException("French republican dates only support registered elements.");
            }
            b0 b0Var = (b0) b0.class.cast(qVar);
            long jH = this.f113219b.h(this.f113218a);
            ((b0) qVar).getClass();
            return (V) Long.class.cast(Long.valueOf(b0Var.h(jH, b0.UTC)));
        }

        @Override // net.time4j.engine.p
        public net.time4j.tz.k x() {
            throw new ChronoException("Timezone not available.");
        }

        private b(c cVar, net.time4j.calendar.frenchrev.b bVar) {
            this.f113218a = cVar;
            this.f113219b = bVar;
        }
    }

    /* JADX INFO: renamed from: net.time4j.calendar.frenchrev.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class C1226c extends net.time4j.engine.e<net.time4j.calendar.frenchrev.a> implements v<net.time4j.calendar.frenchrev.a>, a0<c, net.time4j.calendar.frenchrev.a> {
        private static final long serialVersionUID = -8211850819064695450L;

        C1226c() {
            super("DAY_OF_DECADE");
        }

        private u L(Locale locale, net.time4j.engine.d dVar) {
            x xVar = (x) dVar.b(net.time4j.format.a.f113525g, x.WIDE);
            net.time4j.engine.c<net.time4j.format.m> cVar = net.time4j.format.a.f113526h;
            net.time4j.format.m mVar = net.time4j.format.m.FORMAT;
            return net.time4j.format.b.d("frenchrev", locale).p(name(), net.time4j.calendar.frenchrev.a.class, xVar == x.NARROW ? "N" : ((net.time4j.format.m) dVar.b(cVar, mVar)) == mVar ? "w" : "W");
        }

        @Override // net.time4j.format.v
        public void J0(p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            appendable.append(L((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), dVar).g((net.time4j.calendar.frenchrev.a) pVar.v(this)));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        public q<?> N(c cVar) {
            return null;
        }

        public q<?> P(c cVar) {
            return null;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.a y0() {
            return net.time4j.calendar.frenchrev.a.DECADI;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.a Y0() {
            return net.time4j.calendar.frenchrev.a.PRIMIDI;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public String S(Locale locale) {
            String str = net.time4j.format.b.d("frenchrev", locale).o().get("L_dayofdecade");
            return str == null ? name() : str;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.a u(c cVar) {
            if (!cVar.K0()) {
                return net.time4j.calendar.frenchrev.a.DECADI;
            }
            throw new ChronoException("Cannot get maximum for day of decade on sansculottides: " + cVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.a v(c cVar) {
            if (!cVar.K0()) {
                return net.time4j.calendar.frenchrev.a.PRIMIDI;
            }
            throw new ChronoException("Cannot get minimum for day of decade on sansculottides: " + cVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.a p(c cVar) {
            return cVar.B0();
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(c cVar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean l(c cVar, net.time4j.calendar.frenchrev.a aVar) {
            return (aVar == null || cVar.K0()) ? false : true;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.a z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            return (net.time4j.calendar.frenchrev.a) L((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), dVar).d(charSequence, parsePosition, net.time4j.calendar.frenchrev.a.class, dVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public c o(c cVar, net.time4j.calendar.frenchrev.a aVar, boolean z10) {
            if (aVar == null) {
                throw new IllegalArgumentException("Missing day of decade.");
            }
            if (cVar.K0()) {
                throw new IllegalArgumentException("Cannot set day of decade on sansculottides.");
            }
            int iC = aVar.c() - (((cVar.f113216b - 1) % 10) + 1);
            return iC == 0 ? cVar : new c(cVar.f113215a, cVar.f113216b + iC);
        }

        @Override // net.time4j.engine.q
        public Class<net.time4j.calendar.frenchrev.a> getType() {
            return net.time4j.calendar.frenchrev.a.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'C';
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(c cVar) {
            return null;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class d implements a0<c, net.time4j.calendar.frenchrev.d> {
        private d() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(c cVar) {
            return c.f113202i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(c cVar) {
            return c.f113202i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.d u(c cVar) {
            return net.time4j.calendar.frenchrev.d.REPUBLICAN;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.d v(c cVar) {
            return net.time4j.calendar.frenchrev.d.REPUBLICAN;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.d p(c cVar) {
            return net.time4j.calendar.frenchrev.d.REPUBLICAN;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(c cVar, net.time4j.calendar.frenchrev.d dVar) {
            return dVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public c o(c cVar, net.time4j.calendar.frenchrev.d dVar, boolean z10) {
            if (dVar != null) {
                return cVar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class e implements net.time4j.engine.o0<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f113220a;

        e(k kVar) {
            this.f113220a = kVar;
        }

        private static int e(c cVar) {
            return ((f(cVar) * 3) + (cVar.K0() ? 3 : cVar.E0())) - 1;
        }

        private static int f(c cVar) {
            return ((cVar.f113215a * 12) + (cVar.K0() ? 12 : cVar.H0().d())) - 1;
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c b(c cVar, long j10) {
            int i10 = a.f113217a[this.f113220a.ordinal()];
            if (i10 == 1) {
                int iG = net.time4j.base.c.g(net.time4j.base.c.f(cVar.f113215a, j10));
                if (iG < 1 || iG > 1202) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Resulting year out of bounds: ", iG));
                }
                return new c(iG, Math.min(cVar.f113216b, c.P0(iG) ? 366 : 365));
            }
            if (i10 == 2) {
                long jF = net.time4j.base.c.f(f(cVar), j10);
                return c.S0(net.time4j.base.c.g(net.time4j.base.c.b(jF, 12)), net.time4j.base.c.d(jF, 12) + 1, cVar.K0() ? 30 : cVar.w());
            }
            if (i10 == 3) {
                long jF2 = net.time4j.base.c.f(e(cVar), j10);
                int iG2 = net.time4j.base.c.g(net.time4j.base.c.b(jF2, 36));
                int iD = net.time4j.base.c.d(jF2, 36);
                return c.S0(iG2, net.time4j.base.c.a(iD, 3) + 1, (net.time4j.base.c.c(iD, 3) * 10) + (((cVar.K0() ? 30 : cVar.w()) - 1) % 10) + 1);
            }
            if (i10 == 4) {
                j10 = net.time4j.base.c.i(j10, 7L);
            } else if (i10 != 5) {
                throw new UnsupportedOperationException(this.f113220a.name());
            }
            return (c) c.f113212s.f(net.time4j.base.c.f(c.f113212s.a(cVar), j10));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(c cVar, c cVar2) {
            int i10 = a.f113217a[this.f113220a.ordinal()];
            if (i10 == 1) {
                int i11 = cVar2.f113215a - cVar.f113215a;
                if (i11 > 0 && cVar2.f113216b < cVar.f113216b) {
                    i11--;
                } else if (i11 < 0 && cVar2.f113216b > cVar.f113216b) {
                    i11++;
                }
                return i11;
            }
            if (i10 == 2) {
                long jF = f(cVar2) - f(cVar);
                int iW = cVar.K0() ? cVar.f113216b - 330 : cVar.w();
                int iW2 = cVar2.K0() ? cVar2.f113216b - 330 : cVar2.w();
                return (jF <= 0 || iW2 >= iW) ? (jF >= 0 || iW2 <= iW) ? jF : jF + 1 : jF - 1;
            }
            if (i10 == 3) {
                long jE = e(cVar2) - e(cVar);
                int iC = cVar.K0() ? cVar.f113216b - 350 : cVar.B0().c();
                int iC2 = cVar2.K0() ? cVar2.f113216b - 350 : cVar2.B0().c();
                return (jE <= 0 || iC2 >= iC) ? (jE >= 0 || iC2 <= iC) ? jE : jE + 1 : jE - 1;
            }
            if (i10 != 4) {
                if (i10 == 5) {
                    return c.f113212s.a(cVar2) - c.f113212s.a(cVar);
                }
                throw new UnsupportedOperationException(this.f113220a.name());
            }
            k kVar = k.DAYS;
            kVar.getClass();
            return cVar.U(cVar2, kVar) / 7;
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class f implements e0<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113221a;

        f(int i10) {
            this.f113221a = i10;
        }

        private int f(c cVar) {
            int i10 = this.f113221a;
            if (i10 == 0) {
                return 1202;
            }
            if (i10 == 1 || i10 == 2) {
                if (!cVar.K0()) {
                    return this.f113221a == 2 ? 30 : 3;
                }
                throw new ChronoException("Complementary days (sansculottides) are not part of any month: " + cVar);
            }
            if (i10 == 3) {
                return c.f113214u.g(cVar.f113215a) ? 366 : 365;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113221a);
        }

        private int j(c cVar) {
            int i10 = this.f113221a;
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2) {
                    if (!cVar.K0()) {
                        return 1;
                    }
                    throw new ChronoException("Complementary days (sansculottides) are not part of any month or decade: " + cVar);
                }
                if (i10 != 3) {
                    throw new UnsupportedOperationException("Unknown element index: " + this.f113221a);
                }
            }
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(c cVar) {
            int i10 = this.f113221a;
            if (i10 == 0) {
                return c.f113205l;
            }
            if (i10 == 1) {
                return c.f113208o;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(c cVar) {
            int i10 = this.f113221a;
            if (i10 == 0) {
                return c.f113206m;
            }
            if (i10 == 1) {
                return c.f113208o;
            }
            return null;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(c cVar) {
            int i10 = this.f113221a;
            if (i10 == 0) {
                return cVar.f113215a;
            }
            if (i10 == 1) {
                return cVar.E0();
            }
            if (i10 == 2) {
                return cVar.w();
            }
            if (i10 == 3) {
                return cVar.f113216b;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113221a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(c cVar) {
            return Integer.valueOf(f(cVar));
        }

        public Integer l(c cVar) {
            j(cVar);
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer p(c cVar) {
            return Integer.valueOf(getInt(cVar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean k(c cVar, int i10) {
            int i11 = this.f113221a;
            if ((i11 == 2 || i11 == 1) && cVar.K0()) {
                return false;
            }
            j(cVar);
            return 1 <= i10 && f(cVar) >= i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean l(c cVar, Integer num) {
            return num != null && k(cVar, num.intValue());
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public c d(c cVar, int i10, boolean z10) {
            if (this.f113221a == 2 && cVar.K0()) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Day of month not defined on sansculottides: ", i10));
            }
            if (this.f113221a == 1 && cVar.K0()) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Decade of month not defined on sansculottides: ", i10));
            }
            if (!k(cVar, i10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
            }
            int i11 = this.f113221a;
            if (i11 == 0) {
                return new c(i10, Math.min(cVar.f113216b, c.f113214u.g(i10) ? 366 : 365));
            }
            if (i11 == 1) {
                return c.T0(cVar.f113215a, cVar.H0(), ((cVar.w() - 1) % 10) + ((i10 - 1) * 10) + 1);
            }
            if (i11 == 2) {
                return c.T0(cVar.f113215a, cVar.H0(), i10);
            }
            if (i11 == 3) {
                return new c(cVar.f113215a, i10);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113221a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public c o(c cVar, Integer num, boolean z10) {
            if (num != null) {
                return d(cVar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing new value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            l((c) obj);
            return 1;
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class g implements net.time4j.engine.u<c> {
        private g() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (c) net.time4j.d0.B0(eVar.a()).i1(c.f113213t, kVarG, (g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public c d(r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            int iS;
            net.time4j.calendar.frenchrev.b bVar = (net.time4j.calendar.frenchrev.b) dVar.b(net.time4j.calendar.frenchrev.b.e(), c.f113214u);
            int iS2 = rVar.s(c.f113202i);
            c cVar = null;
            if (iS2 == Integer.MIN_VALUE) {
                rVar.J(p0.ERROR_MESSAGE, "Missing republican year.");
                return null;
            }
            if (iS2 < 1 || iS2 > 1202) {
                rVar.J(p0.ERROR_MESSAGE, "Republican year out of range: " + iS2);
                return null;
            }
            o0<net.time4j.calendar.frenchrev.e, c> o0Var = c.f113206m;
            if (rVar.o(o0Var)) {
                int iD = ((net.time4j.calendar.frenchrev.e) rVar.v(o0Var)).d();
                int iS3 = rVar.s(c.f113209p);
                if (iS3 == Integer.MIN_VALUE) {
                    q<?> qVar = c.f113208o;
                    if (rVar.o(qVar) && (iS = rVar.s(c.f113207n)) != Integer.MIN_VALUE) {
                        iS3 = ((net.time4j.calendar.frenchrev.a) rVar.v(qVar)).c() + ((iS - 1) * 10);
                    }
                }
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 < 1 || iS3 > 30) {
                        rVar.J(p0.ERROR_MESSAGE, "Invalid republican date.");
                    } else {
                        cVar = c.S0(iS2, iD, iS3);
                    }
                }
            } else {
                q<?> qVar2 = c.f113205l;
                if (rVar.o(qVar2)) {
                    int iB = ((net.time4j.calendar.frenchrev.f) rVar.v(qVar2)).b() + 360;
                    if (iB != 6 || bVar.g(iS2)) {
                        cVar = new c(iS2, iB);
                    } else {
                        rVar.J(p0.ERROR_MESSAGE, "Republican date is no leap year.");
                    }
                } else {
                    int iS4 = rVar.s(c.f113210q);
                    if (iS4 != Integer.MIN_VALUE) {
                        if (iS4 < 1) {
                            rVar.J(p0.ERROR_MESSAGE, "Invalid republican date.");
                        } else {
                            if (iS4 <= (bVar.g(iS2) ? 366 : 365)) {
                                cVar = new c(iS2, iS4);
                            }
                        }
                    }
                }
            }
            return (cVar == null || bVar == c.f113214u) ? cVar : c.f113214u.i(bVar.h(cVar));
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p h(c cVar, net.time4j.engine.d dVar) {
            net.time4j.calendar.frenchrev.b bVar = (net.time4j.calendar.frenchrev.b) dVar.b(net.time4j.calendar.frenchrev.b.e(), c.f113214u);
            return bVar == c.f113214u ? cVar : cVar.A0(bVar);
        }

        @Override // net.time4j.engine.u
        public int g() {
            return l0.Y0().g() - 1792;
        }

        @Override // net.time4j.engine.u
        public g0 p() {
            return g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(z zVar, Locale locale) {
            throw new UnsupportedOperationException("Localized format patterns are not available.");
        }

        g(a aVar) {
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class h implements a0<c, net.time4j.calendar.frenchrev.e> {
        private h() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(c cVar) {
            return c.f113209p;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(c cVar) {
            return c.f113209p;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.e u(c cVar) {
            return net.time4j.calendar.frenchrev.e.FRUCTIDOR;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.e v(c cVar) {
            return net.time4j.calendar.frenchrev.e.VENDEMIAIRE;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.e p(c cVar) {
            return cVar.H0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(c cVar, net.time4j.calendar.frenchrev.e eVar) {
            return eVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public c o(c cVar, net.time4j.calendar.frenchrev.e eVar, boolean z10) {
            if (eVar == null) {
                throw new IllegalArgumentException("Missing republican month.");
            }
            if (cVar.K0()) {
                return c.S0(cVar.f113215a, eVar.d(), 30);
            }
            return c.S0(cVar.f113215a, eVar.d(), cVar.w());
        }

        h(a aVar) {
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class i extends net.time4j.engine.e<net.time4j.calendar.frenchrev.f> implements v<net.time4j.calendar.frenchrev.f>, a0<c, net.time4j.calendar.frenchrev.f> {
        private static final long serialVersionUID = -6615947737325572130L;

        i() {
            super("SANSCULOTTIDES");
        }

        private u L(Locale locale, net.time4j.format.m mVar) {
            return net.time4j.format.b.d("frenchrev", locale).p(name(), net.time4j.calendar.frenchrev.f.class, mVar == net.time4j.format.m.FORMAT ? "w" : "W");
        }

        @Override // net.time4j.format.v
        public void J0(p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            appendable.append(L((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT)).g((net.time4j.calendar.frenchrev.f) pVar.v(this)));
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        public q<?> N(c cVar) {
            return null;
        }

        public q<?> P(c cVar) {
            return null;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.f y0() {
            return net.time4j.calendar.frenchrev.f.COMPLEMENTARY_DAY_5;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.f Y0() {
            return net.time4j.calendar.frenchrev.f.COMPLEMENTARY_DAY_1;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public String S(Locale locale) {
            String str = net.time4j.format.b.d("frenchrev", locale).o().get("L_sansculottides");
            return str == null ? name() : str;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.f u(c cVar) {
            return cVar.O0() ? net.time4j.calendar.frenchrev.f.LEAP_DAY : net.time4j.calendar.frenchrev.f.COMPLEMENTARY_DAY_5;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.f v(c cVar) {
            return net.time4j.calendar.frenchrev.f.COMPLEMENTARY_DAY_1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.f p(c cVar) {
            return cVar.I0();
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(c cVar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean l(c cVar, net.time4j.calendar.frenchrev.f fVar) {
            if (fVar != null) {
                return cVar.O0() || fVar != net.time4j.calendar.frenchrev.f.LEAP_DAY;
            }
            return false;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.frenchrev.f z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            int index = parsePosition.getIndex();
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            net.time4j.engine.c<net.time4j.format.m> cVar = net.time4j.format.a.f113526h;
            net.time4j.format.m mVar = net.time4j.format.m.FORMAT;
            net.time4j.format.m mVar2 = (net.time4j.format.m) dVar.b(cVar, mVar);
            net.time4j.calendar.frenchrev.f fVar = (net.time4j.calendar.frenchrev.f) L(locale, mVar2).d(charSequence, parsePosition, net.time4j.calendar.frenchrev.f.class, dVar);
            if (fVar != null || !((Boolean) dVar.b(net.time4j.format.a.f113529k, Boolean.TRUE)).booleanValue()) {
                return fVar;
            }
            parsePosition.setErrorIndex(-1);
            parsePosition.setIndex(index);
            if (mVar2 == mVar) {
                mVar = net.time4j.format.m.STANDALONE;
            }
            return (net.time4j.calendar.frenchrev.f) L(locale, mVar).d(charSequence, parsePosition, net.time4j.calendar.frenchrev.f.class, dVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public c o(c cVar, net.time4j.calendar.frenchrev.f fVar, boolean z10) {
            if (fVar != null) {
                return c.V0(cVar.f113215a, fVar);
            }
            throw new IllegalArgumentException("Missing sansculottides value.");
        }

        @Override // net.time4j.engine.q
        public Class<net.time4j.calendar.frenchrev.f> getType() {
            return net.time4j.calendar.frenchrev.f.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'S';
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(c cVar) {
            return null;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class j implements net.time4j.engine.l<c> {
        private j() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(net.time4j.calendar.frenchrev.d.REPUBLICAN);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return a(new c(1202, 366));
        }

        @Override // net.time4j.engine.l
        public long g() {
            return a(new c(1, 1));
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(c cVar) {
            return c.f113214u.h(cVar);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public c f(long j10) {
            return c.f113214u.i(j10);
        }

        j(a aVar) {
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    public enum k implements w {
        YEARS(3.1556941113599997E7d),
        MONTHS(2592000.0d),
        DECADES(864000.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        k(double d10) {
            this.length = d10;
        }

        public long a(c cVar, c cVar2) {
            return cVar.U(cVar2, this);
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

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class l implements a0<c, g1> {
        private l() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(c cVar) {
            return null;
        }

        public q<?> b(c cVar) {
            return null;
        }

        public q<?> c(c cVar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public g1 u(c cVar) {
            return (cVar.f113215a == 1202 && cVar.f113216b == 366) ? g1.SUNDAY : g1.SATURDAY;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public g1 v(c cVar) {
            return (cVar.f113215a == 1 && cVar.f113216b == 1) ? g1.SATURDAY : g1.SUNDAY;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public g1 p(c cVar) {
            return cVar.C0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(c cVar, g1 g1Var) {
            if (g1Var == null) {
                return false;
            }
            int iE = g1Var.e(c.F0());
            return v(cVar).e(c.F0()) <= iE && iE <= u(cVar).e(c.F0());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public c o(c cVar, g1 g1Var, boolean z10) {
            if (g1Var == null) {
                throw new IllegalArgumentException("Missing weekday.");
            }
            i1 i1VarF0 = c.F0();
            return cVar.f0(net.time4j.engine.i.i(g1Var.e(i1VarF0) - cVar.C0().e(i1VarF0)));
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(c cVar) {
            return null;
        }

        l(a aVar) {
        }
    }

    /* JADX INFO: compiled from: FrenchRepublicanCalendar.java */
    private static class m extends net.time4j.calendar.service.a<c> {
        private static final long serialVersionUID = 7337125729623271040L;

        /* synthetic */ m(a aVar) {
            this();
        }

        @Override // net.time4j.calendar.service.a
        protected net.time4j.format.j Q(net.time4j.engine.d dVar) {
            return (((String) dVar.b(net.time4j.format.a.f113542x, "")).contains("Y") && ((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)).getLanguage().equals("fr")) ? net.time4j.format.j.ROMAN : (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ROMAN);
        }

        private m() {
            super(c.class, 1, 1202, 'Y');
        }
    }

    static {
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", c.class, net.time4j.calendar.frenchrev.d.class, 'G');
        f113201h = iVar;
        m mVar = new m(null);
        f113202i = mVar;
        i iVar2 = new i();
        f113203j = iVar2;
        C1226c c1226c = new C1226c();
        f113204k = c1226c;
        f113205l = iVar2;
        net.time4j.calendar.service.i iVar3 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", c.class, net.time4j.calendar.frenchrev.e.class, 'M');
        f113206m = iVar3;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("DECADE_OF_MONTH", c.class, 1, 3, (char) 0, null, null);
        f113207n = jVar;
        f113208o = c1226c;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", c.class, 1, 30, 'D');
        f113209p = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", c.class, 1, 365, (char) 0);
        f113210q = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(c.class, F0());
        f113211r = kVar;
        f113214u = net.time4j.calendar.frenchrev.b.EQUINOX;
        j jVar4 = new j();
        f113212s = jVar4;
        j0.c cVarM = j0.c.m(k.class, c.class, new g(), jVar4);
        cVarM.f(iVar, new d());
        f fVar = new f(0);
        k kVar2 = k.YEARS;
        cVarM.g(mVar, fVar, kVar2);
        cVarM.f(iVar2, iVar2);
        h hVar = new h();
        k kVar3 = k.MONTHS;
        cVarM.g(iVar3, hVar, kVar3);
        f fVar2 = new f(1);
        k kVar4 = k.DECADES;
        cVarM.g(jVar, fVar2, kVar4);
        f fVar3 = new f(2);
        k kVar5 = k.DAYS;
        cVarM.g(jVar2, fVar3, kVar5);
        cVarM.g(jVar3, new f(3), kVar5);
        cVarM.g(kVar, new l(), kVar5);
        cVarM.f(c1226c, c1226c);
        e eVar = new e(kVar2);
        double length = kVar2.getLength();
        Set set = Collections.EMPTY_SET;
        cVarM.j(kVar2, eVar, length, set);
        cVarM.j(kVar3, new e(kVar3), kVar3.getLength(), set);
        cVarM.j(kVar4, new e(kVar4), kVar4.getLength(), set);
        k kVar6 = k.WEEKS;
        cVarM.j(kVar6, new e(kVar6), kVar6.getLength(), Collections.singleton(kVar5));
        cVarM.j(kVar5, new e(kVar5), kVar5.getLength(), Collections.singleton(kVar6));
        f113213t = cVarM.c();
    }

    c(int i10, int i11) {
        this.f113215a = i10;
        this.f113216b = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i1 F0() {
        g1 g1Var = g1.SUNDAY;
        return i1.m(g1Var, 1, g1Var, g1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <V> boolean L0(c cVar, q<V> qVar) {
        try {
            return cVar.F(qVar, cVar.v(qVar));
        } catch (ChronoException unused) {
            return false;
        }
    }

    public static boolean P0(int i10) {
        return f113214u.g(i10);
    }

    public static boolean Q0(int i10, int i11, int i12) {
        return i10 >= 1 && i10 <= 1202 && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= 30;
    }

    public static c R0() {
        return (c) w0.g().f(f113213t);
    }

    public static c S0(int i10, int i11, int i12) {
        if (i10 >= 1 && i10 <= 1202 && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= 30) {
            return new c(i10, u4.a(i11, 1, 30, i12));
        }
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Invalid French republican date: year=", i10, ", month=", i11, ", day=");
        sbA.append(i12);
        throw new IllegalArgumentException(sbA.toString());
    }

    public static c T0(int i10, net.time4j.calendar.frenchrev.e eVar, int i11) {
        return S0(i10, eVar.d(), i11);
    }

    public static c V0(int i10, net.time4j.calendar.frenchrev.f fVar) {
        if (i10 < 1 || i10 > 1202) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Year out of range: ", i10));
        }
        if (fVar != net.time4j.calendar.frenchrev.f.LEAP_DAY || f113214u.g(i10)) {
            return new c(i10, fVar.b() + 360);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Day of Revolution only exists in leap years: ", i10));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 18);
    }

    public static j0<k, c> y0() {
        return f113213t;
    }

    @Override // net.time4j.engine.r
    protected r A() {
        return this;
    }

    public b A0(net.time4j.calendar.frenchrev.b bVar) {
        net.time4j.calendar.frenchrev.b bVar2 = f113214u;
        a aVar = null;
        return bVar == bVar2 ? new b(this, bVar2, aVar) : new b(bVar.i(bVar2.h(this)), bVar, aVar);
    }

    public net.time4j.calendar.frenchrev.a B0() {
        if (!K0()) {
            return net.time4j.calendar.frenchrev.a.d(((this.f113216b - 1) % 10) + 1);
        }
        throw new ChronoException("Day of decade does not exist on sansculottides: " + toString());
    }

    public g1 C0() {
        return g1.k(net.time4j.base.c.d(f113212s.a(this) + 5, 7) + 1);
    }

    public int D0() {
        return this.f113216b;
    }

    public int E0() {
        int i10 = this.f113216b;
        if (i10 <= 360) {
            return (((i10 - 1) % 30) / 10) + 1;
        }
        throw new ChronoException("Complementary days (sansculottides) do not represent any decade: " + toString());
    }

    @Override // net.time4j.engine.r
    public <V> boolean F(q<V> qVar, V v10) {
        return qVar == f113206m ? v10 != null : qVar == f113205l ? f113203j.l(this, (net.time4j.calendar.frenchrev.f) net.time4j.calendar.frenchrev.f.class.cast(v10)) : super.F(qVar, v10);
    }

    public net.time4j.calendar.frenchrev.d G0() {
        return net.time4j.calendar.frenchrev.d.REPUBLICAN;
    }

    public net.time4j.calendar.frenchrev.e H0() {
        int i10 = this.f113216b;
        if (i10 <= 360) {
            return net.time4j.calendar.frenchrev.e.e(((i10 - 1) / 30) + 1);
        }
        throw new ChronoException("Complementary days (sansculottides) do not represent any month: " + toString());
    }

    public net.time4j.calendar.frenchrev.f I0() {
        int i10 = this.f113216b;
        if (i10 > 360) {
            return net.time4j.calendar.frenchrev.f.c(i10 - 360);
        }
        throw new ChronoException("Not a sansculottides day: " + toString());
    }

    public boolean J0() {
        return this.f113216b <= 360;
    }

    public boolean K0() {
        return this.f113216b > 360;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public j0<k, c> z() {
        return f113213t;
    }

    public boolean O0() {
        return f113214u.g(this.f113215a);
    }

    public c W0() {
        int i10 = this.f113215a;
        while (!f113214u.g(i10)) {
            i10++;
        }
        return new c(i10, 366);
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f113215a == cVar.f113215a && this.f113216b == cVar.f113216b) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f113215a * 37) + (this.f113216b * 17);
    }

    public int l() {
        return this.f113215a;
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public boolean o(q<?> qVar) {
        if (qVar == f113206m || qVar == f113207n || qVar == f113208o || qVar == f113209p) {
            return J0();
        }
        if (qVar == f113205l) {
            return K0();
        }
        if (B().contains(qVar)) {
            return true;
        }
        return L0(this, qVar);
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "French-Republic-");
        sbA.append(net.time4j.format.j.ROMAN.q(this.f113215a));
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f113216b > 360) {
            sbA.append("Sansculottides-");
            sbA.append(String.valueOf(this.f113216b - 360));
        } else {
            int iD = H0().d();
            if (iD < 10) {
                sbA.append('0');
            }
            sbA.append(iD);
            sbA.append(org.objectweb.asm.signature.b.f117578c);
            int iW = w();
            if (iW < 10) {
                sbA.append('0');
            }
            sbA.append(iW);
        }
        return sbA.toString();
    }

    public net.time4j.u<c> v0(m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public int w() {
        int i10 = this.f113216b;
        if (i10 <= 360) {
            return ((i10 - 1) % 30) + 1;
        }
        throw new ChronoException("Complementary days (sansculottides) are not part of any month: " + toString());
    }

    public net.time4j.u<c> x0(int i10, int i11) {
        return net.time4j.u.g(this, m0.g1(i10, i11));
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f113213t;
    }

    protected c z0() {
        return this;
    }
}