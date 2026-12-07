package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.i;
import androidx.constraintlayout.core.motion.utils.v;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: compiled from: SplineSet.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f39248f = "SplineSet";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected androidx.constraintlayout.core.motion.utils.b f39249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int[] f39250b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float[] f39251c = new float[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39253e;

    /* JADX INFO: compiled from: SplineSet.java */
    private static class a extends o {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f39254g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f39255h;

        a(String str, long j10) {
            this.f39254g = str;
            this.f39255h = j10;
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void h(v vVar, float f10) {
            vVar.c(vVar.a(this.f39254g), a(f10));
        }
    }

    /* JADX INFO: compiled from: SplineSet.java */
    public static class b extends o {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f39256g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        i.a f39257h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f39258i;

        public b(String str, i.a aVar) {
            this.f39256g = str.split(",")[1];
            this.f39257h = aVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void g(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void j(int i10) {
            int iF = this.f39257h.f();
            int iH = this.f39257h.g(0).h();
            double[] dArr = new double[iF];
            this.f39258i = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iF, iH);
            for (int i11 = 0; i11 < iF; i11++) {
                int iD = this.f39257h.d(i11);
                androidx.constraintlayout.core.motion.a aVarG = this.f39257h.g(i11);
                dArr[i11] = ((double) iD) * 0.01d;
                aVarG.e(this.f39258i);
                int i12 = 0;
                while (true) {
                    if (i12 < this.f39258i.length) {
                        dArr2[i11][i12] = r6[i12];
                        i12++;
                    }
                }
            }
            this.f39249a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        public void k(int i10, androidx.constraintlayout.core.motion.a aVar) {
            this.f39257h.a(i10, aVar);
        }

        public void l(androidx.constraintlayout.core.state.v vVar, float f10) {
            this.f39249a.e(f10, this.f39258i);
            this.f39257h.g(0);
            vVar.getClass();
        }
    }

    /* JADX INFO: compiled from: SplineSet.java */
    public static class c extends o {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f39259g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        i.b f39260h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f39261i;

        public c(String str, i.b bVar) {
            this.f39259g = str.split(",")[1];
            this.f39260h = bVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void g(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void h(v vVar, float f10) {
            l((androidx.constraintlayout.core.motion.f) vVar, f10);
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void j(int i10) {
            int iF = this.f39260h.f();
            int iR = this.f39260h.g(0).r();
            double[] dArr = new double[iF];
            this.f39261i = new float[iR];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iF, iR);
            for (int i11 = 0; i11 < iF; i11++) {
                int iD = this.f39260h.d(i11);
                androidx.constraintlayout.core.motion.b bVarG = this.f39260h.g(i11);
                dArr[i11] = ((double) iD) * 0.01d;
                bVarG.o(this.f39261i);
                int i12 = 0;
                while (true) {
                    if (i12 < this.f39261i.length) {
                        dArr2[i11][i12] = r6[i12];
                        i12++;
                    }
                }
            }
            this.f39249a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        public void k(int i10, androidx.constraintlayout.core.motion.b bVar) {
            this.f39260h.a(i10, bVar);
        }

        public void l(androidx.constraintlayout.core.motion.f fVar, float f10) {
            this.f39249a.e(f10, this.f39261i);
            this.f39260h.g(0).w(fVar, this.f39261i);
        }
    }

    /* JADX INFO: compiled from: SplineSet.java */
    private static class d {
        private d() {
        }

        static void a(int[] iArr, float[] fArr, int i10, int i11) {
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

        private static int b(int[] iArr, float[] fArr, int i10, int i11) {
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

        private static void c(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
        }
    }

    public static o d(String str, i.a aVar) {
        return new b(str, aVar);
    }

    public static o e(String str, i.b bVar) {
        return new c(str, bVar);
    }

    public static o f(String str, long j10) {
        return new a(str, j10);
    }

    public float a(float f10) {
        return (float) this.f39249a.c(f10, 0);
    }

    public androidx.constraintlayout.core.motion.utils.b b() {
        return this.f39249a;
    }

    public float c(float f10) {
        return (float) this.f39249a.f(f10, 0);
    }

    public void g(int i10, float f10) {
        int[] iArr = this.f39250b;
        if (iArr.length < this.f39252d + 1) {
            this.f39250b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f39251c;
            this.f39251c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f39250b;
        int i11 = this.f39252d;
        iArr2[i11] = i10;
        this.f39251c[i11] = f10;
        this.f39252d = i11 + 1;
    }

    public void h(v vVar, float f10) {
        vVar.c(v.a.a(this.f39253e), a(f10));
    }

    public void i(String str) {
        this.f39253e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(int i10) {
        int i11 = this.f39252d;
        if (i11 == 0) {
            return;
        }
        d.a(this.f39250b, this.f39251c, 0, i11 - 1);
        int i12 = 1;
        for (int i13 = 1; i13 < this.f39252d; i13++) {
            int[] iArr = this.f39250b;
            if (iArr[i13 - 1] != iArr[i13]) {
                i12++;
            }
        }
        double[] dArr = new double[i12];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i12, 1);
        int i14 = 0;
        for (int i15 = 0; i15 < this.f39252d; i15++) {
            if (i15 > 0) {
                int[] iArr2 = this.f39250b;
                if (iArr2[i15] != iArr2[i15 - 1]) {
                    dArr[i14] = ((double) this.f39250b[i15]) * 0.01d;
                    dArr2[i14][0] = this.f39251c[i15];
                    i14++;
                }
            }
        }
        this.f39249a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
    }

    public String toString() {
        String string = this.f39253e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f39252d; i10++) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(string, "[");
            sbA.append(this.f39250b[i10]);
            sbA.append(" , ");
            sbA.append(decimalFormat.format(this.f39251c[i10]));
            sbA.append("] ");
            string = sbA.toString();
        }
        return string;
    }
}