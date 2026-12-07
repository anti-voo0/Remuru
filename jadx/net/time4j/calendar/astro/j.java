package net.time4j.calendar.astro;

import androidx.compose.ui.graphics.colorspace.k0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import net.time4j.d0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.b0;
import net.time4j.engine.t;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.n0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: SolarTime.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j implements net.time4j.calendar.astro.d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final double f113054a = 16.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final double f113055b = 34.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final double f113056c = 90.83333333333333d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f113057d = "declination";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f113058e = "right-ascension";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final double f113059f = 0.016666666666666666d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p f113060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ConcurrentMap<String, p> f113061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final j f113062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final j f113063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ boolean f113064k = false;
    private static final long serialVersionUID = -4816619838743247977L;
    private final int altitude;
    private final String calculator;
    private final double latitude;
    private final double longitude;
    private final net.time4j.tz.k observerZoneID;

    /* JADX INFO: compiled from: SolarTime.java */
    class a implements t<net.time4j.engine.h, d0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ double f113065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f113066b;

        a(double d10, double d11) {
            this.f113065a = d10;
            this.f113066b = d11;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.this.P(hVar, false, this.f113065a, this.f113066b);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class b implements t<net.time4j.engine.h, d0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ double f113068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f113069b;

        b(double d10, double d11) {
            this.f113068a = d10;
            this.f113069b = d11;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.this.P(hVar, true, this.f113068a, this.f113069b);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    static class c implements t<d0, n0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.time4j.tz.p f113071a;

        c(net.time4j.tz.p pVar) {
            this.f113071a = pVar;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n0 apply(d0 d0Var) {
            return j.F(d0Var, this.f113071a).S((long) Math.floor(j.r(d0Var)), net.time4j.j.SECONDS).S((int) ((r1 - r3) * 1.0E9d), net.time4j.j.NANOS);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    static class d implements t<d0, n0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.time4j.tz.p f113072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f113073b;

        d(net.time4j.tz.p pVar, String str) {
            this.f113072a = pVar;
            this.f113073b = str;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n0 apply(d0 d0Var) {
            return j.F(d0Var, this.f113072a).S((long) Math.floor(j.s(d0Var, this.f113073b)), net.time4j.j.SECONDS).S((int) ((r1 - r3) * 1.0E9d), net.time4j.j.NANOS);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    static class e implements t<d0, n0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.time4j.tz.p f113074a;

        e(net.time4j.tz.p pVar) {
            this.f113074a = pVar;
        }

        public n0 a(d0 d0Var) {
            return j.F(d0Var, this.f113074a);
        }

        @Override // net.time4j.engine.t
        public n0 apply(d0 d0Var) {
            return j.F(d0Var, this.f113074a);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class f implements t<net.time4j.engine.h, d0> {
        f() {
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.this.v().a(j.this.T(hVar), j.this.latitude, j.this.longitude, j.this.Y());
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class g implements t<net.time4j.engine.h, d0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ double f113076a;

        g(double d10) {
            this.f113076a = d10;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.this.v().a(j.this.T(hVar), j.this.latitude, j.this.longitude, this.f113076a);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class h implements t<net.time4j.engine.h, d0> {
        h() {
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.this.v().d(j.this.T(hVar), j.this.latitude, j.this.longitude, j.this.Y());
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class i implements t<net.time4j.engine.h, d0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ double f113079a;

        i(double d10) {
            this.f113079a = d10;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.this.v().d(j.this.T(hVar), j.this.latitude, j.this.longitude, this.f113079a);
        }
    }

    /* JADX INFO: renamed from: net.time4j.calendar.astro.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SolarTime.java */
    class C1221j implements t<net.time4j.engine.h, q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.time4j.tz.k f113081a;

        C1221j(net.time4j.tz.k kVar) {
            this.f113081a = kVar;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q apply(net.time4j.engine.h hVar) {
            l0 l0VarS = j.S(j.this.T(hVar));
            p pVarV = j.this.v();
            double dY = j.this.Y();
            d0 d0VarA = pVarV.a(hVar, j.this.latitude, j.this.longitude, dY);
            d0 d0VarD = pVarV.d(hVar, j.this.latitude, j.this.longitude, dY);
            return new q(l0VarS, d0VarA, d0VarD, this.f113081a, d0VarA == null && d0VarD == null && Double.compare(j.this.w(l0VarS), 90.0d - dY) < 0, null);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class k implements net.time4j.engine.o<net.time4j.engine.h> {
        k() {
        }

        @Override // net.time4j.engine.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(net.time4j.engine.h hVar) {
            if (Double.compare(Math.abs(j.this.latitude), 66.0d) < 0) {
                return false;
            }
            l0 l0VarS = j.S(j.this.T(hVar));
            p pVarV = j.this.v();
            double dY = j.this.Y();
            return pVarV.a(hVar, j.this.latitude, j.this.longitude, dY) == null && pVarV.d(hVar, j.this.latitude, j.this.longitude, dY) == null && Double.compare(j.this.w(l0VarS), 90.0d - dY) < 0;
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class l implements net.time4j.engine.o<net.time4j.engine.h> {
        l() {
        }

        @Override // net.time4j.engine.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(net.time4j.engine.h hVar) {
            if (Double.compare(Math.abs(j.this.latitude), 66.0d) < 0) {
                return false;
            }
            l0 l0VarS = j.S(j.this.T(hVar));
            p pVarV = j.this.v();
            double dY = j.this.Y();
            return pVarV.a(hVar, j.this.latitude, j.this.longitude, dY) == null && pVarV.d(hVar, j.this.latitude, j.this.longitude, dY) == null && Double.compare(j.this.w(l0VarS), 90.0d - dY) > 0;
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class m implements t<net.time4j.engine.h, d0> {
        m() {
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.W(j.this.T(hVar), j.this.longitude, j.this.calculator);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    class n implements t<net.time4j.engine.h, d0> {
        n() {
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 apply(net.time4j.engine.h hVar) {
            return j.U(j.this.T(hVar), j.this.longitude, j.this.calculator);
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f113087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f113088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f113089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f113090d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private net.time4j.tz.k f113091e;

        /* synthetic */ o(f fVar) {
            this();
        }

        private static void c(int i10, int i11, double d10, int i12) {
            if (i10 < 0 || i10 > i12 || (i10 == i12 && i12 != 179 && (i11 > 0 || Double.compare(d10, 0.0d) > 0))) {
                throw new IllegalArgumentException("Degrees out of range: " + i10 + " (decimal=" + ((d10 / 3600.0d) + (((double) i11) / 60.0d) + ((double) i10)) + ")");
            }
            if (i11 < 0 || i11 >= 60) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Arc minutes out of range: ", i11));
            }
            if (Double.isNaN(d10) || Double.isInfinite(d10)) {
                throw new IllegalArgumentException("Arc seconds must be finite.");
            }
            if (Double.compare(d10, 0.0d) < 0 || Double.compare(d10, 60.0d) >= 0) {
                throw new IllegalArgumentException(k0.a("Arc seconds out of range: ", d10));
            }
        }

        public o a(int i10) {
            double d10 = i10;
            if (Double.isInfinite(d10) || Double.isNaN(d10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Altitude must be finite: ", i10));
            }
            if (i10 < 0 || i10 >= 11000) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Meters out of range 0 <= altitude < +11,000: ", i10));
            }
            this.f113089c = i10;
            return this;
        }

        public j b() {
            if (Double.isNaN(this.f113087a)) {
                throw new IllegalStateException("Latitude was not yet set.");
            }
            if (Double.isNaN(this.f113088b)) {
                throw new IllegalStateException("Longitude was not yet set.");
            }
            return new j(this.f113087a, this.f113088b, this.f113089c, this.f113090d, this.f113091e, null);
        }

        public o d(int i10, int i11, double d10) {
            c(i10, i11, d10, w.f117706n3);
            if (!Double.isNaN(this.f113088b)) {
                throw new IllegalStateException("Longitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113088b = d11 + (((double) i11) / 60.0d) + ((double) i10);
            return this;
        }

        public o e(net.time4j.tz.k kVar) {
            if (kVar == null) {
                throw new NullPointerException("Missing timezone identifier.");
            }
            this.f113091e = kVar;
            return this;
        }

        public o f(int i10, int i11, double d10) {
            c(i10, i11, d10, 90);
            if (!Double.isNaN(this.f113087a)) {
                throw new IllegalStateException("Latitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113087a = d11 + (((double) i11) / 60.0d) + ((double) i10);
            return this;
        }

        public o g(int i10, int i11, double d10) {
            c(i10, i11, d10, 90);
            if (!Double.isNaN(this.f113087a)) {
                throw new IllegalStateException("Latitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113087a = (d11 + (((double) i11) / 60.0d) + ((double) i10)) * (-1.0d);
            return this;
        }

        public o h(String str) {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Missing calculator.");
            }
            if (!j.f113061h.containsKey(str)) {
                throw new IllegalArgumentException("Unknown calculator: ".concat(str));
            }
            this.f113090d = str;
            return this;
        }

        public o i(p pVar) {
            j.f113061h.putIfAbsent(pVar.name(), pVar);
            this.f113090d = pVar.name();
            return this;
        }

        public o j(int i10, int i11, double d10) {
            c(i10, i11, d10, w.f117711o3);
            if (!Double.isNaN(this.f113088b)) {
                throw new IllegalStateException("Longitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113088b = (d11 + (((double) i11) / 60.0d) + ((double) i10)) * (-1.0d);
            return this;
        }

        private o() {
            this.f113087a = Double.NaN;
            this.f113088b = Double.NaN;
            this.f113089c = 0;
            this.f113090d = j.f113060g.name();
            this.f113091e = null;
        }
    }

    /* JADX INFO: compiled from: SolarTime.java */
    public interface p {
        d0 a(net.time4j.engine.h hVar, double d10, double d11, double d12);

        double b(double d10, int i10);

        double c(double d10);

        d0 d(net.time4j.engine.h hVar, double d10, double d11, double d12);

        double e(double d10, int i10);

        double f(double d10, String str);

        String name();
    }

    /* JADX INFO: compiled from: SolarTime.java */
    public static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d0 f113092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d0 f113093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n0 f113094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final n0 f113095d;

        /* synthetic */ q(l0 l0Var, d0 d0Var, d0 d0Var2, net.time4j.tz.k kVar, boolean z10, f fVar) {
            this(l0Var, d0Var, d0Var2, kVar, z10);
        }

        private static <T> T a(T t10) {
            if (t10 != null) {
                return t10;
            }
            throw new IllegalStateException("Sunshine is absent (polar night).");
        }

        public n0 b() {
            n0 n0Var = this.f113095d;
            a(n0Var);
            return n0Var;
        }

        public d0 c() {
            d0 d0Var = this.f113093b;
            a(d0Var);
            return d0Var;
        }

        public boolean d() {
            return this.f113092a == null;
        }

        public boolean e(d0 d0Var) {
            return (d() || this.f113092a.n(d0Var) || !d0Var.h(this.f113093b)) ? false : true;
        }

        public boolean f(n0 n0Var) {
            return (d() || this.f113094c.n(n0Var) || !n0Var.h(this.f113095d)) ? false : true;
        }

        public int g() {
            if (d()) {
                return 0;
            }
            return (int) this.f113092a.U(this.f113093b, TimeUnit.SECONDS);
        }

        public n0 h() {
            n0 n0Var = this.f113094c;
            a(n0Var);
            return n0Var;
        }

        public d0 i() {
            d0 d0Var = this.f113092a;
            a(d0Var);
            return d0Var;
        }

        public String toString() {
            if (d()) {
                return "Polar night";
            }
            StringBuilder sbA = androidx.fragment.app.a.a(128, "Sunshine[utc=");
            sbA.append(this.f113092a);
            sbA.append('/');
            sbA.append(this.f113093b);
            sbA.append(",local=");
            sbA.append(this.f113094c);
            sbA.append('/');
            sbA.append(this.f113095d);
            sbA.append(",length=");
            sbA.append(g());
            sbA.append(']');
            return sbA.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private q(l0 l0Var, d0 d0Var, d0 d0Var2, net.time4j.tz.k kVar, boolean z10) {
            net.time4j.tz.l lVarC0 = net.time4j.tz.l.c0(kVar);
            boolean z11 = lVarC0.F() != null;
            if (z10) {
                this.f113092a = null;
                this.f113093b = null;
                this.f113094c = null;
                this.f113095d = null;
                return;
            }
            if (d0Var != null) {
                this.f113092a = d0Var;
                this.f113094c = d0Var.o1(kVar);
                if (d0Var2 != null) {
                    this.f113093b = d0Var2;
                    this.f113095d = d0Var2.o1(kVar);
                    return;
                } else if (z11) {
                    l0 l0Var2 = (l0) l0Var.S(1L, net.time4j.h.DAYS);
                    this.f113093b = l0Var2.O0(kVar);
                    this.f113095d = l0Var2.S0(kVar);
                    return;
                } else {
                    d0 d0VarQ0 = ((l0) l0Var.S(1L, net.time4j.h.DAYS)).Q0().q0(lVarC0);
                    this.f113093b = d0VarQ0;
                    this.f113095d = d0VarQ0.o1(kVar);
                    return;
                }
            }
            if (d0Var2 != null) {
                if (z11) {
                    this.f113092a = l0Var.O0(kVar);
                    this.f113094c = l0Var.S0(kVar);
                    this.f113093b = d0Var2;
                    this.f113095d = d0Var2.o1(kVar);
                    return;
                }
                d0 d0VarQ02 = l0Var.Q0().q0(lVarC0);
                this.f113092a = d0VarQ02;
                this.f113094c = d0VarQ02.o1(kVar);
                this.f113093b = d0Var2;
                this.f113095d = d0Var2.o1(kVar);
                return;
            }
            if (z11) {
                this.f113092a = l0Var.O0(kVar);
                this.f113094c = l0Var.S0(kVar);
                l0 l0Var3 = (l0) l0Var.S(1L, net.time4j.h.DAYS);
                this.f113093b = l0Var3.O0(kVar);
                this.f113095d = l0Var3.S0(kVar);
                return;
            }
            d0 d0VarQ03 = l0Var.Q0().q0(lVarC0);
            this.f113092a = d0VarQ03;
            this.f113094c = d0VarQ03.o1(kVar);
            d0 d0VarQ04 = ((l0) l0Var.S(1L, net.time4j.h.DAYS)).Q0().q0(lVarC0);
            this.f113093b = d0VarQ04;
            this.f113095d = d0VarQ04.o1(kVar);
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        pVar = null;
        for (p pVar : net.time4j.base.d.c().g(p.class)) {
            concurrentHashMap.put(pVar.name(), pVar);
        }
        for (net.time4j.calendar.astro.k kVar : net.time4j.calendar.astro.k.values()) {
            concurrentHashMap.put(kVar.name(), kVar);
        }
        f113061h = concurrentHashMap;
        if (pVar == null) {
            pVar = net.time4j.calendar.astro.k.NOAA;
        }
        f113060g = pVar;
        o oVarA = A();
        oVarA.d(35, 14, 5.0d);
        oVarA.f(31, 46, 44.0d);
        oVarA.a(721);
        net.time4j.calendar.astro.k kVar2 = net.time4j.calendar.astro.k.TIME4J;
        oVarA.i(kVar2);
        f113062i = oVarA.b();
        o oVarA2 = A();
        oVarA2.d(39, 49, 34.06d);
        oVarA2.f(21, 25, 21.22d);
        oVarA2.a(298);
        oVarA2.i(kVar2);
        f113063j = oVarA2.b();
    }

    /* synthetic */ j(double d10, double d11, int i10, String str, net.time4j.tz.k kVar, f fVar) {
        this(d10, d11, i10, str, kVar);
    }

    public static o A() {
        return new o(null);
    }

    public static j B(double d10, double d11) {
        return D(d10, d11, 0, f113060g);
    }

    public static j C(double d10, double d11, int i10, String str) {
        o(d10, d11, i10, str);
        return new j(d10, d11, i10, str, null);
    }

    public static j D(double d10, double d11, int i10, p pVar) {
        String strName = pVar.name();
        f113061h.putIfAbsent(strName, pVar);
        o(d10, d11, i10, strName);
        return new j(d10, d11, i10, strName, null);
    }

    public static j E() {
        return f113063j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n0 F(d0 d0Var, net.time4j.tz.p pVar) {
        net.time4j.scale.f fVar = net.time4j.scale.f.UT;
        return d0.a1(d0Var.e(fVar) + 63072000, d0Var.m(fVar), net.time4j.scale.f.POSIX).o1(pVar);
    }

    public static t<d0, n0> G(net.time4j.tz.p pVar) {
        return new e(pVar);
    }

    private static TimeUnit I(String str) {
        return str.equals(net.time4j.calendar.astro.k.SIMPLE.name()) ? TimeUnit.MINUTES : TimeUnit.SECONDS;
    }

    private d0 O(long j10, long j11, double d10) {
        d0 d0VarB1 = d0.b1(net.time4j.base.c.f(j10, j11) / 2, net.time4j.scale.f.POSIX);
        double dE = net.time4j.calendar.astro.l.c(d0VarB1, this).e();
        return Math.abs(dE - d10) < f113059f ? d0VarB1 : ((double) Double.compare(d10, dE)) > 0.0d ? O(d0VarB1.j(), j11, d10) : O(j10, d0VarB1.j(), d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 P(net.time4j.engine.h hVar, boolean z10, double d10, double d11) {
        l0 l0VarS = S(T(hVar));
        d0 d0Var = (d0) l0VarS.y(z10 ? new h() : new f());
        d0 d0Var2 = (d0) l0VarS.y(new m());
        double dE = net.time4j.calendar.astro.l.c(d0Var2, this).e();
        if (dE <= f113059f) {
            return d0Var;
        }
        double degrees = d11 == 0.0d ? 90.0d : Math.toDegrees(Math.atan(d10 / d11));
        if (degrees > dE + f113059f) {
            return null;
        }
        return O(d0Var.j(), d0Var2.j(), degrees);
    }

    static l0 S(net.time4j.engine.h hVar) {
        return hVar instanceof l0 ? (l0) hVar : l0.C1(hVar.d(), b0.UTC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public net.time4j.engine.h T(net.time4j.engine.h hVar) {
        if (this.observerZoneID == null || Math.abs(this.longitude) < 150.0d) {
            return hVar;
        }
        l0 l0VarS = S(hVar);
        m0 m0VarF1 = m0.f1(12);
        l0VarS.getClass();
        n0 n0VarE0 = n0.E0(l0VarS, m0VarF1);
        if (n0VarE0.z0(this.observerZoneID)) {
            return n0VarE0.t0(this.observerZoneID).o1(net.time4j.tz.p.e(new BigDecimal(this.longitude))).i0();
        }
        throw new ChronoException("Calendar date does not exist in zone: " + hVar + " (" + this.observerZoneID.b() + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static d0 U(net.time4j.engine.h hVar, double d10, String str) {
        return (d0) t(hVar, 0, d10, str).J(d0.f113425v, I(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static d0 W(net.time4j.engine.h hVar, double d10, String str) {
        return (d0) t(hVar, 12, d10, str).J(d0.f113425v, I(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double Y() {
        return v().e(this.latitude, this.altitude);
    }

    public static t<d0, n0> m(net.time4j.tz.p pVar) {
        return new c(pVar);
    }

    public static t<d0, n0> n(net.time4j.tz.p pVar, String str) {
        return new d(pVar, str);
    }

    private static void o(double d10, double d11, int i10, String str) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(k0.a("Latitude must be a finite value: ", d10));
        }
        if (Double.isNaN(d11) || Double.isInfinite(d11)) {
            throw new IllegalArgumentException(k0.a("Longitude must be a finite value: ", d11));
        }
        if (Double.compare(d10, 90.0d) > 0 || Double.compare(d10, -90.0d) < 0) {
            throw new IllegalArgumentException(k0.a("Degrees out of range -90.0 <= latitude <= +90.0: ", d10));
        }
        if (Double.compare(d11, 180.0d) >= 0 || Double.compare(d11, -180.0d) < 0) {
            throw new IllegalArgumentException(k0.a("Degrees out of range -180.0 <= longitude < +180.0: ", d11));
        }
        double d12 = i10;
        if (Double.isNaN(d12) || Double.isInfinite(d12)) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Altitude must be finite: ", i10));
        }
        if (i10 < 0 || i10 >= 11000) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Meters out of range 0 <= altitude < +11,000: ", i10));
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Missing calculator.");
        }
        if (!f113061h.containsKey(str)) {
            throw new IllegalArgumentException("Unknown calculator: ".concat(str));
        }
    }

    private void p(double d10, double d11) {
        if (Double.isInfinite(d10) || Double.isNaN(d10) || d10 <= 0.0d) {
            throw new IllegalArgumentException("Object height must be finite and positive.");
        }
        if (Double.isInfinite(d11) || Double.isNaN(d11) || d11 < 0.0d) {
            throw new IllegalArgumentException("Length of shadow must be finite and not negative.");
        }
        if (Math.abs(this.latitude) > 66.0d) {
            throw new UnsupportedOperationException("Cannot calculate time of shadow for polar regions.");
        }
    }

    private static boolean q(net.time4j.tz.k kVar, net.time4j.tz.k kVar2) {
        if (kVar == null) {
            return kVar2 == null;
        }
        if (kVar2 == null) {
            return false;
        }
        return kVar.b().equals(kVar2.b());
    }

    public static double r(d0 d0Var) {
        return f113060g.c(net.time4j.calendar.astro.e.f(d0Var, net.time4j.scale.f.TT));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        o(this.latitude, this.longitude, this.altitude, this.calculator);
    }

    public static double s(d0 d0Var, String str) {
        if (str == null) {
            throw new NullPointerException("Missing calculator parameter.");
        }
        ConcurrentMap<String, p> concurrentMap = f113061h;
        if (!concurrentMap.containsKey(str)) {
            throw new IllegalArgumentException("Unknown calculator: ".concat(str));
        }
        return concurrentMap.get(str).c(net.time4j.calendar.astro.e.f(d0Var, net.time4j.scale.f.TT));
    }

    static d0 t(net.time4j.engine.h hVar, int i10, double d10, String str) {
        p pVar = f113061h.get(str);
        double d11 = ((hVar.d() * 86400) + ((long) (i10 * 3600))) - (d10 * 240.0d);
        long jFloor = (long) Math.floor(d11);
        int i11 = (int) ((d11 - jFloor) * 1.0E9d);
        net.time4j.scale.f fVar = net.time4j.scale.f.UT;
        if (!net.time4j.scale.d.v0().U0()) {
            jFloor += 63072000;
            fVar = net.time4j.scale.f.POSIX;
        }
        d0 d0VarA1 = d0.a1(jFloor, i11, fVar);
        net.time4j.scale.f fVar2 = net.time4j.scale.f.TT;
        double dC = pVar.c(net.time4j.calendar.astro.e.f(d0VarA1, fVar2));
        long jFloor2 = (long) Math.floor(dC);
        int i12 = (int) ((dC - jFloor2) * 1.0E9d);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        d0 d0VarQ = d0VarA1.Q(jFloor2, timeUnit);
        long j10 = i12;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        return d0VarA1.Q((long) Math.floor(pVar.c(net.time4j.calendar.astro.e.f(d0VarQ.Q(j10, timeUnit2), fVar2))), timeUnit).Q((int) ((r2 - r4) * 1.0E9d), timeUnit2);
    }

    private double u() {
        return v().b(this.latitude, this.altitude);
    }

    public static j z() {
        return f113062i;
    }

    public net.time4j.engine.o<net.time4j.engine.h> H() {
        return new k();
    }

    public t<net.time4j.engine.h, d0> J() {
        return new f();
    }

    public t<net.time4j.engine.h, d0> K(net.time4j.calendar.astro.m mVar) {
        return new g(u() + 90.0d + mVar.a());
    }

    public t<net.time4j.engine.h, d0> L() {
        return new h();
    }

    public t<net.time4j.engine.h, d0> M(net.time4j.calendar.astro.m mVar) {
        return new i(u() + 90.0d + mVar.a());
    }

    public t<net.time4j.engine.h, q> N(net.time4j.tz.k kVar) {
        return new C1221j(kVar);
    }

    public t<net.time4j.engine.h, d0> Q(double d10, double d11) {
        p(d10, d11);
        return new b(d10, d11);
    }

    public t<net.time4j.engine.h, d0> R(double d10, double d11) {
        p(d10, d11);
        return new a(d10, d11);
    }

    public t<net.time4j.engine.h, d0> V() {
        return new n();
    }

    public t<net.time4j.engine.h, d0> X() {
        return new m();
    }

    @Override // net.time4j.calendar.astro.d
    public int a() {
        return this.altitude;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.calculator.equals(jVar.calculator) && Double.compare(this.latitude, jVar.latitude) == 0 && Double.compare(this.longitude, jVar.longitude) == 0 && this.altitude == jVar.altitude && q(this.observerZoneID, jVar.observerZoneID)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.calendar.astro.d
    public double getLatitude() {
        return this.latitude;
    }

    @Override // net.time4j.calendar.astro.d
    public double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return (this.altitude * 37) + (net.time4j.calendar.astro.a.c(this.longitude) * 31) + (net.time4j.calendar.astro.a.c(this.latitude) * 7) + this.calculator.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SolarTime[latitude=");
        sb2.append(this.latitude);
        sb2.append(",longitude=");
        sb2.append(this.longitude);
        if (this.altitude != 0) {
            sb2.append(",altitude=");
            sb2.append(this.altitude);
        }
        if (!this.calculator.equals(f113060g.name())) {
            sb2.append(",calculator=");
            sb2.append(this.calculator);
        }
        if (this.observerZoneID != null) {
            sb2.append(",observerZoneID=");
            sb2.append(this.observerZoneID.b());
        }
        sb2.append(']');
        return sb2.toString();
    }

    public p v() {
        return f113061h.get(this.calculator);
    }

    double w(l0 l0Var) {
        double radians = Math.toRadians(v().f(net.time4j.calendar.astro.e.f((d0) l0Var.y(new m()), net.time4j.scale.f.TT), "declination"));
        double radians2 = Math.toRadians(this.latitude);
        double degrees = Math.toDegrees(Math.asin((Math.cos(radians) * Math.cos(radians2)) + (Math.sin(radians) * Math.sin(radians2))));
        if (!Double.isNaN(degrees)) {
            return degrees;
        }
        throw new UnsupportedOperationException("Solar declination not supported by: " + v().name());
    }

    public net.time4j.tz.k x() {
        return this.observerZoneID;
    }

    public net.time4j.engine.o<net.time4j.engine.h> y() {
        return new l();
    }

    private j(double d10, double d11, int i10, String str, net.time4j.tz.k kVar) {
        this.latitude = d10;
        this.longitude = d11;
        this.altitude = i10;
        this.calculator = str;
        this.observerZoneID = kVar;
    }
}