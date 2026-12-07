package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.compose.material3.ob;
import androidx.constraintlayout.motion.utils.c;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.motion.utils.f;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MotionController.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {
    public static final int N = 0;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 4;
    public static final int S = 5;
    public static final int T = 0;
    public static final int U = 1;
    public static final int V = 2;
    public static final int W = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 6;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f40527a0 = 1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f40528b0 = 2;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f40529c0 = "MotionController";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final boolean f40530d0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final boolean f40531e0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static final int f40532f0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static final int f40533g0 = 1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    static final int f40534h0 = 2;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final int f40535i0 = 3;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final int f40536j0 = 4;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final int f40537k0 = 5;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final int f40538l0 = -1;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int f40539m0 = -2;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final int f40540n0 = -3;
    private HashMap<String, androidx.constraintlayout.motion.utils.f> B;
    private HashMap<String, androidx.constraintlayout.motion.utils.d> C;
    private HashMap<String, androidx.constraintlayout.motion.utils.c> D;
    private m[] E;
    private int F;
    private int G;
    private View H;
    private int I;
    private float J;
    private Interpolator K;
    private boolean L;
    String[] M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f40542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f40543c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f40545e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.b[] f40551k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.b f40552l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f40556p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f40557q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f40558r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double[] f40559s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double[] f40560t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String[] f40561u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int[] f40562v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Rect f40541a = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f40544d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40546f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f40547g = new r();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f40548h = new r();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n f40549i = new n();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private n f40550j = new n();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f40553m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f40554n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f40555o = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f40563w = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f40564x = new float[4];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList<r> f40565y = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f40566z = new float[1];
    private ArrayList<f> A = new ArrayList<>();

    /* JADX INFO: compiled from: MotionController.java */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.core.motion.utils.d f40567a;

        a(androidx.constraintlayout.core.motion.utils.d dVar) {
            this.f40567a = dVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f40567a.a(f10);
        }
    }

    o(View view) {
        int i10 = f.f40344f;
        this.F = i10;
        this.G = i10;
        this.H = null;
        this.I = i10;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        Z(view);
    }

    private float D() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dA = f11;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f40547g.f40575a;
            ArrayList<r> arrayList = this.f40565y;
            int size = arrayList.size();
            float f12 = Float.NaN;
            int i11 = 0;
            float f13 = 0.0f;
            while (i11 < size) {
                r rVar = arrayList.get(i11);
                i11++;
                r rVar2 = rVar;
                float f14 = f10;
                androidx.constraintlayout.core.motion.utils.d dVar2 = rVar2.f40575a;
                if (dVar2 != null) {
                    float f15 = rVar2.f40577c;
                    if (f15 < f11) {
                        f13 = f15;
                        dVar = dVar2;
                    } else if (Float.isNaN(f12)) {
                        f12 = rVar2.f40577c;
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
            this.f40551k[0].d(d12, this.f40559s);
            int i12 = i10;
            this.f40547g.h(d12, this.f40558r, this.f40559s, fArr, 0);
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

    private void K(r rVar) {
        if (Collections.binarySearch(this.f40565y, rVar) == 0) {
            float f10 = rVar.f40578d;
        }
        this.f40565y.add((-r0) - 1, rVar);
    }

    private void O(r rVar) {
        rVar.t((int) this.f40542b.getX(), (int) this.f40542b.getY(), this.f40542b.getWidth(), this.f40542b.getHeight());
    }

    private float j(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f40555o;
            if (f12 != 1.0d) {
                float f13 = this.f40554n;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        androidx.constraintlayout.core.motion.utils.d dVar = this.f40547g.f40575a;
        ArrayList<r> arrayList = this.f40565y;
        int size = arrayList.size();
        float f14 = Float.NaN;
        int i10 = 0;
        while (i10 < size) {
            r rVar = arrayList.get(i10);
            i10++;
            r rVar2 = rVar;
            androidx.constraintlayout.core.motion.utils.d dVar2 = rVar2.f40575a;
            if (dVar2 != null) {
                float f15 = rVar2.f40577c;
                if (f15 < f10) {
                    dVar = dVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = rVar2.f40577c;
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

    private static Interpolator v(Context context, int i10, String str, int i11) {
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, i11);
        }
        if (i10 == -1) {
            return new a(androidx.constraintlayout.core.motion.utils.d.c(str));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    double[] A(double d10) {
        this.f40551k[0].d(d10, this.f40559s);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f40552l;
        if (bVar != null) {
            double[] dArr = this.f40559s;
            if (dArr.length > 0) {
                bVar.d(d10, dArr);
            }
        }
        return this.f40559s;
    }

    k B(int i10, int i11, float f10, float f11) {
        int i12;
        int i13;
        float f12;
        float f13;
        RectF rectF = new RectF();
        r rVar = this.f40547g;
        float f14 = rVar.f40579e;
        rectF.left = f14;
        float f15 = rVar.f40580f;
        rectF.top = f15;
        rectF.right = f14 + rVar.f40581g;
        rectF.bottom = f15 + rVar.f40582h;
        RectF rectF2 = new RectF();
        r rVar2 = this.f40548h;
        float f16 = rVar2.f40579e;
        rectF2.left = f16;
        float f17 = rVar2.f40580f;
        rectF2.top = f17;
        rectF2.right = f16 + rVar2.f40581g;
        rectF2.bottom = f17 + rVar2.f40582h;
        ArrayList<f> arrayList = this.A;
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            int i15 = i14 + 1;
            f fVar = arrayList.get(i14);
            if (fVar instanceof k) {
                k kVar = (k) fVar;
                i12 = i10;
                i13 = i11;
                f12 = f10;
                f13 = f11;
                if (kVar.r(i12, i13, rectF, rectF2, f12, f13)) {
                    return kVar;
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

    void C(float f10, int i10, int i11, float f11, float f12, float[] fArr) {
        float fJ = j(f10, this.f40566z);
        HashMap<String, androidx.constraintlayout.motion.utils.d> map = this.C;
        androidx.constraintlayout.motion.utils.d dVar = map == null ? null : map.get("translationX");
        HashMap<String, androidx.constraintlayout.motion.utils.d> map2 = this.C;
        androidx.constraintlayout.motion.utils.d dVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, androidx.constraintlayout.motion.utils.d> map3 = this.C;
        androidx.constraintlayout.motion.utils.d dVar3 = map3 == null ? null : map3.get("rotation");
        HashMap<String, androidx.constraintlayout.motion.utils.d> map4 = this.C;
        androidx.constraintlayout.motion.utils.d dVar4 = map4 == null ? null : map4.get("scaleX");
        HashMap<String, androidx.constraintlayout.motion.utils.d> map5 = this.C;
        androidx.constraintlayout.motion.utils.d dVar5 = map5 == null ? null : map5.get("scaleY");
        HashMap<String, androidx.constraintlayout.motion.utils.c> map6 = this.D;
        androidx.constraintlayout.motion.utils.c cVar = map6 == null ? null : map6.get("translationX");
        HashMap<String, androidx.constraintlayout.motion.utils.c> map7 = this.D;
        androidx.constraintlayout.motion.utils.c cVar2 = map7 == null ? null : map7.get("translationY");
        HashMap<String, androidx.constraintlayout.motion.utils.c> map8 = this.D;
        androidx.constraintlayout.motion.utils.c cVar3 = map8 == null ? null : map8.get("rotation");
        HashMap<String, androidx.constraintlayout.motion.utils.c> map9 = this.D;
        androidx.constraintlayout.motion.utils.c cVar4 = map9 == null ? null : map9.get("scaleX");
        HashMap<String, androidx.constraintlayout.motion.utils.c> map10 = this.D;
        androidx.constraintlayout.motion.utils.c cVar5 = map10 != null ? map10.get("scaleY") : null;
        androidx.constraintlayout.core.motion.utils.x xVar = new androidx.constraintlayout.core.motion.utils.x();
        xVar.b();
        xVar.d(dVar3, fJ);
        xVar.h(dVar, dVar2, fJ);
        xVar.f(dVar4, dVar5, fJ);
        xVar.c(cVar3, fJ);
        xVar.g(cVar, cVar2, fJ);
        xVar.e(cVar4, cVar5, fJ);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f40552l;
        if (bVar != null) {
            double[] dArr = this.f40559s;
            if (dArr.length > 0) {
                double d10 = fJ;
                bVar.d(d10, dArr);
                this.f40552l.g(d10, this.f40560t);
                this.f40547g.u(f11, f12, fArr, this.f40558r, this.f40560t, this.f40559s);
            }
            xVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        int i12 = 0;
        if (this.f40551k == null) {
            r rVar = this.f40548h;
            float f13 = rVar.f40579e;
            r rVar2 = this.f40547g;
            float f14 = f13 - rVar2.f40579e;
            float f15 = rVar.f40580f - rVar2.f40580f;
            float f16 = rVar.f40581g - rVar2.f40581g;
            float f17 = f15 + (rVar.f40582h - rVar2.f40582h);
            fArr[0] = ((f16 + f14) * f11) + ((1.0f - f11) * f14);
            fArr[1] = (f17 * f12) + ((1.0f - f12) * f15);
            xVar.b();
            xVar.d(dVar3, fJ);
            xVar.h(dVar, dVar2, fJ);
            xVar.f(dVar4, dVar5, fJ);
            xVar.c(cVar3, fJ);
            xVar.g(cVar, cVar2, fJ);
            xVar.e(cVar4, cVar5, fJ);
            xVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        double dJ = j(fJ, this.f40566z);
        this.f40551k[0].g(dJ, this.f40560t);
        this.f40551k[0].d(dJ, this.f40559s);
        float f18 = this.f40566z[0];
        while (true) {
            double[] dArr2 = this.f40560t;
            if (i12 >= dArr2.length) {
                this.f40547g.u(f11, f12, fArr, this.f40558r, dArr2, this.f40559s);
                xVar.a(f11, f12, i10, i11, fArr);
                return;
            } else {
                dArr2[i12] = dArr2[i12] * ((double) f18);
                i12++;
            }
        }
    }

    public float E() {
        return this.f40547g.f40582h;
    }

    public float F() {
        return this.f40547g.f40581g;
    }

    public float G() {
        return this.f40547g.f40579e;
    }

    public float H() {
        return this.f40547g.f40580f;
    }

    public int I() {
        return this.G;
    }

    public View J() {
        return this.f40542b;
    }

    boolean L(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
        f.d dVar;
        boolean zK;
        View view2;
        View view3;
        float f11;
        float f12;
        double d10;
        View view4 = view;
        float fJ = j(f10, null);
        int i10 = this.I;
        if (i10 != f.f40344f) {
            float f13 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fJ / f13)) * f13;
            float f14 = (fJ % f13) / f13;
            if (!Float.isNaN(this.J)) {
                f14 = (f14 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            fJ = ((interpolator != null ? interpolator.getInterpolation(f14) : ((double) f14) > 0.5d ? 1.0f : 0.0f) * f13) + fFloor;
        }
        HashMap<String, androidx.constraintlayout.motion.utils.d> map = this.C;
        if (map != null) {
            Iterator<androidx.constraintlayout.motion.utils.d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().m(view4, fJ);
            }
        }
        HashMap<String, androidx.constraintlayout.motion.utils.f> map2 = this.B;
        if (map2 != null) {
            f.d dVar2 = null;
            boolean zJ = false;
            for (androidx.constraintlayout.motion.utils.f fVar : map2.values()) {
                if (fVar instanceof f.d) {
                    dVar2 = (f.d) fVar;
                } else {
                    zJ |= fVar.j(view4, fJ, j10, gVar);
                    view4 = view;
                }
            }
            zK = zJ;
            dVar = dVar2;
        } else {
            dVar = null;
            zK = false;
        }
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f40551k;
        if (bVarArr != null) {
            double d11 = fJ;
            bVarArr[0].d(d11, this.f40559s);
            this.f40551k[0].g(d11, this.f40560t);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f40552l;
            if (bVar != null) {
                double[] dArr = this.f40559s;
                if (dArr.length > 0) {
                    bVar.d(d11, dArr);
                    this.f40552l.g(d11, this.f40560t);
                }
            }
            if (this.L) {
                view3 = view;
                f11 = 1.0f;
                f12 = 0.0f;
                d10 = d11;
            } else {
                float f15 = fJ;
                f11 = 1.0f;
                d10 = d11;
                f12 = 0.0f;
                this.f40547g.v(f15, view, this.f40558r, this.f40559s, this.f40560t, null, this.f40544d);
                fJ = f15;
                view3 = view;
                this.f40544d = false;
            }
            if (this.G != f.f40344f) {
                if (this.H == null) {
                    this.H = ((View) view3.getParent()).findViewById(this.G);
                }
                if (this.H != null) {
                    float bottom = (this.H.getBottom() + r1.getTop()) / 2.0f;
                    float right = (this.H.getRight() + this.H.getLeft()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        view3.setPivotX(right - view3.getLeft());
                        view3.setPivotY(bottom - view3.getTop());
                    }
                }
            }
            HashMap<String, androidx.constraintlayout.motion.utils.d> map3 = this.C;
            if (map3 != null) {
                for (androidx.constraintlayout.motion.utils.d dVar3 : map3.values()) {
                    if (dVar3 instanceof d.C0320d) {
                        double[] dArr2 = this.f40560t;
                        if (dArr2.length > 1) {
                            ((d.C0320d) dVar3).n(view3, fJ, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.f40560t;
                view2 = view;
                float f16 = fJ;
                fJ = f16;
                zK |= dVar.k(view2, gVar, f16, j10, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
            }
            int i11 = 1;
            while (true) {
                androidx.constraintlayout.core.motion.utils.b[] bVarArr2 = this.f40551k;
                if (i11 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i11].e(d10, this.f40564x);
                androidx.constraintlayout.motion.utils.a.b(this.f40547g.f40589o.get(this.f40561u[i11 - 1]), view2, this.f40564x);
                i11++;
            }
            n nVar = this.f40549i;
            if (nVar.f40502b == 0) {
                if (fJ <= f12) {
                    view2.setVisibility(nVar.f40503c);
                } else if (fJ >= f11) {
                    view2.setVisibility(this.f40550j.f40503c);
                } else if (this.f40550j.f40503c != nVar.f40503c) {
                    view2.setVisibility(0);
                }
            }
            if (this.E != null) {
                int i12 = 0;
                while (true) {
                    m[] mVarArr = this.E;
                    if (i12 >= mVarArr.length) {
                        break;
                    }
                    mVarArr[i12].A(fJ, view2);
                    i12++;
                }
            }
        } else {
            view2 = view;
            r rVar = this.f40547g;
            float f17 = rVar.f40579e;
            r rVar2 = this.f40548h;
            float fA = androidx.appcompat.graphics.drawable.d.a(rVar2.f40579e, f17, fJ, f17);
            float f18 = rVar.f40580f;
            float fA2 = androidx.appcompat.graphics.drawable.d.a(rVar2.f40580f, f18, fJ, f18);
            float f19 = rVar.f40581g;
            float f20 = rVar2.f40581g;
            float fA3 = androidx.appcompat.graphics.drawable.d.a(f20, f19, fJ, f19);
            float f21 = rVar.f40582h;
            float f22 = rVar2.f40582h;
            float f23 = fA + 0.5f;
            int i13 = (int) f23;
            float f24 = fA2 + 0.5f;
            int i14 = (int) f24;
            int i15 = (int) (f23 + fA3);
            int iA = (int) (f24 + androidx.appcompat.graphics.drawable.d.a(f22, f21, fJ, f21));
            int i16 = i15 - i13;
            int i17 = iA - i14;
            if (f20 != f19 || f22 != f21 || this.f40544d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i16, 1073741824), View.MeasureSpec.makeMeasureSpec(i17, 1073741824));
                this.f40544d = false;
            }
            view2.layout(i13, i14, i15, iA);
        }
        HashMap<String, androidx.constraintlayout.motion.utils.c> map4 = this.D;
        if (map4 != null) {
            for (androidx.constraintlayout.motion.utils.c cVar : map4.values()) {
                if (cVar instanceof c.d) {
                    double[] dArr4 = this.f40560t;
                    ((c.d) cVar).n(view2, fJ, dArr4[0], dArr4[1]);
                } else {
                    cVar.m(view2, fJ);
                }
            }
        }
        return zK;
    }

    String M() {
        return this.f40542b.getContext().getResources().getResourceEntryName(this.f40542b.getId());
    }

    void N(View view, k kVar, float f10, float f11, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        r rVar = this.f40547g;
        float f12 = rVar.f40579e;
        rectF.left = f12;
        float f13 = rVar.f40580f;
        rectF.top = f13;
        rectF.right = f12 + rVar.f40581g;
        rectF.bottom = f13 + rVar.f40582h;
        RectF rectF2 = new RectF();
        r rVar2 = this.f40548h;
        float f14 = rVar2.f40579e;
        rectF2.left = f14;
        float f15 = rVar2.f40580f;
        rectF2.top = f15;
        rectF2.right = f14 + rVar2.f40581g;
        rectF2.bottom = f15 + rVar2.f40582h;
        kVar.s(view, rectF, rectF2, f10, f11, strArr, fArr);
    }

    public void P() {
        this.f40544d = true;
    }

    void Q(Rect rect, Rect rect2, int i10, int i11, int i12) {
        if (i10 == 1) {
            int i13 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i12 - ((rect.height() + i13) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i10 == 2) {
            int i14 = rect.left + rect.right;
            rect2.left = i11 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i14 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i10 == 3) {
            int i15 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i15 / 2);
            rect2.top = i12 - ((rect.height() + i15) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i16 = rect.left + rect.right;
        rect2.left = i11 - ((rect.width() + (rect.bottom + rect.top)) / 2);
        rect2.top = (i16 - rect.height()) / 2;
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    void R(View view) {
        r rVar = this.f40547g;
        rVar.f40577c = 0.0f;
        rVar.f40578d = 0.0f;
        this.L = true;
        rVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f40548h.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f40549i.o(view);
        this.f40550j.o(view);
    }

    public void S(int i10) {
        this.f40547g.f40576b = i10;
    }

    void T(Rect rect, androidx.constraintlayout.widget.e eVar, int i10, int i11) {
        o oVar;
        int i12 = eVar.f41169e;
        if (i12 != 0) {
            oVar = this;
            oVar.Q(rect, this.f40541a, i12, i10, i11);
            rect = oVar.f40541a;
        } else {
            oVar = this;
        }
        r rVar = oVar.f40548h;
        rVar.f40577c = 1.0f;
        rVar.f40578d = 1.0f;
        O(rVar);
        oVar.f40548h.t(rect.left, rect.top, rect.width(), rect.height());
        oVar.f40548h.a(eVar.q0(oVar.f40543c));
        oVar.f40550j.n(rect, eVar, i12, oVar.f40543c);
    }

    public void U(int i10) {
        this.F = i10;
    }

    void V(View view) {
        r rVar = this.f40547g;
        rVar.f40577c = 0.0f;
        rVar.f40578d = 0.0f;
        rVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f40549i.o(view);
    }

    void W(Rect rect, androidx.constraintlayout.widget.e eVar, int i10, int i11) {
        o oVar;
        Rect rect2;
        int i12 = eVar.f41169e;
        if (i12 != 0) {
            oVar = this;
            rect2 = rect;
            oVar.Q(rect2, this.f40541a, i12, i10, i11);
        } else {
            oVar = this;
            rect2 = rect;
        }
        r rVar = oVar.f40547g;
        rVar.f40577c = 0.0f;
        rVar.f40578d = 0.0f;
        O(rVar);
        oVar.f40547g.t(rect2.left, rect2.top, rect2.width(), rect2.height());
        e.a aVarQ0 = eVar.q0(oVar.f40543c);
        oVar.f40547g.a(aVarQ0);
        oVar.f40553m = aVarQ0.f41176d.f41293g;
        oVar.f40549i.n(rect2, eVar, i12, oVar.f40543c);
        oVar.G = aVarQ0.f41178f.f41326i;
        e.c cVar = aVarQ0.f41176d;
        oVar.I = cVar.f41297k;
        oVar.J = cVar.f41296j;
        Context context = oVar.f40542b.getContext();
        e.c cVar2 = aVarQ0.f41176d;
        oVar.K = v(context, cVar2.f41299m, cVar2.f41298l, cVar2.f41300n);
    }

    public void X(androidx.constraintlayout.motion.utils.e eVar, View view, int i10, int i11, int i12) {
        r rVar = this.f40547g;
        rVar.f40577c = 0.0f;
        rVar.f40578d = 0.0f;
        Rect rect = new Rect();
        if (i10 == 1) {
            int i13 = eVar.f40229b + eVar.f40231d;
            rect.left = ((eVar.f40230c + eVar.f40232e) - eVar.c()) / 2;
            rect.top = i11 - ((eVar.b() + i13) / 2);
            rect.right = eVar.c() + rect.left;
            rect.bottom = eVar.b() + rect.top;
        } else if (i10 == 2) {
            int i14 = eVar.f40229b + eVar.f40231d;
            rect.left = i12 - ((eVar.c() + (eVar.f40230c + eVar.f40232e)) / 2);
            rect.top = (i14 - eVar.b()) / 2;
            rect.right = eVar.c() + rect.left;
            rect.bottom = eVar.b() + rect.top;
        }
        this.f40547g.t(rect.left, rect.top, rect.width(), rect.height());
        this.f40549i.m(rect, view, i10, eVar.f40228a);
    }

    public void Y(int i10) {
        this.G = i10;
        this.H = null;
    }

    public void Z(View view) {
        this.f40542b = view;
        this.f40543c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f40545e = ((ConstraintLayout.LayoutParams) layoutParams).a();
        }
    }

    public void a(f fVar) {
        this.A.add(fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a0(int i10, int i11, float f10, long j10) {
        ArrayList arrayList;
        int i12;
        String[] strArr;
        int i13;
        int i14;
        androidx.constraintlayout.widget.a aVar;
        androidx.constraintlayout.motion.utils.f fVarI;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        int i15;
        androidx.constraintlayout.motion.utils.d dVarL;
        androidx.constraintlayout.widget.a aVar3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i16 = this.F;
        if (i16 != f.f40344f) {
            this.f40547g.f40585k = i16;
        }
        this.f40549i.f(this.f40550j, hashSet2);
        ArrayList<f> arrayList2 = this.A;
        int i17 = 0;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i18 = 0;
            arrayList = null;
            while (i18 < size) {
                f fVar = arrayList2.get(i18);
                i18++;
                f fVar2 = fVar;
                if (fVar2 instanceof j) {
                    j jVar = (j) fVar2;
                    K(new r(i10, i11, jVar, this.f40547g, this.f40548h));
                    int i19 = jVar.D;
                    if (i19 != f.f40344f) {
                        this.f40546f = i19;
                    }
                } else if (fVar2 instanceof h) {
                    fVar2.d(hashSet3);
                } else if (fVar2 instanceof l) {
                    fVar2.d(hashSet);
                } else if (fVar2 instanceof m) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((m) fVar2);
                } else {
                    fVar2.i(map);
                    fVar2.d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.E = (m[]) arrayList.toArray(new m[0]);
        }
        int i20 = 1;
        if (hashSet2.isEmpty()) {
            i12 = 1;
        } else {
            this.C = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[i20];
                    ArrayList<f> arrayList3 = this.A;
                    int size2 = arrayList3.size();
                    int i21 = i17;
                    while (i21 < size2) {
                        f fVar3 = arrayList3.get(i21);
                        i21++;
                        int i22 = i20;
                        f fVar4 = fVar3;
                        HashMap<String, androidx.constraintlayout.widget.a> map2 = fVar4.f40369e;
                        if (map2 != null && (aVar3 = map2.get(str2)) != null) {
                            sparseArray.append(fVar4.f40365a, aVar3);
                        }
                        i20 = i22;
                    }
                    i15 = i20;
                    dVarL = new d.b(str, sparseArray);
                } else {
                    i15 = i20;
                    dVarL = androidx.constraintlayout.motion.utils.d.l(str);
                }
                if (dVarL != null) {
                    dVarL.i(str);
                    this.C.put(str, dVarL);
                }
                i20 = i15;
                i17 = 0;
            }
            i12 = i20;
            ArrayList<f> arrayList4 = this.A;
            if (arrayList4 != null) {
                int size3 = arrayList4.size();
                int i23 = 0;
                while (i23 < size3) {
                    f fVar5 = arrayList4.get(i23);
                    i23++;
                    f fVar6 = fVar5;
                    if (fVar6 instanceof g) {
                        fVar6.a(this.C);
                    }
                }
            }
            this.f40549i.a(this.C, 0);
            this.f40550j.a(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                androidx.constraintlayout.motion.utils.d dVar = this.C.get(str3);
                if (dVar != null) {
                    dVar.j(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[i12];
                        ArrayList<f> arrayList5 = this.A;
                        int size4 = arrayList5.size();
                        int i24 = 0;
                        while (i24 < size4) {
                            f fVar7 = arrayList5.get(i24);
                            i24++;
                            f fVar8 = fVar7;
                            HashMap<String, androidx.constraintlayout.widget.a> map3 = fVar8.f40369e;
                            if (map3 != null && (aVar2 = map3.get(str5)) != null) {
                                sparseArray2.append(fVar8.f40365a, aVar2);
                            }
                        }
                        fVarI = new f.b(str4, sparseArray2);
                    } else {
                        fVarI = androidx.constraintlayout.motion.utils.f.i(str4, j10);
                    }
                    if (fVarI != null) {
                        fVarI.e(str4);
                        this.B.put(str4, fVarI);
                    }
                }
            }
            ArrayList<f> arrayList6 = this.A;
            if (arrayList6 != null) {
                int size5 = arrayList6.size();
                int i25 = 0;
                while (i25 < size5) {
                    f fVar9 = arrayList6.get(i25);
                    i25++;
                    f fVar10 = fVar9;
                    if (fVar10 instanceof l) {
                        ((l) fVar10).W(this.B);
                    }
                }
            }
            for (String str6 : this.B.keySet()) {
                this.B.get(str6).f(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size6 = this.f40565y.size();
        int i26 = size6 + 2;
        r[] rVarArr = new r[i26];
        rVarArr[0] = this.f40547g;
        rVarArr[size6 + 1] = this.f40548h;
        if (this.f40565y.size() > 0 && this.f40546f == -1) {
            this.f40546f = 0;
        }
        ArrayList<r> arrayList7 = this.f40565y;
        int size7 = arrayList7.size();
        int i27 = i12;
        int i28 = 0;
        while (i28 < size7) {
            r rVar = arrayList7.get(i28);
            i28++;
            rVarArr[i27] = rVar;
            i27++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f40548h.f40589o.keySet()) {
            if (this.f40547g.f40589o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f40561u = strArr2;
        this.f40562v = new int[strArr2.length];
        int i29 = 0;
        while (true) {
            strArr = this.f40561u;
            if (i29 >= strArr.length) {
                break;
            }
            String str8 = strArr[i29];
            this.f40562v[i29] = 0;
            int i30 = 0;
            while (true) {
                if (i30 >= i26) {
                    break;
                }
                if (rVarArr[i30].f40589o.containsKey(str8) && (aVar = rVarArr[i30].f40589o.get(str8)) != null) {
                    int[] iArr = this.f40562v;
                    iArr[i29] = aVar.p() + iArr[i29];
                    break;
                }
                i30++;
            }
            i29++;
        }
        boolean z10 = rVarArr[0].f40585k != f.f40344f ? i12 : 0;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i31 = i12; i31 < i26; i31++) {
            rVarArr[i31].e(rVarArr[i31 - 1], zArr, this.f40561u, z10);
        }
        int i32 = 0;
        for (int i33 = i12; i33 < length; i33++) {
            if (zArr[i33]) {
                i32++;
            }
        }
        this.f40558r = new int[i32];
        int i34 = 2;
        int iMax = Math.max(2, i32);
        this.f40559s = new double[iMax];
        this.f40560t = new double[iMax];
        int i35 = 0;
        for (int i36 = i12; i36 < length; i36++) {
            if (zArr[i36]) {
                this.f40558r[i35] = i36;
                i35++;
            }
        }
        int[] iArr2 = new int[2];
        iArr2[i12] = this.f40558r.length;
        iArr2[0] = i26;
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i26];
        for (int i37 = 0; i37 < i26; i37++) {
            rVarArr[i37].f(dArr[i37], this.f40558r);
            dArr2[i37] = rVarArr[i37].f40577c;
        }
        int i38 = 0;
        while (true) {
            int[] iArr3 = this.f40558r;
            if (i38 >= iArr3.length) {
                break;
            }
            if (iArr3[i38] < r.F.length) {
                String strA = android.support.v4.media.c.a(new StringBuilder(), r.F[this.f40558r[i38]], " [");
                for (int i39 = 0; i39 < i26; i39++) {
                    StringBuilder sbA = ob.a(strA);
                    sbA.append(dArr[i39][i38]);
                    strA = sbA.toString();
                }
            }
            i38++;
        }
        this.f40551k = new androidx.constraintlayout.core.motion.utils.b[this.f40561u.length + 1];
        int i40 = 0;
        while (true) {
            String[] strArr3 = this.f40561u;
            if (i40 >= strArr3.length) {
                break;
            }
            String str9 = strArr3[i40];
            int i41 = 0;
            int i42 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i41 < i26) {
                if (rVarArr[i41].n(str9)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i26];
                        int[] iArr4 = new int[i34];
                        iArr4[i12] = rVarArr[i41].l(str9);
                        i14 = 0;
                        iArr4[0] = i26;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    } else {
                        i14 = 0;
                    }
                    r rVar2 = rVarArr[i41];
                    i13 = i40;
                    dArr3[i42] = rVar2.f40577c;
                    rVar2.k(str9, dArr4[i42], i14);
                    i42++;
                } else {
                    i13 = i40;
                }
                i41++;
                i40 = i13;
                i34 = 2;
            }
            int i43 = i40 + 1;
            this.f40551k[i43] = androidx.constraintlayout.core.motion.utils.b.a(this.f40546f, Arrays.copyOf(dArr3, i42), (double[][]) Arrays.copyOf(dArr4, i42));
            i40 = i43;
            i34 = 2;
        }
        int i44 = 0;
        this.f40551k[0] = androidx.constraintlayout.core.motion.utils.b.a(this.f40546f, dArr2, dArr);
        if (rVarArr[0].f40585k != f.f40344f) {
            int[] iArr5 = new int[i26];
            double[] dArr5 = new double[i26];
            int[] iArr6 = new int[2];
            iArr6[i12] = 2;
            iArr6[0] = i26;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i45 = 0; i45 < i26; i45++) {
                iArr5[i45] = rVarArr[i45].f40585k;
                dArr5[i45] = r8.f40577c;
                double[] dArr7 = dArr6[i45];
                dArr7[0] = r8.f40579e;
                dArr7[i12] = r8.f40580f;
            }
            i44 = 0;
            this.f40552l = new androidx.constraintlayout.core.motion.utils.a(iArr5, dArr5, dArr6);
        }
        this.D = new HashMap<>();
        if (this.A != null) {
            float fD = Float.NaN;
            for (String str10 : hashSet3) {
                androidx.constraintlayout.motion.utils.c cVarL = androidx.constraintlayout.motion.utils.c.l(str10);
                if (cVarL != null) {
                    if (cVarL.k() && Float.isNaN(fD)) {
                        fD = D();
                    }
                    cVarL.i(str10);
                    this.D.put(str10, cVarL);
                }
            }
            ArrayList<f> arrayList8 = this.A;
            int size8 = arrayList8.size();
            int i46 = i44;
            while (i46 < size8) {
                f fVar11 = arrayList8.get(i46);
                i46++;
                f fVar12 = fVar11;
                if (fVar12 instanceof h) {
                    ((h) fVar12).a0(this.D);
                }
            }
            Iterator<androidx.constraintlayout.motion.utils.c> it = this.D.values().iterator();
            while (it.hasNext()) {
                it.next().j(fD);
            }
        }
    }

    void b(ArrayList<f> arrayList) {
        this.A.addAll(arrayList);
    }

    public void b0(o oVar) {
        this.f40547g.w(oVar, oVar.f40547g);
        this.f40548h.w(oVar, oVar.f40548h);
    }

    void c(float[] fArr, int i10) {
        float f10 = 1.0f;
        float f11 = 1.0f / (i10 - 1);
        HashMap<String, androidx.constraintlayout.motion.utils.d> map = this.C;
        if (map != null) {
            map.get("translationX");
        }
        HashMap<String, androidx.constraintlayout.motion.utils.d> map2 = this.C;
        if (map2 != null) {
            map2.get("translationY");
        }
        HashMap<String, androidx.constraintlayout.motion.utils.c> map3 = this.D;
        if (map3 != null) {
            map3.get("translationX");
        }
        HashMap<String, androidx.constraintlayout.motion.utils.c> map4 = this.D;
        if (map4 != null) {
            map4.get("translationY");
        }
        int i11 = 0;
        while (i11 < i10) {
            float fMin = i11 * f11;
            float f12 = this.f40555o;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.f40554n;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double dA = fMin;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f40547g.f40575a;
            ArrayList<r> arrayList = this.f40565y;
            int size = arrayList.size();
            float f15 = Float.NaN;
            int i12 = 0;
            while (i12 < size) {
                r rVar = arrayList.get(i12);
                i12++;
                r rVar2 = rVar;
                androidx.constraintlayout.core.motion.utils.d dVar2 = rVar2.f40575a;
                if (dVar2 != null) {
                    float f16 = rVar2.f40577c;
                    if (f16 < fMin) {
                        dVar = dVar2;
                        f13 = f16;
                    } else if (Float.isNaN(f15)) {
                        f15 = rVar2.f40577c;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                dA = (((float) dVar.a((fMin - f13) / r13)) * (f15 - f13)) + f13;
            }
            this.f40551k[0].d(dA, this.f40559s);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f40552l;
            if (bVar != null) {
                double[] dArr = this.f40559s;
                if (dArr.length > 0) {
                    bVar.d(dA, dArr);
                }
            }
            this.f40547g.g(this.f40558r, this.f40559s, fArr, i11 * 2);
            i11++;
            f10 = 1.0f;
        }
    }

    int d(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrH = this.f40551k[0].h();
        if (iArr != null) {
            ArrayList<r> arrayList = this.f40565y;
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                r rVar = arrayList.get(i11);
                i11++;
                iArr[i10] = rVar.f40590p;
                i10++;
            }
        }
        int i12 = 0;
        for (double d10 : dArrH) {
            this.f40551k[0].d(d10, this.f40559s);
            this.f40547g.g(this.f40558r, this.f40559s, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    int e(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrH = this.f40551k[0].h();
        if (iArr != null) {
            ArrayList<r> arrayList = this.f40565y;
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                r rVar = arrayList.get(i11);
                i11++;
                iArr[i10] = rVar.f40590p;
                i10++;
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < dArrH.length; i13++) {
            this.f40551k[0].d(dArrH[i13], this.f40559s);
            this.f40547g.h(dArrH[i13], this.f40558r, this.f40559s, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    void f(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / (i11 - 1);
        HashMap<String, androidx.constraintlayout.motion.utils.d> map = this.C;
        androidx.constraintlayout.motion.utils.d dVar = map == null ? null : map.get("translationX");
        HashMap<String, androidx.constraintlayout.motion.utils.d> map2 = this.C;
        androidx.constraintlayout.motion.utils.d dVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, androidx.constraintlayout.motion.utils.c> map3 = this.D;
        androidx.constraintlayout.motion.utils.c cVar = map3 == null ? null : map3.get("translationX");
        HashMap<String, androidx.constraintlayout.motion.utils.c> map4 = this.D;
        androidx.constraintlayout.motion.utils.c cVar2 = map4 != null ? map4.get("translationY") : null;
        int i12 = 0;
        while (i12 < i11) {
            float fMin = i12 * f11;
            float f12 = this.f40555o;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.f40554n;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double dA = fMin;
            androidx.constraintlayout.core.motion.utils.d dVar3 = this.f40547g.f40575a;
            ArrayList<r> arrayList = this.f40565y;
            int size = arrayList.size();
            float f15 = Float.NaN;
            int i13 = 0;
            while (i13 < size) {
                r rVar = arrayList.get(i13);
                i13++;
                r rVar2 = rVar;
                float f16 = f11;
                androidx.constraintlayout.core.motion.utils.d dVar4 = rVar2.f40575a;
                if (dVar4 != null) {
                    float f17 = rVar2.f40577c;
                    if (f17 < fMin) {
                        f13 = f17;
                        dVar3 = dVar4;
                    } else if (Float.isNaN(f15)) {
                        f15 = rVar2.f40577c;
                    }
                }
                f11 = f16;
            }
            float f18 = f11;
            if (dVar3 != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                dA = (((float) dVar3.a((fMin - f13) / r17)) * (f15 - f13)) + f13;
            }
            this.f40551k[0].d(dA, this.f40559s);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f40552l;
            if (bVar != null) {
                double[] dArr = this.f40559s;
                if (dArr.length > 0) {
                    bVar.d(dA, dArr);
                }
            }
            int i14 = i12 * 2;
            this.f40547g.h(dA, this.f40558r, this.f40559s, fArr, i14);
            if (cVar != null) {
                fArr[i14] = cVar.a(fMin) + fArr[i14];
            } else if (dVar != null) {
                fArr[i14] = dVar.a(fMin) + fArr[i14];
            }
            if (cVar2 != null) {
                int i15 = i14 + 1;
                fArr[i15] = cVar2.a(fMin) + fArr[i15];
            } else if (dVar2 != null) {
                int i16 = i14 + 1;
                fArr[i16] = dVar2.a(fMin) + fArr[i16];
            }
            i12++;
            i11 = i10;
            f11 = f18;
            f10 = 1.0f;
        }
    }

    void g(float f10, float[] fArr, int i10) {
        this.f40551k[0].d(j(f10, null), this.f40559s);
        this.f40547g.m(this.f40558r, this.f40559s, fArr, i10);
    }

    void h(float[] fArr, int i10) {
        float f10 = 1.0f / (i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f40551k[0].d(j(i11 * f10, null), this.f40559s);
            this.f40547g.m(this.f40558r, this.f40559s, fArr, i11 * 8);
        }
    }

    void i(boolean z10) {
        if (!"button".equals(c.k(this.f40542b)) || this.E == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            m[] mVarArr = this.E;
            if (i10 >= mVarArr.length) {
                return;
            }
            mVarArr[i10].A(z10 ? -100.0f : 100.0f, this.f40542b);
            i10++;
        }
    }

    public int k() {
        return this.f40547g.f40586l;
    }

    int l(String str, float[] fArr, int i10) {
        androidx.constraintlayout.motion.utils.d dVar = this.C.get(str);
        if (dVar == null) {
            return -1;
        }
        for (int i11 = 0; i11 < fArr.length; i11++) {
            fArr[i11] = dVar.a(i11 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public void m(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f40551k[0].d(d10, dArr);
        this.f40551k[0].g(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f40547g.i(d10, this.f40558r, dArr, fArr, dArr2, fArr2);
    }

    public float n() {
        return this.f40556p;
    }

    public float o() {
        return this.f40557q;
    }

    void p(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float fJ = j(f10, this.f40566z);
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f40551k;
        int i10 = 0;
        if (bVarArr == null) {
            r rVar = this.f40548h;
            float f13 = rVar.f40579e;
            r rVar2 = this.f40547g;
            float f14 = f13 - rVar2.f40579e;
            float f15 = rVar.f40580f - rVar2.f40580f;
            float f16 = rVar.f40581g - rVar2.f40581g;
            float f17 = (rVar.f40582h - rVar2.f40582h) + f15;
            fArr[0] = ((f16 + f14) * f11) + ((1.0f - f11) * f14);
            fArr[1] = (f17 * f12) + ((1.0f - f12) * f15);
            return;
        }
        double d10 = fJ;
        bVarArr[0].g(d10, this.f40560t);
        this.f40551k[0].d(d10, this.f40559s);
        float f18 = this.f40566z[0];
        while (true) {
            dArr = this.f40560t;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f18);
            i10++;
        }
        androidx.constraintlayout.core.motion.utils.b bVar = this.f40552l;
        if (bVar == null) {
            this.f40547g.u(f11, f12, fArr, this.f40558r, dArr, this.f40559s);
            return;
        }
        double[] dArr2 = this.f40559s;
        if (dArr2.length > 0) {
            bVar.d(d10, dArr2);
            this.f40552l.g(d10, this.f40560t);
            this.f40547g.u(f11, f12, fArr, this.f40558r, this.f40560t, this.f40559s);
        }
    }

    public int q() {
        int iMax = this.f40547g.f40576b;
        ArrayList<r> arrayList = this.f40565y;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            r rVar = arrayList.get(i10);
            i10++;
            iMax = Math.max(iMax, rVar.f40576b);
        }
        return Math.max(iMax, this.f40548h.f40576b);
    }

    public float r() {
        return this.f40548h.f40582h;
    }

    public float s() {
        return this.f40548h.f40581g;
    }

    public float t() {
        return this.f40548h.f40579e;
    }

    public String toString() {
        return " start: x: " + this.f40547g.f40579e + " y: " + this.f40547g.f40580f + " end: x: " + this.f40548h.f40579e + " y: " + this.f40548h.f40580f;
    }

    public float u() {
        return this.f40548h.f40580f;
    }

    r w(int i10) {
        return this.f40565y.get(i10);
    }

    public int x(int i10, int[] iArr) {
        float[] fArr = new float[2];
        ArrayList<f> arrayList = this.A;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < size) {
            int i14 = i11 + 1;
            f fVar = arrayList.get(i11);
            int i15 = fVar.f40368d;
            if (i15 == i10 || i10 != -1) {
                iArr[i13] = 0;
                iArr[i13 + 1] = i15;
                int i16 = fVar.f40365a;
                iArr[i13 + 2] = i16;
                double d10 = i16 / 100.0f;
                this.f40551k[0].d(d10, this.f40559s);
                this.f40547g.h(d10, this.f40558r, this.f40559s, fArr, 0);
                iArr[i13 + 3] = Float.floatToIntBits(fArr[0]);
                int i17 = i13 + 4;
                iArr[i17] = Float.floatToIntBits(fArr[1]);
                if (fVar instanceof j) {
                    j jVar = (j) fVar;
                    iArr[i13 + 5] = jVar.O;
                    iArr[i13 + 6] = Float.floatToIntBits(jVar.K);
                    i17 = i13 + 7;
                    iArr[i17] = Float.floatToIntBits(jVar.L);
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

    float y(int i10, float f10, float f11) {
        r rVar = this.f40548h;
        float f12 = rVar.f40579e;
        r rVar2 = this.f40547g;
        float f13 = rVar2.f40579e;
        float f14 = f12 - f13;
        float f15 = rVar.f40580f;
        float f16 = rVar2.f40580f;
        float f17 = f15 - f16;
        float f18 = (rVar2.f40581g / 2.0f) + f13;
        float f19 = (rVar2.f40582h / 2.0f) + f16;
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

    public int z(int[] iArr, float[] fArr) {
        ArrayList<f> arrayList = this.A;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            int i13 = i11 + 1;
            f fVar = arrayList.get(i11);
            int i14 = fVar.f40365a;
            iArr[i10] = (fVar.f40368d * 1000) + i14;
            double d10 = i14 / 100.0f;
            this.f40551k[0].d(d10, this.f40559s);
            this.f40547g.h(d10, this.f40558r, this.f40559s, fArr, i12);
            i12 += 2;
            i11 = i13;
            i10++;
        }
        return i10;
    }
}