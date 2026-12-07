package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.o0;
import androidx.constraintlayout.widget.e;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MotionPaths.java */
/* JADX INFO: loaded from: classes2.dex */
class r implements Comparable<r> {
    static final int A = 4;
    static final int B = 5;
    static final int C = 1;
    static final int D = 0;
    static final int E = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f40569u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f40570v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f40571w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f40572x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f40573y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f40574z = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    androidx.constraintlayout.core.motion.utils.d f40575a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f40577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f40578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f40579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f40580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f40581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f40582h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f40585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f40586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f40587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    o f40588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f40589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f40590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f40591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    double[] f40592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    double[] f40593s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f40568t = "MotionPaths";
    static String[] F = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40576b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f40583i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f40584j = Float.NaN;

    r() {
        int i10 = f.f40344f;
        this.f40585k = i10;
        this.f40586l = i10;
        this.f40587m = Float.NaN;
        this.f40588n = null;
        this.f40589o = new LinkedHashMap<>();
        this.f40590p = 0;
        this.f40592r = new double[18];
        this.f40593s = new double[18];
    }

    private boolean d(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    private static float x(float f10, float f11, float f12, float f13, float f14, float f15) {
        return (((f14 - f12) * f11) - ((f15 - f13) * f10)) + f12;
    }

    private static float y(float f10, float f11, float f12, float f13, float f14, float f15) {
        return ((f15 - f13) * f11) + ((f14 - f12) * f10) + f13;
    }

    public void a(e.a aVar) {
        this.f40575a = androidx.constraintlayout.core.motion.utils.d.c(aVar.f41176d.f41290d);
        e.c cVar = aVar.f41176d;
        this.f40585k = cVar.f41291e;
        this.f40586l = cVar.f41288b;
        this.f40583i = cVar.f41295i;
        this.f40576b = cVar.f41292f;
        this.f40591q = cVar.f41289c;
        this.f40584j = aVar.f41175c.f41305e;
        this.f40587m = aVar.f41177e.D;
        for (String str : aVar.f41179g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f41179g.get(str);
            if (aVar2 != null && aVar2.n()) {
                this.f40589o.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@o0 r rVar) {
        return Float.compare(this.f40578d, rVar.f40578d);
    }

    public void c(o oVar) {
        oVar.A(this.f40584j);
    }

    void e(r rVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zD = d(this.f40579e, rVar.f40579e);
        boolean zD2 = d(this.f40580f, rVar.f40580f);
        zArr[0] = zArr[0] | d(this.f40578d, rVar.f40578d);
        boolean z11 = zD | zD2 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | d(this.f40581g, rVar.f40581g);
        zArr[4] = d(this.f40582h, rVar.f40582h) | zArr[4];
    }

    void f(double[] dArr, int[] iArr) {
        float[] fArr = {this.f40578d, this.f40579e, this.f40580f, this.f40581g, this.f40582h, this.f40583i};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[r2];
                i10++;
            }
        }
    }

    void g(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f40581g;
        float f11 = this.f40582h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        fArr[i10] = f10;
        fArr[i10 + 1] = f11;
    }

    void h(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fA = this.f40579e;
        float fCos = this.f40580f;
        float f10 = this.f40581g;
        float f11 = this.f40582h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fA = f12;
            } else if (i12 == 2) {
                fCos = f12;
            } else if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        o oVar = this.f40588n;
        if (oVar != null) {
            float[] fArr2 = new float[2];
            oVar.m(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = fA;
            double d12 = fCos;
            fA = (float) (androidx.appcompat.app.x.a(d12, d11, f13) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (Math.cos(d12) * d11)) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = (f10 / 2.0f) + fA + 0.0f;
        fArr[i10 + 1] = (f11 / 2.0f) + fCos + 0.0f;
    }

    void i(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        float fA = this.f40579e;
        float fCos = this.f40580f;
        float f11 = this.f40581g;
        float f12 = this.f40582h;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f17 = (float) dArr[i10];
            float f18 = (float) dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fA = f17;
                f13 = f18;
            } else if (i11 == 2) {
                fCos = f17;
                f15 = f18;
            } else if (i11 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i11 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = (f14 / 2.0f) + f13;
        float fA2 = (f16 / 2.0f) + f15;
        o oVar = this.f40588n;
        if (oVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            oVar.m(d10, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            f10 = 2.0f;
            double d11 = fA;
            double d12 = fCos;
            fA = (float) (androidx.appcompat.app.x.a(d12, d11, f20) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d12) * d11)) - ((double) (f12 / 2.0f)));
            double d13 = f13;
            double dA = androidx.appcompat.app.x.a(d12, d13, f22);
            double d14 = f15;
            float fCos2 = (float) ((Math.cos(d12) * d14) + dA);
            fA2 = (float) androidx.appcompat.app.x.a(d12, d14, ((double) f23) - (Math.cos(d12) * d13));
            f19 = fCos2;
        } else {
            f10 = 2.0f;
        }
        fArr[0] = (f11 / f10) + fA + 0.0f;
        fArr[1] = (f12 / f10) + fCos + 0.0f;
        fArr2[0] = f19;
        fArr2[1] = fA2;
    }

