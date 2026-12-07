package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.annotation.c1;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.w0;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: UseCase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class t3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.impl.s3<?> f5634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    private androidx.camera.core.impl.s3<?> f5635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private androidx.camera.core.impl.s3<?> f5636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.camera.core.impl.f3 f5637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.impl.s3<?> f5638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private Rect f5639i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("mCameraLock")
    private androidx.camera.core.impl.i0 f5641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mCameraLock")
    private androidx.camera.core.impl.i0 f5642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private r f5643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private String f5644n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f5631a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5632b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f5633c = a.INACTIVE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    private Matrix f5640j = new Matrix();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.o0
    private androidx.camera.core.impl.z2 f5645o = androidx.camera.core.impl.z2.b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.o0
    private androidx.camera.core.impl.z2 f5646p = androidx.camera.core.impl.z2.b();

    /* JADX INFO: compiled from: UseCase.java */
    enum a {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: compiled from: UseCase.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public interface b {
        void e(@androidx.annotation.o0 t3 t3Var);

        void k(@androidx.annotation.o0 t3 t3Var);

        void q(@androidx.annotation.o0 t3 t3Var);

        void t(@androidx.annotation.o0 t3 t3Var);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected t3(@androidx.annotation.o0 androidx.camera.core.impl.s3<?> s3Var) {
        this.f5635e = s3Var;
        this.f5636f = s3Var;
    }

    private void U(@androidx.annotation.o0 b bVar) {
        this.f5631a.remove(bVar);
    }

    private void a(@androidx.annotation.o0 b bVar) {
        this.f5631a.add(bVar);
    }

    public static int a0(@androidx.annotation.g0(from = 0, to = 359) int i10) {
        androidx.core.util.t.g(i10, 0, 359, "orientation");
        if (i10 >= 315 || i10 < 45) {
            return 0;
        }
        if (i10 >= 225) {
            return 1;
        }
        return i10 >= 135 ? 2 : 3;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @SuppressLint({"WrongConstant"})
    protected int A() {
        return ((androidx.camera.core.impl.u1) this.f5636f).z(0);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public abstract s3.a<?, ?, ?> B(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var);

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Rect C() {
        return this.f5639i;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected boolean D(@androidx.annotation.o0 String str) {
        if (g() == null) {
            return false;
        }
        return Objects.equals(str, i());
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean E(int i10) {
        Iterator<Integer> it = y().iterator();
        while (it.hasNext()) {
            if (androidx.camera.core.processing.z0.e(i10, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean F(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var) {
        int iN = n();
        if (iN == -1 || iN == 0) {
            return false;
        }
        if (iN == 1) {
            return true;
        }
        if (iN == 2) {
            return i0Var.h();
        }
        throw new AssertionError(android.support.v4.media.a.a("Unknown mirrorMode: ", iN));
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.s3<?> G(@androidx.annotation.o0 androidx.camera.core.impl.h0 h0Var, @androidx.annotation.q0 androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.q0 androidx.camera.core.impl.s3<?> s3Var2) {
        androidx.camera.core.impl.h2 h2VarS0;
        if (s3Var2 != null) {
            h2VarS0 = androidx.camera.core.impl.h2.t0(s3Var2);
            h2VarS0.c0(androidx.camera.core.internal.m.J);
        } else {
            h2VarS0 = androidx.camera.core.impl.h2.s0();
        }
        if (this.f5635e.g(androidx.camera.core.impl.u1.f4689n) || this.f5635e.g(androidx.camera.core.impl.u1.f4693r)) {
            w0.a<androidx.camera.core.resolutionselector.c> aVar = androidx.camera.core.impl.u1.f4697v;
            if (h2VarS0.g(aVar)) {
                h2VarS0.c0(aVar);
            }
        }
        androidx.camera.core.impl.s3<?> s3Var3 = this.f5635e;
        w0.a<androidx.camera.core.resolutionselector.c> aVar2 = androidx.camera.core.impl.u1.f4697v;
        if (s3Var3.g(aVar2)) {
            w0.a<Size> aVar3 = androidx.camera.core.impl.u1.f4695t;
            if (h2VarS0.g(aVar3) && ((androidx.camera.core.resolutionselector.c) this.f5635e.c(aVar2)).d() != null) {
                h2VarS0.c0(aVar3);
            }
        }
        Iterator<w0.a<?>> it = this.f5635e.i().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.w0.A(h2VarS0, h2VarS0, this.f5635e, it.next());
        }
        if (s3Var != null) {
            for (w0.a<?> aVar4 : s3Var.i()) {
                if (!aVar4.c().equals(androidx.camera.core.internal.m.J.c())) {
                    androidx.camera.core.impl.w0.A(h2VarS0, h2VarS0, s3Var, aVar4);
                }
            }
        }
        if (h2VarS0.g(androidx.camera.core.impl.u1.f4693r)) {
            w0.a<Integer> aVar5 = androidx.camera.core.impl.u1.f4689n;
            if (h2VarS0.g(aVar5)) {
                h2VarS0.c0(aVar5);
            }
        }
        w0.a<androidx.camera.core.resolutionselector.c> aVar6 = androidx.camera.core.impl.u1.f4697v;
        if (h2VarS0.g(aVar6) && ((androidx.camera.core.resolutionselector.c) h2VarS0.c(aVar6)).a() != 0) {
            h2VarS0.U(androidx.camera.core.impl.s3.D, Boolean.TRUE);
        }
        return O(h0Var, B(h2VarS0));
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected final void H() {
        this.f5633c = a.ACTIVE;
        K();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected final void I() {
        this.f5633c = a.INACTIVE;
        K();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected final void J() {
        Iterator<b> it = this.f5631a.iterator();
        while (it.hasNext()) {
            it.next().q(this);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void K() {
        int iOrdinal = this.f5633c.ordinal();
        if (iOrdinal == 0) {
            Iterator<b> it = this.f5631a.iterator();
            while (it.hasNext()) {
                it.next().k(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator<b> it2 = this.f5631a.iterator();
            while (it2.hasNext()) {
                it2.next().t(this);
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected final void L() {
        Iterator<b> it = this.f5631a.iterator();
        while (it.hasNext()) {
            it.next().e(this);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void M() {
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void N() {
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.s3<?> O(@androidx.annotation.o0 androidx.camera.core.impl.h0 h0Var, @androidx.annotation.o0 s3.a<?, ?, ?> aVar) {
        return aVar.u();
    }

    @androidx.annotation.i
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void P() {
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void Q() {
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 R(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        androidx.camera.core.impl.f3 f3Var = this.f5637g;
        if (f3Var == null) {
            throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
        }
        f3.a aVarG = f3Var.g();
        aVarG.d(w0Var);
        return aVarG.a();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 S(@androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 androidx.camera.core.impl.f3 f3Var2) {
        return f3Var;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void T() {
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void V(@androidx.annotation.q0 r rVar) {
        androidx.core.util.t.a(rVar == null || E(rVar.g()));
        this.f5643m = rVar;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void W(@androidx.annotation.o0 String str) {
        this.f5644n = str;
    }

    @androidx.annotation.i
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void X(@androidx.annotation.o0 Matrix matrix) {
        this.f5640j = new Matrix(matrix);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected boolean Y(int i10) {
        int iZ = ((androidx.camera.core.impl.u1) j()).z(-1);
        if (iZ != -1 && iZ == i10) {
            return false;
        }
        s3.a<?, ?, ?> aVarB = B(this.f5635e);
        androidx.camera.core.internal.utils.d.a(aVarB, i10);
        this.f5635e = aVarB.u();
        androidx.camera.core.impl.i0 i0VarG = g();
        if (i0VarG == null) {
            this.f5636f = this.f5635e;
            return true;
        }
        this.f5636f = G(i0VarG.f(), this.f5634d, this.f5638h);
        return true;
    }

    @androidx.annotation.i
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void Z(@androidx.annotation.o0 Rect rect) {
        this.f5639i = rect;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @SuppressLint({"WrongConstant"})
    public final void b(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var, @androidx.annotation.q0 androidx.camera.core.impl.i0 i0Var2, @androidx.annotation.q0 androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.q0 androidx.camera.core.impl.s3<?> s3Var2) {
        synchronized (this.f5632b) {
            try {
                this.f5641k = i0Var;
                this.f5642l = i0Var2;
                a(i0Var);
                if (i0Var2 != null) {
                    a(i0Var2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5634d = s3Var;
        this.f5638h = s3Var2;
        this.f5636f = G(i0Var.f(), this.f5634d, this.f5638h);
        M();
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final void b0(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var) {
        T();
        synchronized (this.f5632b) {
            try {
                androidx.camera.core.impl.i0 i0Var2 = this.f5641k;
                if (i0Var == i0Var2) {
                    U(i0Var2);
                    this.f5641k = null;
                }
                androidx.camera.core.impl.i0 i0Var3 = this.f5642l;
                if (i0Var == i0Var3) {
                    U(i0Var3);
                    this.f5642l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5637g = null;
        this.f5639i = null;
        this.f5636f = this.f5635e;
        this.f5634d = null;
        this.f5638h = null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.s3<?> c() {
        return this.f5635e;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected void c0(@androidx.annotation.o0 List<androidx.camera.core.impl.z2> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f5645o = list.get(0);
        if (list.size() > 1) {
            this.f5646p = list.get(1);
        }
        Iterator<androidx.camera.core.impl.z2> it = list.iterator();
        while (it.hasNext()) {
            for (DeferrableSurface deferrableSurface : it.next().p()) {
                if (deferrableSurface.g() == null) {
                    deferrableSurface.q(getClass());
                }
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected int d() {
        return ((androidx.camera.core.impl.u1) this.f5636f).r(-1);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void d0(@androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 androidx.camera.core.impl.f3 f3Var2) {
        this.f5637g = S(f3Var, f3Var2);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.impl.f3 e() {
        return this.f5637g;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void e0(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        this.f5637g = R(w0Var);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Size f() {
        androidx.camera.core.impl.f3 f3Var = this.f5637g;
        if (f3Var != null) {
            return f3Var.e();
        }
        return null;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.impl.i0 g() {
        androidx.camera.core.impl.i0 i0Var;
        synchronized (this.f5632b) {
            i0Var = this.f5641k;
        }
        return i0Var;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected CameraControlInternal h() {
        synchronized (this.f5632b) {
            try {
                androidx.camera.core.impl.i0 i0Var = this.f5641k;
                if (i0Var == null) {
                    return CameraControlInternal.f4417a;
                }
                return i0Var.m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected String i() {
        androidx.camera.core.impl.i0 i0VarG = g();
        androidx.core.util.t.m(i0VarG, "No camera attached to use case: " + this);
        return i0VarG.f().h();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.s3<?> j() {
        return this.f5636f;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public abstract androidx.camera.core.impl.s3<?> k(boolean z10, @androidx.annotation.o0 androidx.camera.core.impl.t3 t3Var);

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public r l() {
        return this.f5643m;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public int m() {
        return this.f5636f.getInputFormat();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected int n() {
        return ((androidx.camera.core.impl.u1) this.f5636f).O(-1);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public String o() {
        String strS = this.f5636f.s("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strS);
        return strS;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public String p() {
        return this.f5644n;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.g0(from = 0, to = 359)
    protected int q(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var) {
        return r(i0Var, false);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.g0(from = 0, to = 359)
    protected int r(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var, boolean z10) {
        int iP = i0Var.f().p(A());
        return (i0Var.s() || !z10) ? iP : androidx.camera.core.impl.utils.y.D(-iP);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected x2 s() {
        androidx.camera.core.impl.i0 i0VarG = g();
        Size sizeF = f();
        if (i0VarG == null || sizeF == null) {
            return null;
        }
        Rect rectC = C();
        if (rectC == null) {
            rectC = new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight());
        }
        return new x2(sizeF, rectC, q(i0VarG));
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.impl.i0 t() {
        androidx.camera.core.impl.i0 i0Var;
        synchronized (this.f5632b) {
            i0Var = this.f5642l;
        }
        return i0Var;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected String u() {
        if (t() == null) {
            return null;
        }
        return t().f().h();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.z2 v() {
        return this.f5646p;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public Matrix w() {
        return this.f5640j;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.z2 x() {
        return this.f5645o;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected Set<Integer> y() {
        return Collections.EMPTY_SET;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected Range<Integer> z() {
        return this.f5636f.b0(androidx.camera.core.impl.f3.f4514a);
    }
}