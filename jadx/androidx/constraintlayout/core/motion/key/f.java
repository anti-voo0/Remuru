package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.t;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.motion.utils.w;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MotionKeyTimeCycle.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends b {
    static final String Q = "KeyTimeCycle";
    private static final String R = "KeyTimeCycle";
    public static final int S = 3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f39066y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f39067z = -1;
    private float A = Float.NaN;
    private float B = Float.NaN;
    private float C = Float.NaN;
    private float D = Float.NaN;
    private float E = Float.NaN;
    private float F = Float.NaN;
    private float G = Float.NaN;
    private float H = Float.NaN;
    private float I = Float.NaN;
    private float J = Float.NaN;
    private float K = Float.NaN;
    private float L = Float.NaN;
    private int M = 0;
    private String N = null;
    private float O = Float.NaN;
    private float P = 0.0f;

    public f() {
        this.f39053k = 3;
        this.f39054l = new HashMap<>();
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public int a(String str) {
        return v.c.a(str);
    }

    @Override // androidx.constraintlayout.core.motion.key.b, androidx.constraintlayout.core.motion.utils.v
    public boolean b(int i10, int i11) {
        if (i10 == 100) {
            this.f39050h = i11;
            return true;
        }
        if (i10 != 421) {
            return super.b(i10, i11);
        }
        this.M = i11;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.b, androidx.constraintlayout.core.motion.utils.v
    public boolean c(int i10, float f10) {
        if (i10 == 315) {
            this.L = t(Float.valueOf(f10));
            return true;
        }
        if (i10 == 401) {
            this.f39067z = u(Float.valueOf(f10));
            return true;
        }
        if (i10 == 403) {
            this.A = f10;
            return true;
        }
        if (i10 == 416) {
            this.F = t(Float.valueOf(f10));
            return true;
        }
        if (i10 == 423) {
            this.O = t(Float.valueOf(f10));
            return true;
        }
        if (i10 == 424) {
            this.P = t(Float.valueOf(f10));
            return true;
        }
        switch (i10) {
            case 304:
                this.I = t(Float.valueOf(f10));
                return true;
            case 305:
                this.J = t(Float.valueOf(f10));
                return true;
            case 306:
                this.K = t(Float.valueOf(f10));
                return true;
            case 307:
                this.B = t(Float.valueOf(f10));
                return true;
            case 308:
                this.D = t(Float.valueOf(f10));
                return true;
            case 309:
                this.E = t(Float.valueOf(f10));
                return true;
            case 310:
                this.C = t(Float.valueOf(f10));
                return true;
            case 311:
                this.G = t(Float.valueOf(f10));
                return true;
            case 312:
                this.H = t(Float.valueOf(f10));
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.b, androidx.constraintlayout.core.motion.utils.v
    public boolean d(int i10, boolean z10) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.key.b, androidx.constraintlayout.core.motion.utils.v
    public boolean e(int i10, String str) {
        if (i10 == 420) {
            this.f39066y = str;
            return true;
        }
        if (i10 != 421) {
            return super.e(i10, str);
        }
        this.M = 7;
        this.N = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.b
    public void f(HashMap<String, o> map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.b
    /* JADX INFO: renamed from: g */
    public b clone() {
        f fVar = new f();
        fVar.h(this);
        return fVar;
    }

    @Override // androidx.constraintlayout.core.motion.key.b
    public void i(HashSet<String> hashSet) {
        if (!Float.isNaN(this.A)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.B)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.C)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.D)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.E)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.F)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("translationZ");
        }
        if (this.f39054l.size() > 0) {
            Iterator<String> it = this.f39054l.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void v(HashMap<String, t> map) {
        for (String str : map.keySet()) {
            t tVar = map.get(str);
            if (tVar != null) {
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
                        case -1249320804:
                            if (str.equals("rotationZ")) {
                                b10 = 2;
                            }
                            break;
                        case -1225497657:
                            if (str.equals("translationX")) {
                                b10 = 3;
                            }
                            break;
                        case -1225497656:
                            if (str.equals("translationY")) {
                                b10 = 4;
                            }
                            break;
                        case -1225497655:
                            if (str.equals("translationZ")) {
                                b10 = 5;
                            }
                            break;
                        case -1001078227:
                            if (str.equals("progress")) {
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
                        case -4379043:
                            if (str.equals("elevation")) {
                                b10 = 9;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                b10 = 10;
                            }
                            break;
                        case 803192288:
                            if (str.equals("pathRotate")) {
                                b10 = com.google.common.base.c.f81822m;
                            }
                            break;
                    }
                    switch (b10) {
                        case 0:
                            if (!Float.isNaN(this.D)) {
                                tVar.c(this.f39050h, this.D, this.O, this.M, this.P);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.E)) {
                                tVar.c(this.f39050h, this.E, this.O, this.M, this.P);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.C)) {
                                tVar.c(this.f39050h, this.C, this.O, this.M, this.P);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.I)) {
                                tVar.c(this.f39050h, this.I, this.O, this.M, this.P);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.J)) {
                                tVar.c(this.f39050h, this.J, this.O, this.M, this.P);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.K)) {
                                tVar.c(this.f39050h, this.K, this.O, this.M, this.P);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.L)) {
                                tVar.c(this.f39050h, this.L, this.O, this.M, this.P);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.G)) {
                                tVar.c(this.f39050h, this.G, this.O, this.M, this.P);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.H)) {
                                tVar.c(this.f39050h, this.H, this.O, this.M, this.P);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.K)) {
                                tVar.c(this.f39050h, this.K, this.O, this.M, this.P);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.A)) {
                                tVar.c(this.f39050h, this.A, this.O, this.M, this.P);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.F)) {
                                tVar.c(this.f39050h, this.F, this.O, this.M, this.P);
                            }
                            break;
                        default:
                            w.f("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    androidx.constraintlayout.core.motion.b bVar = this.f39054l.get(str.substring(7));
                    if (bVar != null) {
                        ((t.b) tVar).g(this.f39050h, bVar, this.O, this.M, this.P);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.b
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public f h(b bVar) {
        super.h(bVar);
        f fVar = (f) bVar;
        this.f39066y = fVar.f39066y;
        this.f39067z = fVar.f39067z;
        this.M = fVar.M;
        this.O = fVar.O;
        this.P = fVar.P;
        this.L = fVar.L;
        this.A = fVar.A;
        this.B = fVar.B;
        this.C = fVar.C;
        this.F = fVar.F;
        this.D = fVar.D;
        this.E = fVar.E;
        this.G = fVar.G;
        this.H = fVar.H;
        this.I = fVar.I;
        this.J = fVar.J;
        this.K = fVar.K;
        return this;
    }
}