    void j(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fA = this.f40579e;
        float fCos = this.f40580f;
        float f10 = this.f40581g;
        float f11 = this.f40582h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fA = f12;
            } else if (i12 == 2) {
                fCos = f12;
            } else if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        o oVar = this.f40588n;
        if (oVar != null) {
            float[] fArr2 = new float[2];
            oVar.m(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = fA;
            double d12 = fCos;
            fA = (float) (androidx.appcompat.app.x.a(d12, d11, f13) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (Math.cos(d12) * d11)) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = (f10 / 2.0f) + fA + 0.0f;
        fArr[i10 + 1] = (f11 / 2.0f) + fCos + 0.0f;
    }

    int k(String str, double[] dArr, int i10) {
        androidx.constraintlayout.widget.a aVar = this.f40589o.get(str);
        int i11 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.p() == 1) {
            dArr[i10] = aVar.k();
            return 1;
        }
        int iP = aVar.p();
        aVar.l(new float[iP]);
        while (i11 < iP) {
            dArr[i10] = r2[i11];
            i11++;
            i10++;
        }
        return iP;
    }

    int l(String str) {
        androidx.constraintlayout.widget.a aVar = this.f40589o.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.p();
    }

    void m(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fA = this.f40579e;
        float fCos = this.f40580f;
        float f10 = this.f40581g;
        float f11 = this.f40582h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fA = f12;
            } else if (i12 == 2) {
                fCos = f12;
            } else if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        o oVar = this.f40588n;
        if (oVar != null) {
            float fN = oVar.n();
            float fO = this.f40588n.o();
            double d10 = fA;
            double d11 = fCos;
            fA = (float) (androidx.appcompat.app.x.a(d11, d10, fN) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) fO) - (Math.cos(d11) * d10)) - ((double) (f11 / 2.0f)));
        }
        float f13 = f10 + fA;
        float f14 = f11 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        float f15 = fA + 0.0f;
        float f16 = fCos + 0.0f;
        float f17 = f13 + 0.0f;
        float f18 = f14 + 0.0f;
        fArr[i10] = f15;
        fArr[i10 + 1] = f16;
        fArr[i10 + 2] = f17;
        fArr[i10 + 3] = f16;
        fArr[i10 + 4] = f17;
        fArr[i10 + 5] = f18;
        fArr[i10 + 6] = f15;
        fArr[i10 + 7] = f18;
    }

    boolean n(String str) {
        return this.f40589o.containsKey(str);
    }

    void o(j jVar, r rVar, r rVar2) {
        float f10 = jVar.f40365a / 100.0f;
        this.f40577c = f10;
        this.f40576b = jVar.H;
        float f11 = Float.isNaN(jVar.I) ? f10 : jVar.I;
        float f12 = Float.isNaN(jVar.J) ? f10 : jVar.J;
        float f13 = rVar2.f40581g;
        float f14 = rVar.f40581g;
        float f15 = f13 - f14;
        float f16 = rVar2.f40582h;
        float f17 = rVar.f40582h;
        float f18 = f16 - f17;
        this.f40578d = this.f40577c;
        float f19 = (f14 / 2.0f) + rVar.f40579e;
        float f20 = (f17 / 2.0f) + rVar.f40580f;
        float f21 = f10;
        float f22 = (f13 / 2.0f) + rVar2.f40579e;
        float f23 = (f16 / 2.0f) + rVar2.f40580f;
        if (f19 > f22) {
            f19 = f22;
            f22 = f19;
        }
        if (f20 <= f23) {
            f20 = f23;
            f23 = f20;
        }
        float f24 = f22 - f19;
        float f25 = f20 - f23;
        float f26 = (f15 * f11) / 2.0f;
        this.f40579e = (int) (((f24 * f21) + r13) - f26);
        float f27 = (f18 * f12) / 2.0f;
        this.f40580f = (int) (((f25 * f21) + r14) - f27);
        this.f40581g = (int) (f14 + r9);
        this.f40582h = (int) (f17 + r12);
        float f28 = Float.isNaN(jVar.K) ? f21 : jVar.K;
        float f29 = Float.isNaN(jVar.N) ? 0.0f : jVar.N;
        if (!Float.isNaN(jVar.L)) {
            f21 = jVar.L;
        }
        float f30 = Float.isNaN(jVar.M) ? 0.0f : jVar.M;
        this.f40590p = 0;
        this.f40579e = (int) (((f30 * f25) + ((f28 * f24) + rVar.f40579e)) - f26);
        this.f40580f = (int) (((f25 * f21) + ((f24 * f29) + rVar.f40580f)) - f27);
        this.f40575a = androidx.constraintlayout.core.motion.utils.d.c(jVar.F);
        this.f40585k = jVar.G;
    }

    void p(j jVar, r rVar, r rVar2) {
        float f10 = jVar.f40365a / 100.0f;
        this.f40577c = f10;
        this.f40576b = jVar.H;
        float f11 = Float.isNaN(jVar.I) ? f10 : jVar.I;
        float f12 = Float.isNaN(jVar.J) ? f10 : jVar.J;
        float f13 = rVar2.f40581g;
        float f14 = rVar.f40581g;
        float f15 = f13 - f14;
        float f16 = rVar2.f40582h;
        float f17 = rVar.f40582h;
        float f18 = f16 - f17;
        this.f40578d = this.f40577c;
        float f19 = rVar.f40579e;
        float f20 = rVar.f40580f;
        float f21 = f10;
        float f22 = ((f13 / 2.0f) + rVar2.f40579e) - ((f14 / 2.0f) + f19);
        float f23 = ((f16 / 2.0f) + rVar2.f40580f) - ((f17 / 2.0f) + f20);
        float f24 = (f15 * f11) / 2.0f;
        this.f40579e = (int) (((f22 * f21) + f19) - f24);
        float f25 = (f18 * f12) / 2.0f;
        this.f40580f = (int) (((f23 * f21) + f20) - f25);
        this.f40581g = (int) (f14 + r9);
        this.f40582h = (int) (f17 + r12);
        float f26 = Float.isNaN(jVar.K) ? f21 : jVar.K;
        float f27 = Float.isNaN(jVar.N) ? 0.0f : jVar.N;
        if (!Float.isNaN(jVar.L)) {
            f21 = jVar.L;
        }
        float f28 = Float.isNaN(jVar.M) ? 0.0f : jVar.M;
        this.f40590p = 0;
        this.f40579e = (int) (((f28 * f23) + ((f26 * f22) + rVar.f40579e)) - f24);
        this.f40580f = (int) (((f23 * f21) + ((f22 * f27) + rVar.f40580f)) - f25);
        this.f40575a = androidx.constraintlayout.core.motion.utils.d.c(jVar.F);
        this.f40585k = jVar.G;
    }

    void q(j jVar, r rVar, r rVar2) {
        float f10 = jVar.f40365a / 100.0f;
        this.f40577c = f10;
        this.f40576b = jVar.H;
        float f11 = Float.isNaN(jVar.I) ? f10 : jVar.I;
        float f12 = Float.isNaN(jVar.J) ? f10 : jVar.J;
        float f13 = rVar2.f40581g - rVar.f40581g;
        float f14 = rVar2.f40582h - rVar.f40582h;
        this.f40578d = this.f40577c;
        if (!Float.isNaN(jVar.K)) {
            f10 = jVar.K;
        }
        float f15 = rVar.f40579e;
        float f16 = rVar.f40581g;
        float f17 = rVar.f40580f;
        float f18 = rVar.f40582h;
        float f19 = f10;
        float f20 = ((rVar2.f40581g / 2.0f) + rVar2.f40579e) - ((f16 / 2.0f) + f15);
        float f21 = ((rVar2.f40582h / 2.0f) + rVar2.f40580f) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = (f13 * f11) / 2.0f;
        this.f40579e = (int) ((f15 + f22) - f23);
        float f24 = f21 * f19;
        float f25 = (f14 * f12) / 2.0f;
        this.f40580f = (int) ((f17 + f24) - f25);
        this.f40581g = (int) (f16 + r7);
        this.f40582h = (int) (f18 + r8);
        float f26 = Float.isNaN(jVar.L) ? 0.0f : jVar.L;
        this.f40590p = 1;
        float f27 = (int) ((rVar.f40579e + f22) - f23);
        float f28 = (int) ((rVar.f40580f + f24) - f25);
        this.f40579e = f27 + ((-f21) * f26);
        this.f40580f = f28 + (f20 * f26);
        this.f40586l = this.f40586l;
        this.f40575a = androidx.constraintlayout.core.motion.utils.d.c(jVar.F);
        this.f40585k = jVar.G;
    }

    void r(int i10, int i11, j jVar, r rVar, r rVar2) {
        float fMin;
        float fA;
        float f10 = jVar.f40365a / 100.0f;
        this.f40577c = f10;
        this.f40576b = jVar.H;
        this.f40590p = jVar.O;
        float f11 = Float.isNaN(jVar.I) ? f10 : jVar.I;
        float f12 = Float.isNaN(jVar.J) ? f10 : jVar.J;
        float f13 = rVar2.f40581g;
        float f14 = rVar.f40581g;
        float f15 = rVar2.f40582h;
        float f16 = rVar.f40582h;
        this.f40578d = this.f40577c;
        this.f40581g = (int) (((f13 - f14) * f11) + f14);
        this.f40582h = (int) (((f15 - f16) * f12) + f16);
        if (jVar.O != 2) {
            float f17 = Float.isNaN(jVar.K) ? f10 : jVar.K;
            float f18 = rVar2.f40579e;
            float f19 = rVar.f40579e;
            this.f40579e = androidx.appcompat.graphics.drawable.d.a(f18, f19, f17, f19);
            if (!Float.isNaN(jVar.L)) {
                f10 = jVar.L;
            }
            float f20 = rVar2.f40580f;
            float f21 = rVar.f40580f;
            this.f40580f = androidx.appcompat.graphics.drawable.d.a(f20, f21, f10, f21);
        } else {
            if (Float.isNaN(jVar.K)) {
                float f22 = rVar2.f40579e;
                float f23 = rVar.f40579e;
                fMin = androidx.appcompat.graphics.drawable.d.a(f22, f23, f10, f23);
            } else {
                fMin = Math.min(f12, f11) * jVar.K;
            }
            this.f40579e = fMin;
            if (Float.isNaN(jVar.L)) {
                float f24 = rVar2.f40580f;
                float f25 = rVar.f40580f;
                fA = androidx.appcompat.graphics.drawable.d.a(f24, f25, f10, f25);
            } else {
                fA = jVar.L;
            }
            this.f40580f = fA;
        }
        this.f40586l = rVar.f40586l;
        this.f40575a = androidx.constraintlayout.core.motion.utils.d.c(jVar.F);
        this.f40585k = jVar.G;
    }

    void s(int i10, int i11, j jVar, r rVar, r rVar2) {
        float f10 = jVar.f40365a / 100.0f;
        this.f40577c = f10;
        this.f40576b = jVar.H;
        float f11 = Float.isNaN(jVar.I) ? f10 : jVar.I;
        float f12 = Float.isNaN(jVar.J) ? f10 : jVar.J;
        float f13 = rVar2.f40581g;
        float f14 = f13 - rVar.f40581g;
        float f15 = rVar2.f40582h;
        float f16 = f15 - rVar.f40582h;
        this.f40578d = this.f40577c;
        float f17 = rVar.f40579e;
        float f18 = rVar.f40580f;
        float f19 = (f13 / 2.0f) + rVar2.f40579e;
        float f20 = (f15 / 2.0f) + rVar2.f40580f;
        float f21 = f14 * f11;
        this.f40579e = (int) ((((f19 - ((r8 / 2.0f) + f17)) * f10) + f17) - (f21 / 2.0f));
        float f22 = f16 * f12;
        this.f40580f = (int) ((((f20 - ((r11 / 2.0f) + f18)) * f10) + f18) - (f22 / 2.0f));
        this.f40581g = (int) (r8 + f21);
        this.f40582h = (int) (r11 + f22);
        this.f40590p = 2;
        if (!Float.isNaN(jVar.K)) {
            this.f40579e = (int) (jVar.K * (i10 - ((int) this.f40581g)));
        }
        if (!Float.isNaN(jVar.L)) {
            this.f40580f = (int) (jVar.L * (i11 - ((int) this.f40582h)));
        }
        this.f40586l = this.f40586l;
        this.f40575a = androidx.constraintlayout.core.motion.utils.d.c(jVar.F);
        this.f40585k = jVar.G;
    }

    void t(float f10, float f11, float f12, float f13) {
        this.f40579e = f10;
        this.f40580f = f11;
        this.f40581g = f12;
        this.f40582h = f13;
    }

    void u(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (((f13 * 1.0f) + f17) * f10) + ((1.0f - f10) * f17) + 0.0f;
        fArr[1] = (((f15 * 1.0f) + f18) * f11) + ((1.0f - f11) * f18) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void v(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        float f12 = this.f40579e;
        float f13 = this.f40580f;
        float f14 = this.f40581g;
        float f15 = this.f40582h;
        if (iArr.length != 0 && this.f40592r.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f40592r = new double[i10];
            this.f40593s = new double[i10];
        }
        Arrays.fill(this.f40592r, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f40592r;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f40593s[i12] = dArr2[i11];
        }
        float f16 = Float.NaN;
        int i13 = 0;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        while (true) {
            double[] dArr5 = this.f40592r;
            if (i13 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i13]) && (dArr3 == null || dArr3[i13] == 0.0d)) {
                f11 = f16;
            } else {
                double d10 = dArr3 != null ? dArr3[i13] : 0.0d;
                if (!Double.isNaN(this.f40592r[i13])) {
                    d10 = this.f40592r[i13] + d10;
                }
                f11 = f16;
                float f21 = (float) d10;
                float f22 = (float) this.f40593s[i13];
                if (i13 == 1) {
                    f16 = f11;
                    f17 = f22;
                    f12 = f21;
                } else if (i13 == 2) {
                    f16 = f11;
                    f18 = f22;
                    f13 = f21;
                } else if (i13 == 3) {
                    f16 = f11;
                    f19 = f22;
                    f14 = f21;
                } else if (i13 == 4) {
                    f16 = f11;
                    f20 = f22;
                    f15 = f21;
                } else if (i13 == 5) {
                    f16 = f21;
                }
                i13++;
            }
            f16 = f11;
            i13++;
        }
        float f23 = f16;
        o oVar = this.f40588n;
        if (oVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            oVar.m(f10, fArr, fArr2);
            float f24 = fArr[0];
            float f25 = fArr[1];
            float f26 = fArr2[0];
            float f27 = fArr2[1];
            double d11 = f24;
            double d12 = f12;
            double d13 = f13;
            float fA = (float) (androidx.appcompat.app.x.a(d13, d12, d11) - ((double) (f14 / 2.0f)));
            float fCos = (float) ((((double) f25) - (Math.cos(d13) * d12)) - ((double) (f15 / 2.0f)));
            double d14 = f26;
            double d15 = f17;
            double d16 = f18;
            float fCos2 = (float) ((Math.cos(d13) * d12 * d16) + androidx.appcompat.app.x.a(d13, d15, d14));
            float fSin = (float) ((Math.sin(d13) * d12 * d16) + (((double) f27) - (Math.cos(d13) * d15)));
            if (dArr2.length >= 2) {
                dArr2[0] = fCos2;
                dArr2[1] = fSin;
            }
            if (!Float.isNaN(f23)) {
                view.setRotation((float) (Math.toDegrees(Math.atan2(fSin, fCos2)) + ((double) f23)));
            }
            f12 = fA;
            f13 = fCos;
        } else if (!Float.isNaN(f23)) {
            view.setRotation(f23 + ((float) Math.toDegrees(Math.atan2((f20 / 2.0f) + f18, (f19 / 2.0f) + f17))) + 0.0f);
        }
        if (view instanceof e) {
            ((e) view).a(f12, f13, f14 + f12, f15 + f13);
            return;
        }
        float f28 = f12 + 0.5f;
        int i14 = (int) f28;
        float f29 = f13 + 0.5f;
        int i15 = (int) f29;
        int i16 = (int) (f28 + f14);
        int i17 = (int) (f29 + f15);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight() || z10) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view.layout(i14, i15, i16, i17);
    }

    public void w(o oVar, r rVar) {
        double d10 = (((this.f40581g / 2.0f) + this.f40579e) - rVar.f40579e) - (rVar.f40581g / 2.0f);
        double d11 = (((this.f40582h / 2.0f) + this.f40580f) - rVar.f40580f) - (rVar.f40582h / 2.0f);
        this.f40588n = oVar;
        this.f40579e = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f40587m)) {
            this.f40580f = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f40580f = (float) Math.toRadians(this.f40587m);
        }
    }

    r(int i10, int i11, j jVar, r rVar, r rVar2) {
        int i12 = f.f40344f;
        this.f40585k = i12;
        this.f40586l = i12;
        this.f40587m = Float.NaN;
        this.f40588n = null;
        this.f40589o = new LinkedHashMap<>();
        this.f40590p = 0;
        this.f40592r = new double[18];
        this.f40593s = new double[18];
        if (rVar.f40586l != f.f40344f) {
            r(i10, i11, jVar, rVar, rVar2);
            return;
        }
        int i13 = jVar.O;
        if (i13 == 1) {
            q(jVar, rVar, rVar2);
            return;
        }
        if (i13 == 2) {
            s(i10, i11, jVar, rVar, rVar2);
        } else if (i13 != 3) {
            p(jVar, rVar, rVar2);
        } else {
            o(jVar, rVar, rVar2);
        }
    }
}