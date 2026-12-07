package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.m;
import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.w;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MotionConstrainedPoint.java */
/* JADX INFO: loaded from: classes2.dex */
class d implements Comparable<d> {
    public static final boolean E = false;
    static final int F = 1;
    static final int G = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f38936c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.d f38949p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f38951r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f38952s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f38953t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f38954u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f38955v;
    public static final String D = "MotionPaths";
    static String[] H = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f38934a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f38935b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f38937d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f38938e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f38939f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f38940g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f38941h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f38942i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f38943j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f38944k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f38945l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f38946m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f38947n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f38948o = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38950q = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f38956w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f38957x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f38958y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    LinkedHashMap<String, b> f38959z = new LinkedHashMap<>();
    int A = 0;
    double[] B = new double[18];
    double[] C = new double[18];

    d() {
    }

    private boolean d(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(HashMap<String, o> map, int i10) {
        for (String str : map.keySet()) {
            o oVar = map.get(str);
            str.getClass();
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
                case -987906986:
                    if (str.equals("pivotX")) {
                        b10 = 7;
                    }
                    break;
                case -987906985:
                    if (str.equals("pivotY")) {
                        b10 = 8;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b10 = 9;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b10 = 10;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b10 = com.google.common.base.c.f81822m;
                    }
                    break;
                case 803192288:
                    if (str.equals("pathRotate")) {
                        b10 = com.google.common.base.c.f81823n;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    oVar.g(i10, Float.isNaN(this.f38940g) ? 0.0f : this.f38940g);
                    break;
                case 1:
                    oVar.g(i10, Float.isNaN(this.f38941h) ? 0.0f : this.f38941h);
                    break;
                case 2:
                    oVar.g(i10, Float.isNaN(this.f38939f) ? 0.0f : this.f38939f);
                    break;
                case 3:
                    oVar.g(i10, Float.isNaN(this.f38946m) ? 0.0f : this.f38946m);
                    break;
                case 4:
                    oVar.g(i10, Float.isNaN(this.f38947n) ? 0.0f : this.f38947n);
                    break;
                case 5:
                    oVar.g(i10, Float.isNaN(this.f38948o) ? 0.0f : this.f38948o);
                    break;
                case 6:
                    oVar.g(i10, Float.isNaN(this.f38957x) ? 0.0f : this.f38957x);
                    break;
                case 7:
                    oVar.g(i10, Float.isNaN(this.f38944k) ? 0.0f : this.f38944k);
                    break;
                case 8:
                    oVar.g(i10, Float.isNaN(this.f38945l) ? 0.0f : this.f38945l);
                    break;
                case 9:
                    oVar.g(i10, Float.isNaN(this.f38942i) ? 1.0f : this.f38942i);
                    break;
                case 10:
                    oVar.g(i10, Float.isNaN(this.f38943j) ? 1.0f : this.f38943j);
                    break;
                case 11:
                    oVar.g(i10, Float.isNaN(this.f38934a) ? 1.0f : this.f38934a);
                    break;
                case 12:
                    oVar.g(i10, Float.isNaN(this.f38956w) ? 0.0f : this.f38956w);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f38959z.containsKey(str2)) {
                            b bVar = this.f38959z.get(str2);
                            if (oVar instanceof o.c) {
                                ((o.c) oVar).k(i10, bVar);
                            } else {
                                w.f("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i10 + ", value" + bVar.n() + oVar);
                            }
                        }
                    } else {
                        w.f("MotionPaths", "UNKNOWN spline ".concat(str));
                    }
                    break;
            }
        }
    }

