package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Pair;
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
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import androidx.camera.core.internal.n;
import androidx.camera.core.resolutionselector.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysis.java */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends t3 {
    private static final int C = 4;
    private static final int D = 0;
    private static final int E = 6;
    private static final int F = 1;
    private static final boolean H = false;
    public static final int I = 0;
    public static final int J = 1;
    public static final int K = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f4202w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f4203x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f4204y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f4205z = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final k1 f4206q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f4207r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.b0("mAnalysisLock")
    private a f4208s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    z2.b f4209t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.q0
    private DeferrableSurface f4210u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private z2.c f4211v;
    private static final String B = "ImageAnalysis";

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final d A = new d();
    private static final Boolean G = null;

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public interface a {
        default void a(@androidx.annotation.q0 Matrix matrix) {
        }

        @androidx.annotation.q0
        default Size b() {
            return null;
        }

        default int c() {
            return 0;
        }

        void d(@androidx.annotation.o0 c2 c2Var);
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class c implements u1.a<c>, n.a<c>, s3.a<h1, androidx.camera.core.impl.p1, c>, t1.a<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.h2 f4212a;

        public c() {
            this(androidx.camera.core.impl.h2.s0());
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        static c y(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
            return new c(androidx.camera.core.impl.h2.t0(w0Var));
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public static c z(@androidx.annotation.o0 androidx.camera.core.impl.p1 p1Var) {
            return new c(androidx.camera.core.impl.h2.t0(p1Var));
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.p1 u() {
            return new androidx.camera.core.impl.p1(androidx.camera.core.impl.m2.r0(this.f4212a));
        }

        @androidx.annotation.o0
        public c B(@androidx.annotation.o0 Executor executor) {
            this.f4212a.U(androidx.camera.core.internal.n.L, executor);
            return this;
        }

        @androidx.annotation.o0
        public c C(int i10) {
            this.f4212a.U(androidx.camera.core.impl.p1.N, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c D(@androidx.annotation.o0 u0.b bVar) {
            this.f4212a.U(androidx.camera.core.impl.s3.A, bVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c E(@androidx.annotation.o0 t3.b bVar) {
            this.f4212a.U(androidx.camera.core.impl.s3.F, bVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c F(@androidx.annotation.o0 List<Size> list) {
            this.f4212a.U(androidx.camera.core.impl.u1.f4698w, list);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c G(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
            this.f4212a.U(androidx.camera.core.impl.s3.f4658y, u0Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c H(@androidx.annotation.o0 Size size) {
            this.f4212a.U(androidx.camera.core.impl.u1.f4694s, size);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c I(@androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var) {
            this.f4212a.U(androidx.camera.core.impl.s3.f4657x, z2Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY})
        @androidx.annotation.o0
        public c J(@androidx.annotation.o0 m0 m0Var) {
            if (!Objects.equals(m0.f5149n, m0Var)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            this.f4212a.U(androidx.camera.core.impl.t1.f4662k, m0Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c K(boolean z10) {
            this.f4212a.U(androidx.camera.core.impl.s3.E, Boolean.valueOf(z10));
            return this;
        }

        @androidx.annotation.o0
        public c L(int i10) {
            this.f4212a.U(androidx.camera.core.impl.p1.O, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c M(@androidx.annotation.o0 f2 f2Var) {
            this.f4212a.U(androidx.camera.core.impl.p1.P, f2Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c N(@androidx.annotation.o0 Size size) {
            this.f4212a.U(androidx.camera.core.impl.u1.f4695t, size);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c O(int i10) {
            throw new UnsupportedOperationException("setMirrorMode is not supported.");
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c P(boolean z10) {
            this.f4212a.U(androidx.camera.core.impl.p1.R, Boolean.valueOf(z10));
            return this;
        }

        @androidx.annotation.o0
        public c Q(int i10) {
            this.f4212a.U(androidx.camera.core.impl.p1.Q, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.o0
        @androidx.annotation.x0(23)
        public c R(boolean z10) {
            this.f4212a.U(androidx.camera.core.impl.p1.S, Boolean.valueOf(z10));
            return this;
        }

        @androidx.annotation.o0
        public c S(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar) {
            this.f4212a.U(androidx.camera.core.impl.u1.f4697v, cVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c T(@androidx.annotation.o0 z2.e eVar) {
            this.f4212a.U(androidx.camera.core.impl.s3.f4659z, eVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c U(@androidx.annotation.o0 List<Pair<Integer, Size[]>> list) {
            this.f4212a.U(androidx.camera.core.impl.u1.f4696u, list);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c V(int i10) {
            this.f4212a.U(androidx.camera.core.impl.s3.B, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.o0
        @Deprecated
        public c W(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            this.f4212a.U(androidx.camera.core.impl.u1.f4689n, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c X(@androidx.annotation.o0 Class<h1> cls) {
            Object objC;
            this.f4212a.U(androidx.camera.core.internal.m.K, cls);
            androidx.camera.core.impl.h2 h2Var = this.f4212a;
            w0.a<String> aVar = androidx.camera.core.internal.m.J;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            if (objC == null) {
                Y(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @androidx.annotation.o0
        public c Y(@androidx.annotation.o0 String str) {
            this.f4212a.U(androidx.camera.core.internal.m.J, str);
            return this;
        }

        @androidx.annotation.o0
        @Deprecated
        public c Z(@androidx.annotation.o0 Size size) {
            this.f4212a.U(androidx.camera.core.impl.u1.f4693r, size);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c a(boolean z10) {
            b0(z10);
            return this;
        }

        @androidx.annotation.o0
        public c a0(int i10) {
            this.f4212a.U(androidx.camera.core.impl.u1.f4690o, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c b(int i10) {
            O(i10);
            throw null;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public c b0(boolean z10) {
            this.f4212a.U(androidx.camera.core.impl.s3.D, Boolean.valueOf(z10));
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c c(int i10) {
            a0(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c d(boolean z10) {
            K(z10);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c e(@androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var) {
            I(z2Var);
            return this;
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ Object f(@androidx.annotation.o0 Class cls) {
            X(cls);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c g(@androidx.annotation.o0 t3.b bVar) {
            E(bVar);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c h(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
            G(u0Var);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c i(int i10) {
            V(i10);
            return this;
        }

        @Override // androidx.camera.core.w0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public androidx.camera.core.impl.g2 j() {
            return this.f4212a;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c k(@androidx.annotation.o0 u0.b bVar) {
            D(bVar);
            return this;
        }

        @Override // androidx.camera.core.internal.n.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c l(@androidx.annotation.o0 Executor executor) {
            B(executor);
            return this;
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ Object m(@androidx.annotation.o0 String str) {
            Y(str);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c n(@androidx.annotation.o0 Size size) {
            H(size);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c o(@androidx.annotation.o0 List list) {
            F(list);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c p(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar) {
            S(cVar);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c q(@androidx.annotation.o0 Size size) {
            N(size);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        @Deprecated
        public /* bridge */ /* synthetic */ c r(@androidx.annotation.o0 Size size) {
            Z(size);
            return this;
        }

        @Override // androidx.camera.core.impl.t1.a
        @androidx.annotation.c1({c1.a.LIBRARY})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c s(@androidx.annotation.o0 m0 m0Var) {
            J(m0Var);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        @Deprecated
        public /* bridge */ /* synthetic */ c t(int i10) {
            W(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c v(@androidx.annotation.o0 z2.e eVar) {
            T(eVar);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ c w(@androidx.annotation.o0 List list) {
            U(list);
            return this;
        }

        @Override // androidx.camera.core.w0
        @androidx.annotation.o0
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public h1 build() {
            androidx.camera.core.impl.p1 p1VarU = u();
            androidx.camera.core.impl.u1.Y(p1VarU);
            return new h1(p1VarU);
        }

        private c(androidx.camera.core.impl.h2 h2Var) {
            Object objC;
            this.f4212a = h2Var;
            w0.a<Class<?>> aVar = androidx.camera.core.internal.m.K;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            Class cls = (Class) objC;
            if (cls == null || cls.equals(h1.class)) {
                E(t3.b.IMAGE_ANALYSIS);
                X(h1.class);
            } else {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final class d implements androidx.camera.core.impl.x0<androidx.camera.core.impl.p1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Size f4213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f4214b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f4215c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final m0 f4216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final androidx.camera.core.resolutionselector.c f4217e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final androidx.camera.core.impl.p1 f4218f;

        static {
            Size size = new Size(640, g4.b.f96925h);
            f4213a = size;
            m0 m0Var = m0.f5149n;
            f4216d = m0Var;
            c.b bVar = new c.b();
            bVar.d(androidx.camera.core.resolutionselector.a.f5535e);
            bVar.f(new androidx.camera.core.resolutionselector.d(androidx.camera.core.internal.utils.c.f5072c, 1));
            androidx.camera.core.resolutionselector.c cVarA = bVar.a();
            f4217e = cVarA;
            c cVar = new c();
            cVar.H(size);
            cVar.V(1);
            cVar.W(0);
            cVar.S(cVarA);
            cVar.J(m0Var);
            f4218f = cVar.u();
        }

        @androidx.annotation.o0
        public androidx.camera.core.impl.p1 a() {
            return f4218f;
        }

        @Override // androidx.camera.core.impl.x0
        @androidx.annotation.o0
        public androidx.camera.core.impl.w0 getConfig() {
            return f4218f;
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    h1(@androidx.annotation.o0 androidx.camera.core.impl.p1 p1Var) {
        super(p1Var);
        this.f4207r = new Object();
        if (((androidx.camera.core.impl.p1) j()).q0(0) == 1) {
            this.f4206q = new l1();
        } else {
            this.f4206q = new m1(p1Var.N(androidx.camera.core.impl.utils.executor.c.c()));
        }
        this.f4206q.r(q0());
        this.f4206q.s(v0());
    }

    public static void f0(h1 h1Var, androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
        if (h1Var.g() == null) {
            return;
        }
        h1Var.k0();
        h1Var.f4206q.g();
        String strI = h1Var.i();
        androidx.camera.core.impl.p1 p1Var = (androidx.camera.core.impl.p1) h1Var.j();
        androidx.camera.core.impl.f3 f3VarE = h1Var.e();
        f3VarE.getClass();
        z2.b bVarL0 = h1Var.l0(strI, p1Var, f3VarE);
        h1Var.f4209t = bVarL0;
        h1Var.c0(b1.a(new Object[]{bVarL0.p()}));
        h1Var.J();
    }

    public static /* synthetic */ void g0(c3 c3Var, c3 c3Var2) {
        c3Var.l();
        if (c3Var2 != null) {
            c3Var2.l();
        }
    }

    public static /* synthetic */ List i0(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    private boolean u0(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var) {
        return v0() && r(i0Var, false) % org.objectweb.asm.w.f117711o3 != 0;
    }

    private void y0() {
        androidx.camera.core.impl.i0 i0VarG = g();
        if (i0VarG != null) {
            this.f4206q.u(r(i0VarG, false));
        }
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public s3.a<?, ?, ?> B(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        return c.y(w0Var);
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void M() {
        this.f4206q.f();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.s3<?> O(@androidx.annotation.o0 androidx.camera.core.impl.h0 h0Var, @androidx.annotation.o0 s3.a<?, ?, ?> aVar) {
        Boolean boolP0 = p0();
        boolean zB = h0Var.A().b(OnePixelShiftQuirk.class);
        k1 k1Var = this.f4206q;
        if (boolP0 != null) {
            zB = boolP0.booleanValue();
        }
        k1Var.q(zB);
        synchronized (this.f4207r) {
        }
        return aVar.u();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 R(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        this.f4209t.g(w0Var);
        c0(b1.a(new Object[]{this.f4209t.p()}));
        f3.a aVarG = e().g();
        aVarG.d(w0Var);
        return aVarG.a();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 S(@androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 androidx.camera.core.impl.f3 f3Var2) {
        z2.b bVarL0 = l0(i(), (androidx.camera.core.impl.p1) j(), f3Var);
        this.f4209t = bVarL0;
        c0(b1.a(new Object[]{bVarL0.p()}));
        return f3Var;
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void T() {
        k0();
        this.f4206q.j();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void X(@androidx.annotation.o0 Matrix matrix) {
        super.X(matrix);
        this.f4206q.v(matrix);
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void Z(@androidx.annotation.o0 Rect rect) {
        super.Z(rect);
        this.f4206q.w(rect);
    }

    public void j0() {
        synchronized (this.f4207r) {
            try {
                this.f4206q.p(null, null);
                if (this.f4208s != null) {
                    I();
                }
                this.f4208s = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.impl.s3<?> k(boolean z10, @androidx.annotation.o0 androidx.camera.core.impl.t3 t3Var) {
        d dVar = A;
        androidx.camera.core.impl.w0 w0VarA = t3Var.a(dVar.a().l0(), 1);
        if (z10) {
            w0VarA = androidx.camera.core.impl.w0.m0(w0VarA, dVar.a());
        }
        if (w0VarA == null) {
            return null;
        }
        return c.y(w0VarA).u();
    }

    void k0() {
        androidx.camera.core.impl.utils.x.c();
        z2.c cVar = this.f4211v;
        if (cVar != null) {
            cVar.b();
            this.f4211v = null;
        }
        DeferrableSurface deferrableSurface = this.f4210u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f4210u = null;
        }
    }

    z2.b l0(@androidx.annotation.o0 String str, @androidx.annotation.o0 androidx.camera.core.impl.p1 p1Var, @androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var) {
        androidx.camera.core.impl.utils.x.c();
        Size sizeE = f3Var.e();
        Executor executorN = p1Var.N(androidx.camera.core.impl.utils.executor.c.c());
        executorN.getClass();
        boolean z10 = true;
        int iO0 = n0() == 1 ? o0() : 4;
        final c3 c3Var = p1Var.t0() != null ? new c3(p1Var.t0().a(sizeE.getWidth(), sizeE.getHeight(), m(), iO0, 0L)) : new c3(g2.a(sizeE.getWidth(), sizeE.getHeight(), m(), iO0));
        boolean zU0 = g() != null ? u0(g()) : false;
        int height = zU0 ? sizeE.getHeight() : sizeE.getWidth();
        int width = zU0 ? sizeE.getWidth() : sizeE.getHeight();
        int i10 = q0() == 2 ? 1 : 35;
        boolean z11 = m() == 35 && q0() == 2;
        if (m() != 35 || ((g() == null || r(g(), false) == 0) && !Boolean.TRUE.equals(p0()))) {
            z10 = false;
        }
        final c3 c3Var2 = (z11 || z10) ? new c3(g2.a(height, width, i10, c3Var.b())) : null;
        if (c3Var2 != null) {
            this.f4206q.t(c3Var2);
        }
        y0();
        c3Var.g(this.f4206q, executorN);
        z2.b bVarR = z2.b.r(p1Var, f3Var.e());
        if (f3Var.d() != null) {
            bVarR.g(f3Var.d());
        }
        DeferrableSurface deferrableSurface = this.f4210u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        androidx.camera.core.impl.x1 x1Var = new androidx.camera.core.impl.x1(c3Var.getSurface(), sizeE, m());
        this.f4210u = x1Var;
        x1Var.k().addListener(new Runnable() { // from class: androidx.camera.core.c1
            @Override // java.lang.Runnable
            public final void run() {
                h1.g0(c3Var, c3Var2);
            }
        }, androidx.camera.core.impl.utils.executor.c.f());
        bVarR.w(f3Var.c());
        bVarR.n(this.f4210u, f3Var.b(), null, -1);
        z2.c cVar = this.f4211v;
        if (cVar != null) {
            cVar.b();
        }
        z2.c cVar2 = new z2.c(new z2.d() { // from class: androidx.camera.core.d1
            @Override // androidx.camera.core.impl.z2.d
            public final void a(androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
                h1.f0(this.f4153a, z2Var, gVar);
            }
        });
        this.f4211v = cVar2;
        bVarR.v(cVar2);
        return bVarR;
    }

    @androidx.annotation.q0
    @t0
    public Executor m0() {
        return ((androidx.camera.core.impl.p1) j()).N(null);
    }

    public int n0() {
        return ((androidx.camera.core.impl.p1) j()).q0(0);
    }

    public int o0() {
        return ((androidx.camera.core.impl.p1) j()).s0(6);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Boolean p0() {
        return ((androidx.camera.core.impl.p1) j()).u0(G);
    }

    public int q0() {
        return ((androidx.camera.core.impl.p1) j()).v0(1);
    }

    @androidx.annotation.q0
    public x2 r0() {
        return s();
    }

    @androidx.annotation.q0
    public androidx.camera.core.resolutionselector.c s0() {
        return ((androidx.camera.core.impl.u1) j()).a0(null);
    }

    public int t0() {
        return A();
    }

    @androidx.annotation.o0
    public String toString() {
        return "ImageAnalysis:".concat(o());
    }

    public boolean v0() {
        return ((androidx.camera.core.impl.p1) j()).w0(Boolean.FALSE).booleanValue();
    }

    public void w0(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 final a aVar) {
        synchronized (this.f4207r) {
            try {
                this.f4206q.p(executor, new a() { // from class: androidx.camera.core.e1
                    @Override // androidx.camera.core.h1.a
                    public final void d(c2 c2Var) {
                        aVar.d(c2Var);
                    }
                });
                if (this.f4208s == null) {
                    H();
                }
                this.f4208s = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x0(int i10) {
        if (Y(i10)) {
            y0();
        }
    }
}