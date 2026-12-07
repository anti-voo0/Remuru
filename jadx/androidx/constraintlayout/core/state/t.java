package androidx.constraintlayout.core.state;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.constraintlayout.core.motion.utils.s;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes2.dex */
public class t implements androidx.constraintlayout.core.motion.utils.v {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    static final int D = 0;
    static final int E = 1;
    static final int F = 2;
    static final int G = 3;
    static final int H = 4;
    static final int I = 5;
    static final int J = 6;
    private static final int K = -1;
    private static final int L = -2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final boolean f39710z = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap<Integer, HashMap<String, a>> f39711h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, c> f39712i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.u f39713j = new androidx.constraintlayout.core.motion.utils.u();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39714k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f39715l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.d f39716m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f39717n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f39718o = 400;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f39719p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f39720q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final d f39721r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f39722s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f39723t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f39724u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f39725v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f39726w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f39727x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f39728y;

    /* JADX INFO: compiled from: Transition.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f39729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f39730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f39731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f39732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f39733e;

        a(String str, int i10, int i11, float f10, float f11) {
            this.f39730b = str;
            this.f39729a = i10;
            this.f39731c = i11;
            this.f39732d = f10;
            this.f39733e = f11;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    static class b {
        public static final int A = 6;
        public static final int D = 0;
        public static final int E = 1;
        public static final int F = 2;
        public static final int G = 3;
        public static final int H = 4;
        public static final int I = 5;
        public static final int J = 6;
        public static final int K = 7;
        public static final int M = 0;
        public static final int N = 1;
        public static final int P = 0;
        public static final int Q = 1;
        public static final int R = 2;
        public static final int S = 3;
        public static final int T = 4;
        public static final int U = 5;
        public static final int V = 6;
        public static final int W = 7;
        public static final int Y = 0;
        public static final int Z = 1;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public static final int f39734a0 = 2;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public static final int f39735b0 = 3;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f39738u = 0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f39739v = 1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f39740w = 2;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f39741x = 3;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f39742y = 4;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int f39743z = 5;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f39745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.constraintlayout.core.motion.utils.r f39746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f39747d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f39748e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f39749f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f39750g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f39751h = 1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f39752i = 10.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f39753j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f39754k = 4.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f39755l = 1.2f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f39756m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f39757n = 1.0f;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private float f39758o = 400.0f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private float f39759p = 10.0f;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f39760q = 0.01f;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f39761r = 0.0f;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f39762s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f39763t;
        public static final String[] B = {"top", "left", "right", "bottom", "middle", "start", "end"};
        private static final float[][] C = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
        public static final String[] L = {"up", "down", "left", "right", "start", "end", "clockwise", "anticlockwise"};
        public static final String[] O = {"velocity", "spring"};
        public static final String[] X = {"autocomplete", "toStart", "toEnd", "stop", "decelerate", "decelerateComplete", "neverCompleteStart", "neverCompleteEnd"};

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public static final String[] f39736c0 = {"overshoot", "bounceStart", "bounceEnd", "bounceBoth"};

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        private static final float[][] f39737d0 = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

        b() {
        }

        void a(float f10, float f11, long j10, float f12) {
            androidx.constraintlayout.core.motion.utils.p pVar;
            androidx.constraintlayout.core.motion.utils.s sVar;
            s.a aVar;
            this.f39763t = j10;
            float fAbs = Math.abs(f11);
            float f13 = this.f39754k;
            if (fAbs > f13) {
                f11 = Math.signum(f11) * f13;
            }
            float f14 = f11;
            float fB = b(f10, f14, f12);
            this.f39761r = fB;
            if (fB == f10) {
                this.f39746c = null;
                return;
            }
            if (this.f39756m == 4 && this.f39753j == 0) {
                androidx.constraintlayout.core.motion.utils.r rVar = this.f39746c;
                if (rVar instanceof s.a) {
                    aVar = (s.a) rVar;
                } else {
                    aVar = new s.a();
                    this.f39746c = aVar;
                }
                aVar.b(f10, this.f39761r, f14);
                return;
            }
            if (this.f39753j == 0) {
                androidx.constraintlayout.core.motion.utils.r rVar2 = this.f39746c;
                if (rVar2 instanceof androidx.constraintlayout.core.motion.utils.s) {
                    sVar = (androidx.constraintlayout.core.motion.utils.s) rVar2;
                } else {
                    sVar = new androidx.constraintlayout.core.motion.utils.s();
                    this.f39746c = sVar;
                }
                sVar.c(f10, this.f39761r, f14, f12, this.f39755l, this.f39754k);
                return;
            }
            androidx.constraintlayout.core.motion.utils.r rVar3 = this.f39746c;
            if (rVar3 instanceof androidx.constraintlayout.core.motion.utils.p) {
                pVar = (androidx.constraintlayout.core.motion.utils.p) rVar3;
            } else {
                pVar = new androidx.constraintlayout.core.motion.utils.p();
                this.f39746c = pVar;
            }
            pVar.e(f10, this.f39761r, f14, this.f39757n, this.f39758o, this.f39759p, this.f39760q, this.f39762s);
        }

        float b(float f10, float f11, float f12) {
            float fAbs = (((Math.abs(f11) * 0.5f) * f11) / this.f39755l) + f10;
            switch (this.f39756m) {
                case 1:
                    return f10 >= 1.0f ? 1.0f : 0.0f;
                case 2:
                    return f10 <= 0.0f ? 0.0f : 1.0f;
                case 3:
                    return Float.NaN;
                case 4:
                    return Math.max(0.0f, Math.min(1.0f, fAbs));
                case 5:
                    return (fAbs <= 0.2f || fAbs >= 0.8f) ? fAbs > 0.5f ? 1.0f : 0.0f : fAbs;
                case 6:
                    return 1.0f;
                default:
                    if (fAbs > 0.5d) {
                        return 1.0f;
                    }
                case 7:
                    return 0.0f;
            }
        }

        float[] c() {
            return f39737d0[this.f39750g];
        }

        float d() {
            return this.f39751h;
        }

        float[] e() {
            return C[this.f39745b];
        }

        public float f(long j10) {
            return this.f39746c.y() ? this.f39761r : this.f39746c.getInterpolation((j10 - this.f39763t) * 1.0E-9f);
        }

        public boolean g(float f10) {
            androidx.constraintlayout.core.motion.utils.r rVar;
            return (this.f39756m == 3 || (rVar = this.f39746c) == null || rVar.y()) ? false : true;
        }

        public void h() {
            if (this.f39753j == 0) {
                System.out.println("velocity = " + this.f39746c.a());
                System.out.println("mMaxAcceleration = " + this.f39755l);
                System.out.println("mMaxVelocity = " + this.f39754k);
                return;
            }
            System.out.println("mSpringMass          = " + this.f39757n);
            System.out.println("mSpringStiffness     = " + this.f39758o);
            System.out.println("mSpringDamping       = " + this.f39759p);
            System.out.println("mSpringStopThreshold = " + this.f39760q);
            System.out.println("mSpringBoundary      = " + this.f39762s);
        }

        void i(String str) {
            this.f39744a = str;
        }

        void j(int i10) {
            this.f39745b = i10;
        }

        void k(int i10) {
            this.f39753j = i10;
        }

        void l(int i10) {
            this.f39750g = i10;
            this.f39749f = i10 < 2;
        }

        void m(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39751h = f10;
        }

        void n(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39752i = f10;
        }

        void o(String str) {
            this.f39748e = str;
        }

        void p(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39755l = f10;
        }

        void q(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39754k = f10;
        }

        void r(int i10) {
            this.f39756m = i10;
        }

        void s(String str) {
            this.f39747d = str;
        }

        void t(int i10) {
            this.f39762s = i10;
        }

        void u(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39759p = f10;
        }

        void v(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39757n = f10;
        }

        void w(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39758o = f10;
        }

        void x(float f10) {
            if (Float.isNaN(f10)) {
                return;
            }
            this.f39760q = f10;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public static class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.core.motion.c f39767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f39768e = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        androidx.constraintlayout.core.motion.utils.g f39772i = new androidx.constraintlayout.core.motion.utils.g();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f39773j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f39774k = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        v f39764a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        v f39765b = new v();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v f39766c = new v();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.constraintlayout.core.motion.f f39769f = new androidx.constraintlayout.core.motion.f(this.f39764a);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        androidx.constraintlayout.core.motion.f f39770g = new androidx.constraintlayout.core.motion.f(this.f39765b);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        androidx.constraintlayout.core.motion.f f39771h = new androidx.constraintlayout.core.motion.f(this.f39766c);

        public c() {
            androidx.constraintlayout.core.motion.c cVar = new androidx.constraintlayout.core.motion.c(this.f39769f);
            this.f39767d = cVar;
            cVar.d0(this.f39769f);
            this.f39767d.Y(this.f39770g);
        }

        public v a(int i10) {
            return i10 == 0 ? this.f39764a : i10 == 1 ? this.f39765b : this.f39766c;
        }

        String b() {
            return this.f39767d.p();
        }

        public void c(int i10, int i11, float f10, t tVar) {
            this.f39773j = i11;
            this.f39774k = i10;
            if (this.f39768e) {
                this.f39767d.h0(i10, i11, 1.0f, System.nanoTime());
                this.f39768e = false;
            }
            v.p(i10, i11, this.f39766c, this.f39764a, this.f39765b, tVar, f10);
            this.f39766c.f39792q = f10;
            this.f39767d.R(this.f39771h, f10, System.nanoTime(), this.f39772i);
        }

        public void d(androidx.constraintlayout.core.motion.utils.u uVar) {
            androidx.constraintlayout.core.motion.key.c cVar = new androidx.constraintlayout.core.motion.key.c();
            uVar.g(cVar);
            this.f39767d.f(cVar);
        }

        public void e(androidx.constraintlayout.core.motion.utils.u uVar, androidx.constraintlayout.core.motion.b[] bVarArr) {
            androidx.constraintlayout.core.motion.key.c cVar = new androidx.constraintlayout.core.motion.key.c();
            uVar.g(cVar);
            if (bVarArr != null) {
                for (int i10 = 0; i10 < bVarArr.length; i10++) {
                    cVar.f39054l.put(bVarArr[i10].k(), bVarArr[i10]);
                }
            }
            this.f39767d.f(cVar);
        }

        public void f(androidx.constraintlayout.core.motion.utils.u uVar) {
            androidx.constraintlayout.core.motion.key.d dVar = new androidx.constraintlayout.core.motion.key.d();
            uVar.g(dVar);
            this.f39767d.f(dVar);
        }

        public void g(androidx.constraintlayout.core.motion.utils.u uVar) {
            androidx.constraintlayout.core.motion.key.e eVar = new androidx.constraintlayout.core.motion.key.e();
            uVar.g(eVar);
            this.f39767d.f(eVar);
        }

        public void h(c cVar) {
            this.f39767d.j0(cVar.f39767d);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void i(androidx.constraintlayout.core.widgets.e eVar, int i10) {
            if (i10 == 0) {
                this.f39764a.F(eVar);
                androidx.constraintlayout.core.motion.f fVar = this.f39769f;
                fVar.c0(fVar);
                this.f39767d.d0(this.f39769f);
                this.f39768e = true;
            } else if (i10 == 1) {
                this.f39765b.F(eVar);
                this.f39767d.Y(this.f39770g);
                this.f39768e = true;
            }
            this.f39774k = -1;
        }
    }

    public t(@o0 d dVar) {
        this.f39721r = dVar;
    }

    public static g L(int i10, final String str) {
        switch (i10) {
            case -1:
                return new g() { // from class: androidx.constraintlayout.core.state.l
                    @Override // androidx.constraintlayout.core.state.g
                    public final float getInterpolation(float f10) {
                        return t.i(str, f10);
                    }
                };
            case 0:
                return new m();
            case 1:
                return new n();
            case 2:
                return new o();
            case 3:
                return new p();
            case 4:
                return new s();
            case 5:
                return new r();
            case 6:
                return new q();
            default:
                return null;
        }
    }

    private c T(String str) {
        return this.f39712i.get(str);
    }

    public static /* synthetic */ float f(float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c("standard").a(f10);
    }

