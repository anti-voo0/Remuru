package net.time4j.calendar.astro;

import androidx.compose.ui.graphics.colorspace.k0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import net.time4j.d0;
import net.time4j.engine.b0;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.tz.p;

/* JADX INFO: compiled from: JulianDay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f113011a = 1000000000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f113012b = 86400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f113013c = 210866760000L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f113014d = 210929832000L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final double f113015e = 990575.0d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f113016f = 2817152.0d;
    private static final long serialVersionUID = 486345450973062467L;
    private final net.time4j.scale.f scale;
    private final double value;

    /* JADX INFO: compiled from: JulianDay.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113017a;

        static {
            int[] iArr = new int[net.time4j.scale.f.values().length];
            f113017a = iArr;
            try {
                iArr[net.time4j.scale.f.UT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113017a[net.time4j.scale.f.TT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113017a[net.time4j.scale.f.POSIX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private e(double d10, net.time4j.scale.f fVar) {
        a(d10, fVar);
        this.value = d10;
        this.scale = fVar;
    }

    private static void a(double d10, net.time4j.scale.f fVar) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(k0.a("Value is not finite: ", d10));
        }
        int i10 = a.f113017a[fVar.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException("Unsupported time scale: " + fVar);
        }
        if (Double.compare(990575.0d, d10) > 0 || Double.compare(d10, 2817152.0d) > 0) {
            throw new IllegalArgumentException(k0.a("Out of range: ", d10));
        }
    }

    static double f(d0 d0Var, net.time4j.scale.f fVar) {
        return ((((double) d0Var.m(fVar)) / 1.0E9d) + (d0Var.e(fVar) + g(fVar))) / 86400.0d;
    }

    private static long g(net.time4j.scale.f fVar) {
        int i10 = a.f113017a[fVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return f113014d;
        }
        if (i10 == 3) {
            return f113013c;
        }
        throw new UnsupportedOperationException(fVar.name());
    }

    public static e j(double d10) {
        return new e(d10, net.time4j.scale.f.TT);
    }

    public static e k(d0 d0Var) {
        net.time4j.scale.f fVar = net.time4j.scale.f.TT;
        return new e(f(d0Var, fVar), fVar);
    }

    public static e l(net.time4j.engine.h hVar, m0 m0Var, p pVar) {
        return new e(((b0.JULIAN_DAY_NUMBER.h(hVar.d(), b0.UTC) - 0.5d) + (((Long) m0Var.v(m0.I)).longValue() / 8.64E13d)) - (((double) pVar.m()) / 86400.0d), net.time4j.scale.f.TT);
    }

    public static e m(double d10) {
        return new e(d10, net.time4j.scale.f.UT);
    }

    public static e n(d0 d0Var) {
        net.time4j.scale.f fVar = net.time4j.scale.f.UT;
        return new e(f(d0Var, fVar), fVar);
    }

    public static e o(double d10) {
        return new e(d10, net.time4j.scale.f.POSIX);
    }

    public static e p(d0 d0Var) {
        net.time4j.scale.f fVar = net.time4j.scale.f.POSIX;
        return new e(f(d0Var, fVar), fVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        try {
            objectInputStream.defaultReadObject();
            a(this.value, this.scale);
        } catch (ClassNotFoundException unused) {
            throw new StreamCorruptedException();
        } catch (IllegalArgumentException unused2) {
            throw new StreamCorruptedException();
        }
    }

    public double b() {
        return (this.value - 2451545.0d) / 36525.0d;
    }

    public double c() {
        return this.value - 2400000.5d;
    }

    public net.time4j.scale.f d() {
        return this.scale;
    }

    public double e() {
        return this.value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.value == eVar.value && this.scale == eVar.scale) {
                return true;
            }
        }
        return false;
    }

    public e h(double d10) {
        return new e(this.value - d10, this.scale);
    }

    public int hashCode() {
        return net.time4j.calendar.astro.a.c(this.value) ^ this.scale.hashCode();
    }

    public e i(double d10) {
        return new e(this.value - (d10 / 86400.0d), this.scale);
    }

    public e q(double d10) {
        return new e(this.value + d10, this.scale);
    }

    public e r(double d10) {
        return new e((d10 / 86400.0d) + this.value, this.scale);
    }

    public d0 s() {
        net.time4j.scale.f fVar;
        double dB = this.value * 86400.0d;
        net.time4j.scale.f fVar2 = this.scale;
        if (!net.time4j.scale.d.v0().U0() && fVar2 != (fVar = net.time4j.scale.f.POSIX)) {
            if (fVar2 == net.time4j.scale.f.TT) {
                l0 l0VarC1 = l0.C1((long) Math.floor(c()), b0.MODIFIED_JULIAN_DATE);
                dB -= net.time4j.scale.f.b(l0VarC1.l(), l0VarC1.u());
            }
            dB += 6.3072E7d;
            fVar2 = fVar;
        }
        return d0.a1(net.time4j.base.c.m((long) dB, g(fVar2)), (int) ((dB - Math.floor(dB)) * 1.0E9d), fVar2);
    }

    public String toString() {
        return "JD(" + this.scale.name() + ')' + this.value;
    }
}