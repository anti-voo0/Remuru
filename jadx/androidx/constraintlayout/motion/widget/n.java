package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.widget.e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MotionConstrainedPoint.java */
/* JADX INFO: loaded from: classes2.dex */
class n implements Comparable<n> {
    public static final boolean E = false;
    static final int F = 1;
    static final int G = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f40503c;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.d f40520t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f40522v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f40523w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f40524x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f40525y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f40526z;
    public static final String D = "MotionPaths";
    static String[] H = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f40501a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40502b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f40504d = new LinkedHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f40505e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    double[] f40506f = new double[18];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double[] f40507g = new double[18];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f40508h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f40509i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f40510j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f40511k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f40512l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f40513m = 1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f40514n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f40515o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f40516p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f40517q = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f40518r = 0.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f40519s = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f40521u = 0;
    private float A = Float.NaN;
    private float B = Float.NaN;
    private int C = -1;

    n() {
    }

    private boolean e(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(HashMap<String, androidx.constraintlayout.motion.utils.d> map, int i10) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.d dVar = map.get(str);
            if (dVar != null) {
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
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            b10 = 8;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            b10 = 9;
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            b10 = 10;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b10 = com.google.common.base.c.f81822m;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b10 = com.google.common.base.c.f81823n;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b10 = 13;
                        }
                        break;
                }
                switch (b10) {
                    case 0:
                        dVar.g(i10, Float.isNaN(this.f40512l) ? 0.0f : this.f40512l);
                        break;
                    case 1:
                        dVar.g(i10, Float.isNaN(this.f40501a) ? 0.0f : this.f40501a);
                        break;
                    case 2:
                        dVar.g(i10, Float.isNaN(this.f40517q) ? 0.0f : this.f40517q);
                        break;
                    case 3:
                        dVar.g(i10, Float.isNaN(this.f40518r) ? 0.0f : this.f40518r);
                        break;
                    case 4:
                        dVar.g(i10, Float.isNaN(this.f40519s) ? 0.0f : this.f40519s);
                        break;
                    case 5:
                        dVar.g(i10, Float.isNaN(this.B) ? 0.0f : this.B);
                        break;
                    case 6:
                        dVar.g(i10, Float.isNaN(this.f40513m) ? 1.0f : this.f40513m);
                        break;
                    case 7:
                        dVar.g(i10, Float.isNaN(this.f40514n) ? 1.0f : this.f40514n);
                        break;
                    case 8:
                        dVar.g(i10, Float.isNaN(this.f40515o) ? 0.0f : this.f40515o);
                        break;
                    case 9:
                        dVar.g(i10, Float.isNaN(this.f40516p) ? 0.0f : this.f40516p);
                        break;
                    case 10:
                        dVar.g(i10, Float.isNaN(this.f40511k) ? 0.0f : this.f40511k);
                        break;
                    case 11:
                        dVar.g(i10, Float.isNaN(this.f40510j) ? 0.0f : this.f40510j);
                        break;
                    case 12:
                        dVar.g(i10, Float.isNaN(this.A) ? 0.0f : this.A);
                        break;
                    case 13:
                        dVar.g(i10, Float.isNaN(this.f40508h) ? 1.0f : this.f40508h);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            if (this.f40504d.containsKey(str2)) {
                                androidx.constraintlayout.widget.a aVar = this.f40504d.get(str2);
                                if (dVar instanceof d.b) {
                                    ((d.b) dVar).n(i10, aVar);
                                } else {
                                    aVar.k();
                                    dVar.toString();
                                }
                            }
                        }
                        break;
                }
            }
        }
    }

    public void b(View view) {
        this.f40503c = view.getVisibility();
        this.f40508h = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f40509i = false;
        this.f40510j = view.getElevation();
        this.f40511k = view.getRotation();
        this.f40512l = view.getRotationX();
        this.f40501a = view.getRotationY();
        this.f40513m = view.getScaleX();
        this.f40514n = view.getScaleY();
        this.f40515o = view.getPivotX();
        this.f40516p = view.getPivotY();
        this.f40517q = view.getTranslationX();
        this.f40518r = view.getTranslationY();
        this.f40519s = view.getTranslationZ();
    }

    public void c(e.a aVar) {
        e.d dVar = aVar.f41175c;
        int i10 = dVar.f41303c;
        this.f40502b = i10;
        int i11 = dVar.f41302b;
        this.f40503c = i11;
        this.f40508h = (i11 == 0 || i10 != 0) ? dVar.f41304d : 0.0f;
        e.C0325e c0325e = aVar.f41178f;
        this.f40509i = c0325e.f41330m;
        this.f40510j = c0325e.f41331n;
        this.f40511k = c0325e.f41319b;
        this.f40512l = c0325e.f41320c;
        this.f40501a = c0325e.f41321d;
        this.f40513m = c0325e.f41322e;
        this.f40514n = c0325e.f41323f;
        this.f40515o = c0325e.f41324g;
        this.f40516p = c0325e.f41325h;
        this.f40517q = c0325e.f41327j;
        this.f40518r = c0325e.f41328k;
        this.f40519s = c0325e.f41329l;
        this.f40520t = androidx.constraintlayout.core.motion.utils.d.c(aVar.f41176d.f41290d);
        e.c cVar = aVar.f41176d;
        this.A = cVar.f41295i;
        this.f40521u = cVar.f41292f;
        this.C = cVar.f41288b;
        this.B = aVar.f41175c.f41305e;
        for (String str : aVar.f41179g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f41179g.get(str);
            if (aVar2.n()) {
                this.f40504d.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(n nVar) {
        return Float.compare(this.f40522v, nVar.f40522v);
    }

    void f(n nVar, HashSet<String> hashSet) {
        if (e(this.f40508h, nVar.f40508h)) {
            hashSet.add("alpha");
        }
        if (e(this.f40510j, nVar.f40510j)) {
            hashSet.add("elevation");
        }
        int i10 = this.f40503c;
        int i11 = nVar.f40503c;
        if (i10 != i11 && this.f40502b == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (e(this.f40511k, nVar.f40511k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.A) || !Float.isNaN(nVar.A)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.B) || !Float.isNaN(nVar.B)) {
            hashSet.add("progress");
        }
        if (e(this.f40512l, nVar.f40512l)) {
            hashSet.add("rotationX");
        }
        if (e(this.f40501a, nVar.f40501a)) {
            hashSet.add("rotationY");
        }
        if (e(this.f40515o, nVar.f40515o)) {
            hashSet.add("transformPivotX");
        }
        if (e(this.f40516p, nVar.f40516p)) {
            hashSet.add("transformPivotY");
        }
        if (e(this.f40513m, nVar.f40513m)) {
            hashSet.add("scaleX");
        }
        if (e(this.f40514n, nVar.f40514n)) {
            hashSet.add("scaleY");
        }
        if (e(this.f40517q, nVar.f40517q)) {
            hashSet.add("translationX");
        }
        if (e(this.f40518r, nVar.f40518r)) {
            hashSet.add("translationY");
        }
        if (e(this.f40519s, nVar.f40519s)) {
            hashSet.add("translationZ");
        }
    }

    void g(n nVar, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | e(this.f40522v, nVar.f40522v);
        zArr[1] = zArr[1] | e(this.f40523w, nVar.f40523w);
        zArr[2] = zArr[2] | e(this.f40524x, nVar.f40524x);
        zArr[3] = zArr[3] | e(this.f40525y, nVar.f40525y);
        zArr[4] = e(this.f40526z, nVar.f40526z) | zArr[4];
    }

    void h(double[] dArr, int[] iArr) {
        int i10 = 0;
        float[] fArr = {this.f40522v, this.f40523w, this.f40524x, this.f40525y, this.f40526z, this.f40508h, this.f40510j, this.f40511k, this.f40512l, this.f40501a, this.f40513m, this.f40514n, this.f40515o, this.f40516p, this.f40517q, this.f40518r, this.f40519s, this.A};
        for (int i11 : iArr) {
            if (i11 < 18) {
                dArr[i10] = fArr[r4];
                i10++;
            }
        }
    }

    int i(String str, double[] dArr, int i10) {
        androidx.constraintlayout.widget.a aVar = this.f40504d.get(str);
        if (aVar.p() == 1) {
            dArr[i10] = aVar.k();
            return 1;
        }
        int iP = aVar.p();
        aVar.l(new float[iP]);
        int i11 = 0;
        while (i11 < iP) {
            dArr[i10] = r1[i11];
            i11++;
            i10++;
        }
        return iP;
    }

    int j(String str) {
        return this.f40504d.get(str).p();
    }

    boolean k(String str) {
        return this.f40504d.containsKey(str);
    }

    void l(float f10, float f11, float f12, float f13) {
        this.f40523w = f10;
        this.f40524x = f11;
        this.f40525y = f12;
        this.f40526z = f13;
    }

    public void m(Rect rect, View view, int i10, float f10) {
        l(rect.left, rect.top, rect.width(), rect.height());
        b(view);
        this.f40515o = Float.NaN;
        this.f40516p = Float.NaN;
        if (i10 == 1) {
            this.f40511k = f10 - 90.0f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f40511k = f10 + 90.0f;
        }
    }

    public void n(Rect rect, androidx.constraintlayout.widget.e eVar, int i10, int i11) {
        l(rect.left, rect.top, rect.width(), rect.height());
        c(eVar.q0(i11));
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            float f10 = this.f40511k + 90.0f;
            this.f40511k = f10;
            if (f10 > 180.0f) {
                this.f40511k = f10 - 360.0f;
                return;
            }
            return;
        }
        this.f40511k -= 90.0f;
    }

    public void o(View view) {
        l(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}