    public static /* synthetic */ float g(float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c("spline(0.0, 0.2, 0.4, 0.6, 0.8 ,1.0, 0.8, 1.0, 0.9, 1.0)").a(f10);
    }

    public static /* synthetic */ float h(float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c("anticipate").a(f10);
    }

    public static /* synthetic */ float i(String str, float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c(str).a(f10);
    }

    public static /* synthetic */ float j(float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c("linear").a(f10);
    }

    public static /* synthetic */ float k(float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c("decelerate").a(f10);
    }

    public static /* synthetic */ float l(float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c("overshoot").a(f10);
    }

    public static /* synthetic */ float m(float f10) {
        return (float) androidx.constraintlayout.core.motion.utils.d.c("accelerate").a(f10);
    }

    private void v(float f10) {
        this.f39726w = (int) (((this.f39724u - r0) * f10) + this.f39722s + 0.5f);
        this.f39727x = (int) (((this.f39725v - r0) * f10) + this.f39723t + 0.5f);
    }

    public void A(v vVar, float[] fArr, float[] fArr2, float[] fArr3) {
        a aVar;
        int i10 = 0;
        for (int i11 = 0; i11 <= 100; i11++) {
            HashMap<String, a> map = this.f39711h.get(Integer.valueOf(i11));
            if (map != null && (aVar = map.get(vVar.f39776a.f40023o)) != null) {
                fArr[i10] = aVar.f39732d;
                fArr2[i10] = aVar.f39733e;
                fArr3[i10] = aVar.f39729a;
                i10++;
            }
        }
    }

