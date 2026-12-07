package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: HyperSpline.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f39152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a[][] f39153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f39154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double[] f39155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f39156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    double[][] f39157f;

    /* JADX INFO: compiled from: HyperSpline.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f39158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f39159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f39160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f39161d;

        public a(double d10, double d11, double d12, double d13) {
            this.f39158a = d10;
            this.f39159b = d11;
            this.f39160c = d12;
            this.f39161d = d13;
        }

        public double a(double d10) {
            return (((((this.f39161d * d10) + this.f39160c) * d10) + this.f39159b) * d10) + this.f39158a;
        }

        public double b(double d10) {
            return (((this.f39160c * 2.0d) + (this.f39161d * 3.0d * d10)) * d10) + this.f39159b;
        }
    }

    public f(double[][] dArr) {
        g(dArr);
    }

    static a[] b(int i10, double[] dArr) {
        double[] dArr2 = new double[i10];
        double[] dArr3 = new double[i10];
        double[] dArr4 = new double[i10];
        int i11 = i10 - 1;
        int i12 = 0;
        dArr2[0] = 0.5d;
        int i13 = 1;
        for (int i14 = 1; i14 < i11; i14++) {
            dArr2[i14] = 1.0d / (4.0d - dArr2[i14 - 1]);
        }
        int i15 = i10 - 2;
        dArr2[i11] = 1.0d / (2.0d - dArr2[i15]);
        dArr3[0] = (dArr[1] - dArr[0]) * 3.0d * dArr2[0];
        while (i13 < i11) {
            int i16 = i13 + 1;
            int i17 = i13 - 1;
            dArr3[i13] = (((dArr[i16] - dArr[i17]) * 3.0d) - dArr3[i17]) * dArr2[i13];
            i13 = i16;
        }
        double d10 = (((dArr[i11] - dArr[i15]) * 3.0d) - dArr3[i15]) * dArr2[i11];
        dArr3[i11] = d10;
        dArr4[i11] = d10;
        while (i15 >= 0) {
            dArr4[i15] = dArr3[i15] - (dArr2[i15] * dArr4[i15 + 1]);
            i15--;
        }
        a[] aVarArr = new a[i11];
        while (i12 < i11) {
            double d11 = dArr[i12];
            double d12 = dArr4[i12];
            int i18 = i12 + 1;
            double d13 = dArr[i18];
            double d14 = dArr4[i18];
            aVarArr[i12] = new a((float) d11, d12, (((d13 - d11) * 3.0d) - (d12 * 2.0d)) - d14, ((d11 - d13) * 2.0d) + d12 + d14);
            i12 = i18;
        }
        return aVarArr;
    }

    public double a(a[] aVarArr) {
        int i10;
        int length = aVarArr.length;
        double[] dArr = new double[length];
        double d10 = 0.0d;
        double d11 = 0.0d;
        double dSqrt = 0.0d;
        while (true) {
            i10 = 0;
            if (d11 >= 1.0d) {
                break;
            }
            double d12 = 0.0d;
            while (i10 < length) {
                double d13 = dArr[i10];
                double dA = aVarArr[i10].a(d11);
                dArr[i10] = dA;
                double d14 = d13 - dA;
                d12 += d14 * d14;
                i10++;
            }
            if (d11 > 0.0d) {
                dSqrt += Math.sqrt(d12);
            }
            d11 += 0.1d;
        }
        while (i10 < length) {
            double d15 = dArr[i10];
            double dA2 = aVarArr[i10].a(1.0d);
            dArr[i10] = dA2;
            double d16 = d15 - dA2;
            d10 += d16 * d16;
            i10++;
        }
        return Math.sqrt(d10) + dSqrt;
    }

    public double c(double d10, int i10) {
        double[] dArr;
        double d11 = d10 * this.f39156e;
        int i11 = 0;
        while (true) {
            dArr = this.f39155d;
            if (i11 >= dArr.length - 1) {
                break;
            }
            double d12 = dArr[i11];
            if (d12 >= d11) {
                break;
            }
            d11 -= d12;
            i11++;
        }
        return this.f39153b[i10][i11].a(d11 / dArr[i11]);
    }

    public void d(double d10, double[] dArr) {
        double d11 = d10 * this.f39156e;
        int i10 = 0;
        while (true) {
            double[] dArr2 = this.f39155d;
            if (i10 >= dArr2.length - 1) {
                break;
            }
            double d12 = dArr2[i10];
            if (d12 >= d11) {
                break;
            }
            d11 -= d12;
            i10++;
        }
        for (int i11 = 0; i11 < dArr.length; i11++) {
            dArr[i11] = this.f39153b[i11][i10].a(d11 / this.f39155d[i10]);
        }
    }

    public void e(double d10, float[] fArr) {
        double d11 = d10 * this.f39156e;
        int i10 = 0;
        while (true) {
            double[] dArr = this.f39155d;
            if (i10 >= dArr.length - 1) {
                break;
            }
            double d12 = dArr[i10];
            if (d12 >= d11) {
                break;
            }
            d11 -= d12;
            i10++;
        }
        for (int i11 = 0; i11 < fArr.length; i11++) {
            fArr[i11] = (float) this.f39153b[i11][i10].a(d11 / this.f39155d[i10]);
        }
    }

    public void f(double d10, double[] dArr) {
        double d11 = d10 * this.f39156e;
        int i10 = 0;
        while (true) {
            double[] dArr2 = this.f39155d;
            if (i10 >= dArr2.length - 1) {
                break;
            }
            double d12 = dArr2[i10];
            if (d12 >= d11) {
                break;
            }
            d11 -= d12;
            i10++;
        }
        for (int i11 = 0; i11 < dArr.length; i11++) {
            dArr[i11] = this.f39153b[i11][i10].b(d11 / this.f39155d[i10]);
        }
    }

    public void g(double[][] dArr) {
        int i10;
        int length = dArr[0].length;
        this.f39154c = length;
        int length2 = dArr.length;
        this.f39152a = length2;
        this.f39157f = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
        this.f39153b = new a[this.f39154c][];
        for (int i11 = 0; i11 < this.f39154c; i11++) {
            for (int i12 = 0; i12 < this.f39152a; i12++) {
                this.f39157f[i11][i12] = dArr[i12][i11];
            }
        }
        int i13 = 0;
        while (true) {
            i10 = this.f39154c;
            if (i13 >= i10) {
                break;
            }
            a[][] aVarArr = this.f39153b;
            double[] dArr2 = this.f39157f[i13];
            aVarArr[i13] = b(dArr2.length, dArr2);
            i13++;
        }
        this.f39155d = new double[this.f39152a - 1];
        this.f39156e = 0.0d;
        a[] aVarArr2 = new a[i10];
        for (int i14 = 0; i14 < this.f39155d.length; i14++) {
            for (int i15 = 0; i15 < this.f39154c; i15++) {
                aVarArr2[i15] = this.f39153b[i15][i14];
            }
            double d10 = this.f39156e;
            double[] dArr3 = this.f39155d;
            double dA = a(aVarArr2);
            dArr3[i14] = dA;
            this.f39156e = d10 + dA;
        }
    }

    public f() {
    }
}