    public void b(f fVar) {
        this.f38936c = fVar.B();
        this.f38934a = fVar.B() != 4 ? 0.0f : fVar.g();
        this.f38937d = false;
        this.f38939f = fVar.t();
        this.f38940g = fVar.r();
        this.f38941h = fVar.s();
        this.f38942i = fVar.u();
        this.f38943j = fVar.v();
        this.f38944k = fVar.o();
        this.f38945l = fVar.p();
        this.f38946m = fVar.x();
        this.f38947n = fVar.y();
        this.f38948o = fVar.z();
        for (String str : fVar.j()) {
            b bVarI = fVar.i(str);
            if (bVarI != null && bVarI.q()) {
                this.f38959z.put(str, bVarI);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        return Float.compare(this.f38951r, dVar.f38951r);
    }

    void e(d dVar, HashSet<String> hashSet) {
        if (d(this.f38934a, dVar.f38934a)) {
            hashSet.add("alpha");
        }
        if (d(this.f38938e, dVar.f38938e)) {
            hashSet.add("translationZ");
        }
        int i10 = this.f38936c;
        int i11 = dVar.f38936c;
        if (i10 != i11 && this.f38935b == 0 && (i10 == 4 || i11 == 4)) {
            hashSet.add("alpha");
        }
        if (d(this.f38939f, dVar.f38939f)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f38956w) || !Float.isNaN(dVar.f38956w)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f38957x) || !Float.isNaN(dVar.f38957x)) {
            hashSet.add("progress");
        }
        if (d(this.f38940g, dVar.f38940g)) {
            hashSet.add("rotationX");
        }
        if (d(this.f38941h, dVar.f38941h)) {
            hashSet.add("rotationY");
        }
        if (d(this.f38944k, dVar.f38944k)) {
            hashSet.add("pivotX");
        }
        if (d(this.f38945l, dVar.f38945l)) {
            hashSet.add("pivotY");
        }
        if (d(this.f38942i, dVar.f38942i)) {
            hashSet.add("scaleX");
        }
        if (d(this.f38943j, dVar.f38943j)) {
            hashSet.add("scaleY");
        }
        if (d(this.f38946m, dVar.f38946m)) {
            hashSet.add("translationX");
        }
        if (d(this.f38947n, dVar.f38947n)) {
            hashSet.add("translationY");
        }
        if (d(this.f38948o, dVar.f38948o)) {
            hashSet.add("translationZ");
        }
        if (d(this.f38938e, dVar.f38938e)) {
            hashSet.add("elevation");
        }
    }

    void f(d dVar, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | d(this.f38951r, dVar.f38951r);
        zArr[1] = zArr[1] | d(this.f38952s, dVar.f38952s);
        zArr[2] = zArr[2] | d(this.f38953t, dVar.f38953t);
        zArr[3] = zArr[3] | d(this.f38954u, dVar.f38954u);
        zArr[4] = d(this.f38955v, dVar.f38955v) | zArr[4];
    }

    void g(double[] dArr, int[] iArr) {
        int i10 = 0;
        float[] fArr = {this.f38951r, this.f38952s, this.f38953t, this.f38954u, this.f38955v, this.f38934a, this.f38938e, this.f38939f, this.f38940g, this.f38941h, this.f38942i, this.f38943j, this.f38944k, this.f38945l, this.f38946m, this.f38947n, this.f38948o, this.f38956w};
        for (int i11 : iArr) {
            if (i11 < 18) {
                dArr[i10] = fArr[r4];
                i10++;
            }
        }
    }

    int h(String str, double[] dArr, int i10) {
        b bVar = this.f38959z.get(str);
        if (bVar.r() == 1) {
            dArr[i10] = bVar.n();
            return 1;
        }
        int iR = bVar.r();
        bVar.o(new float[iR]);
        int i11 = 0;
        while (i11 < iR) {
            dArr[i10] = r1[i11];
            i11++;
            i10++;
        }
        return iR;
    }

    int i(String str) {
        return this.f38959z.get(str).r();
    }

    boolean j(String str) {
        return this.f38959z.containsKey(str);
    }

    void k(float f10, float f11, float f12, float f13) {
        this.f38952s = f10;
        this.f38953t = f11;
        this.f38954u = f12;
        this.f38955v = f13;
    }

    public void l(f fVar) {
        k(fVar.E(), fVar.F(), fVar.D(), fVar.k());
        b(fVar);
    }

    public void m(m mVar, f fVar, int i10, float f10) {
        k(mVar.f39241b, mVar.f39243d, mVar.b(), mVar.a());
        b(fVar);
        this.f38944k = Float.NaN;
        this.f38945l = Float.NaN;
        if (i10 == 1) {
            this.f38939f = f10 - 90.0f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f38939f = f10 + 90.0f;
        }
    }
}