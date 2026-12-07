package androidx.camera.core.streamsharing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.l0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.b1;
import androidx.camera.core.i2;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.m2;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.utils.x;
import androidx.camera.core.impl.utils.y;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.z2;
import androidx.camera.core.processing.concurrent.n;
import androidx.camera.core.processing.concurrent.q;
import androidx.camera.core.processing.n0;
import androidx.camera.core.processing.s;
import androidx.camera.core.processing.v0;
import androidx.camera.core.r;
import androidx.camera.core.t3;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: StreamSharing.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends t3 {
    private static final String E = "StreamSharing";

    @q0
    private n0 A;
    z2.b B;
    z2.b C;

    @q0
    private z2.c D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    private final h f5579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    private final j f5580r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @o0
    private final i2 f5581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @o0
    private final i2 f5582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private v0 f5583u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private v0 f5584v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @q0
    private androidx.camera.core.processing.concurrent.q f5585w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @q0
    private n0 f5586x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private n0 f5587y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @q0
    private n0 f5588z;

    /* JADX INFO: compiled from: StreamSharing.java */
    interface a {
        @o0
        t1<Void> a(@g0(from = 0, to = 100) int i10, @g0(from = 0, to = 359) int i11);
    }

    public f(@o0 i0 i0Var, @q0 i0 i0Var2, @o0 i2 i2Var, @o0 i2 i2Var2, @o0 Set<t3> set, @o0 androidx.camera.core.impl.t3 t3Var) {
        super(t0(set));
        this.f5579q = t0(set);
        this.f5581s = i2Var;
        this.f5582t = i2Var2;
        this.f5580r = new j(i0Var, i0Var2, set, t3Var, new a() { // from class: androidx.camera.core.streamsharing.e
            @Override // androidx.camera.core.streamsharing.f.a
            public final t1 a(int i10, int i11) {
                return f.g0(this.f5578a, i10, i11);
            }
        });
    }

    @o0
    private v0 A0(@o0 i0 i0Var, @o0 f3 f3Var) {
        if (l() == null || l().e() != 1) {
            return new v0(i0Var, s.a.a(f3Var.b()));
        }
        v0 v0Var = new v0(i0Var, l().a());
        this.f5583u = v0Var;
        return v0Var;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static boolean C0(@q0 t3 t3Var) {
        return t3Var instanceof f;
    }

    private void D0(@o0 Size size, @o0 z2.b bVar) {
        Iterator<t3> it = q0().iterator();
        while (it.hasNext()) {
            z2 z2VarP = z2.b.r(it.next().j(), size).p();
            bVar.c(z2VarP.k());
            bVar.a(z2VarP.o());
            bVar.d(z2VarP.m());
            bVar.b(z2VarP.c());
            bVar.g(z2VarP.g());
        }
    }

    private void E0(@o0 z2.b bVar) {
        Iterator<t3> it = q0().iterator();
        int iF = -1;
        while (it.hasNext()) {
            iF = z2.f(iF, p0(it.next()));
        }
        if (iF != -1) {
            bVar.C(iF);
        }
    }

    public static /* synthetic */ void f0(f fVar, String str, String str2, s3 s3Var, f3 f3Var, f3 f3Var2, z2 z2Var, z2.g gVar) {
        if (fVar.g() == null) {
            return;
        }
        fVar.i0();
        fVar.c0(fVar.j0(str, str2, s3Var, f3Var, f3Var2));
        fVar.J();
        fVar.f5580r.J();
    }

    public static /* synthetic */ t1 g0(f fVar, int i10, int i11) {
        v0 v0Var = fVar.f5584v;
        return v0Var != null ? v0Var.f().a(i10, i11) : androidx.camera.core.impl.utils.futures.n.n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    private void h0(@o0 z2.b bVar, @o0 final String str, @q0 final String str2, @o0 final s3<?> s3Var, @o0 final f3 f3Var, @q0 final f3 f3Var2) {
        z2.c cVar = this.D;
        if (cVar != null) {
            cVar.b();
        }
        z2.c cVar2 = new z2.c(new z2.d() { // from class: androidx.camera.core.streamsharing.d
            @Override // androidx.camera.core.impl.z2.d
            public final void a(z2 z2Var, z2.g gVar) {
                f.f0(this.f5572a, str, str2, s3Var, f3Var, f3Var2, z2Var, gVar);
            }
        });
        this.D = cVar2;
        bVar.v(cVar2);
    }

    private void i0() {
        z2.c cVar = this.D;
        if (cVar != null) {
            cVar.b();
            this.D = null;
        }
        n0 n0Var = this.f5586x;
        if (n0Var != null) {
            n0Var.i();
            this.f5586x = null;
        }
        n0 n0Var2 = this.f5587y;
        if (n0Var2 != null) {
            n0Var2.i();
            this.f5587y = null;
        }
        n0 n0Var3 = this.f5588z;
        if (n0Var3 != null) {
            n0Var3.i();
            this.f5588z = null;
        }
        n0 n0Var4 = this.A;
        if (n0Var4 != null) {
            n0Var4.i();
            this.A = null;
        }
        v0 v0Var = this.f5584v;
        if (v0Var != null) {
            v0Var.release();
            this.f5584v = null;
        }
        androidx.camera.core.processing.concurrent.q qVar = this.f5585w;
        if (qVar != null) {
            qVar.release();
            this.f5585w = null;
        }
        v0 v0Var2 = this.f5583u;
        if (v0Var2 != null) {
            v0Var2.release();
            this.f5583u = null;
        }
    }

    @o0
    @l0
    private List<z2> j0(@o0 String str, @q0 String str2, @o0 s3<?> s3Var, @o0 f3 f3Var, @q0 f3 f3Var2) {
        x.c();
        if (f3Var2 != null) {
            k0(str, str2, s3Var, f3Var, f3Var2);
            l0(str, str2, s3Var, f3Var, f3Var2);
            this.f5585w = u0(g(), t(), f3Var, this.f5581s, this.f5582t);
            HashMap map = (HashMap) this.f5580r.B(this.f5588z, this.A, A(), C() != null);
            q.c cVarG = this.f5585w.a(q.b.d(this.f5588z, this.A, new ArrayList(map.values())));
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                map2.put((t3) entry.getKey(), cVarG.get(entry.getValue()));
            }
            this.f5580r.L(map2);
            return b1.a(new Object[]{this.B.p(), this.C.p()});
        }
        k0(str, str2, s3Var, f3Var, null);
        i0 i0VarG = g();
        Objects.requireNonNull(i0VarG);
        this.f5584v = A0(i0VarG, f3Var);
        HashMap map3 = (HashMap) this.f5580r.A(this.f5588z, A(), C() != null);
        v0.c cVarJ = this.f5584v.a(v0.b.c(this.f5588z, new ArrayList(map3.values())));
        HashMap map4 = new HashMap();
        for (Map.Entry entry2 : map3.entrySet()) {
            map4.put((t3) entry2.getKey(), cVarJ.get(entry2.getValue()));
        }
        this.f5580r.L(map4);
        return b1.a(new Object[]{this.B.p()});
    }

    private void k0(@o0 String str, @q0 String str2, @o0 s3<?> s3Var, @o0 f3 f3Var, @q0 f3 f3Var2) {
        Matrix matrixW = w();
        i0 i0VarG = g();
        Objects.requireNonNull(i0VarG);
        boolean zS = i0VarG.s();
        Rect rectR0 = r0(f3Var.e());
        Objects.requireNonNull(rectR0);
        i0 i0VarG2 = g();
        Objects.requireNonNull(i0VarG2);
        int iQ = q(i0VarG2);
        i0 i0VarG3 = g();
        Objects.requireNonNull(i0VarG3);
        n0 n0Var = new n0(3, 34, f3Var, matrixW, zS, rectR0, iQ, -1, F(i0VarG3));
        this.f5586x = n0Var;
        i0 i0VarG4 = g();
        Objects.requireNonNull(i0VarG4);
        this.f5588z = y0(n0Var, i0VarG4);
        z2.b bVarM0 = m0(this.f5586x, s3Var, f3Var);
        this.B = bVarM0;
        h0(bVarM0, str, str2, s3Var, f3Var, f3Var2);
    }

    private void l0(@o0 String str, @q0 String str2, @o0 s3<?> s3Var, @o0 f3 f3Var, @q0 f3 f3Var2) {
        Matrix matrixW = w();
        i0 i0VarT = t();
        Objects.requireNonNull(i0VarT);
        boolean zS = i0VarT.s();
        Rect rectR0 = r0(f3Var2.e());
        Objects.requireNonNull(rectR0);
        i0 i0VarT2 = t();
        Objects.requireNonNull(i0VarT2);
        int iQ = q(i0VarT2);
        i0 i0VarT3 = t();
        Objects.requireNonNull(i0VarT3);
        n0 n0Var = new n0(3, 34, f3Var2, matrixW, zS, rectR0, iQ, -1, F(i0VarT3));
        this.f5587y = n0Var;
        i0 i0VarT4 = t();
        Objects.requireNonNull(i0VarT4);
        this.A = y0(n0Var, i0VarT4);
        z2.b bVarM0 = m0(this.f5587y, s3Var, f3Var2);
        this.C = bVarM0;
        h0(bVarM0, str, str2, s3Var, f3Var, f3Var2);
    }

    @o0
    private z2.b m0(@o0 n0 n0Var, @o0 s3<?> s3Var, @o0 f3 f3Var) {
        z2.b bVarR = z2.b.r(s3Var, f3Var.e());
        E0(bVarR);
        D0(f3Var.e(), bVarR);
        bVarR.n(n0Var.o(), f3Var.b(), null, -1);
        bVarR.k(this.f5580r.D());
        if (f3Var.d() != null) {
            bVarR.g(f3Var.d());
        }
        return bVarR;
    }

    @o0
    public static List<t3.b> o0(@o0 androidx.camera.core.t3 t3Var) {
        ArrayList arrayList = new ArrayList();
        if (!(t3Var instanceof f)) {
            arrayList.add(t3Var.j().l0());
            return arrayList;
        }
        Iterator<androidx.camera.core.t3> it = ((f) t3Var).q0().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().j().l0());
        }
        return arrayList;
    }

    private static int p0(@o0 androidx.camera.core.t3 t3Var) {
        return t3Var.j().F().q();
    }

    @q0
    private Rect r0(@o0 Size size) {
        return C() != null ? C() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    private Rect s0(n0 n0Var) {
        r rVarL = l();
        rVarL.getClass();
        return rVarL.h() == 1 ? y.w(n0Var.t().e()) : n0Var.n();
    }

    private static h t0(Set<androidx.camera.core.t3> set) {
        h2 h2Var = (h2) new g().j();
        h2Var.U(androidx.camera.core.impl.t1.f4661j, 34);
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.t3 t3Var : set) {
            if (t3Var.j().g(s3.F)) {
                arrayList.add(t3Var.j().l0());
            }
        }
        h2Var.U(h.N, arrayList);
        h2Var.U(u1.f4692q, 2);
        return new h(m2.r0(h2Var));
    }

    @o0
    private androidx.camera.core.processing.concurrent.q u0(@o0 i0 i0Var, @o0 i0 i0Var2, @o0 f3 f3Var, @o0 i2 i2Var, @o0 i2 i2Var2) {
        return new androidx.camera.core.processing.concurrent.q(i0Var, i0Var2, n.a.a(f3Var.b(), i2Var, i2Var2));
    }

    private boolean v0() {
        r rVarL = l();
        rVarL.getClass();
        if (rVarL.h() != 1) {
            return false;
        }
        i0 i0VarG = g();
        i0VarG.getClass();
        return i0VarG.h() && i0VarG.s();
    }

    private int w0() {
        r rVarL = l();
        rVarL.getClass();
        if (rVarL.h() != 1) {
            return 0;
        }
        i0 i0VarG = g();
        i0VarG.getClass();
        return q(i0VarG);
    }

    @o0
    private n0 y0(@o0 n0 n0Var, @o0 i0 i0Var) {
        if (l() == null || l().h() == 2 || l().e() == 1) {
            return n0Var;
        }
        this.f5583u = new v0(i0Var, l().a());
        int iW0 = w0();
        Rect rectS0 = s0(n0Var);
        androidx.camera.core.processing.util.h hVarI = androidx.camera.core.processing.util.h.i(n0Var.u(), n0Var.q(), rectS0, y.g(rectS0, iW0), iW0, v0(), true);
        n0 n0Var2 = this.f5583u.a(v0.b.c(n0Var, Collections.singletonList(hVarI))).get(hVarI);
        Objects.requireNonNull(n0Var2);
        return n0Var2;
    }

    @Override // androidx.camera.core.t3
    @o0
    public s3.a<?, ?, ?> B(@o0 w0 w0Var) {
        return new g(h2.t0(w0Var));
    }

    @o0
    @m1
    j B0() {
        return this.f5580r;
    }

    @Override // androidx.camera.core.t3
    public void M() {
        this.f5580r.g();
    }

    @Override // androidx.camera.core.t3
    @o0
    protected s3<?> O(@o0 h0 h0Var, @o0 s3.a<?, ?, ?> aVar) {
        this.f5580r.G(aVar.j());
        return aVar.u();
    }

    @Override // androidx.camera.core.t3
    public void P() {
        this.f5580r.H();
    }

    @Override // androidx.camera.core.t3
    public void Q() {
        this.f5580r.I();
    }

    @Override // androidx.camera.core.t3
    @c1({c1.a.LIBRARY_GROUP})
    @o0
    protected f3 R(@o0 w0 w0Var) {
        this.B.g(w0Var);
        c0(b1.a(new Object[]{this.B.p()}));
        f3.a aVarG = e().g();
        aVarG.d(w0Var);
        return aVarG.a();
    }

    @Override // androidx.camera.core.t3
    @o0
    protected f3 S(@o0 f3 f3Var, @q0 f3 f3Var2) {
        c0(j0(i(), u(), j(), f3Var, f3Var2));
        H();
        return f3Var;
    }

    @Override // androidx.camera.core.t3
    public void T() {
        i0();
        this.f5580r.N();
    }

    @Override // androidx.camera.core.t3
    @q0
    public s3<?> k(boolean z10, @o0 androidx.camera.core.impl.t3 t3Var) {
        w0 w0VarA = t3Var.a(this.f5579q.l0(), 1);
        if (z10) {
            w0VarA = w0.m0(w0VarA, this.f5579q.getConfig());
        }
        if (w0VarA == null) {
            return null;
        }
        return ((g) B(w0VarA)).u();
    }

    @q0
    @m1
    n0 n0() {
        return this.f5586x;
    }

    @o0
    public Set<androidx.camera.core.t3> q0() {
        return this.f5580r.z();
    }

    @q0
    @m1
    public n0 x0() {
        return this.f5588z;
    }

    @Override // androidx.camera.core.t3
    @o0
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @q0
    @m1
    v0 z0() {
        return this.f5584v;
    }
}