package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.i;
import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: TimeCycleSplineSet.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f39300k = "SplineSet";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final int f39301l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final int f39302m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final int f39303n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static float f39304o = 6.2831855f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected androidx.constraintlayout.core.motion.utils.b f39305a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f39309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f39310f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f39313i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f39306b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int[] f39307c = new int[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float[][] f39308d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float[] f39311g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f39312h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f39314j = Float.NaN;

    /* JADX INFO: compiled from: TimeCycleSplineSet.java */
    public static class a extends t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f39315p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i.a f39316q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        i.c f39317r = new i.c();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        float[] f39318s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        float[] f39319t;

        public a(String str, i.a aVar) {
            this.f39315p = str.split(",")[1];
            this.f39316q = aVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.t
        public void c(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.t
        public void f(int i10) {
            int iF = this.f39316q.f();
            int iH = this.f39316q.g(0).h();
            double[] dArr = new double[iF];
            int i11 = iH + 2;
            this.f39318s = new float[i11];
            this.f39319t = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iF, i11);
            for (int i12 = 0; i12 < iF; i12++) {
                int iD = this.f39316q.d(i12);
                androidx.constraintlayout.core.motion.a aVarG = this.f39316q.g(i12);
                float[] fArrG = this.f39317r.g(i12);
                dArr[i12] = ((double) iD) * 0.01d;
                aVarG.e(this.f39318s);
                int i13 = 0;
                while (true) {
                    if (i13 < this.f39318s.length) {
                        dArr2[i12][i13] = r8[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iH] = fArrG[0];
                dArr3[iH + 1] = fArrG[1];
            }
            this.f39305a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        public void g(int i10, androidx.constraintlayout.core.motion.a aVar, float f10, int i11, float f11) {
            this.f39316q.a(i10, aVar);
            this.f39317r.a(i10, new float[]{f10, f11});
            this.f39306b = Math.max(this.f39306b, i11);
        }

        public boolean h(androidx.constraintlayout.core.motion.f fVar, float f10, long j10, g gVar) {
            this.f39305a.e(f10, this.f39318s);
            float[] fArr = this.f39318s;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.f39313i;
            if (Float.isNaN(this.f39314j)) {
                float fA = gVar.a(fVar, this.f39315p, 0);
                this.f39314j = fA;
                if (Float.isNaN(fA)) {
                    this.f39314j = 0.0f;
                }
            }
            float f13 = (float) ((((j11 * 1.0E-9d) * ((double) f11)) + ((double) this.f39314j)) % 1.0d);
            this.f39314j = f13;
            this.f39313i = j10;
            float fA2 = a(f13);
            this.f39312h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f39319t;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f39312h;
                float f14 = this.f39318s[i10];
                this.f39312h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fA2) + f12;
                i10++;
            }
            fVar.M(this.f39316q.g(0), this.f39319t);
            if (f11 != 0.0f) {
                this.f39312h = true;
            }
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: TimeCycleSplineSet.java */
    public static class b extends t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f39320p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i.b f39321q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        i.c f39322r = new i.c();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        float[] f39323s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        float[] f39324t;

        public b(String str, i.b bVar) {
            this.f39320p = str.split(",")[1];
            this.f39321q = bVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.t
        public void c(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.t
        public void f(int i10) {
            int iF = this.f39321q.f();
            int iR = this.f39321q.g(0).r();
            double[] dArr = new double[iF];
            int i11 = iR + 2;
            this.f39323s = new float[i11];
            this.f39324t = new float[iR];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iF, i11);
            for (int i12 = 0; i12 < iF; i12++) {
                int iD = this.f39321q.d(i12);
                androidx.constraintlayout.core.motion.b bVarG = this.f39321q.g(i12);
                float[] fArrG = this.f39322r.g(i12);
                dArr[i12] = ((double) iD) * 0.01d;
                bVarG.o(this.f39323s);
                int i13 = 0;
                while (true) {
                    if (i13 < this.f39323s.length) {
                        dArr2[i12][i13] = r8[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iR] = fArrG[0];
                dArr3[iR + 1] = fArrG[1];
            }
            this.f39305a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        public void g(int i10, androidx.constraintlayout.core.motion.b bVar, float f10, int i11, float f11) {
            this.f39321q.a(i10, bVar);
            this.f39322r.a(i10, new float[]{f10, f11});
            this.f39306b = Math.max(this.f39306b, i11);
        }

        public boolean h(androidx.constraintlayout.core.motion.f fVar, float f10, long j10, g gVar) {
            this.f39305a.e(f10, this.f39323s);
            float[] fArr = this.f39323s;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.f39313i;
            if (Float.isNaN(this.f39314j)) {
                float fA = gVar.a(fVar, this.f39320p, 0);
                this.f39314j = fA;
                if (Float.isNaN(fA)) {
                    this.f39314j = 0.0f;
                }
            }
            float f13 = (float) ((((j11 * 1.0E-9d) * ((double) f11)) + ((double) this.f39314j)) % 1.0d);
            this.f39314j = f13;
            this.f39313i = j10;
            float fA2 = a(f13);
            this.f39312h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f39324t;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f39312h;
                float f14 = this.f39323s[i10];
                this.f39312h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fA2) + f12;
                i10++;
            }
            this.f39321q.g(0).w(fVar, this.f39324t);
            if (f11 != 0.0f) {
                this.f39312h = true;
            }
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: TimeCycleSplineSet.java */
    protected static class c {
        protected c() {
        }

        static void a(int[] iArr, float[][] fArr, int i10, int i11) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = iArr2[i12 - 1];
                int i14 = i12 - 2;
                int i15 = iArr2[i14];
                if (i13 < i15) {
                    int iB = b(iArr, fArr, i13, i15);
                    iArr2[i14] = iB - 1;
                    iArr2[i12 - 1] = i13;
                    int i16 = i12 + 1;
                    iArr2[i12] = i15;
                    i12 += 2;
                    iArr2[i16] = iB + 1;
                } else {
                    i12 = i14;
                }
            }
        }

        private static int b(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    c(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            c(iArr, fArr, i13, i11);
            return i13;
        }

        private static void c(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float[] fArr2 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = fArr2;
        }
    }

    protected float a(float f10) {
        float fAbs;
        switch (this.f39306b) {
            case 1:
                return Math.signum(f10 * f39304o);
            case 2:
                fAbs = Math.abs(f10);
                break;
            case 3:
                return (((f10 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f10 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f10 * f39304o);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f10 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f10 * f39304o);
        }
        return 1.0f - fAbs;
    }

    public androidx.constraintlayout.core.motion.utils.b b() {
        return this.f39305a;
    }

    public void c(int i10, float f10, float f11, int i11, float f12) {
        int[] iArr = this.f39307c;
        int i12 = this.f39309e;
        iArr[i12] = i10;
        float[] fArr = this.f39308d[i12];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        this.f39306b = Math.max(this.f39306b, i11);
        this.f39309e++;
    }

    protected void d(long j10) {
        this.f39313i = j10;
    }

    public void e(String str) {
        this.f39310f = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(int i10) {
        int i11 = this.f39309e;
        if (i11 == 0) {
            System.err.println("Error no points added to " + this.f39310f);
            return;
        }
        c.a(this.f39307c, this.f39308d, 0, i11 - 1);
        int i12 = 1;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f39307c;
            if (i12 >= iArr.length) {
                break;
            }
            if (iArr[i12] != iArr[i12 - 1]) {
                i13++;
            }
            i12++;
        }
        if (i13 == 0) {
            i13 = 1;
        }
        double[] dArr = new double[i13];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i13, 3);
        int i14 = 0;
        for (int i15 = 0; i15 < this.f39309e; i15++) {
            if (i15 > 0) {
                int[] iArr2 = this.f39307c;
                if (iArr2[i15] != iArr2[i15 - 1]) {
                    dArr[i14] = ((double) this.f39307c[i15]) * 0.01d;
                    double[] dArr3 = dArr2[i14];
                    float[] fArr = this.f39308d[i15];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i14++;
                }
            }
        }
        this.f39305a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
    }

    public String toString() {
        String string = this.f39310f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f39309e; i10++) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(string, "[");
            sbA.append(this.f39307c[i10]);
            sbA.append(" , ");
            sbA.append(decimalFormat.format(this.f39308d[i10]));
            sbA.append("] ");
            string = sbA.toString();
        }
        return string;
    }
}