    public a B(String str, int i10) {
        a aVar;
        while (i10 <= 100) {
            HashMap<String, a> map = this.f39711h.get(Integer.valueOf(i10));
            if (map != null && (aVar = map.get(str)) != null) {
                return aVar;
            }
            i10++;
        }
        return null;
    }

    public a C(String str, int i10) {
        a aVar;
        while (i10 >= 0) {
            HashMap<String, a> map = this.f39711h.get(Integer.valueOf(i10));
            if (map != null && (aVar = map.get(str)) != null) {
                return aVar;
            }
            i10--;
        }
        return null;
    }

    public int D() {
        return this.f39717n;
    }

    public v E(androidx.constraintlayout.core.widgets.e eVar) {
        return U(eVar.f40023o, null, 1).f39765b;
    }

    public v F(String str) {
        c cVar = this.f39712i.get(str);
        if (cVar == null) {
            return null;
        }
        return cVar.f39765b;
    }

    public v G(androidx.constraintlayout.core.widgets.e eVar) {
        return U(eVar.f40023o, null, 2).f39766c;
    }

    public v H(String str) {
        c cVar = this.f39712i.get(str);
        if (cVar == null) {
            return null;
        }
        return cVar.f39766c;
    }

    public int I() {
        return this.f39727x;
    }

