package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: compiled from: Easing.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f39141a = "identity";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f39128c = "cubic(0.4, 0.0, 0.2, 1)";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f39129d = "cubic(0.4, 0.05, 0.8, 0.7)";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39130e = "cubic(0.0, 0.0, 0.2, 0.95)";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f39131f = "cubic(1, 1, 0, 0)";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39132g = "cubic(0.36, 0, 0.66, -0.56)";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f39133h = "cubic(0.34, 1.56, 0.64, 1)";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39134i = "decelerate";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f39135j = "accelerate";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f39136k = "standard";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f39137l = "linear";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f39138m = "anticipate";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f39139n = "overshoot";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static d f39127b = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String[] f39140o = {"standard", "accelerate", "decelerate", "linear"};

    public static d c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new q(str);
        }
        if (str.startsWith("Schlick")) {
            return new n(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f39140o));
                return f39127b;
        }
    }

    public double a(double d10) {
        return d10;
    }

    public double b(double d10) {
        return 1.0d;
    }

    public String toString() {
        return this.f39141a;
    }

    /* JADX INFO: compiled from: Easing.java */
    static class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static double f39142t = 0.01d;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static double f39143u = 1.0E-4d;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f39144p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        double f39145q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        double f39146r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        double f39147s;

        a(String str) {
            this.f39141a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f39144p = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i10 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i10);
            this.f39145q = Double.parseDouble(str.substring(i10, iIndexOf3).trim());
            int i11 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i11);
            this.f39146r = Double.parseDouble(str.substring(i11, iIndexOf4).trim());
            int i12 = iIndexOf4 + 1;
            this.f39147s = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        private double d(double d10) {
            double d11 = 1.0d - d10;
            double d12 = this.f39144p;
            double d13 = d11 * 3.0d * d11 * d12;
            double d14 = d11 * 6.0d * d10;
            double d15 = this.f39146r;
            return b0.f.a(1.0d, d15, 3.0d * d10 * d10, b0.f.a(d15, d12, d14, d13));
        }

        private double e(double d10) {
            double d11 = 1.0d - d10;
            double d12 = this.f39145q;
            double d13 = d11 * 3.0d * d11 * d12;
            double d14 = d11 * 6.0d * d10;
            double d15 = this.f39147s;
            return b0.f.a(1.0d, d15, 3.0d * d10 * d10, b0.f.a(d15, d12, d14, d13));
        }

        private double f(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            double d13 = d11 * d12 * d10;
            double d14 = d12 * d10 * d10;
            return (this.f39146r * d14) + (this.f39144p * d13) + (d10 * d10 * d10);
        }

        private double g(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            double d13 = d11 * d12 * d10;
            double d14 = d12 * d10 * d10;
            return (this.f39147s * d14) + (this.f39145q * d13) + (d10 * d10 * d10);
        }

        @Override // androidx.constraintlayout.core.motion.utils.d
        public double a(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f39142t) {
                d11 *= 0.5d;
                d12 = f(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double dF = f(d13);
            double d14 = d12 + d11;
            double dF2 = f(d14);
            double dG = g(d13);
            return (((d10 - dF) * (g(d14) - dG)) / (dF2 - dF)) + dG;
        }

        @Override // androidx.constraintlayout.core.motion.utils.d
        public double b(double d10) {
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f39143u) {
                d11 *= 0.5d;
                d12 = f(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double d14 = d12 + d11;
            return (g(d14) - g(d13)) / (f(d14) - f(d13));
        }

        void h(double d10, double d11, double d12, double d13) {
            this.f39144p = d10;
            this.f39145q = d11;
            this.f39146r = d12;
            this.f39147s = d13;
        }

        a(double d10, double d11, double d12, double d13) {
            h(d10, d11, d12, d13);
        }
    }
}