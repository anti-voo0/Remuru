package androidx.constraintlayout.core.motion;

import androidx.appcompat.app.x;
import androidx.constraintlayout.core.motion.f;
import androidx.constraintlayout.core.state.v;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: MotionPaths.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements Comparable<e> {
    static final int A = 3;
    static final int B = 4;
    static final int C = 5;
    public static final int D = 1;
    public static final int E = 0;
    public static final int F = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f38961v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final boolean f38962w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f38963x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f38964y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f38965z = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.core.motion.utils.d f38967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f38968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f38969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f38970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f38971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f38972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f38973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f38974i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f38975j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f38976k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f38977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f38978m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f38979n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    c f38980o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    HashMap<String, b> f38981p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f38982q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f38983r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    double[] f38984s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    double[] f38985t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f38960u = "MotionPaths";
    static String[] G = {"position", "x", "y", "width", "height", "pathRotate"};

    public e() {
        this.f38968c = 0;
        this.f38975j = Float.NaN;
        this.f38976k = Float.NaN;
        this.f38977l = -1;
        this.f38978m = null;
        this.f38979n = Float.NaN;
        this.f38980o = null;
        this.f38981p = new HashMap<>();
        this.f38982q = 0;
        this.f38984s = new double[18];
        this.f38985t = new double[18];
    }

    private boolean d(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    private static float w(float f10, float f11, float f12, float f13, float f14, float f15) {
        return (((f14 - f12) * f11) - ((f15 - f13) * f10)) + f12;
    }

    private static float x(float f10, float f11, float f12, float f13, float f14, float f15) {
        return ((f15 - f13) * f11) + ((f14 - f12) * f10) + f13;
    }

    public void a(f fVar) {
        androidx.constraintlayout.core.widgets.e eVar;
        this.f38967b = androidx.constraintlayout.core.motion.utils.d.c(fVar.f39001i.f39010c);
        f.a aVar = fVar.f39001i;
        this.f38977l = aVar.f39011d;
        this.f38978m = aVar.f39008a;
        this.f38975j = aVar.f39015h;
        this.f38968c = aVar.f39012e;
        this.f38983r = aVar.f39009b;
        this.f38976k = fVar.f39002j.f39024d;
        v vVar = fVar.f39000h;
        if (vVar != null && (eVar = vVar.f39776a) != null) {
            this.f38979n = eVar.K;
        }
        for (String str : fVar.j()) {
            b bVarI = fVar.i(str);
            if (bVarI != null && bVarI.q()) {
                this.f38981p.put(str, bVarI);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        return Float.compare(this.f38970e, eVar.f38970e);
    }

    public void c(c cVar) {
        cVar.G(this.f38976k);
    }

    void e(e eVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zD = d(this.f38971f, eVar.f38971f);
        boolean zD2 = d(this.f38972g, eVar.f38972g);
        zArr[0] = zArr[0] | d(this.f38970e, eVar.f38970e);
        zArr[1] = zArr[1] | (zD || zD2 || z10);
        zArr[2] = zArr[2] | (zD || zD2 || z10);
        zArr[3] = zArr[3] | d(this.f38973h, eVar.f38973h);
        zArr[4] = d(this.f38974i, eVar.f38974i) | zArr[4];
    }

    void f(double[] dArr, int[] iArr) {
        float[] fArr = {this.f38970e, this.f38971f, this.f38972g, this.f38973h, this.f38974i, this.f38975j};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[r2];
                i10++;
            }
        }
    }

    void g(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f38973h;
        float f11 = this.f38974i;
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
        float fA = this.f38971f;
        float fCos = this.f38972g;
        float f10 = this.f38973h;
        float f11 = this.f38974i;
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
        c cVar = this.f38980o;
        if (cVar != null) {
            float[] fArr2 = new float[2];
            cVar.r(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = fA;
            double d12 = fCos;
            fA = (float) (x.a(d12, d11, f13) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (Math.cos(d12) * d11)) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = (f10 / 2.0f) + fA + 0.0f;
        fArr[i10 + 1] = (f11 / 2.0f) + fCos + 0.0f;
    }

    void i(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        float fA = this.f38971f;
        float fCos = this.f38972g;
        float f11 = this.f38973h;
        float f12 = this.f38974i;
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
        c cVar = this.f38980o;
        if (cVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            cVar.r(d10, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            f10 = 2.0f;
            double d11 = fA;
            double d12 = fCos;
            fA = (float) (x.a(d12, d11, f20) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d12) * d11)) - ((double) (f12 / 2.0f)));
            double d13 = f13;
            double dA = x.a(d12, d13, f22);
            double d14 = f15;
            float fCos2 = (float) ((Math.cos(d12) * d14) + dA);
            fA2 = (float) x.a(d12, d14, ((double) f23) - (Math.cos(d12) * d13));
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
        float fA = this.f38971f;
        float fCos = this.f38972g;
        float f10 = this.f38973h;
        float f11 = this.f38974i;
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
        c cVar = this.f38980o;
        if (cVar != null) {
            float[] fArr2 = new float[2];
            cVar.r(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = fA;
            double d12 = fCos;
            fA = (float) (x.a(d12, d11, f13) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (Math.cos(d12) * d11)) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = (f10 / 2.0f) + fA + 0.0f;
        fArr[i10 + 1] = (f11 / 2.0f) + fCos + 0.0f;
    }

    int k(String str, double[] dArr, int i10) {
        b bVar = this.f38981p.get(str);
        int i11 = 0;
        if (bVar == null) {
            return 0;
        }
        if (bVar.r() == 1) {
            dArr[i10] = bVar.n();
            return 1;
        }
        int iR = bVar.r();
        bVar.o(new float[iR]);
        while (i11 < iR) {
            dArr[i10] = r2[i11];
            i11++;
            i10++;
        }
        return iR;
    }

    int l(String str) {
        b bVar = this.f38981p.get(str);
        if (bVar == null) {
            return 0;
        }
        return bVar.r();
    }

    void m(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fA = this.f38971f;
        float fCos = this.f38972g;
        float f10 = this.f38973h;
        float f11 = this.f38974i;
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
        c cVar = this.f38980o;
        if (cVar != null) {
            float fS = cVar.s();
            float fT = this.f38980o.t();
            double d10 = fA;
            double d11 = fCos;
            fA = (float) (x.a(d11, d10, fS) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) fT) - (Math.cos(d11) * d10)) - ((double) (f11 / 2.0f)));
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
        return this.f38981p.containsKey(str);
    }

    void o(androidx.constraintlayout.core.motion.key.e eVar, e eVar2, e eVar3) {
        float f10 = eVar.f39050h / 100.0f;
        this.f38969d = f10;
        this.f38968c = eVar.B;
        float f11 = Float.isNaN(eVar.C) ? f10 : eVar.C;
        float f12 = Float.isNaN(eVar.D) ? f10 : eVar.D;
        float f13 = eVar3.f38973h;
        float f14 = eVar2.f38973h;
        float f15 = f13 - f14;
        float f16 = eVar3.f38974i;
        float f17 = eVar2.f38974i;
        float f18 = f16 - f17;
        this.f38970e = this.f38969d;
        float f19 = eVar2.f38971f;
        float f20 = eVar2.f38972g;
        float f21 = f10;
        float f22 = ((f13 / 2.0f) + eVar3.f38971f) - ((f14 / 2.0f) + f19);
        float f23 = ((f16 / 2.0f) + eVar3.f38972g) - ((f17 / 2.0f) + f20);
        float f24 = (f15 * f11) / 2.0f;
        this.f38971f = (int) (((f22 * f21) + f19) - f24);
        float f25 = (f18 * f12) / 2.0f;
        this.f38972g = (int) (((f23 * f21) + f20) - f25);
        this.f38973h = (int) (f14 + r9);
        this.f38974i = (int) (f17 + r12);
        float f26 = Float.isNaN(eVar.E) ? f21 : eVar.E;
        float f27 = Float.isNaN(eVar.H) ? 0.0f : eVar.H;
        if (!Float.isNaN(eVar.F)) {
            f21 = eVar.F;
        }
        float f28 = Float.isNaN(eVar.G) ? 0.0f : eVar.G;
        this.f38982q = 0;
        this.f38971f = (int) (((f28 * f23) + ((f26 * f22) + eVar2.f38971f)) - f24);
        this.f38972g = (int) (((f23 * f21) + ((f22 * f27) + eVar2.f38972g)) - f25);
        this.f38967b = androidx.constraintlayout.core.motion.utils.d.c(eVar.f39065z);
        this.f38977l = eVar.A;
    }

    void p(androidx.constraintlayout.core.motion.key.e eVar, e eVar2, e eVar3) {
        float f10 = eVar.f39050h / 100.0f;
        this.f38969d = f10;
        this.f38968c = eVar.B;
        float f11 = Float.isNaN(eVar.C) ? f10 : eVar.C;
        float f12 = Float.isNaN(eVar.D) ? f10 : eVar.D;
        float f13 = eVar3.f38973h - eVar2.f38973h;
        float f14 = eVar3.f38974i - eVar2.f38974i;
        this.f38970e = this.f38969d;
        if (!Float.isNaN(eVar.E)) {
            f10 = eVar.E;
        }
        float f15 = eVar2.f38971f;
        float f16 = eVar2.f38973h;
        float f17 = eVar2.f38972g;
        float f18 = eVar2.f38974i;
        float f19 = f10;
        float f20 = ((eVar3.f38973h / 2.0f) + eVar3.f38971f) - ((f16 / 2.0f) + f15);
        float f21 = ((eVar3.f38974i / 2.0f) + eVar3.f38972g) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = (f13 * f11) / 2.0f;
        this.f38971f = (int) ((f15 + f22) - f23);
        float f24 = f21 * f19;
        float f25 = (f14 * f12) / 2.0f;
        this.f38972g = (int) ((f17 + f24) - f25);
        this.f38973h = (int) (f16 + r7);
        this.f38974i = (int) (f18 + r8);
        float f26 = Float.isNaN(eVar.F) ? 0.0f : eVar.F;
        this.f38982q = 1;
        float f27 = (int) ((eVar2.f38971f + f22) - f23);
        float f28 = (int) ((eVar2.f38972g + f24) - f25);
        this.f38971f = f27 + ((-f21) * f26);
        this.f38972g = f28 + (f20 * f26);
        this.f38978m = this.f38978m;
        this.f38967b = androidx.constraintlayout.core.motion.utils.d.c(eVar.f39065z);
        this.f38977l = eVar.A;
    }

    void q(int i10, int i11, androidx.constraintlayout.core.motion.key.e eVar, e eVar2, e eVar3) {
        float fMin;
        float fA;
        float f10 = eVar.f39050h / 100.0f;
        this.f38969d = f10;
        this.f38968c = eVar.B;
        this.f38982q = eVar.I;
        float f11 = Float.isNaN(eVar.C) ? f10 : eVar.C;
        float f12 = Float.isNaN(eVar.D) ? f10 : eVar.D;
        float f13 = eVar3.f38973h;
        float f14 = eVar2.f38973h;
        float f15 = eVar3.f38974i;
        float f16 = eVar2.f38974i;
        this.f38970e = this.f38969d;
        this.f38973h = (int) (((f13 - f14) * f11) + f14);
        this.f38974i = (int) (((f15 - f16) * f12) + f16);
        int i12 = eVar.I;
        if (i12 == 1) {
            float f17 = Float.isNaN(eVar.E) ? f10 : eVar.E;
            float f18 = eVar3.f38971f;
            float f19 = eVar2.f38971f;
            this.f38971f = androidx.appcompat.graphics.drawable.d.a(f18, f19, f17, f19);
            if (!Float.isNaN(eVar.F)) {
                f10 = eVar.F;
            }
            float f20 = eVar3.f38972g;
            float f21 = eVar2.f38972g;
            this.f38972g = androidx.appcompat.graphics.drawable.d.a(f20, f21, f10, f21);
        } else if (i12 != 2) {
            float f22 = Float.isNaN(eVar.E) ? f10 : eVar.E;
            float f23 = eVar3.f38971f;
            float f24 = eVar2.f38971f;
            this.f38971f = androidx.appcompat.graphics.drawable.d.a(f23, f24, f22, f24);
            if (!Float.isNaN(eVar.F)) {
                f10 = eVar.F;
            }
            float f25 = eVar3.f38972g;
            float f26 = eVar2.f38972g;
            this.f38972g = androidx.appcompat.graphics.drawable.d.a(f25, f26, f10, f26);
        } else {
            if (Float.isNaN(eVar.E)) {
                float f27 = eVar3.f38971f;
                float f28 = eVar2.f38971f;
                fMin = androidx.appcompat.graphics.drawable.d.a(f27, f28, f10, f28);
            } else {
                fMin = Math.min(f12, f11) * eVar.E;
            }
            this.f38971f = fMin;
            if (Float.isNaN(eVar.F)) {
                float f29 = eVar3.f38972g;
                float f30 = eVar2.f38972g;
                fA = androidx.appcompat.graphics.drawable.d.a(f29, f30, f10, f30);
            } else {
                fA = eVar.F;
            }
            this.f38972g = fA;
        }
        this.f38978m = eVar2.f38978m;
        this.f38967b = androidx.constraintlayout.core.motion.utils.d.c(eVar.f39065z);
        this.f38977l = eVar.A;
    }

    void r(int i10, int i11, androidx.constraintlayout.core.motion.key.e eVar, e eVar2, e eVar3) {
        float f10 = eVar.f39050h / 100.0f;
        this.f38969d = f10;
        this.f38968c = eVar.B;
        float f11 = Float.isNaN(eVar.C) ? f10 : eVar.C;
        float f12 = Float.isNaN(eVar.D) ? f10 : eVar.D;
        float f13 = eVar3.f38973h;
        float f14 = f13 - eVar2.f38973h;
        float f15 = eVar3.f38974i;
        float f16 = f15 - eVar2.f38974i;
        this.f38970e = this.f38969d;
        float f17 = eVar2.f38971f;
        float f18 = eVar2.f38972g;
        float f19 = (f13 / 2.0f) + eVar3.f38971f;
        float f20 = (f15 / 2.0f) + eVar3.f38972g;
        float f21 = f14 * f11;
        this.f38971f = (int) ((((f19 - ((r8 / 2.0f) + f17)) * f10) + f17) - (f21 / 2.0f));
        float f22 = f16 * f12;
        this.f38972g = (int) ((((f20 - ((r11 / 2.0f) + f18)) * f10) + f18) - (f22 / 2.0f));
        this.f38973h = (int) (r8 + f21);
        this.f38974i = (int) (r11 + f22);
        this.f38982q = 2;
        if (!Float.isNaN(eVar.E)) {
            this.f38971f = (int) (eVar.E * (i10 - ((int) this.f38973h)));
        }
        if (!Float.isNaN(eVar.F)) {
            this.f38972g = (int) (eVar.F * (i11 - ((int) this.f38974i)));
        }
        this.f38978m = this.f38978m;
        this.f38967b = androidx.constraintlayout.core.motion.utils.d.c(eVar.f39065z);
        this.f38977l = eVar.A;
    }

    void s(float f10, float f11, float f12, float f13) {
        this.f38971f = f10;
        this.f38972g = f11;
        this.f38973h = f12;
        this.f38974i = f13;
    }

    void t(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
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

    void u(float f10, f fVar, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f11;
        float f12 = this.f38971f;
        float f13 = this.f38972g;
        float f14 = this.f38973h;
        float f15 = this.f38974i;
        if (iArr.length != 0 && this.f38984s.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f38984s = new double[i10];
            this.f38985t = new double[i10];
        }
        Arrays.fill(this.f38984s, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f38984s;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f38985t[i12] = dArr2[i11];
        }
        float f16 = Float.NaN;
        int i13 = 0;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        while (true) {
            double[] dArr5 = this.f38984s;
            if (i13 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i13]) && (dArr3 == null || dArr3[i13] == 0.0d)) {
                f11 = f16;
            } else {
                double d10 = dArr3 != null ? dArr3[i13] : 0.0d;
                if (!Double.isNaN(this.f38984s[i13])) {
                    d10 = this.f38984s[i13] + d10;
                }
                f11 = f16;
                float f21 = (float) d10;
                float f22 = (float) this.f38985t[i13];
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
        c cVar = this.f38980o;
        if (cVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            cVar.r(f10, fArr, fArr2);
            float f24 = fArr[0];
            float f25 = fArr[1];
            float f26 = fArr2[0];
            float f27 = fArr2[1];
            double d11 = f24;
            double d12 = f12;
            double d13 = f13;
            float fA = (float) (x.a(d13, d12, d11) - ((double) (f14 / 2.0f)));
            float fCos = (float) ((((double) f25) - (Math.cos(d13) * d12)) - ((double) (f15 / 2.0f)));
            double d14 = f26;
            double d15 = f17;
            double d16 = f18;
            float fCos2 = (float) ((Math.cos(d13) * d12 * d16) + x.a(d13, d15, d14));
            float fSin = (float) ((Math.sin(d13) * d12 * d16) + (((double) f27) - (Math.cos(d13) * d15)));
            if (dArr2.length >= 2) {
                dArr2[0] = fCos2;
                dArr2[1] = fSin;
            }
            if (!Float.isNaN(f23)) {
                fVar.R((float) (Math.toDegrees(Math.atan2(fSin, fCos2)) + ((double) f23)));
            }
            f12 = fA;
            f13 = fCos;
        } else if (!Float.isNaN(f23)) {
            fVar.R(((float) (Math.toDegrees(Math.atan2((f20 / 2.0f) + f18, (f19 / 2.0f) + f17)) + ((double) f23))) + 0.0f);
        }
        float f28 = f12 + 0.5f;
        float f29 = f13 + 0.5f;
        fVar.G((int) f28, (int) f29, (int) (f28 + f14), (int) (f29 + f15));
    }

    public void v(c cVar, e eVar) {
        double d10 = (((this.f38973h / 2.0f) + this.f38971f) - eVar.f38971f) - (eVar.f38973h / 2.0f);
        double d11 = (((this.f38974i / 2.0f) + this.f38972g) - eVar.f38972g) - (eVar.f38974i / 2.0f);
        this.f38980o = cVar;
        this.f38971f = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f38979n)) {
            this.f38972g = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f38972g = (float) Math.toRadians(this.f38979n);
        }
    }

    public e(int i10, int i11, androidx.constraintlayout.core.motion.key.e eVar, e eVar2, e eVar3) {
        this.f38968c = 0;
        this.f38975j = Float.NaN;
        this.f38976k = Float.NaN;
        this.f38977l = -1;
        this.f38978m = null;
        this.f38979n = Float.NaN;
        this.f38980o = null;
        this.f38981p = new HashMap<>();
        this.f38982q = 0;
        this.f38984s = new double[18];
        this.f38985t = new double[18];
        if (eVar2.f38978m != null) {
            q(i10, i11, eVar, eVar2, eVar3);
            return;
        }
        int i12 = eVar.I;
        if (i12 == 1) {
            p(eVar, eVar2, eVar3);
        } else if (i12 != 2) {
            o(eVar, eVar2, eVar3);
        } else {
            r(i10, i11, eVar, eVar2, eVar3);
        }
    }
}