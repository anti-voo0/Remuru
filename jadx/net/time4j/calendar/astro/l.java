package net.time4j.calendar.astro;

import androidx.compose.ui.graphics.colorspace.k0;
import java.io.Serializable;
import net.time4j.calendar.astro.n;
import net.time4j.d0;

/* JADX INFO: compiled from: SunPosition.java */
/* JADX INFO: loaded from: classes7.dex */
public class l implements c, Serializable {
    private static final long serialVersionUID = -3023032442869934354L;
    private final double azimuth;
    private final double declination;
    private final double elevation;
    private final double rightAscension;

    private l(double d10, double d11, double d12, double d13) {
        this.rightAscension = d10;
        this.declination = d11;
        this.azimuth = d12;
        this.elevation = d13;
    }

    public static l c(d0 d0Var, d dVar) {
        e eVarK = e.k(d0Var);
        double dB = eVarK.b();
        k kVar = k.TIME4J;
        double[] dArr = new double[2];
        k.m(dB, dArr);
        double d10 = dArr[0];
        double dL = k.l(dB) + dArr[1];
        double radians = Math.toRadians(kVar.n(eVarK.e()));
        double radians2 = Math.toRadians(kVar.k(eVarK.e()));
        double radians3 = Math.toRadians(dVar.getLatitude());
        double radians4 = Math.toRadians(dVar.getLongitude());
        double dCos = Math.cos(radians3);
        double dSin = Math.sin(radians3);
        int iA = dVar.a();
        double dC = e.n(d0Var).c();
        double dCos2 = Math.cos(Math.toRadians(dL)) * d10;
        double radians5 = ((Math.toRadians(dCos2) + a.b(dC)) + radians4) - radians;
        double degrees = Math.toDegrees(Math.asin((Math.cos(radians5) * Math.cos(radians2) * dCos) + (Math.sin(radians2) * dSin)));
        if (degrees >= (-0.5d) - kVar.b(dVar.getLatitude(), iA)) {
            degrees += (a.d(iA) * a.a(degrees)) / 60.0d;
        }
        double degrees2 = Math.toDegrees(Math.atan2(Math.sin(radians5), (Math.cos(radians5) * dSin) - (Math.tan(radians2) * dCos))) + 180.0d;
        return new l(Math.toDegrees(radians), Math.toDegrees(radians2), degrees2, degrees);
    }

    public static n.a g(n nVar) {
        return n.a.g('S', nVar);
    }

    public static n.a h(n nVar) {
        return n.a.h('S', nVar);
    }

    @Override // net.time4j.calendar.astro.c
    public double a() {
        return this.rightAscension;
    }

    @Override // net.time4j.calendar.astro.c
    public double b() {
        return this.declination;
    }

    public double d() {
        return this.azimuth;
    }

    public double e() {
        return this.elevation;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.rightAscension == lVar.rightAscension && this.declination == lVar.declination && this.azimuth == lVar.azimuth && this.elevation == lVar.elevation) {
                return true;
            }
        }
        return false;
    }

    public double f(double d10) {
        double dE = e();
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(k0.a("Object height must be finite and positive: ", d10));
        }
        if (d10 <= 0.0d) {
            throw new IllegalArgumentException(k0.a("Object height must be greater than zero: ", d10));
        }
        if (dE <= 0.0d) {
            return Double.POSITIVE_INFINITY;
        }
        if (dE != 90.0d) {
            double dTan = d10 / Math.tan(Math.toRadians(dE));
            if (dTan >= 0.016666666666666666d) {
                return dTan;
            }
        }
        return 0.0d;
    }

    public int hashCode() {
        return (a.c(this.declination) * 31) + a.c(this.rightAscension);
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(100, "sun-position[ra=");
        sbA.append(this.rightAscension);
        sbA.append(",decl=");
        sbA.append(this.declination);
        sbA.append(",azimuth=");
        sbA.append(this.azimuth);
        sbA.append(",elevation=");
        sbA.append(this.elevation);
        sbA.append(']');
        return sbA.toString();
    }
}