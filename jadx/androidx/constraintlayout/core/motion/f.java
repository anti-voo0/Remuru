package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.v;
import java.util.Set;

/* JADX INFO: compiled from: MotionWidget.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements v {
    public static final int A = 0;
    public static final int B = 0;
    public static final int C = -1;
    public static final int D = -1;
    public static final int E = -2;
    public static final int F = Integer.MIN_VALUE;
    public static final int G = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f38986m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f38987n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f38988o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f38989p = -2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f38990q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f38991r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f38992s = -3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f38993t = -4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f38994u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f38995v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f38996w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f38997x = 3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f38998y = 4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f38999z = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.constraintlayout.core.state.v f39000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f39001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b f39002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f39003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f39004l;

    /* JADX INFO: compiled from: MotionWidget.java */
    public static class a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f39005n = -2;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f39006o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f39007p = -3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f39008a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39009b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f39010c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39011d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39012e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f39013f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f39014g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f39015h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f39016i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f39017j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f39018k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f39019l = -3;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f39020m = -1;
    }

    /* JADX INFO: compiled from: MotionWidget.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39021a = 4;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39022b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f39023c = 1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f39024d = Float.NaN;
    }

    public f() {
        this.f39000h = new androidx.constraintlayout.core.state.v();
        this.f39001i = new a();
        this.f39002j = new b();
    }

    public float A(int i10) {
        switch (i10) {
            case 303:
                return this.f39000h.f39791p;
            case 304:
                return this.f39000h.f39786k;
            case 305:
                return this.f39000h.f39787l;
            case 306:
                return this.f39000h.f39788m;
            case 307:
            default:
                return Float.NaN;
            case 308:
                return this.f39000h.f39783h;
            case 309:
                return this.f39000h.f39784i;
            case 310:
                return this.f39000h.f39785j;
            case 311:
                return this.f39000h.f39789n;
            case 312:
                return this.f39000h.f39790o;
            case 313:
                return this.f39000h.f39781f;
            case 314:
                return this.f39000h.f39782g;
            case 315:
                return this.f39003k;
            case v.a.f39364q /* 316 */:
                return this.f39004l;
        }
    }

    public int B() {
        return this.f39002j.f39021a;
    }

    public androidx.constraintlayout.core.state.v C() {
        return this.f39000h;
    }

    public int D() {
        androidx.constraintlayout.core.state.v vVar = this.f39000h;
        return vVar.f39779d - vVar.f39777b;
    }

    public int E() {
        return this.f39000h.f39777b;
    }

    public int F() {
        return this.f39000h.f39778c;
    }

    public void G(int i10, int i11, int i12, int i13) {
        H(i10, i11, i12, i13);
    }

    public void H(int i10, int i11, int i12, int i13) {
        if (this.f39000h == null) {
            this.f39000h = new androidx.constraintlayout.core.state.v((androidx.constraintlayout.core.widgets.e) null);
        }
        androidx.constraintlayout.core.state.v vVar = this.f39000h;
        vVar.f39778c = i11;
        vVar.f39777b = i10;
        vVar.f39779d = i12;
        vVar.f39780e = i13;
    }

    public void I(String str, int i10, float f10) {
        this.f39000h.x(str, i10, f10);
    }

    public void J(String str, int i10, int i11) {
        this.f39000h.y(str, i10, i11);
    }

    public void K(String str, int i10, String str2) {
        this.f39000h.z(str, i10, str2);
    }

    public void L(String str, int i10, boolean z10) {
        this.f39000h.A(str, i10, z10);
    }

    public void M(androidx.constraintlayout.core.motion.a aVar, float[] fArr) {
        this.f39000h.x(aVar.f38878b, v.b.f39384k, fArr[0]);
    }

    public void N(float f10) {
        this.f39000h.f39781f = f10;
    }

    public void O(float f10) {
        this.f39000h.f39782g = f10;
    }

    public void P(float f10) {
        this.f39000h.f39783h = f10;
    }

    public void Q(float f10) {
        this.f39000h.f39784i = f10;
    }

    public void R(float f10) {
        this.f39000h.f39785j = f10;
    }

    public void S(float f10) {
        this.f39000h.f39789n = f10;
    }

    public void T(float f10) {
        this.f39000h.f39790o = f10;
    }

    public void U(float f10) {
        this.f39000h.f39786k = f10;
    }

    public void V(float f10) {
        this.f39000h.f39787l = f10;
    }

    public void W(float f10) {
        this.f39000h.f39788m = f10;
    }

    public boolean X(int i10, float f10) {
        switch (i10) {
            case 303:
                this.f39000h.f39791p = f10;
                return true;
            case 304:
                this.f39000h.f39786k = f10;
                return true;
            case 305:
                this.f39000h.f39787l = f10;
                return true;
            case 306:
                this.f39000h.f39788m = f10;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.f39000h.f39783h = f10;
                return true;
            case 309:
                this.f39000h.f39784i = f10;
                return true;
            case 310:
                this.f39000h.f39785j = f10;
                return true;
            case 311:
                this.f39000h.f39789n = f10;
                return true;
            case 312:
                this.f39000h.f39790o = f10;
                return true;
            case 313:
                this.f39000h.f39781f = f10;
                return true;
            case 314:
                this.f39000h.f39782g = f10;
                return true;
            case 315:
                this.f39003k = f10;
                return true;
            case v.a.f39364q /* 316 */:
                this.f39004l = f10;
                return true;
        }
    }

    public boolean Y(int i10, float f10) {
        switch (i10) {
            case 600:
                this.f39001i.f39013f = f10;
                return true;
            case 601:
                this.f39001i.f39015h = f10;
                return true;
            case v.e.f39439r /* 602 */:
                this.f39001i.f39016i = f10;
                return true;
            default:
                return false;
        }
    }

    public boolean Z(int i10, int i11) {
        switch (i10) {
            case v.e.f39443v /* 606 */:
                this.f39001i.f39009b = i11;
                return true;
            case v.e.f39444w /* 607 */:
                this.f39001i.f39011d = i11;
                return true;
            case v.e.f39445x /* 608 */:
                this.f39001i.f39012e = i11;
                return true;
            case v.e.f39446y /* 609 */:
                this.f39001i.f39014g = i11;
                return true;
            case v.e.f39447z /* 610 */:
                this.f39001i.f39017j = i11;
                return true;
            case v.e.A /* 611 */:
                this.f39001i.f39019l = i11;
                return true;
            case v.e.B /* 612 */:
                this.f39001i.f39020m = i11;
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public int a(String str) {
        int iA = v.a.a(str);
        return iA != -1 ? iA : v.e.a(str);
    }

    public boolean a0(int i10, String str) {
        if (i10 == 603) {
            this.f39001i.f39010c = str;
            return true;
        }
        if (i10 != 604) {
            return false;
        }
        this.f39001i.f39018k = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean b(int i10, int i11) {
        if (X(i10, i11)) {
            return true;
        }
        return Z(i10, i11);
    }

    public void b0(int i10) {
        this.f39002j.f39021a = i10;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean c(int i10, float f10) {
        if (X(i10, f10)) {
            return true;
        }
        return Y(i10, f10);
    }

    public void c0(v vVar) {
        if (this.f39000h.m() != null) {
            this.f39000h.m().g(vVar);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean d(int i10, boolean z10) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean e(int i10, String str) {
        if (i10 != 605) {
            return a0(i10, str);
        }
        this.f39001i.f39008a = str;
        return true;
    }

    public f f(int i10) {
        return null;
    }

    public float g() {
        return this.f39000h.f39791p;
    }

    public int h() {
        return this.f39000h.f39780e;
    }

    public androidx.constraintlayout.core.motion.b i(String str) {
        return this.f39000h.h(str);
    }

    public Set<String> j() {
        return this.f39000h.i();
    }

    public int k() {
        androidx.constraintlayout.core.state.v vVar = this.f39000h;
        return vVar.f39780e - vVar.f39778c;
    }

    public int l() {
        return this.f39000h.f39777b;
    }

    public String m() {
        return this.f39000h.l();
    }

    public f n() {
        return null;
    }

    public float o() {
        return this.f39000h.f39781f;
    }

    public float p() {
        return this.f39000h.f39782g;
    }

    public int q() {
        return this.f39000h.f39779d;
    }

    public float r() {
        return this.f39000h.f39783h;
    }

    public float s() {
        return this.f39000h.f39784i;
    }

    public float t() {
        return this.f39000h.f39785j;
    }

    public String toString() {
        return this.f39000h.f39777b + ", " + this.f39000h.f39778c + ", " + this.f39000h.f39779d + ", " + this.f39000h.f39780e;
    }

    public float u() {
        return this.f39000h.f39789n;
    }

    public float v() {
        return this.f39000h.f39790o;
    }

    public int w() {
        return this.f39000h.f39778c;
    }

    public float x() {
        return this.f39000h.f39786k;
    }

    public float y() {
        return this.f39000h.f39787l;
    }

    public float z() {
        return this.f39000h.f39788m;
    }

    public f(androidx.constraintlayout.core.state.v vVar) {
        new androidx.constraintlayout.core.state.v();
        this.f39001i = new a();
        this.f39002j = new b();
        this.f39000h = vVar;
    }
}