    public int J() {
        return this.f39726w;
    }

    public g K() {
        return L(this.f39714k, this.f39715l);
    }

    public int M(String str, float[] fArr, int[] iArr, int[] iArr2) {
        return this.f39712i.get(str).f39767d.j(fArr, iArr, iArr2);
    }

    public androidx.constraintlayout.core.motion.c N(String str) {
        return U(str, null, 0).f39767d;
    }

    public int O(v vVar) {
        int i10 = 0;
        for (int i11 = 0; i11 <= 100; i11++) {
            HashMap<String, a> map = this.f39711h.get(Integer.valueOf(i11));
            if (map != null && map.get(vVar.f39776a.f40023o) != null) {
                i10++;
            }
        }
        return i10;
    }

    public float[] P(String str) {
        c cVar = this.f39712i.get(str);
        float[] fArr = new float[w.f117690k2];
        cVar.f39767d.k(fArr, 62);
        return fArr;
    }

    public v Q(androidx.constraintlayout.core.widgets.e eVar) {
        return U(eVar.f40023o, null, 0).f39764a;
    }

    public v R(String str) {
        c cVar = this.f39712i.get(str);
        if (cVar == null) {
            return null;
        }
        return cVar.f39764a;
    }

    public float S(long j10) {
        b bVar = this.f39720q;
        if (bVar != null) {
            return bVar.f(j10);
        }
        return 0.0f;
    }

    public c U(String str, androidx.constraintlayout.core.widgets.e eVar, int i10) {
        c cVar = this.f39712i.get(str);
        if (cVar == null) {
            cVar = new c();
            this.f39713j.g(cVar.f39767d);
            cVar.f39769f.c0(cVar.f39767d);
            this.f39712i.put(str, cVar);
            if (eVar != null) {
                cVar.i(eVar, i10);
            }
        }
        return cVar;
    }

    public boolean V() {
        return this.f39720q != null;
    }

    public boolean W() {
        return this.f39711h.size() > 0;
    }

    public void X(int i10, int i11, float f10) {
        if (this.f39728y) {
            v(f10);
        }
        androidx.constraintlayout.core.motion.utils.d dVar = this.f39716m;
        if (dVar != null) {
            f10 = (float) dVar.a(f10);
        }
        Iterator<String> it = this.f39712i.keySet().iterator();
        while (it.hasNext()) {
            this.f39712i.get(it.next()).c(i10, i11, f10, this);
        }
    }

