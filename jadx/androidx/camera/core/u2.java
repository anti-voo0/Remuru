package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.annotation.c1;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.z2;
import androidx.camera.core.internal.n;
import androidx.camera.core.processing.v0;
import androidx.camera.core.resolutionselector.c;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Preview.java */
/* JADX INFO: loaded from: classes.dex */
public final class u2 extends t3 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private c f5688q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.o0
    private Executor f5689r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    z2.b f5690s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private DeferrableSurface f5691t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.processing.n0 f5692u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.m1
    r3 f5693v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.processing.v0 f5694w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    private z2.c f5695x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f5687z = "Preview";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final b f5686y = new b();
    private static final Executor A = androidx.camera.core.impl.utils.executor.c.f();

    /* JADX INFO: compiled from: Preview.java */
    public static final class a implements s3.a<u2, androidx.camera.core.impl.p2, a>, u1.a<a>, t1.a<a>, n.a<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.h2 f5696a;

        public a() {
            this(androidx.camera.core.impl.h2.s0());
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        static a y(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
            return new a(androidx.camera.core.impl.h2.t0(w0Var));
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public static a z(@androidx.annotation.o0 androidx.camera.core.impl.p2 p2Var) {
            return new a(androidx.camera.core.impl.h2.t0(p2Var));
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.p2 u() {
            return new androidx.camera.core.impl.p2(androidx.camera.core.impl.m2.r0(this.f5696a));
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a B(@androidx.annotation.o0 Executor executor) {
            this.f5696a.U(androidx.camera.core.internal.n.L, executor);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a C(@androidx.annotation.o0 u0.b bVar) {
            this.f5696a.U(androidx.camera.core.impl.s3.A, bVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a D(@androidx.annotation.o0 t3.b bVar) {
            this.f5696a.U(androidx.camera.core.impl.s3.F, bVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a E(@androidx.annotation.o0 List<Size> list) {
            this.f5696a.U(androidx.camera.core.impl.u1.f4698w, list);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a F(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
            this.f5696a.U(androidx.camera.core.impl.s3.f4658y, u0Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a G(@androidx.annotation.o0 Size size) {
            this.f5696a.U(androidx.camera.core.impl.u1.f4694s, size);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a H(@androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var) {
            this.f5696a.U(androidx.camera.core.impl.s3.f4657x, z2Var);
            return this;
        }

        @androidx.annotation.o0
        public a I(@androidx.annotation.o0 m0 m0Var) {
            this.f5696a.U(androidx.camera.core.impl.t1.f4662k, m0Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a J(boolean z10) {
            this.f5696a.U(androidx.camera.core.impl.s3.E, Boolean.valueOf(z10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a K(@androidx.annotation.o0 Size size) {
            this.f5696a.U(androidx.camera.core.impl.u1.f4695t, size);
            return this;
        }

        @r0
        @androidx.annotation.o0
        public a L(int i10) {
            if (Build.VERSION.SDK_INT >= 33) {
                this.f5696a.U(androidx.camera.core.impl.u1.f4692q, Integer.valueOf(i10));
            }
            return this;
        }

        @androidx.annotation.o0
        public a M(boolean z10) {
            this.f5696a.U(androidx.camera.core.impl.s3.G, Integer.valueOf(z10 ? 2 : 1));
            return this;
        }

        @androidx.annotation.o0
        public a N(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar) {
            this.f5696a.U(androidx.camera.core.impl.u1.f4697v, cVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a O(@androidx.annotation.o0 z2.e eVar) {
            this.f5696a.U(androidx.camera.core.impl.s3.f4659z, eVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a P(@androidx.annotation.o0 List<Pair<Integer, Size[]>> list) {
            this.f5696a.U(androidx.camera.core.impl.u1.f4696u, list);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a Q(int i10) {
            this.f5696a.U(androidx.camera.core.impl.s3.B, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.o0
        @Deprecated
        public a R(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            this.f5696a.U(androidx.camera.core.impl.u1.f4689n, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a S(@androidx.annotation.o0 Class<u2> cls) {
            Object objC;
            this.f5696a.U(androidx.camera.core.internal.m.K, cls);
            androidx.camera.core.impl.h2 h2Var = this.f5696a;
            w0.a<String> aVar = androidx.camera.core.internal.m.J;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            if (objC == null) {
                U(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @androidx.annotation.o0
        public a T(@androidx.annotation.o0 Range<Integer> range) {
            this.f5696a.U(androidx.camera.core.impl.s3.C, range);
            return this;
        }

        @androidx.annotation.o0
        public a U(@androidx.annotation.o0 String str) {
            this.f5696a.U(androidx.camera.core.internal.m.J, str);
            return this;
        }

        @androidx.annotation.o0
        @Deprecated
        public a V(@androidx.annotation.o0 Size size) {
            this.f5696a.U(androidx.camera.core.impl.u1.f4693r, size);
            return this;
        }

        @androidx.annotation.o0
        public a W(int i10) {
            this.f5696a.U(androidx.camera.core.impl.u1.f4690o, Integer.valueOf(i10));
            this.f5696a.U(androidx.camera.core.impl.u1.f4691p, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a X(boolean z10) {
            this.f5696a.U(androidx.camera.core.impl.s3.D, Boolean.valueOf(z10));
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a a(boolean z10) {
            X(z10);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @r0
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a b(int i10) {
            L(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a c(int i10) {
            W(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a d(boolean z10) {
            J(z10);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a e(@androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var) {
            H(z2Var);
            return this;
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ Object f(@androidx.annotation.o0 Class cls) {
            S(cls);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a g(@androidx.annotation.o0 t3.b bVar) {
            D(bVar);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a h(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
            F(u0Var);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a i(int i10) {
            Q(i10);
            return this;
        }

        @Override // androidx.camera.core.w0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public androidx.camera.core.impl.g2 j() {
            return this.f5696a;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a k(@androidx.annotation.o0 u0.b bVar) {
            C(bVar);
            return this;
        }

        @Override // androidx.camera.core.internal.n.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a l(@androidx.annotation.o0 Executor executor) {
            B(executor);
            return this;
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ Object m(@androidx.annotation.o0 String str) {
            U(str);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a n(@androidx.annotation.o0 Size size) {
            G(size);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a o(@androidx.annotation.o0 List list) {
            E(list);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a p(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar) {
            N(cVar);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a q(@androidx.annotation.o0 Size size) {
            K(size);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        @Deprecated
        public /* bridge */ /* synthetic */ a r(@androidx.annotation.o0 Size size) {
            V(size);
            return this;
        }

        @Override // androidx.camera.core.impl.t1.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a s(@androidx.annotation.o0 m0 m0Var) {
            I(m0Var);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        @Deprecated
        public /* bridge */ /* synthetic */ a t(int i10) {
            R(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a v(@androidx.annotation.o0 z2.e eVar) {
            O(eVar);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a w(@androidx.annotation.o0 List list) {
            P(list);
            return this;
        }

        @Override // androidx.camera.core.w0
        @androidx.annotation.o0
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public u2 build() {
            androidx.camera.core.impl.p2 p2VarU = u();
            androidx.camera.core.impl.u1.Y(p2VarU);
            return new u2(p2VarU);
        }

        private a(androidx.camera.core.impl.h2 h2Var) {
            Object objC;
            this.f5696a = h2Var;
            w0.a<Class<?>> aVar = androidx.camera.core.internal.m.K;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            Class cls = (Class) objC;
            if (cls != null && !cls.equals(u2.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            D(t3.b.PREVIEW);
            S(u2.class);
            Object objC2 = -1;
            try {
                objC2 = h2Var.c(androidx.camera.core.impl.u1.f4692q);
            } catch (IllegalArgumentException unused2) {
            }
            if (((Integer) objC2).intValue() == -1) {
                h2Var.U(androidx.camera.core.impl.u1.f4692q, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final class b implements androidx.camera.core.impl.x0<androidx.camera.core.impl.p2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f5697a = 2;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f5698b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f5699c = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final androidx.camera.core.resolutionselector.c f5700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final androidx.camera.core.impl.p2 f5701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final m0 f5702f;

        static {
            c.b bVar = new c.b();
            bVar.d(androidx.camera.core.resolutionselector.a.f5535e);
            bVar.f(androidx.camera.core.resolutionselector.d.f5549c);
            androidx.camera.core.resolutionselector.c cVarA = bVar.a();
            f5700d = cVarA;
            m0 m0Var = m0.f5148m;
            f5702f = m0Var;
            a aVar = new a();
            aVar.Q(2);
            aVar.R(0);
            aVar.N(cVarA);
            aVar.I(m0Var);
            f5701e = aVar.u();
        }

        @androidx.annotation.o0
        public androidx.camera.core.impl.p2 b() {
            return f5701e;
        }

        @Override // androidx.camera.core.impl.x0
        @androidx.annotation.o0
        public androidx.camera.core.impl.w0 getConfig() {
            return f5701e;
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public interface c {
        void a(@androidx.annotation.o0 r3 r3Var);
    }

    @androidx.annotation.l0
    u2(@androidx.annotation.o0 androidx.camera.core.impl.p2 p2Var) {
        super(p2Var);
        this.f5689r = A;
    }

    private boolean B0(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var) {
        return i0Var.s() && F(i0Var);
    }

    private void C0(@androidx.annotation.o0 androidx.camera.core.impl.p2 p2Var, @androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var) {
        z2.b bVarK0 = k0(p2Var, f3Var);
        this.f5690s = bVarK0;
        c0(b1.a(new Object[]{bVarK0.p()}));
    }

    public static /* synthetic */ void f0(u2 u2Var, androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
        if (u2Var.g() == null) {
            return;
        }
        u2Var.C0((androidx.camera.core.impl.p2) u2Var.j(), u2Var.e());
        u2Var.J();
    }

    private void i0(@androidx.annotation.o0 z2.b bVar, @androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var) {
        if (this.f5688q != null) {
            bVar.n(this.f5691t, f3Var.b(), p(), n());
        }
        z2.c cVar = this.f5695x;
        if (cVar != null) {
            cVar.b();
        }
        z2.c cVar2 = new z2.c(new z2.d() { // from class: androidx.camera.core.t2
            @Override // androidx.camera.core.impl.z2.d
            public final void a(androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
                u2.f0(this.f5630a, z2Var, gVar);
            }
        });
        this.f5695x = cVar2;
        bVar.v(cVar2);
    }

    private void j0() {
        z2.c cVar = this.f5695x;
        if (cVar != null) {
            cVar.b();
            this.f5695x = null;
        }
        DeferrableSurface deferrableSurface = this.f5691t;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f5691t = null;
        }
        androidx.camera.core.processing.v0 v0Var = this.f5694w;
        if (v0Var != null) {
            v0Var.release();
            this.f5694w = null;
        }
        androidx.camera.core.processing.n0 n0Var = this.f5692u;
        if (n0Var != null) {
            n0Var.i();
            this.f5692u = null;
        }
        this.f5693v = null;
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    private z2.b k0(@androidx.annotation.o0 androidx.camera.core.impl.p2 p2Var, @androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var) {
        androidx.camera.core.impl.utils.x.c();
        final androidx.camera.core.impl.i0 i0VarG = g();
        Objects.requireNonNull(i0VarG);
        j0();
        androidx.core.util.t.o(this.f5692u == null, null);
        Matrix matrixW = w();
        boolean zS = i0VarG.s();
        Rect rectM0 = m0(f3Var.e());
        Objects.requireNonNull(rectM0);
        this.f5692u = new androidx.camera.core.processing.n0(1, 34, f3Var, matrixW, zS, rectM0, r(i0VarG, F(i0VarG)), d(), B0(i0VarG));
        r rVarL = l();
        if (rVarL != null) {
            this.f5694w = new androidx.camera.core.processing.v0(i0VarG, rVarL.a());
            this.f5692u.e(new Runnable() { // from class: androidx.camera.core.r2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5498a.J();
                }
            });
            androidx.camera.core.processing.util.h hVarJ = androidx.camera.core.processing.util.h.j(this.f5692u);
            androidx.camera.core.processing.n0 n0Var = this.f5694w.a(v0.b.c(this.f5692u, Collections.singletonList(hVarJ))).get(hVarJ);
            Objects.requireNonNull(n0Var);
            n0Var.e(new Runnable() { // from class: androidx.camera.core.s2
                @Override // java.lang.Runnable
                public final void run() {
                    u2 u2Var = this.f5557a;
                    u2Var.v0(u2Var.f5692u, i0VarG);
                }
            });
            this.f5693v = n0Var.k(i0VarG);
            this.f5691t = this.f5692u.o();
        } else {
            this.f5692u.e(new Runnable() { // from class: androidx.camera.core.r2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5498a.J();
                }
            });
            r3 r3VarK = this.f5692u.k(i0VarG);
            this.f5693v = r3VarK;
            this.f5691t = r3VarK.m();
        }
        if (this.f5688q != null) {
            w0();
        }
        z2.b bVarR = z2.b.r(p2Var, f3Var.e());
        bVarR.w(f3Var.c());
        bVarR.A(p2Var.x());
        if (f3Var.d() != null) {
            bVarR.g(f3Var.d());
        }
        i0(bVarR, f3Var);
        return bVarR;
    }

    @androidx.annotation.q0
    private Rect m0(@androidx.annotation.q0 Size size) {
        if (C() != null) {
            return C();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    @androidx.annotation.o0
    public static v2 o0(@androidx.annotation.o0 v vVar) {
        return androidx.camera.core.impl.capability.a.b(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.l0
    public void v0(@androidx.annotation.o0 androidx.camera.core.processing.n0 n0Var, @androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var) {
        androidx.camera.core.impl.utils.x.c();
        if (i0Var == g()) {
            n0Var.x();
        }
    }

    private void w0() {
        x0();
        final c cVar = this.f5688q;
        cVar.getClass();
        final r3 r3Var = this.f5693v;
        r3Var.getClass();
        this.f5689r.execute(new Runnable() { // from class: androidx.camera.core.q2
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(r3Var);
            }
        });
    }

    private void x0() {
        androidx.camera.core.impl.i0 i0VarG = g();
        androidx.camera.core.processing.n0 n0Var = this.f5692u;
        if (i0VarG == null || n0Var == null) {
            return;
        }
        n0Var.E(r(i0VarG, F(i0VarG)), d());
    }

    public void A0(int i10) {
        if (Y(i10)) {
            x0();
        }
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public s3.a<?, ?, ?> B(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        return a.y(w0Var);
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.s3<?> O(@androidx.annotation.o0 androidx.camera.core.impl.h0 h0Var, @androidx.annotation.o0 s3.a<?, ?, ?> aVar) {
        ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4661j, 34);
        return aVar.u();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 R(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        this.f5690s.g(w0Var);
        c0(b1.a(new Object[]{this.f5690s.p()}));
        f3.a aVarG = e().g();
        aVarG.d(w0Var);
        return aVarG.a();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 S(@androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 androidx.camera.core.impl.f3 f3Var2) {
        C0((androidx.camera.core.impl.p2) j(), f3Var);
        return f3Var;
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void T() {
        j0();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY})
    public void Z(@androidx.annotation.o0 Rect rect) {
        super.Z(rect);
        x0();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.impl.s3<?> k(boolean z10, @androidx.annotation.o0 androidx.camera.core.impl.t3 t3Var) {
        b bVar = f5686y;
        androidx.camera.core.impl.w0 w0VarA = t3Var.a(bVar.b().l0(), 1);
        if (z10) {
            w0VarA = androidx.camera.core.impl.w0.m0(w0VarA, bVar.b());
        }
        if (w0VarA == null) {
            return null;
        }
        return a.y(w0VarA).u();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    @androidx.annotation.m1
    public androidx.camera.core.processing.n0 l0() {
        androidx.camera.core.processing.n0 n0Var = this.f5692u;
        Objects.requireNonNull(n0Var);
        return n0Var;
    }

    @androidx.annotation.o0
    public m0 n0() {
        return j().D() ? j().B() : b.f5702f;
    }

    @androidx.annotation.q0
    public x2 p0() {
        return s();
    }

    @androidx.annotation.q0
    public androidx.camera.core.resolutionselector.c q0() {
        return ((androidx.camera.core.impl.u1) j()).a0(null);
    }

    @androidx.annotation.l1
    @androidx.annotation.m1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public c r0() {
        androidx.camera.core.impl.utils.x.c();
        return this.f5688q;
    }

    @androidx.annotation.o0
    public Range<Integer> s0() {
        return z();
    }

    public int t0() {
        return A();
    }

    @androidx.annotation.o0
    public String toString() {
        return "Preview:".concat(o());
    }

    public boolean u0() {
        return j().x() == 2;
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @androidx.annotation.l1
    public void y0(@androidx.annotation.q0 c cVar) {
        z0(A, cVar);
    }

    @androidx.annotation.l1
    public void z0(@androidx.annotation.o0 Executor executor, @androidx.annotation.q0 c cVar) {
        androidx.camera.core.impl.utils.x.c();
        if (cVar == null) {
            this.f5688q = null;
            I();
            return;
        }
        this.f5688q = cVar;
        this.f5689r = executor;
        if (f() != null) {
            C0((androidx.camera.core.impl.p2) j(), e());
            J();
        }
        H();
    }
}