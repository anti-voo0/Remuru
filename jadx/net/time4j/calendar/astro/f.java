package net.time4j.calendar.astro;

import androidx.compose.ui.graphics.colorspace.k0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import net.time4j.d0;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.n0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: LunarTime.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f113018a = 1000000000;
    private static final long serialVersionUID = -8029871830105935048L;
    private final int altitude;
    private final double latitude;
    private final double longitude;
    private final net.time4j.tz.k observerZoneID;

    /* JADX INFO: compiled from: LunarTime.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f113019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f113020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f113021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final net.time4j.tz.k f113022d;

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

        public b a(int i10) {
            double d10 = i10;
            if (Double.isInfinite(d10) || Double.isNaN(d10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Altitude must be finite: ", i10));
            }
            if (i10 < 0 || i10 >= 11000) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Meters out of range 0 <= altitude < +11,000: ", i10));
            }
            this.f113021c = i10;
            return this;
        }

        public f b() {
            if (Double.isNaN(this.f113019a)) {
                throw new IllegalStateException("Latitude was not yet set.");
            }
            if (Double.isNaN(this.f113020b)) {
                throw new IllegalStateException("Longitude was not yet set.");
            }
            return new f(this.f113019a, this.f113020b, this.f113021c, this.f113022d);
        }

        public b d(int i10, int i11, double d10) {
            c(i10, i11, d10, w.f117706n3);
            if (!Double.isNaN(this.f113020b)) {
                throw new IllegalStateException("Longitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113020b = d11 + (((double) i11) / 60.0d) + ((double) i10);
            return this;
        }

        public b e(int i10, int i11, double d10) {
            c(i10, i11, d10, 90);
            if (!Double.isNaN(this.f113019a)) {
                throw new IllegalStateException("Latitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113019a = d11 + (((double) i11) / 60.0d) + ((double) i10);
            return this;
        }

        public b f(int i10, int i11, double d10) {
            c(i10, i11, d10, 90);
            if (!Double.isNaN(this.f113019a)) {
                throw new IllegalStateException("Latitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113019a = (d11 + (((double) i11) / 60.0d) + ((double) i10)) * (-1.0d);
            return this;
        }

        public b g(int i10, int i11, double d10) {
            c(i10, i11, d10, w.f117711o3);
            if (!Double.isNaN(this.f113020b)) {
                throw new IllegalStateException("Longitude has already been set.");
            }
            double d11 = d10 / 3600.0d;
            this.f113020b = (d11 + (((double) i11) / 60.0d) + ((double) i10)) * (-1.0d);
            return this;
        }

        private b(net.time4j.tz.k kVar) {
            this.f113019a = Double.NaN;
            this.f113020b = Double.NaN;
            this.f113021c = 0;
            this.f113022d = kVar;
        }
    }

    /* JADX INFO: compiled from: LunarTime.java */
    public static class c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final /* synthetic */ boolean f113023g = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.tz.k f113024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d0 f113025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d0 f113026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final d0 f113027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final d0 f113028e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f113029f;

        public boolean a() {
            return d() == 0;
        }

        public boolean b(d0 d0Var) {
            if (d0Var.h(this.f113025b) || !d0Var.h(this.f113026c)) {
                return false;
            }
            d0 d0Var2 = this.f113027d;
            if (d0Var2 == null) {
                net.time4j.scale.g gVar = this.f113028e;
                return gVar == null ? this.f113029f : d0Var.h(gVar);
            }
            d0 d0Var3 = this.f113028e;
            return d0Var3 == null ? !d0Var.h(d0Var2) : d0Var2.h(d0Var3) ? !d0Var.h(this.f113027d) && d0Var.h(this.f113028e) : d0Var.h(this.f113028e) || !d0Var.h(this.f113027d);
        }

        public boolean c() {
            return this.f113029f && this.f113027d == null && this.f113028e == null;
        }

        public int d() {
            d0 d0Var = this.f113027d;
            if (d0Var == null) {
                d0 d0Var2 = this.f113028e;
                if (d0Var2 != null) {
                    return (int) this.f113025b.U(d0Var2, TimeUnit.SECONDS);
                }
                if (this.f113029f) {
                    return (int) this.f113025b.U(this.f113026c, TimeUnit.SECONDS);
                }
                return 0;
            }
            d0 d0Var3 = this.f113028e;
            if (d0Var3 == null) {
                return (int) d0Var.U(this.f113026c, TimeUnit.SECONDS);
            }
            if (d0Var.h(d0Var3)) {
                return (int) this.f113027d.U(this.f113028e, TimeUnit.SECONDS);
            }
            d0 d0Var4 = this.f113025b;
            d0 d0Var5 = this.f113028e;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return (int) (this.f113027d.U(this.f113026c, timeUnit) + d0Var4.U(d0Var5, timeUnit));
        }

        public d0 e() {
            return this.f113027d;
        }

        public n0 f(net.time4j.tz.k kVar) {
            d0 d0Var = this.f113027d;
            if (d0Var == null) {
                return null;
            }
            return d0Var.o1(kVar);
        }

        public n0 g() {
            d0 d0Var = this.f113027d;
            if (d0Var == null) {
                return null;
            }
            return d0Var.o1(this.f113024a);
        }

        public d0 h() {
            return this.f113028e;
        }

        public n0 i(net.time4j.tz.k kVar) {
            d0 d0Var = this.f113028e;
            if (d0Var == null) {
                return null;
            }
            return d0Var.o1(kVar);
        }

        public n0 j() {
            d0 d0Var = this.f113028e;
            if (d0Var == null) {
                return null;
            }
            return d0Var.o1(this.f113024a);
        }

        public String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(128, "Moonlight[tz=");
            sbA.append(this.f113024a.b());
            sbA.append(" | ");
            d0 d0Var = this.f113027d;
            if (d0Var != null) {
                d0 d0Var2 = this.f113028e;
                if (d0Var2 == null) {
                    sbA.append("moonrise=");
                    sbA.append(this.f113027d.o1(this.f113024a));
                } else if (d0Var.h(d0Var2)) {
                    sbA.append("moonrise=");
                    sbA.append(this.f113027d.o1(this.f113024a));
                    sbA.append(" | moonset=");
                    sbA.append(this.f113028e.o1(this.f113024a));
                } else {
                    sbA.append("moonset=");
                    sbA.append(this.f113028e.o1(this.f113024a));
                    sbA.append(" | moonrise=");
                    sbA.append(this.f113027d.o1(this.f113024a));
                }
            } else if (this.f113028e == null) {
                sbA.append("always ");
                sbA.append(this.f113029f ? "up" : "down");
            } else {
                sbA.append("moonset=");
                sbA.append(this.f113028e.o1(this.f113024a));
            }
            sbA.append(" | length=");
            sbA.append(d());
            sbA.append(']');
            return sbA.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private c(l0 l0Var, net.time4j.tz.k kVar, d0 d0Var, d0 d0Var2, boolean z10) {
            this.f113024a = kVar;
            net.time4j.tz.l lVarC0 = net.time4j.tz.l.c0(kVar);
            l0 l0Var2 = (l0) l0Var.S(1L, net.time4j.h.DAYS);
            if (lVarC0.F() == null) {
                this.f113025b = l0Var.Q0().q0(lVarC0);
                this.f113026c = l0Var2.Q0().q0(lVarC0);
            } else {
                this.f113025b = l0Var.O0(kVar);
                this.f113026c = l0Var2.O0(kVar);
            }
            this.f113027d = d0Var;
            this.f113028e = d0Var2;
            this.f113029f = z10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static d0 b(d0 d0Var, double d10) {
        double d11 = d10 * 3600.0d;
        long jFloor = (long) Math.floor(d11);
        long j10 = (long) ((d11 - jFloor) * 1.0E9d);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return (d0) d0Var.S(jFloor, timeUnit).S(j10, TimeUnit.NANOSECONDS).J(d0.f113425v, timeUnit);
    }

    private static void c(double d10, double d11, int i10, net.time4j.tz.k kVar) {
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
        net.time4j.tz.l.c0(kVar);
    }

    private static double d(double d10) {
        return Math.toDegrees(Math.asin(6378.14d / d10));
    }

    private static int f(double d10, double d11, double d12, double[] dArr) {
        double d13;
        int i10;
        double d14 = ((d12 + d10) * 0.5d) - d11;
        double d15 = (d12 - d10) * 0.5d;
        double d16 = (-d15) / (2.0d * d14);
        double d17 = (((d14 * d16) + d15) * d16) + d11;
        double d18 = (d15 * d15) - ((4.0d * d14) * d11);
        double d19 = Double.NaN;
        if (d18 >= 0.0d) {
            double dSqrt = (Math.sqrt(d18) * 0.5d) / Math.abs(d14);
            double d20 = d16 - dSqrt;
            if (Math.abs(d20) <= 1.0d) {
                i10 = 1;
            } else {
                d20 = Double.NaN;
                i10 = 0;
            }
            d13 = dSqrt + d16;
            if (Math.abs(d13) <= 1.0d) {
                i10++;
            } else {
                d13 = Double.NaN;
            }
            d19 = d20;
        } else {
            d13 = Double.NaN;
            i10 = 0;
        }
        dArr[0] = d16;
        dArr[1] = d17;
        dArr[2] = d19;
        dArr[3] = d13;
        return i10;
    }

    public static b g(net.time4j.tz.k kVar) {
        if (kVar != null) {
            return new b(kVar);
        }
        throw new NullPointerException("Missing observer timezone.");
    }

    public static f h(net.time4j.tz.k kVar, double d10, double d11) {
        return new f(d10, d11, 0, kVar);
    }

    public static f i(net.time4j.tz.k kVar, double d10, double d11, int i10) {
        return new f(d10, d11, i10, kVar);
    }

    private static double k(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        double d18 = (d11 / 24.0d) + d10;
        double[] dArrE = h.e(l((d17 / 86400.0d) + d18));
        double dCos = Math.cos(Math.toRadians(dArrE[1])) * dArrE[0];
        double radians = ((Math.toRadians(dCos) + net.time4j.calendar.astro.a.b(d18)) + d12) - Math.toRadians(dArrE[2]);
        double radians2 = Math.toRadians(dArrE[3]);
        return ((Math.cos(radians) * (Math.cos(radians2) * d13)) + (Math.sin(radians2) * d14)) - Math.sin(Math.toRadians(((d(dArrE[4]) * 0.7275d) - d16) - d15));
    }

    private static double l(double d10) {
        return (d10 - 51544.5d) / 36525.0d;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c(this.latitude, this.longitude, this.altitude, this.observerZoneID);
    }

    @Override // net.time4j.calendar.astro.d
    public int a() {
        return this.altitude;
    }

    public net.time4j.tz.k e() {
        return this.observerZoneID;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.altitude == fVar.altitude && Double.compare(this.latitude, fVar.latitude) == 0 && Double.compare(this.longitude, fVar.longitude) == 0 && this.observerZoneID.b().equals(fVar.observerZoneID.b())) {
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
        return (this.altitude * 37) + (net.time4j.calendar.astro.a.c(this.longitude) * 31) + (net.time4j.calendar.astro.a.c(this.latitude) * 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c j(net.time4j.engine.h hVar) {
        d0 d0VarO0;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        d0 d0VarB;
        l0 l0VarS = j.S(hVar);
        net.time4j.tz.l lVarC0 = net.time4j.tz.l.c0(this.observerZoneID);
        if (lVarC0.F() == null) {
            m0 m0VarD1 = m0.d1();
            l0VarS.getClass();
            d0VarO0 = n0.E0(l0VarS, m0VarD1).q0(lVarC0);
        } else {
            d0VarO0 = l0VarS.O0(this.observerZoneID);
        }
        double dC = e.n(d0VarO0).c();
        double radians = Math.toRadians(this.longitude);
        double dCos = Math.cos(Math.toRadians(this.latitude));
        double dSin = Math.sin(Math.toRadians(this.latitude));
        double dB = k.TIME4J.b(this.latitude, this.altitude);
        double d16 = (net.time4j.calendar.astro.a.d(this.altitude) * 34.0d) / 60.0d;
        double dC2 = net.time4j.scale.f.c(l0VarS);
        double dK = k(dC, 0.0d, radians, dCos, dSin, dB, d16, dC2);
        double[] dArr = new double[4];
        int i10 = 1;
        boolean z10 = dK > 0.0d;
        int i11 = 0;
        int i12 = 0;
        double d17 = Double.NaN;
        double d18 = Double.NaN;
        double d19 = dK;
        double d20 = 1.0d;
        while (true) {
            double dK2 = k(dC, d20, radians, dCos, dSin, dB, d16, dC2);
            double d21 = d20;
            double dK3 = k(dC, d21 + 1.0d, radians, dCos, dSin, dB, d16, dC2);
            int iF = f(d19, dK2, dK3, dArr);
            if (iF == i10) {
                double d22 = dArr[2];
                if (Double.isNaN(d22)) {
                    d22 = dArr[3];
                }
                if (d19 < 0.0d) {
                    d17 = d21 + d22;
                    i11 = i10;
                } else {
                    d18 = d21 + d22;
                    i12 = i10;
                }
            } else {
                if (iF == 2) {
                    if (dArr[i10] < 0.0d) {
                        d10 = d21 + dArr[3];
                        d11 = dArr[2];
                    } else {
                        d10 = d21 + dArr[2];
                        d11 = dArr[3];
                    }
                    i11 = i10;
                    i12 = i11;
                    double d23 = d10;
                    d12 = dC;
                    d13 = d21 + d11;
                    d14 = d23;
                }
                d15 = d21 + 2.0d;
                if (d15 > 25.0d || !(i11 == 0 || i12 == 0)) {
                    break;
                }
                d18 = d13;
                d17 = d14;
                dC = d12;
                d20 = d15;
                d19 = dK3;
                i10 = 1;
            }
            d12 = dC;
            d14 = d17;
            d13 = d18;
            d15 = d21 + 2.0d;
            if (d15 > 25.0d) {
                break;
            }
            break;
            break;
        }
        d0 d0Var = null;
        if (i11 != 0) {
            d0VarB = b(d0VarO0, d14);
            if (!d0VarB.o1(this.observerZoneID).i0().equals(l0VarS)) {
                d0VarB = null;
            }
        }
        if (i12 != 0) {
            d0 d0VarB2 = b(d0VarO0, d13);
            if (d0VarB2.o1(this.observerZoneID).i0().equals(l0VarS)) {
                d0Var = d0VarB2;
            }
        }
        return new c(l0VarS, this.observerZoneID, d0VarB, d0Var, z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LunarTime[,observer-tz=");
        sb2.append(this.observerZoneID.b());
        sb2.append(",latitude=");
        sb2.append(this.latitude);
        sb2.append(",longitude=");
        sb2.append(this.longitude);
        if (this.altitude != 0) {
            sb2.append(",altitude=");
            sb2.append(this.altitude);
        }
        sb2.append(']');
        return sb2.toString();
    }

    private f(double d10, double d11, int i10, net.time4j.tz.k kVar) {
        c(d10, d11, i10, kVar);
        this.latitude = d10;
        this.longitude = d11;
        this.altitude = i10;
        this.observerZoneID = kVar;
    }
}