package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.widgets.e;

/* JADX INFO: compiled from: Dimension.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f39632i = new String("FIXED_DIMENSION");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f39633j = new String("WRAP_DIMENSION");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f39634k = new String("SPREAD_DIMENSION");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f39635l = new String("PARENT_DIMENSION");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f39636m = new String("PERCENT_DIMENSION");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f39637n = new String("RATIO_DIMENSION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f39640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f39641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f39642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f39643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Object f39644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f39645h;

    /* JADX INFO: compiled from: Dimension.java */
    public enum a {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    private e() {
        this.f39638a = -2;
        this.f39639b = 0;
        this.f39640c = Integer.MAX_VALUE;
        this.f39641d = 1.0f;
        this.f39642e = 0;
        this.f39643f = null;
        this.f39644g = f39633j;
        this.f39645h = false;
    }

    @Deprecated
    public static e a(int i10) {
        return k(i10);
    }

    @Deprecated
    public static e b(Object obj) {
        e eVar = new e(f39632i);
        eVar.v(obj);
        return eVar;
    }

    @Deprecated
    public static e c() {
        return m();
    }

    @Deprecated
    public static e d(Object obj, float f10) {
        return n(obj, f10);
    }

    @Deprecated
    public static e e(String str) {
        return o(str);
    }

    @Deprecated
    public static e f() {
        return p();
    }

    @Deprecated
    public static e g(int i10) {
        return q(i10);
    }

    @Deprecated
    public static e h(Object obj) {
        return r(obj);
    }

    @Deprecated
    public static e i() {
        return s();
    }

    public static e k(int i10) {
        e eVar = new e(f39632i);
        eVar.u(i10);
        return eVar;
    }

    public static e l(Object obj) {
        e eVar = new e(f39632i);
        eVar.v(obj);
        return eVar;
    }

    public static e m() {
        return new e(f39635l);
    }

    public static e n(Object obj, float f10) {
        e eVar = new e(f39636m);
        eVar.f39641d = f10;
        return eVar;
    }

    public static e o(String str) {
        e eVar = new e(f39637n);
        eVar.f39643f = str;
        return eVar;
    }

    public static e p() {
        return new e(f39634k);
    }

    public static e q(int i10) {
        e eVar = new e();
        eVar.E(i10);
        return eVar;
    }

    public static e r(Object obj) {
        e eVar = new e();
        eVar.F(obj);
        return eVar;
    }

    public static e s() {
        return new e(f39633j);
    }

    public e A(Object obj) {
        if (obj == f39633j) {
            this.f39639b = -2;
        }
        return this;
    }

    public e B(Object obj, float f10) {
        this.f39641d = f10;
        return this;
    }

    public e C(String str) {
        this.f39643f = str;
        return this;
    }

    void D(int i10) {
        this.f39645h = false;
        this.f39644g = null;
        this.f39642e = i10;
    }

    public e E(int i10) {
        this.f39645h = true;
        if (i10 >= 0) {
            this.f39640c = i10;
        }
        return this;
    }

    public e F(Object obj) {
        this.f39644g = obj;
        this.f39645h = true;
        return this;
    }

    public void j(k kVar, androidx.constraintlayout.core.widgets.e eVar, int i10) {
        String str = this.f39643f;
        if (str != null) {
            eVar.o1(str);
        }
        int i11 = 2;
        if (i10 == 0) {
            if (this.f39645h) {
                eVar.E1(e.b.MATCH_CONSTRAINT);
                Object obj = this.f39644g;
                if (obj == f39633j) {
                    i11 = 1;
                } else if (obj != f39636m) {
                    i11 = 0;
                }
                eVar.F1(i11, this.f39639b, this.f39640c, this.f39641d);
                return;
            }
            int i12 = this.f39639b;
            if (i12 > 0) {
                eVar.Q1(i12);
            }
            int i13 = this.f39640c;
            if (i13 < Integer.MAX_VALUE) {
                eVar.N1(i13);
            }
            Object obj2 = this.f39644g;
            if (obj2 == f39633j) {
                eVar.E1(e.b.WRAP_CONTENT);
                return;
            }
            if (obj2 == f39635l) {
                eVar.E1(e.b.MATCH_PARENT);
                return;
            } else {
                if (obj2 == null) {
                    eVar.E1(e.b.FIXED);
                    eVar.d2(this.f39642e);
                    return;
                }
                return;
            }
        }
        if (this.f39645h) {
            eVar.Z1(e.b.MATCH_CONSTRAINT);
            Object obj3 = this.f39644g;
            if (obj3 == f39633j) {
                i11 = 1;
            } else if (obj3 != f39636m) {
                i11 = 0;
            }
            eVar.a2(i11, this.f39639b, this.f39640c, this.f39641d);
            return;
        }
        int i14 = this.f39639b;
        if (i14 > 0) {
            eVar.P1(i14);
        }
        int i15 = this.f39640c;
        if (i15 < Integer.MAX_VALUE) {
            eVar.M1(i15);
        }
        Object obj4 = this.f39644g;
        if (obj4 == f39633j) {
            eVar.Z1(e.b.WRAP_CONTENT);
            return;
        }
        if (obj4 == f39635l) {
            eVar.Z1(e.b.MATCH_PARENT);
        } else if (obj4 == null) {
            eVar.Z1(e.b.FIXED);
            eVar.z1(this.f39642e);
        }
    }

    public boolean t(int i10) {
        return this.f39644g == null && this.f39642e == i10;
    }

    public e u(int i10) {
        this.f39644g = null;
        this.f39642e = i10;
        return this;
    }

    public e v(Object obj) {
        this.f39644g = obj;
        if (obj instanceof Integer) {
            this.f39642e = ((Integer) obj).intValue();
            this.f39644g = null;
        }
        return this;
    }

    int w() {
        return this.f39642e;
    }

    public e x(int i10) {
        if (this.f39640c >= 0) {
            this.f39640c = i10;
        }
        return this;
    }

    public e y(Object obj) {
        Object obj2 = f39633j;
        if (obj == obj2 && this.f39645h) {
            this.f39644g = obj2;
            this.f39640c = Integer.MAX_VALUE;
        }
        return this;
    }

    public e z(int i10) {
        if (i10 >= 0) {
            this.f39639b = i10;
        }
        return this;
    }

    private e(Object obj) {
        this.f39638a = -2;
        this.f39639b = 0;
        this.f39640c = Integer.MAX_VALUE;
        this.f39641d = 1.0f;
        this.f39642e = 0;
        this.f39643f = null;
        this.f39645h = false;
        this.f39644g = obj;
    }
}