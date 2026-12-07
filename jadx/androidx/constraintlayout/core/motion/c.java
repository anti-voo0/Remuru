package androidx.constraintlayout.core.motion;

import androidx.compose.material3.ob;
import androidx.constraintlayout.core.motion.key.g;
import androidx.constraintlayout.core.motion.utils.h;
import androidx.constraintlayout.core.motion.utils.i;
import androidx.constraintlayout.core.motion.utils.m;
import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.t;
import androidx.constraintlayout.core.motion.utils.u;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.motion.utils.w;
import androidx.constraintlayout.core.motion.utils.x;
import androidx.constraintlayout.core.motion.utils.y;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: Motion.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements v {
    public static final int U = 0;
    public static final int V = 1;
    public static final int W = 2;
    public static final int X = 3;
    public static final int Y = 4;
    public static final int Z = 5;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f38892a0 = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f38893b0 = 1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f38894c0 = 2;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f38895d0 = 3;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f38896e0 = 4;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f38897f0 = 5;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f38898g0 = 6;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f38899h0 = 1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int f38900i0 = 2;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f38901j0 = "MotionController";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final boolean f38902k0 = false;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final boolean f38903l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    static final int f38904m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final int f38905n0 = 1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    static final int f38906o0 = 2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final int f38907p0 = 3;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    static final int f38908q0 = 4;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    static final int f38909r0 = 5;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final int f38910s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final int f38911t0 = -2;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final int f38912u0 = -3;
    private String[] A;
    private int[] B;
    private HashMap<String, t> H;
    private HashMap<String, o> I;
    private HashMap<String, h> J;
    private g[] K;
    c S;
    String[] T;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f38914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f38915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f38916k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.b[] f38922q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.b f38923r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float f38927v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float f38928w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f38929x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private double[] f38930y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private double[] f38931z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    m f38913h = new m();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38917l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e f38918m = new e();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f38919n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f38920o = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f38921p = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f38924s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f38925t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    float f38926u = 1.0f;
    private int C = 4;
    private float[] D = new float[4];
    private ArrayList<e> E = new ArrayList<>();
    private float[] F = new float[1];
    private ArrayList<androidx.constraintlayout.core.motion.key.b> G = new ArrayList<>();
    private int L = -1;
    private int M = -1;
    private f N = null;
    private int O = -1;
    private float P = Float.NaN;
    private androidx.constraintlayout.core.motion.utils.c Q = null;
    private boolean R = false;

    /* JADX INFO: compiled from: Motion.java */
    class a implements androidx.constraintlayout.core.motion.utils.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f38932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.core.motion.utils.d f38933b;

        a(androidx.constraintlayout.core.motion.utils.d dVar) {
            this.f38933b = dVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.c
        public float a() {
            return (float) this.f38933b.b(this.f38932a);
        }

        @Override // androidx.constraintlayout.core.motion.utils.c
        public float getInterpolation(float f10) {
            this.f38932a = f10;
            return (float) this.f38933b.a(f10);
        }
    }

    public c(f fVar) {
        g0(fVar);
    }

    private static androidx.constraintlayout.core.motion.utils.c A(int i10, String str, int i11) {
        if (i10 != -1) {
            return null;
        }
        return new a(androidx.constraintlayout.core.motion.utils.d.c(str));
    }

    private float J() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dA = f11;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f38918m.f38967b;
            ArrayList<e> arrayList = this.E;
            int size = arrayList.size();
            float f12 = Float.NaN;
            int i11 = 0;
            float f13 = 0.0f;
            while (i11 < size) {
                e eVar = arrayList.get(i11);
                i11++;
                e eVar2 = eVar;
                float f14 = f10;
                androidx.constraintlayout.core.motion.utils.d dVar2 = eVar2.f38967b;
                if (dVar2 != null) {
                    float f15 = eVar2.f38969d;
                    if (f15 < f11) {
                        f13 = f15;
                        dVar = dVar2;
                    } else if (Float.isNaN(f12)) {
                        f12 = eVar2.f38969d;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (dVar != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                dA = (((float) dVar.a((f11 - f13) / r17)) * (f12 - f13)) + f13;
            }
            double d12 = dA;
            this.f38922q[0].d(d12, this.f38930y);
            int i12 = i10;
            this.f38918m.h(d12, this.f38929x, this.f38930y, fArr, 0);
            if (i12 > 0) {
                fHypot += (float) Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0]));
            }
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i12 + 1;
            f10 = f16;
        }
        return fHypot;
    }

    private void Q(e eVar) {
        ArrayList<e> arrayList = this.E;
        int size = arrayList.size();
        e eVar2 = null;
        int i10 = 0;
        while (i10 < size) {
            e eVar3 = arrayList.get(i10);
            i10++;
            e eVar4 = eVar3;
            if (eVar.f38970e == eVar4.f38970e) {
                eVar2 = eVar4;
            }
        }
        if (eVar2 != null) {
            this.E.remove(eVar2);
        }
        if (Collections.binarySearch(this.E, eVar) == 0) {
            w.f("MotionController", " KeyPath position \"" + eVar.f38970e + "\" outside of range");
        }
        this.E.add((-r0) - 1, eVar);
    }

    private void U(e eVar) {
        eVar.s(this.f38914i.E(), this.f38914i.F(), this.f38914i.D(), this.f38914i.k());
    }

    private void i0() {
        c cVar = this.S;
        if (cVar == null) {
            return;
        }
        this.f38918m.v(cVar, cVar.f38918m);
        e eVar = this.f38919n;
        c cVar2 = this.S;
        eVar.v(cVar2, cVar2.f38919n);
    }

    private float o(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f38926u;
            if (f12 != 1.0d) {
                float f13 = this.f38925t;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        androidx.constraintlayout.core.motion.utils.d dVar = this.f38918m.f38967b;
        ArrayList<e> arrayList = this.E;
        int size = arrayList.size();
        float f14 = Float.NaN;
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            e eVar2 = eVar;
            androidx.constraintlayout.core.motion.utils.d dVar2 = eVar2.f38967b;
            if (dVar2 != null) {
                float f15 = eVar2.f38969d;
                if (f15 < f10) {
                    dVar = dVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = eVar2.f38969d;
                }
            }
        }
        if (dVar != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d10 = (f10 - f11) / f16;
            f10 = (((float) dVar.a(d10)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) dVar.b(d10);
            }
        }
        return f10;
    }

    public e B(int i10) {
        return this.E.get(i10);
    }

    public int C(int i10, int[] iArr) {
        float[] fArr = new float[2];
        ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList = this.G;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < size) {
            int i14 = i11 + 1;
            androidx.constraintlayout.core.motion.key.b bVar = arrayList.get(i11);
            int i15 = bVar.f39053k;
            if (i15 == i10 || i10 != -1) {
                iArr[i13] = 0;
                iArr[i13 + 1] = i15;
                int i16 = bVar.f39050h;
                iArr[i13 + 2] = i16;
                double d10 = i16 / 100.0f;
                this.f38922q[0].d(d10, this.f38930y);
                this.f38918m.h(d10, this.f38929x, this.f38930y, fArr, 0);
                iArr[i13 + 3] = Float.floatToIntBits(fArr[0]);
                int i17 = i13 + 4;
                iArr[i17] = Float.floatToIntBits(fArr[1]);
                if (bVar instanceof androidx.constraintlayout.core.motion.key.e) {
                    androidx.constraintlayout.core.motion.key.e eVar = (androidx.constraintlayout.core.motion.key.e) bVar;
                    iArr[i13 + 5] = eVar.I;
                    iArr[i13 + 6] = Float.floatToIntBits(eVar.E);
                    i17 = i13 + 7;
                    iArr[i17] = Float.floatToIntBits(eVar.F);
                }
                int i18 = i17 + 1;
                iArr[i13] = i18 - i13;
                i12++;
                i13 = i18;
            }
            i11 = i14;
        }
        return i12;
    }

    float D(int i10, float f10, float f11) {
        e eVar = this.f38919n;
        float f12 = eVar.f38971f;
        e eVar2 = this.f38918m;
        float f13 = eVar2.f38971f;
        float f14 = f12 - f13;
        float f15 = eVar.f38972g;
        float f16 = eVar2.f38972g;
        float f17 = f15 - f16;
        float f18 = (eVar2.f38973h / 2.0f) + f13;
        float f19 = (eVar2.f38974i / 2.0f) + f16;
        float fHypot = (float) Math.hypot(f14, f17);
        if (fHypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f20 = f10 - f18;
        float f21 = f11 - f19;
        if (((float) Math.hypot(f20, f21)) == 0.0f) {
            return 0.0f;
        }
        float f22 = (f21 * f17) + (f20 * f14);
        if (i10 == 0) {
            return f22 / fHypot;
        }
        if (i10 == 1) {
            return (float) Math.sqrt((fHypot * fHypot) - (f22 * f22));
        }
        if (i10 == 2) {
            return f20 / f14;
        }
        if (i10 == 3) {
            return f21 / f14;
        }
        if (i10 == 4) {
            return f20 / f17;
        }
        if (i10 != 5) {
            return 0.0f;
        }
        return f21 / f17;
    }

    public int E(int[] iArr, float[] fArr) {
        ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList = this.G;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            int i13 = i11 + 1;
            androidx.constraintlayout.core.motion.key.b bVar = arrayList.get(i11);
            int i14 = bVar.f39050h;
            iArr[i10] = (bVar.f39053k * 1000) + i14;
            double d10 = i14 / 100.0f;
            this.f38922q[0].d(d10, this.f38930y);
            this.f38918m.h(d10, this.f38929x, this.f38930y, fArr, i12);
            i12 += 2;
            i11 = i13;
            i10++;
        }
        return i10;
    }

    public float F() {
        return this.f38924s;
    }

    double[] G(double d10) {
        this.f38922q[0].d(d10, this.f38930y);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f38923r;
        if (bVar != null) {
            double[] dArr = this.f38930y;
            if (dArr.length > 0) {
                bVar.d(d10, dArr);
            }
        }
        return this.f38930y;
    }

    androidx.constraintlayout.core.motion.key.e H(int i10, int i11, float f10, float f11) {
        int i12;
        int i13;
        float f12;
        float f13;
        androidx.constraintlayout.core.motion.utils.e eVar = new androidx.constraintlayout.core.motion.utils.e();
        e eVar2 = this.f38918m;
        float f14 = eVar2.f38971f;
        eVar.f39149b = f14;
        float f15 = eVar2.f38972g;
        eVar.f39151d = f15;
        eVar.f39150c = f14 + eVar2.f38973h;
        eVar.f39148a = f15 + eVar2.f38974i;
        androidx.constraintlayout.core.motion.utils.e eVar3 = new androidx.constraintlayout.core.motion.utils.e();
        e eVar4 = this.f38919n;
        float f16 = eVar4.f38971f;
        eVar3.f39149b = f16;
        float f17 = eVar4.f38972g;
        eVar3.f39151d = f17;
        eVar3.f39150c = f16 + eVar4.f38973h;
        eVar3.f39148a = f17 + eVar4.f38974i;
        ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList = this.G;
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            int i15 = i14 + 1;
            androidx.constraintlayout.core.motion.key.b bVar = arrayList.get(i14);
            if (bVar instanceof androidx.constraintlayout.core.motion.key.e) {
                androidx.constraintlayout.core.motion.key.e eVar5 = (androidx.constraintlayout.core.motion.key.e) bVar;
                i12 = i10;
                i13 = i11;
                f12 = f10;
                f13 = f11;
                if (eVar5.B(i12, i13, eVar, eVar3, f12, f13)) {
                    return eVar5;
                }
            } else {
                i12 = i10;
                i13 = i11;
                f12 = f10;
                f13 = f11;
            }
            i10 = i12;
            i11 = i13;
            f10 = f12;
            f11 = f13;
            i14 = i15;
        }
        return null;
    }

    void I(float f10, int i10, int i11, float f11, float f12, float[] fArr) {
        float fO = o(f10, this.F);
        HashMap<String, o> map = this.I;
        o oVar = map == null ? null : map.get("translationX");
        HashMap<String, o> map2 = this.I;
        o oVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, o> map3 = this.I;
        o oVar3 = map3 == null ? null : map3.get("rotationZ");
        HashMap<String, o> map4 = this.I;
        o oVar4 = map4 == null ? null : map4.get("scaleX");
        HashMap<String, o> map5 = this.I;
        o oVar5 = map5 == null ? null : map5.get("scaleY");
        HashMap<String, h> map6 = this.J;
        h hVar = map6 == null ? null : map6.get("translationX");
        HashMap<String, h> map7 = this.J;
        h hVar2 = map7 == null ? null : map7.get("translationY");
        HashMap<String, h> map8 = this.J;
        h hVar3 = map8 == null ? null : map8.get("rotationZ");
        HashMap<String, h> map9 = this.J;
        h hVar4 = map9 == null ? null : map9.get("scaleX");
        HashMap<String, h> map10 = this.J;
        h hVar5 = map10 != null ? map10.get("scaleY") : null;
        x xVar = new x();
        xVar.b();
        xVar.d(oVar3, fO);
        xVar.h(oVar, oVar2, fO);
        xVar.f(oVar4, oVar5, fO);
        xVar.c(hVar3, fO);
        xVar.g(hVar, hVar2, fO);
        xVar.e(hVar4, hVar5, fO);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f38923r;
        if (bVar != null) {
            double[] dArr = this.f38930y;
            if (dArr.length > 0) {
                double d10 = fO;
                bVar.d(d10, dArr);
                this.f38923r.g(d10, this.f38931z);
                this.f38918m.t(f11, f12, fArr, this.f38929x, this.f38931z, this.f38930y);
            }
            xVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        int i12 = 0;
        if (this.f38922q == null) {
            e eVar = this.f38919n;
            float f13 = eVar.f38971f;
            e eVar2 = this.f38918m;
            float f14 = f13 - eVar2.f38971f;
            float f15 = eVar.f38972g - eVar2.f38972g;
            float f16 = eVar.f38973h - eVar2.f38973h;
            float f17 = f15 + (eVar.f38974i - eVar2.f38974i);
            fArr[0] = ((f16 + f14) * f11) + ((1.0f - f11) * f14);
            fArr[1] = (f17 * f12) + ((1.0f - f12) * f15);
            xVar.b();
            xVar.d(oVar3, fO);
            xVar.h(oVar, oVar2, fO);
            xVar.f(oVar4, oVar5, fO);
            xVar.c(hVar3, fO);
            xVar.g(hVar, hVar2, fO);
            xVar.e(hVar4, hVar5, fO);
            xVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        double dO = o(fO, this.F);
        this.f38922q[0].g(dO, this.f38931z);
        this.f38922q[0].d(dO, this.f38930y);
        float f18 = this.F[0];
        while (true) {
            double[] dArr2 = this.f38931z;
            if (i12 >= dArr2.length) {
                this.f38918m.t(f11, f12, fArr, this.f38929x, dArr2, this.f38930y);
                xVar.a(f11, f12, i10, i11, fArr);
                return;
            } else {
                dArr2[i12] = dArr2[i12] * ((double) f18);
                i12++;
            }
        }
    }

    public float K() {
        return this.f38918m.f38974i;
    }

    public float L() {
        return this.f38918m.f38973h;
    }

    public float M() {
        return this.f38918m.f38971f;
    }

    public float N() {
        return this.f38918m.f38972g;
    }

    public int O() {
        return this.M;
    }

    public f P() {
        return this.f38914i;
    }

    public boolean R(f fVar, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
        f fVar2 = fVar;
        float fO = o(f10, null);
        int i10 = this.O;
        if (i10 != -1) {
            float f11 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fO / f11)) * f11;
            float f12 = (fO % f11) / f11;
            if (!Float.isNaN(this.P)) {
                f12 = (f12 + this.P) % 1.0f;
            }
            androidx.constraintlayout.core.motion.utils.c cVar = this.Q;
            fO = ((cVar != null ? cVar.getInterpolation(f12) : ((double) f12) > 0.5d ? 1.0f : 0.0f) * f11) + fFloor;
        }
        float f13 = fO;
        HashMap<String, o> map = this.I;
        if (map != null) {
            Iterator<o> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().h(fVar2, f13);
            }
        }
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f38922q;
        if (bVarArr != null) {
            double d10 = f13;
            bVarArr[0].d(d10, this.f38930y);
            this.f38922q[0].g(d10, this.f38931z);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f38923r;
            if (bVar != null) {
                double[] dArr = this.f38930y;
                if (dArr.length > 0) {
                    bVar.d(d10, dArr);
                    this.f38923r.g(d10, this.f38931z);
                }
            }
            if (!this.R) {
                this.f38918m.u(f13, fVar2, this.f38929x, this.f38930y, this.f38931z, null);
                f13 = f13;
                fVar2 = fVar2;
            }
            if (this.M != -1) {
                f fVar3 = this.N;
                if (fVar3 == null) {
                    fVar2.getClass();
                    throw null;
                }
                if (fVar3 != null) {
                    float fH = (this.N.h() + fVar3.w()) / 2.0f;
                    float fQ = (this.N.q() + this.N.l()) / 2.0f;
                    if (fVar2.q() - fVar2.l() > 0 && fVar2.h() - fVar2.w() > 0) {
                        fVar2.N(fQ - fVar2.l());
                        fVar2.O(fH - fVar2.w());
                    }
                }
            }
            int i11 = 1;
            while (true) {
                androidx.constraintlayout.core.motion.utils.b[] bVarArr2 = this.f38922q;
                if (i11 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i11].e(d10, this.D);
                this.f38918m.f38981p.get(this.A[i11 - 1]).w(fVar2, this.D);
                i11++;
            }
            d dVar = this.f38920o;
            if (dVar.f38935b == 0) {
                if (f13 <= 0.0f) {
                    fVar2.b0(dVar.f38936c);
                } else if (f13 >= 1.0f) {
                    fVar2.b0(this.f38921p.f38936c);
                } else if (this.f38921p.f38936c != dVar.f38936c) {
                    fVar2.b0(4);
                }
            }
            if (this.K != null) {
                int i12 = 0;
                while (true) {
                    g[] gVarArr = this.K;
                    if (i12 >= gVarArr.length) {
                        break;
                    }
                    gVarArr[i12].getClass();
                    i12++;
                }
            }
        } else {
            e eVar = this.f38918m;
            float f14 = eVar.f38971f;
            e eVar2 = this.f38919n;
            float fA = androidx.appcompat.graphics.drawable.d.a(eVar2.f38971f, f14, f13, f14);
            float f15 = eVar.f38972g;
            float fA2 = androidx.appcompat.graphics.drawable.d.a(eVar2.f38972g, f15, f13, f15);
            float f16 = eVar.f38973h;
            float fA3 = androidx.appcompat.graphics.drawable.d.a(eVar2.f38973h, f16, f13, f16);
            float f17 = eVar.f38974i;
            float f18 = fA + 0.5f;
            float f19 = fA2 + 0.5f;
            fVar2.G((int) f18, (int) f19, (int) (f18 + fA3), (int) (f19 + androidx.appcompat.graphics.drawable.d.a(eVar2.f38974i, f17, f13, f17)));
        }
        HashMap<String, h> map2 = this.J;
        if (map2 != null) {
            for (h hVar : map2.values()) {
                if (hVar instanceof h.d) {
                    double[] dArr2 = this.f38931z;
                    ((h.d) hVar).l(fVar2, f13, dArr2[0], dArr2[1]);
                } else {
                    hVar.h(fVar2, f13);
                }
            }
        }
        return false;
    }

    String S() {
        return this.f38914i.m();
    }

    void T(f fVar, androidx.constraintlayout.core.motion.key.e eVar, float f10, float f11, String[] strArr, float[] fArr) {
        androidx.constraintlayout.core.motion.utils.e eVar2 = new androidx.constraintlayout.core.motion.utils.e();
        e eVar3 = this.f38918m;
        float f12 = eVar3.f38971f;
        eVar2.f39149b = f12;
        float f13 = eVar3.f38972g;
        eVar2.f39151d = f13;
        eVar2.f39150c = f12 + eVar3.f38973h;
        eVar2.f39148a = f13 + eVar3.f38974i;
        androidx.constraintlayout.core.motion.utils.e eVar4 = new androidx.constraintlayout.core.motion.utils.e();
        e eVar5 = this.f38919n;
        float f14 = eVar5.f38971f;
        eVar4.f39149b = f14;
        float f15 = eVar5.f38972g;
        eVar4.f39151d = f15;
        eVar4.f39150c = f14 + eVar5.f38973h;
        eVar4.f39148a = f15 + eVar5.f38974i;
        eVar.C(fVar, eVar2, eVar4, f10, f11, strArr, fArr);
    }

    void V(m mVar, m mVar2, int i10, int i11, int i12) {
        if (i10 == 1) {
            int i13 = mVar.f39241b + mVar.f39242c;
            mVar2.f39241b = ((mVar.f39243d + mVar.f39240a) - mVar.b()) / 2;
            mVar2.f39243d = i12 - ((mVar.a() + i13) / 2);
            mVar2.f39242c = mVar.b() + mVar2.f39241b;
            mVar2.f39240a = mVar.a() + mVar2.f39243d;
            return;
        }
        if (i10 == 2) {
            int i14 = mVar.f39241b + mVar.f39242c;
            mVar2.f39241b = i11 - ((mVar.b() + (mVar.f39243d + mVar.f39240a)) / 2);
            mVar2.f39243d = (i14 - mVar.a()) / 2;
            mVar2.f39242c = mVar.b() + mVar2.f39241b;
            mVar2.f39240a = mVar.a() + mVar2.f39243d;
            return;
        }
        if (i10 == 3) {
            int i15 = mVar.f39241b + mVar.f39242c;
            mVar2.f39241b = ((mVar.a() / 2) + mVar.f39243d) - (i15 / 2);
            mVar2.f39243d = i12 - ((mVar.a() + i15) / 2);
            mVar2.f39242c = mVar.b() + mVar2.f39241b;
            mVar2.f39240a = mVar.a() + mVar2.f39243d;
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i16 = mVar.f39241b + mVar.f39242c;
        mVar2.f39241b = i11 - ((mVar.b() + (mVar.f39240a + mVar.f39243d)) / 2);
        mVar2.f39243d = (i16 - mVar.a()) / 2;
        mVar2.f39242c = mVar.b() + mVar2.f39241b;
        mVar2.f39240a = mVar.a() + mVar2.f39243d;
    }

    void W(f fVar) {
        e eVar = this.f38918m;
        eVar.f38969d = 0.0f;
        eVar.f38970e = 0.0f;
        this.R = true;
        eVar.s(fVar.E(), fVar.F(), fVar.D(), fVar.k());
        this.f38919n.s(fVar.E(), fVar.F(), fVar.D(), fVar.k());
        this.f38920o.l(fVar);
        this.f38921p.l(fVar);
    }

    public void X(int i10) {
        this.f38918m.f38968c = i10;
    }

    public void Y(f fVar) {
        e eVar = this.f38919n;
        eVar.f38969d = 1.0f;
        eVar.f38970e = 1.0f;
        U(eVar);
        this.f38919n.s(fVar.l(), fVar.w(), fVar.D(), fVar.k());
        this.f38919n.a(fVar);
        this.f38921p.l(fVar);
    }

    public void Z(String str) {
        this.f38915j = str;
        this.f38918m.f38966a = str;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public int a(String str) {
        return 0;
    }

    public void a0(int i10) {
        this.L = i10;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean b(int i10, int i11) {
        if (i10 == 509) {
            a0(i11);
            return true;
        }
        if (i10 != 610) {
            return i10 == 704;
        }
        this.O = i11;
        return true;
    }

    public void b0(float f10) {
        this.f38925t = f10;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean c(int i10, float f10) {
        if (602 == i10) {
            this.P = f10;
            return true;
        }
        if (600 != i10) {
            return false;
        }
        this.f38924s = f10;
        return true;
    }

    public void c0(float f10) {
        this.f38926u = f10;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean d(int i10, boolean z10) {
        return false;
    }

    public void d0(f fVar) {
        e eVar = this.f38918m;
        eVar.f38969d = 0.0f;
        eVar.f38970e = 0.0f;
        eVar.s(fVar.E(), fVar.F(), fVar.D(), fVar.k());
        this.f38918m.a(fVar);
        this.f38920o.l(fVar);
        u uVarM = fVar.C().m();
        if (uVarM != null) {
            uVarM.g(this);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean e(int i10, String str) {
        if (705 == i10 || 611 == i10) {
            this.Q = A(-1, str, 0);
            return true;
        }
        if (605 != i10) {
            return false;
        }
        this.f38918m.f38978m = str;
        return true;
    }

    public void e0(y yVar, f fVar, int i10, int i11, int i12) {
        e eVar = this.f38918m;
        eVar.f38969d = 0.0f;
        eVar.f38970e = 0.0f;
        m mVar = new m();
        if (i10 == 1) {
            int i13 = yVar.f39543b + yVar.f39545d;
            mVar.f39241b = ((yVar.f39544c + yVar.f39546e) - yVar.c()) / 2;
            mVar.f39243d = i11 - ((yVar.b() + i13) / 2);
            mVar.f39242c = yVar.c() + mVar.f39241b;
            mVar.f39240a = yVar.b() + mVar.f39243d;
        } else if (i10 == 2) {
            int i14 = yVar.f39543b + yVar.f39545d;
            mVar.f39241b = i12 - ((yVar.c() + (yVar.f39544c + yVar.f39546e)) / 2);
            mVar.f39243d = (i14 - yVar.b()) / 2;
            mVar.f39242c = yVar.c() + mVar.f39241b;
            mVar.f39240a = yVar.b() + mVar.f39243d;
        }
        this.f38918m.s(mVar.f39241b, mVar.f39243d, mVar.b(), mVar.a());
        this.f38920o.m(mVar, fVar, i10, yVar.f39542a);
    }

    public void f(androidx.constraintlayout.core.motion.key.b bVar) {
        this.G.add(bVar);
    }

    public void f0(int i10) {
        this.M = i10;
        this.N = null;
    }

    void g(ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList) {
        this.G.addAll(arrayList);
    }

    public void g0(f fVar) {
        this.f38914i = fVar;
    }

    void h(float[] fArr, int i10) {
        float f10 = 1.0f;
        float f11 = 1.0f / (i10 - 1);
        HashMap<String, o> map = this.I;
        if (map != null) {
            map.get("translationX");
        }
        HashMap<String, o> map2 = this.I;
        if (map2 != null) {
            map2.get("translationY");
        }
        HashMap<String, h> map3 = this.J;
        if (map3 != null) {
            map3.get("translationX");
        }
        HashMap<String, h> map4 = this.J;
        if (map4 != null) {
            map4.get("translationY");
        }
        int i11 = 0;
        while (i11 < i10) {
            float fMin = i11 * f11;
            float f12 = this.f38926u;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.f38925t;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double dA = fMin;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f38918m.f38967b;
            ArrayList<e> arrayList = this.E;
            int size = arrayList.size();
            float f15 = Float.NaN;
            int i12 = 0;
            while (i12 < size) {
                e eVar = arrayList.get(i12);
                i12++;
                e eVar2 = eVar;
                androidx.constraintlayout.core.motion.utils.d dVar2 = eVar2.f38967b;
                if (dVar2 != null) {
                    float f16 = eVar2.f38969d;
                    if (f16 < fMin) {
                        dVar = dVar2;
                        f13 = f16;
                    } else if (Float.isNaN(f15)) {
                        f15 = eVar2.f38969d;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                dA = (((float) dVar.a((fMin - f13) / r13)) * (f15 - f13)) + f13;
            }
            this.f38922q[0].d(dA, this.f38930y);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f38923r;
            if (bVar != null) {
                double[] dArr = this.f38930y;
                if (dArr.length > 0) {
                    bVar.d(dA, dArr);
                }
            }
            this.f38918m.g(this.f38929x, this.f38930y, fArr, i11 * 2);
            i11++;
            f10 = 1.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h0(int i10, int i11, float f10, long j10) {
        ArrayList arrayList;
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        int i12;
        String[] strArr;
        int i13;
        int i14;
        b bVar;
        o oVarF;
        b bVar2;
        Integer num;
        HashSet<String> hashSet3;
        HashSet<String> hashSet4;
        int i15;
        o oVarF2;
        b bVar3;
        new HashSet();
        HashSet<String> hashSet5 = new HashSet<>();
        HashSet<String> hashSet6 = new HashSet<>();
        HashSet<String> hashSet7 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        i0();
        int i16 = this.L;
        if (i16 != -1) {
            e eVar = this.f38918m;
            if (eVar.f38977l == -1) {
                eVar.f38977l = i16;
            }
        }
        this.f38920o.e(this.f38921p, hashSet6);
        ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList2 = this.G;
        int i17 = 0;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i18 = 0;
            arrayList = null;
            while (i18 < size) {
                androidx.constraintlayout.core.motion.key.b bVar4 = arrayList2.get(i18);
                i18++;
                androidx.constraintlayout.core.motion.key.b bVar5 = bVar4;
                if (bVar5 instanceof androidx.constraintlayout.core.motion.key.e) {
                    androidx.constraintlayout.core.motion.key.e eVar2 = (androidx.constraintlayout.core.motion.key.e) bVar5;
                    Q(new e(i10, i11, eVar2, this.f38918m, this.f38919n));
                    int i19 = eVar2.f39064y;
                    if (i19 != -1) {
                        this.f38917l = i19;
                    }
                } else if (bVar5 instanceof androidx.constraintlayout.core.motion.key.d) {
                    bVar5.i(hashSet7);
                } else if (bVar5 instanceof androidx.constraintlayout.core.motion.key.f) {
                    bVar5.i(hashSet5);
                } else if (bVar5 instanceof g) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((g) bVar5);
                } else {
                    bVar5.q(map);
                    bVar5.i(hashSet6);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.K = (g[]) arrayList.toArray(new g[0]);
        }
        int i20 = 1;
        if (hashSet6.isEmpty()) {
            hashSet = hashSet5;
            hashSet2 = hashSet7;
            i12 = 1;
        } else {
            this.I = new HashMap<>();
            for (String str : hashSet6) {
                if (str.startsWith("CUSTOM,")) {
                    i.b bVar6 = new i.b();
                    String str2 = str.split(",")[i20];
                    i15 = i20;
                    ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList3 = this.G;
                    int size2 = arrayList3.size();
                    while (i17 < size2) {
                        androidx.constraintlayout.core.motion.key.b bVar7 = arrayList3.get(i17);
                        i17++;
                        HashSet<String> hashSet8 = hashSet5;
                        androidx.constraintlayout.core.motion.key.b bVar8 = bVar7;
                        HashSet<String> hashSet9 = hashSet7;
                        HashMap<String, b> map2 = bVar8.f39054l;
                        if (map2 != null && (bVar3 = map2.get(str2)) != null) {
                            bVar6.a(bVar8.f39050h, bVar3);
                        }
                        hashSet7 = hashSet9;
                        hashSet5 = hashSet8;
                    }
                    hashSet3 = hashSet5;
                    hashSet4 = hashSet7;
                    oVarF2 = new o.c(str, bVar6);
                } else {
                    hashSet3 = hashSet5;
                    hashSet4 = hashSet7;
                    i15 = i20;
                    oVarF2 = o.f(str, j10);
                }
                oVarF2.i(str);
                this.I.put(str, oVarF2);
                i20 = i15;
                hashSet7 = hashSet4;
                hashSet5 = hashSet3;
                i17 = 0;
            }
            hashSet = hashSet5;
            hashSet2 = hashSet7;
            i12 = i20;
            ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList4 = this.G;
            if (arrayList4 != null) {
                int size3 = arrayList4.size();
                int i21 = 0;
                while (i21 < size3) {
                    androidx.constraintlayout.core.motion.key.b bVar9 = arrayList4.get(i21);
                    i21++;
                    androidx.constraintlayout.core.motion.key.b bVar10 = bVar9;
                    if (bVar10 instanceof androidx.constraintlayout.core.motion.key.c) {
                        bVar10.f(this.I);
                    }
                }
            }
            this.f38920o.a(this.I, 0);
            this.f38921p.a(this.I, 100);
            for (String str3 : this.I.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                o oVar = this.I.get(str3);
                if (oVar != null) {
                    oVar.j(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.H == null) {
                this.H = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.H.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        i.b bVar11 = new i.b();
                        String str5 = str4.split(",")[i12];
                        ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList5 = this.G;
                        int size4 = arrayList5.size();
                        int i22 = 0;
                        while (i22 < size4) {
                            androidx.constraintlayout.core.motion.key.b bVar12 = arrayList5.get(i22);
                            i22++;
                            androidx.constraintlayout.core.motion.key.b bVar13 = bVar12;
                            HashMap<String, b> map3 = bVar13.f39054l;
                            if (map3 != null && (bVar2 = map3.get(str5)) != null) {
                                bVar11.a(bVar13.f39050h, bVar2);
                            }
                        }
                        oVarF = new o.c(str4, bVar11);
                    } else {
                        oVarF = o.f(str4, j10);
                    }
                    oVarF.i(str4);
                }
            }
            ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList6 = this.G;
            if (arrayList6 != null) {
                int size5 = arrayList6.size();
                int i23 = 0;
                while (i23 < size5) {
                    androidx.constraintlayout.core.motion.key.b bVar14 = arrayList6.get(i23);
                    i23++;
                    androidx.constraintlayout.core.motion.key.b bVar15 = bVar14;
                    if (bVar15 instanceof androidx.constraintlayout.core.motion.key.f) {
                        ((androidx.constraintlayout.core.motion.key.f) bVar15).v(this.H);
                    }
                }
            }
            for (String str6 : this.H.keySet()) {
                this.H.get(str6).f(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size6 = this.E.size();
        int i24 = size6 + 2;
        e[] eVarArr = new e[i24];
        eVarArr[0] = this.f38918m;
        eVarArr[size6 + 1] = this.f38919n;
        if (this.E.size() > 0 && this.f38917l == androidx.constraintlayout.core.motion.key.b.f39038m) {
            this.f38917l = 0;
        }
        ArrayList<e> arrayList7 = this.E;
        int size7 = arrayList7.size();
        int i25 = i12;
        int i26 = 0;
        while (i26 < size7) {
            e eVar3 = arrayList7.get(i26);
            i26++;
            eVarArr[i25] = eVar3;
            i25++;
        }
        HashSet hashSet10 = new HashSet();
        for (String str7 : this.f38919n.f38981p.keySet()) {
            if (this.f38918m.f38981p.containsKey(str7)) {
                if (!hashSet6.contains("CUSTOM," + str7)) {
                    hashSet10.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet10.toArray(new String[0]);
        this.A = strArr2;
        this.B = new int[strArr2.length];
        int i27 = 0;
        while (true) {
            strArr = this.A;
            if (i27 >= strArr.length) {
                break;
            }
            String str8 = strArr[i27];
            this.B[i27] = 0;
            int i28 = 0;
            while (true) {
                if (i28 >= i24) {
                    break;
                }
                if (eVarArr[i28].f38981p.containsKey(str8) && (bVar = eVarArr[i28].f38981p.get(str8)) != null) {
                    int[] iArr = this.B;
                    iArr[i27] = bVar.r() + iArr[i27];
                    break;
                }
                i28++;
            }
            i27++;
        }
        boolean z10 = eVarArr[0].f38977l != -1 ? i12 : 0;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i29 = i12; i29 < i24; i29++) {
            eVarArr[i29].e(eVarArr[i29 - 1], zArr, this.A, z10);
        }
        int i30 = 0;
        for (int i31 = i12; i31 < length; i31++) {
            if (zArr[i31]) {
                i30++;
            }
        }
        this.f38929x = new int[i30];
        int i32 = 2;
        int iMax = Math.max(2, i30);
        this.f38930y = new double[iMax];
        this.f38931z = new double[iMax];
        int i33 = 0;
        for (int i34 = i12; i34 < length; i34++) {
            if (zArr[i34]) {
                this.f38929x[i33] = i34;
                i33++;
            }
        }
        int[] iArr2 = new int[2];
        iArr2[i12] = this.f38929x.length;
        iArr2[0] = i24;
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i24];
        for (int i35 = 0; i35 < i24; i35++) {
            eVarArr[i35].f(dArr[i35], this.f38929x);
            dArr2[i35] = eVarArr[i35].f38969d;
        }
        int i36 = 0;
        while (true) {
            int[] iArr3 = this.f38929x;
            if (i36 >= iArr3.length) {
                break;
            }
            if (iArr3[i36] < e.G.length) {
                String strA = android.support.v4.media.c.a(new StringBuilder(), e.G[this.f38929x[i36]], " [");
                for (int i37 = 0; i37 < i24; i37++) {
                    StringBuilder sbA = ob.a(strA);
                    sbA.append(dArr[i37][i36]);
                    strA = sbA.toString();
                }
            }
            i36++;
        }
        this.f38922q = new androidx.constraintlayout.core.motion.utils.b[this.A.length + 1];
        int i38 = 0;
        while (true) {
            String[] strArr3 = this.A;
            if (i38 >= strArr3.length) {
                break;
            }
            String str9 = strArr3[i38];
            int i39 = 0;
            int i40 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i39 < i24) {
                if (eVarArr[i39].n(str9)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i24];
                        int[] iArr4 = new int[i32];
                        iArr4[i12] = eVarArr[i39].l(str9);
                        i14 = 0;
                        iArr4[0] = i24;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    } else {
                        i14 = 0;
                    }
                    e eVar4 = eVarArr[i39];
                    i13 = i38;
                    dArr3[i40] = eVar4.f38969d;
                    eVar4.k(str9, dArr4[i40], i14);
                    i40++;
                } else {
                    i13 = i38;
                }
                i39++;
                i38 = i13;
                i32 = 2;
            }
            int i41 = i38 + 1;
            this.f38922q[i41] = androidx.constraintlayout.core.motion.utils.b.a(this.f38917l, Arrays.copyOf(dArr3, i40), (double[][]) Arrays.copyOf(dArr4, i40));
            i38 = i41;
            i32 = 2;
        }
        int i42 = 0;
        this.f38922q[0] = androidx.constraintlayout.core.motion.utils.b.a(this.f38917l, dArr2, dArr);
        if (eVarArr[0].f38977l != -1) {
            int[] iArr5 = new int[i24];
            double[] dArr5 = new double[i24];
            int[] iArr6 = new int[2];
            iArr6[i12] = 2;
            iArr6[0] = i24;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i43 = 0; i43 < i24; i43++) {
                iArr5[i43] = eVarArr[i43].f38977l;
                dArr5[i43] = r6.f38969d;
                double[] dArr7 = dArr6[i43];
                dArr7[0] = r6.f38971f;
                dArr7[i12] = r6.f38972g;
            }
            i42 = 0;
            this.f38923r = new androidx.constraintlayout.core.motion.utils.a(iArr5, dArr5, dArr6);
        }
        this.J = new HashMap<>();
        if (this.G != null) {
            float fJ = Float.NaN;
            for (String str10 : hashSet2) {
                h hVarD = h.d(str10);
                if (hVarD.k() && Float.isNaN(fJ)) {
                    fJ = J();
                }
                hVarD.i(str10);
                this.J.put(str10, hVarD);
            }
            ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList8 = this.G;
            int size8 = arrayList8.size();
            int i44 = i42;
            while (i44 < size8) {
                androidx.constraintlayout.core.motion.key.b bVar16 = arrayList8.get(i44);
                i44++;
                androidx.constraintlayout.core.motion.key.b bVar17 = bVar16;
                if (bVar17 instanceof androidx.constraintlayout.core.motion.key.d) {
                    ((androidx.constraintlayout.core.motion.key.d) bVar17).v(this.J);
                }
            }
            Iterator<h> it = this.J.values().iterator();
            while (it.hasNext()) {
                it.next().j(fJ);
            }
        }
    }

    int i(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrH = this.f38922q[0].h();
        if (iArr != null) {
            ArrayList<e> arrayList = this.E;
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                e eVar = arrayList.get(i11);
                i11++;
                iArr[i10] = eVar.f38982q;
                i10++;
            }
        }
        int i12 = 0;
        for (double d10 : dArrH) {
            this.f38922q[0].d(d10, this.f38930y);
            this.f38918m.g(this.f38929x, this.f38930y, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    public int j(float[] fArr, int[] iArr, int[] iArr2) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrH = this.f38922q[0].h();
        if (iArr != null) {
            ArrayList<e> arrayList = this.E;
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                e eVar = arrayList.get(i11);
                i11++;
                iArr[i10] = eVar.f38982q;
                i10++;
            }
        }
        if (iArr2 != null) {
            ArrayList<e> arrayList2 = this.E;
            int size2 = arrayList2.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size2) {
                e eVar2 = arrayList2.get(i13);
                i13++;
                iArr2[i12] = (int) (eVar2.f38970e * 100.0f);
                i12++;
            }
        }
        int i14 = 0;
        for (int i15 = 0; i15 < dArrH.length; i15++) {
            this.f38922q[0].d(dArrH[i15], this.f38930y);
            this.f38918m.h(dArrH[i15], this.f38929x, this.f38930y, fArr, i14);
            i14 += 2;
        }
        return i14 / 2;
    }

    public void j0(c cVar) {
        this.S = cVar;
    }

    public void k(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / (i11 - 1);
        HashMap<String, o> map = this.I;
        o oVar = map == null ? null : map.get("translationX");
        HashMap<String, o> map2 = this.I;
        o oVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, h> map3 = this.J;
        h hVar = map3 == null ? null : map3.get("translationX");
        HashMap<String, h> map4 = this.J;
        h hVar2 = map4 != null ? map4.get("translationY") : null;
        int i12 = 0;
        while (i12 < i11) {
            float fMin = i12 * f11;
            float f12 = this.f38926u;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.f38925t;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double dA = fMin;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f38918m.f38967b;
            ArrayList<e> arrayList = this.E;
            int size = arrayList.size();
            float f15 = Float.NaN;
            int i13 = 0;
            while (i13 < size) {
                e eVar = arrayList.get(i13);
                i13++;
                e eVar2 = eVar;
                float f16 = f11;
                androidx.constraintlayout.core.motion.utils.d dVar2 = eVar2.f38967b;
                if (dVar2 != null) {
                    float f17 = eVar2.f38969d;
                    if (f17 < fMin) {
                        f13 = f17;
                        dVar = dVar2;
                    } else if (Float.isNaN(f15)) {
                        f15 = eVar2.f38969d;
                    }
                }
                f11 = f16;
            }
            float f18 = f11;
            if (dVar != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                dA = (((float) dVar.a((fMin - f13) / r17)) * (f15 - f13)) + f13;
            }
            this.f38922q[0].d(dA, this.f38930y);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f38923r;
            if (bVar != null) {
                double[] dArr = this.f38930y;
                if (dArr.length > 0) {
                    bVar.d(dA, dArr);
                }
            }
            int i14 = i12 * 2;
            this.f38918m.h(dA, this.f38929x, this.f38930y, fArr, i14);
            if (hVar != null) {
                fArr[i14] = hVar.a(fMin) + fArr[i14];
            } else if (oVar != null) {
                fArr[i14] = oVar.a(fMin) + fArr[i14];
            }
            if (hVar2 != null) {
                int i15 = i14 + 1;
                fArr[i15] = hVar2.a(fMin) + fArr[i15];
            } else if (oVar2 != null) {
                int i16 = i14 + 1;
                fArr[i16] = oVar2.a(fMin) + fArr[i16];
            }
            i12++;
            i11 = i10;
            f11 = f18;
            f10 = 1.0f;
        }
    }

    public void l(float f10, float[] fArr, int i10) {
        this.f38922q[0].d(o(f10, null), this.f38930y);
        this.f38918m.m(this.f38929x, this.f38930y, fArr, i10);
    }

    void m(float[] fArr, int i10) {
        float f10 = 1.0f / (i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38922q[0].d(o(i11 * f10, null), this.f38930y);
            this.f38918m.m(this.f38929x, this.f38930y, fArr, i11 * 8);
        }
    }

    void n(boolean z10) {
    }

    public String p() {
        return this.f38918m.f38978m;
    }

    int q(String str, float[] fArr, int i10) {
        o oVar = this.I.get(str);
        if (oVar == null) {
            return -1;
        }
        for (int i11 = 0; i11 < fArr.length; i11++) {
            fArr[i11] = oVar.a(i11 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public void r(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f38922q[0].d(d10, dArr);
        this.f38922q[0].g(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f38918m.i(d10, this.f38929x, dArr, fArr, dArr2, fArr2);
    }

    public float s() {
        return this.f38927v;
    }

    public float t() {
        return this.f38928w;
    }

    public String toString() {
        return " start: x: " + this.f38918m.f38971f + " y: " + this.f38918m.f38972g + " end: x: " + this.f38919n.f38971f + " y: " + this.f38919n.f38972g;
    }

    public void u(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float fO = o(f10, this.F);
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f38922q;
        int i10 = 0;
        if (bVarArr == null) {
            e eVar = this.f38919n;
            float f13 = eVar.f38971f;
            e eVar2 = this.f38918m;
            float f14 = f13 - eVar2.f38971f;
            float f15 = eVar.f38972g - eVar2.f38972g;
            float f16 = eVar.f38973h - eVar2.f38973h;
            float f17 = (eVar.f38974i - eVar2.f38974i) + f15;
            fArr[0] = ((f16 + f14) * f11) + ((1.0f - f11) * f14);
            fArr[1] = (f17 * f12) + ((1.0f - f12) * f15);
            return;
        }
        double d10 = fO;
        bVarArr[0].g(d10, this.f38931z);
        this.f38922q[0].d(d10, this.f38930y);
        float f18 = this.F[0];
        while (true) {
            dArr = this.f38931z;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f18);
            i10++;
        }
        androidx.constraintlayout.core.motion.utils.b bVar = this.f38923r;
        if (bVar == null) {
            this.f38918m.t(f11, f12, fArr, this.f38929x, dArr, this.f38930y);
            return;
        }
        double[] dArr2 = this.f38930y;
        if (dArr2.length > 0) {
            bVar.d(d10, dArr2);
            this.f38923r.g(d10, this.f38931z);
            this.f38918m.t(f11, f12, fArr, this.f38929x, this.f38931z, this.f38930y);
        }
    }

    public int v() {
        int iMax = this.f38918m.f38968c;
        ArrayList<e> arrayList = this.E;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            iMax = Math.max(iMax, eVar.f38968c);
        }
        return Math.max(iMax, this.f38919n.f38968c);
    }

    public float w() {
        return this.f38919n.f38974i;
    }

    public float x() {
        return this.f38919n.f38973h;
    }

    public float y() {
        return this.f38919n.f38971f;
    }

    public float z() {
        return this.f38919n.f38972g;
    }
}