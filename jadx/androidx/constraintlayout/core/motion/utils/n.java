package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: Schlick.java */
/* JADX INFO: loaded from: classes2.dex */
public class n extends d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f39244s = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    double f39245p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    double f39246q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    double f39247r;

    n(String str) {
        this.f39141a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f39245p = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i10 = iIndexOf2 + 1;
        this.f39246q = Double.parseDouble(str.substring(i10, str.indexOf(44, i10)).trim());
    }

    private double d(double d10) {
        double d11;
        double dA;
        double d12 = this.f39246q;
        if (d10 < d12) {
            double d13 = this.f39245p;
            d11 = d13 * d12 * d12;
            dA = (((d12 - d10) * d13) + d10) * b0.f.a(d12, d10, d13, d10);
        } else {
            double d14 = this.f39245p;
            d11 = (d12 - 1.0d) * (d12 - 1.0d) * d14;
            dA = ((((d12 - d10) * (-d14)) - d10) + 1.0d) * ((((d12 - d10) * (-d14)) - d10) + 1.0d);
        }
        return d11 / dA;
    }

    private double e(double d10) {
        double d11 = this.f39246q;
        if (d10 < d11) {
            return (d11 * d10) / (((d11 - d10) * this.f39245p) + d10);
        }
        return ((d10 - 1.0d) * (1.0d - d11)) / ((1.0d - d10) - ((d11 - d10) * this.f39245p));
    }

    @Override // androidx.constraintlayout.core.motion.utils.d
    public double a(double d10) {
        return e(d10);
    }

    @Override // androidx.constraintlayout.core.motion.utils.d
    public double b(double d10) {
        return d(d10);
    }
}