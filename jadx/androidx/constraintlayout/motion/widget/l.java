package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.camera.camera2.internal.q2;
import androidx.constraintlayout.motion.utils.f;
import androidx.constraintlayout.widget.h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: KeyTimeCycle.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends f {
    public static final int Y = 0;
    public static final int Z = 1;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f40446a0 = 2;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f40447b0 = 3;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f40448c0 = 4;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f40449d0 = 5;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f40450e0 = 6;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f40451f0 = 3;
    private String D;
    private int E = -1;
    private float F = Float.NaN;
    private float G = Float.NaN;
    private float H = Float.NaN;
    private float I = Float.NaN;
    private float J = Float.NaN;
    private float K = Float.NaN;
    private float L = Float.NaN;
    private float M = Float.NaN;
    private float N = Float.NaN;
    private float O = Float.NaN;
    private float P = Float.NaN;
    private float Q = Float.NaN;
    private int R = 0;
    private String S = null;
    private float T = Float.NaN;
    private float U = 0.0f;
    public static final String V = "wavePeriod";
    public static final String W = "waveOffset";
    public static final String X = "waveShape";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f40453h0 = "KeyTimeCycle";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static final String f40452g0 = "KeyTimeCycle";

    /* JADX INFO: compiled from: KeyTimeCycle.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f40454a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f40455b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f40456c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f40457d = 5;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f40458e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f40459f = 8;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f40460g = 7;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f40461h = 9;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f40462i = 10;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f40463j = 12;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f40464k = 13;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f40465l = 14;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f40466m = 15;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f40467n = 16;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f40468o = 17;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f40469p = 18;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final int f40470q = 19;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int f40471r = 20;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final int f40472s = 21;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static SparseIntArray f40473t;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f40473t = sparseIntArray;
            sparseIntArray.append(h.c.f41897ua, 1);
            f40473t.append(h.c.Da, 2);
            f40473t.append(h.c.f41970za, 4);
            f40473t.append(h.c.Aa, 5);
            f40473t.append(h.c.Ba, 6);
            f40473t.append(h.c.f41942xa, 7);
            f40473t.append(h.c.Ja, 8);
            f40473t.append(h.c.Ia, 9);
            f40473t.append(h.c.Ha, 10);
            f40473t.append(h.c.Fa, 12);
            f40473t.append(h.c.Ea, 13);
            f40473t.append(h.c.f41956ya, 14);
            f40473t.append(h.c.f41912va, 15);
            f40473t.append(h.c.f41927wa, 16);
            f40473t.append(h.c.Ca, 17);
            f40473t.append(h.c.Ga, 18);
            f40473t.append(h.c.Ma, 20);
            f40473t.append(h.c.La, 21);
            f40473t.append(h.c.Oa, 19);
        }

        private a() {
        }

        public static void a(l lVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f40473t.get(index)) {
                    case 1:
                        lVar.F = typedArray.getFloat(index, lVar.F);
                        break;
                    case 2:
                        lVar.G = typedArray.getDimension(index, lVar.G);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f40473t.get(index);
                        break;
                    case 4:
                        lVar.H = typedArray.getFloat(index, lVar.H);
                        break;
                    case 5:
                        lVar.I = typedArray.getFloat(index, lVar.I);
                        break;
                    case 6:
                        lVar.J = typedArray.getFloat(index, lVar.J);
                        break;
                    case 7:
                        lVar.L = typedArray.getFloat(index, lVar.L);
                        break;
                    case 8:
                        lVar.K = typedArray.getFloat(index, lVar.K);
                        break;
                    case 9:
                        lVar.D = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.Y3) {
                            int resourceId = typedArray.getResourceId(index, lVar.f40366b);
                            lVar.f40366b = resourceId;
                            if (resourceId == -1) {
                                lVar.f40367c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            lVar.f40367c = typedArray.getString(index);
                        } else {
                            lVar.f40366b = typedArray.getResourceId(index, lVar.f40366b);
                        }
                        break;
                    case 12:
                        lVar.f40365a = typedArray.getInt(index, lVar.f40365a);
                        break;
                    case 13:
                        lVar.E = typedArray.getInteger(index, lVar.E);
                        break;
                    case 14:
                        lVar.M = typedArray.getFloat(index, lVar.M);
                        break;
                    case 15:
                        lVar.N = typedArray.getDimension(index, lVar.N);
                        break;
                    case 16:
                        lVar.O = typedArray.getDimension(index, lVar.O);
                        break;
                    case 17:
                        lVar.P = typedArray.getDimension(index, lVar.P);
                        break;
                    case 18:
                        lVar.Q = typedArray.getFloat(index, lVar.Q);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            lVar.S = typedArray.getString(index);
                            lVar.R = 7;
                        } else {
                            lVar.R = typedArray.getInt(index, lVar.R);
                        }
                        break;
                    case 20:
                        lVar.T = typedArray.getFloat(index, lVar.T);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            lVar.U = typedArray.getDimension(index, lVar.U);
                        } else {
                            lVar.U = typedArray.getFloat(index, lVar.U);
                        }
                        break;
                }
            }
        }
    }

    public l() {
        this.f40368d = 3;
        this.f40369e = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void W(HashMap<String, androidx.constraintlayout.motion.utils.f> map) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.f fVar = map.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    byte b10 = -1;
                    switch (str.hashCode()) {
                        case -1249320806:
                            if (str.equals("rotationX")) {
                                b10 = 0;
                            }
                            break;
                        case -1249320805:
                            if (str.equals("rotationY")) {
                                b10 = 1;
                            }
                            break;
                        case -1225497657:
                            if (str.equals("translationX")) {
                                b10 = 2;
                            }
                            break;
                        case -1225497656:
                            if (str.equals("translationY")) {
                                b10 = 3;
                            }
                            break;
                        case -1225497655:
                            if (str.equals("translationZ")) {
                                b10 = 4;
                            }
                            break;
                        case -1001078227:
                            if (str.equals("progress")) {
                                b10 = 5;
                            }
                            break;
                        case -908189618:
                            if (str.equals("scaleX")) {
                                b10 = 6;
                            }
                            break;
                        case -908189617:
                            if (str.equals("scaleY")) {
                                b10 = 7;
                            }
                            break;
                        case -40300674:
                            if (str.equals("rotation")) {
                                b10 = 8;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                b10 = 9;
                            }
                            break;
                        case 37232917:
                            if (str.equals("transitionPathRotate")) {
                                b10 = 10;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                b10 = com.google.common.base.c.f81822m;
                            }
                            break;
                    }
                    switch (b10) {
                        case 0:
                            if (!Float.isNaN(this.I)) {
                                fVar.c(this.f40365a, this.I, this.T, this.R, this.U);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.J)) {
                                fVar.c(this.f40365a, this.J, this.T, this.R, this.U);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.N)) {
                                fVar.c(this.f40365a, this.N, this.T, this.R, this.U);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.O)) {
                                fVar.c(this.f40365a, this.O, this.T, this.R, this.U);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.P)) {
                                fVar.c(this.f40365a, this.P, this.T, this.R, this.U);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.Q)) {
                                fVar.c(this.f40365a, this.Q, this.T, this.R, this.U);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.L)) {
                                fVar.c(this.f40365a, this.L, this.T, this.R, this.U);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.M)) {
                                fVar.c(this.f40365a, this.M, this.T, this.R, this.U);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.H)) {
                                fVar.c(this.f40365a, this.H, this.T, this.R, this.U);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.G)) {
                                fVar.c(this.f40365a, this.G, this.T, this.R, this.U);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.K)) {
                                fVar.c(this.f40365a, this.K, this.T, this.R, this.U);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.F)) {
                                fVar.c(this.f40365a, this.F, this.T, this.R, this.U);
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f40369e.get(str.substring(7));
                    if (aVar != null) {
                        ((f.b) fVar).k(this.f40365a, aVar, this.T, this.R, this.U);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public void a(HashMap<String, androidx.constraintlayout.motion.utils.d> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.f
    /* JADX INFO: renamed from: b */
    public f clone() {
        l lVar = new l();
        lVar.c(this);
        return lVar;
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public f c(f fVar) {
        super.c(fVar);
        l lVar = (l) fVar;
        this.D = lVar.D;
        this.E = lVar.E;
        this.R = lVar.R;
        this.T = lVar.T;
        this.U = lVar.U;
        this.Q = lVar.Q;
        this.F = lVar.F;
        this.G = lVar.G;
        this.H = lVar.H;
        this.K = lVar.K;
        this.I = lVar.I;
        this.J = lVar.J;
        this.L = lVar.L;
        this.M = lVar.M;
        this.N = lVar.N;
        this.O = lVar.O;
        this.P = lVar.P;
        this.S = lVar.S;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.F)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.P)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.Q)) {
            hashSet.add("progress");
        }
        if (this.f40369e.size() > 0) {
            Iterator it = this.f40369e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public void f(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, h.c.f41882ta));
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public void i(HashMap<String, Integer> map) {
        if (this.E == -1) {
            return;
        }
        if (!Float.isNaN(this.F)) {
            map.put("alpha", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.G)) {
            map.put("elevation", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.H)) {
            map.put("rotation", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.I)) {
            map.put("rotationX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.J)) {
            map.put("rotationY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.N)) {
            map.put("translationX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.O)) {
            map.put("translationY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.P)) {
            map.put("translationZ", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.K)) {
            map.put("transitionPathRotate", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.L)) {
            map.put("scaleX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.L)) {
            map.put("scaleY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.Q)) {
            map.put("progress", Integer.valueOf(this.E));
        }
        if (this.f40369e.size() > 0) {
            Iterator it = this.f40369e.keySet().iterator();
            while (it.hasNext()) {
                map.put(q2.a("CUSTOM,", (String) it.next()), Integer.valueOf(this.E));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.motion.widget.f
    public void j(String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    b10 = 0;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    b10 = 1;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    b10 = 2;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b10 = 3;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b10 = 4;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b10 = 5;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b10 = 6;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b10 = 7;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b10 = 8;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = 10;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b10 = 13;
                }
                break;
            case 184161818:
                if (str.equals("wavePeriod")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
            case 1532805160:
                if (str.equals("waveShape")) {
                    b10 = com.google.common.base.c.f81827r;
                }
                break;
        }
        switch (b10) {
            case 0:
                this.Q = m(obj);
                break;
            case 1:
                this.D = obj.toString();
                break;
            case 2:
                this.I = m(obj);
                break;
            case 3:
                this.J = m(obj);
                break;
            case 4:
                this.N = m(obj);
                break;
            case 5:
                this.O = m(obj);
                break;
            case 6:
                this.P = m(obj);
                break;
            case 7:
                this.L = m(obj);
                break;
            case 8:
                this.M = m(obj);
                break;
            case 9:
                this.H = m(obj);
                break;
            case 10:
                this.G = m(obj);
                break;
            case 11:
                this.K = m(obj);
                break;
            case 12:
                this.F = m(obj);
                break;
            case 13:
                this.U = m(obj);
                break;
            case 14:
                this.T = m(obj);
                break;
            case 15:
                this.E = n(obj);
                break;
            case 16:
                if (!(obj instanceof Integer)) {
                    this.R = 7;
                    this.S = obj.toString();
                } else {
                    this.R = n(obj);
                }
                break;
        }
    }
}