    public boolean Y() {
        return this.f39712i.isEmpty();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean Z(float f10, float f11) {
        b bVar = this.f39720q;
        if (bVar != null) {
            String str = bVar.f39748e;
            if (str == null) {
                return true;
            }
            c cVar = this.f39712i.get(str);
            if (cVar == null) {
                System.err.println("mLimitBoundsTo target is null");
                return false;
            }
            v vVarA = cVar.a(2);
            if (f10 >= vVarA.f39777b && f10 < vVarA.f39779d && f11 >= vVarA.f39778c && f11 < vVarA.f39780e) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public int a(String str) {
        return 0;
    }

    public boolean a0(float f10) {
        return this.f39720q.g(f10);
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean b(int i10, int i11) {
        return false;
    }

    void b0() {
        this.f39720q = null;
        this.f39713j.h();
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean c(int i10, float f10) {
        if (i10 != 706) {
            return false;
        }
        this.f39719p = f10;
        return false;
    }

    public void c0(float f10, long j10, float f11, float f12) {
        b bVar = this.f39720q;
        if (bVar != null) {
            c cVar = this.f39712i.get(bVar.f39744a);
            float[] fArr = new float[2];
            float[] fArrC = this.f39720q.c();
            float[] fArrE = this.f39720q.e();
            cVar.f39767d.u(f10, fArrE[0], fArrE[1], fArr);
            if (Math.abs((fArrC[1] * fArr[1]) + (fArrC[0] * fArr[0])) < 0.01d) {
                fArr[0] = 0.01f;
                fArr[1] = 0.01f;
            }
            this.f39720q.a(f10, (fArrC[0] != 0.0f ? f11 / fArr[0] : f12 / fArr[1]) * this.f39720q.d(), j10, this.f39718o * 0.001f);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean d(int i10, boolean z10) {
        return false;
    }

    public void d0(androidx.constraintlayout.core.motion.utils.u uVar) {
        uVar.f(this.f39713j);
        uVar.g(this);
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean e(int i10, String str) {
        if (i10 != 705) {
            return false;
        }
        this.f39715l = str;
        this.f39716m = androidx.constraintlayout.core.motion.utils.d.c(str);
        return false;
    }

    public void e0(androidx.constraintlayout.core.widgets.f fVar, int i10) {
        e.b[] bVarArr = fVar.f39998b0;
        e.b bVar = bVarArr[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        boolean z10 = bVar == bVar2;
        this.f39728y = z10;
        this.f39728y = z10 | (bVarArr[1] == bVar2);
        if (i10 == 0) {
            int iM0 = fVar.m0();
            this.f39722s = iM0;
            this.f39726w = iM0;
            int iD = fVar.D();
            this.f39723t = iD;
            this.f39727x = iD;
        } else {
            this.f39724u = fVar.m0();
            this.f39725v = fVar.D();
        }
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = fVar.m2();
        int size = arrayListM2.size();
        c[] cVarArr = new c[size];
        for (int i11 = 0; i11 < size; i11++) {
            androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i11);
            c cVarU = U(eVar.f40023o, null, i10);
            cVarArr[i11] = cVarU;
            cVarU.i(eVar, i10);
            String strB = cVarU.b();
            if (strB != null) {
                cVarU.h(U(strB, null, i10));
            }
        }
        u();
    }

    public void n(int i10, String str, String str2, int i11) {
        U(str, null, i10).a(i10).c(str2, i11);
    }

    public void o(int i10, String str, String str2, float f10) {
        U(str, null, i10).a(i10).d(str2, f10);
    }

    public void p(String str, androidx.constraintlayout.core.motion.utils.u uVar) {
        U(str, null, 0).d(uVar);
    }

    public void q(String str, androidx.constraintlayout.core.motion.utils.u uVar, androidx.constraintlayout.core.motion.b[] bVarArr) {
        U(str, null, 0).e(uVar, bVarArr);
    }

    public void r(String str, androidx.constraintlayout.core.motion.utils.u uVar) {
        U(str, null, 0).f(uVar);
    }

    public void s(String str, int i10, int i11, float f10, float f11) {
        androidx.constraintlayout.core.motion.utils.u uVar = new androidx.constraintlayout.core.motion.utils.u();
        uVar.b(v.g.f39488r, 2);
        uVar.b(100, i10);
        uVar.a(v.g.f39484n, f10);
        uVar.a(507, f11);
        U(str, null, 0).g(uVar);
        a aVar = new a(str, i10, i11, f10, f11);
        HashMap<String, a> map = this.f39711h.get(Integer.valueOf(i10));
        if (map == null) {
            map = new HashMap<>();
            this.f39711h.put(Integer.valueOf(i10), map);
        }
        map.put(str, aVar);
    }

    public void t(String str, androidx.constraintlayout.core.motion.utils.u uVar) {
        U(str, null, 0).g(uVar);
    }

    public void u() {
        float fMin;
        float fMax;
        float f10 = this.f39719p;
        if (f10 == 0.0f) {
            return;
        }
        boolean z10 = ((double) f10) < 0.0d;
        float fAbs = Math.abs(f10);
        Iterator<String> it = this.f39712i.keySet().iterator();
        do {
            fMin = Float.MAX_VALUE;
            fMax = -3.4028235E38f;
            if (!it.hasNext()) {
                Iterator<String> it2 = this.f39712i.keySet().iterator();
                while (it2.hasNext()) {
                    androidx.constraintlayout.core.motion.c cVar = this.f39712i.get(it2.next()).f39767d;
                    float fZ = cVar.z() + cVar.y();
                    fMin = Math.min(fMin, fZ);
                    fMax = Math.max(fMax, fZ);
                }
                Iterator<String> it3 = this.f39712i.keySet().iterator();
                while (it3.hasNext()) {
                    androidx.constraintlayout.core.motion.c cVar2 = this.f39712i.get(it3.next()).f39767d;
                    float fZ2 = cVar2.z() + cVar2.y();
                    float f11 = fMax - fMin;
                    float f12 = fAbs - (((fZ2 - fMin) * fAbs) / f11);
                    if (z10) {
                        f12 = fAbs - (((fMax - fZ2) / f11) * fAbs);
                    }
                    cVar2.c0(1.0f / (1.0f - fAbs));
                    cVar2.b0(f12);
                }
                return;
            }
        } while (Float.isNaN(this.f39712i.get(it.next()).f39767d.F()));
        Iterator<String> it4 = this.f39712i.keySet().iterator();
        while (it4.hasNext()) {
            float F2 = this.f39712i.get(it4.next()).f39767d.F();
            if (!Float.isNaN(F2)) {
                fMin = Math.min(fMin, F2);
                fMax = Math.max(fMax, F2);
            }
        }
        Iterator<String> it5 = this.f39712i.keySet().iterator();
        while (it5.hasNext()) {
            androidx.constraintlayout.core.motion.c cVar3 = this.f39712i.get(it5.next()).f39767d;
            float F3 = cVar3.F();
            if (!Float.isNaN(F3)) {
                float f13 = 1.0f / (1.0f - fAbs);
                float f14 = fMax - fMin;
                float f15 = fAbs - (((F3 - fMin) * fAbs) / f14);
                if (z10) {
                    f15 = fAbs - (((fMax - F3) / f14) * fAbs);
                }
                cVar3.c0(f13);
                cVar3.b0(f15);
            }
        }
    }

    public void w() {
        this.f39712i.clear();
    }

    public boolean x(String str) {
        return this.f39712i.containsKey(str);
    }

    b y() {
        b bVar = new b();
        this.f39720q = bVar;
        return bVar;
    }

    public float z(float f10, int i10, int i11, float f11, float f12) {
        float fAbs;
        float f13;
        Iterator<c> it = this.f39712i.values().iterator();
        c next = it.hasNext() ? it.next() : null;
        b bVar = this.f39720q;
        if (bVar == null || next == null) {
            if (next != null) {
                return (-f12) / next.f39773j;
            }
            return 1.0f;
        }
        String str = bVar.f39744a;
        if (str == null) {
            float[] fArrC = bVar.c();
            float f14 = next.f39773j;
            float f15 = fArrC[0];
            return ((f15 != 0.0f ? Math.abs(f15) * f11 : Math.abs(fArrC[1]) * f12) / f14) * this.f39720q.d();
        }
        c cVar = this.f39712i.get(str);
        float[] fArrC2 = this.f39720q.c();
        float[] fArrE = this.f39720q.e();
        float[] fArr = new float[2];
        cVar.c(i10, i11, f10, this);
        cVar.f39767d.u(f10, fArrE[0], fArrE[1], fArr);
        float f16 = fArrC2[0];
        if (f16 != 0.0f) {
            fAbs = Math.abs(f16) * f11;
            f13 = fArr[0];
        } else {
            fAbs = Math.abs(fArrC2[1]) * f12;
            f13 = fArr[1];
        }
        return (fAbs / f13) * this.f39720q.d();
    }
}