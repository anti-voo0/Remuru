package androidx.camera.core.streamsharing;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import androidx.annotation.g0;
import androidx.annotation.l0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.utils.x;
import androidx.camera.core.impl.utils.y;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.z2;
import androidx.camera.core.m0;
import androidx.camera.core.processing.n0;
import androidx.camera.core.streamsharing.f;
import androidx.camera.core.t3;
import androidx.camera.core.u1;
import androidx.camera.core.u2;
import androidx.core.util.t;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: VirtualCameraAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class j implements t3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    final Set<t3> f5596a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final androidx.camera.core.impl.t3 f5600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private final i0 f5601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private final i0 f5602g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    private final Set<s3<?>> f5604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    private final Map<t3, s3<?>> f5605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    private final b f5606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private b f5607l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    final Map<t3, n0> f5597b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final Map<t3, i> f5598c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    final Map<t3, Boolean> f5599d = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final r f5603h = r();

    /* JADX INFO: compiled from: VirtualCameraAdapter.java */
    class a extends r {
        a() {
        }

        @Override // androidx.camera.core.impl.r
        public void b(int i10, @o0 v vVar) {
            Iterator<t3> it = j.this.f5596a.iterator();
            while (it.hasNext()) {
                j.K(vVar, it.next().x(), i10);
            }
        }
    }

    j(@o0 i0 i0Var, @q0 i0 i0Var2, @o0 Set<t3> set, @o0 androidx.camera.core.impl.t3 t3Var, @o0 f.a aVar) {
        this.f5601f = i0Var;
        this.f5602g = i0Var2;
        this.f5600e = t3Var;
        this.f5596a = set;
        Map<t3, s3<?>> mapM = M(i0Var, set, t3Var);
        this.f5605j = mapM;
        HashSet hashSet = new HashSet(((HashMap) mapM).values());
        this.f5604i = hashSet;
        this.f5606k = new b(i0Var, hashSet);
        if (i0Var2 != null) {
            this.f5607l = new b(i0Var2, hashSet);
        }
        for (t3 t3Var2 : set) {
            this.f5599d.put(t3Var2, Boolean.FALSE);
            this.f5598c.put(t3Var2, new i(i0Var, this, aVar));
        }
    }

    private static int C(Set<s3<?>> set) {
        Iterator<s3<?>> it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().w(0));
        }
        return iMax;
    }

    @o0
    private n0 E(@o0 t3 t3Var) {
        n0 n0Var = this.f5597b.get(t3Var);
        Objects.requireNonNull(n0Var);
        return n0Var;
    }

    private boolean F(@o0 t3 t3Var) {
        Boolean bool = this.f5599d.get(t3Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    static void K(@o0 v vVar, @o0 z2 z2Var, int i10) {
        Iterator it = z2Var.k().iterator();
        while (it.hasNext()) {
            ((r) it.next()).b(i10, new k(z2Var.l().j(), vVar));
        }
    }

    @o0
    private static Map<t3, s3<?>> M(@o0 i0 i0Var, @o0 Set<t3> set, @o0 androidx.camera.core.impl.t3 t3Var) {
        HashMap map = new HashMap();
        for (t3 t3Var2 : set) {
            map.put(t3Var2, t3Var2.G(i0Var.f(), null, t3Var2.k(true, t3Var)));
        }
        return map;
    }

    @o0
    private androidx.camera.core.processing.util.h l(@o0 t3 t3Var, @o0 b bVar, @o0 i0 i0Var, @q0 n0 n0Var, int i10, boolean z10) {
        int iP = i0Var.b().p(i10);
        boolean zM = y.m(n0Var.s());
        s3<?> s3Var = this.f5605j.get(t3Var);
        Objects.requireNonNull(s3Var);
        Pair pairS = bVar.s(s3Var, n0Var.n(), y.h(n0Var.s()), z10);
        Rect rect = (Rect) pairS.first;
        Size size = (Size) pairS.second;
        int iW = w(t3Var, this.f5601f);
        i iVar = this.f5598c.get(t3Var);
        Objects.requireNonNull(iVar);
        iVar.u(iW);
        int iD = y.D((n0Var.r() + iW) - iP);
        return androidx.camera.core.processing.util.h.i(y(t3Var), v(t3Var), rect, y.v(size, iD), iD, t3Var.F(i0Var) ^ zM, false);
    }

    private static void u(@o0 n0 n0Var, @o0 DeferrableSurface deferrableSurface, @o0 z2 z2Var) {
        n0Var.x();
        try {
            n0Var.C(deferrableSurface);
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            if (z2Var.d() != null) {
                z2Var.d().a(z2Var, z2.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    private static int v(@o0 t3 t3Var) {
        return t3Var instanceof u1 ? 256 : 34;
    }

    @g0(from = 0, to = 359)
    private int w(@o0 t3 t3Var, @o0 i0 i0Var) {
        return i0Var.b().p(((androidx.camera.core.impl.u1) t3Var.j()).z(0));
    }

    @q0
    @m1
    static DeferrableSurface x(@o0 t3 t3Var) {
        List listP = t3Var instanceof u1 ? t3Var.x().p() : t3Var.x().l().i();
        t.o(listP.size() <= 1, null);
        if (listP.size() == 1) {
            return (DeferrableSurface) listP.get(0);
        }
        return null;
    }

    private static int y(@o0 t3 t3Var) {
        if (t3Var instanceof u2) {
            return 1;
        }
        return t3Var instanceof u1 ? 4 : 2;
    }

    @o0
    Map<t3, androidx.camera.core.processing.util.h> A(@o0 n0 n0Var, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (t3 t3Var : this.f5596a) {
            n0 n0Var2 = n0Var;
            map.put(t3Var, l(t3Var, this.f5606k, this.f5601f, n0Var2, i10, z10));
            n0Var = n0Var2;
        }
        return map;
    }

    @o0
    Map<t3, androidx.camera.core.processing.concurrent.d> B(@o0 n0 n0Var, @o0 n0 n0Var2, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (t3 t3Var : this.f5596a) {
            n0 n0Var3 = n0Var;
            int i11 = i10;
            boolean z11 = z10;
            androidx.camera.core.processing.util.h hVarL = l(t3Var, this.f5606k, this.f5601f, n0Var3, i11, z11);
            b bVar = this.f5607l;
            i0 i0Var = this.f5602g;
            Objects.requireNonNull(i0Var);
            n0 n0Var4 = n0Var2;
            map.put(t3Var, androidx.camera.core.processing.concurrent.d.c(hVarL, l(t3Var, bVar, i0Var, n0Var4, i11, z11)));
            n0Var = n0Var3;
            n0Var2 = n0Var4;
            i10 = i11;
            z10 = z11;
        }
        return map;
    }

    @o0
    r D() {
        return this.f5603h;
    }

    void G(@o0 g2 g2Var) {
        g2Var.U(androidx.camera.core.impl.u1.f4698w, this.f5606k.o(g2Var));
        g2Var.U(s3.B, Integer.valueOf(C(this.f5604i)));
        m0 m0VarD = androidx.camera.core.streamsharing.a.d(this.f5604i);
        if (m0VarD == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        g2Var.U(t1.f4662k, m0VarD);
        for (t3 t3Var : this.f5596a) {
            if (t3Var.j().v() != 0) {
                g2Var.U(s3.H, Integer.valueOf(t3Var.j().v()));
            }
            if (t3Var.j().x() != 0) {
                g2Var.U(s3.G, Integer.valueOf(t3Var.j().x()));
            }
        }
    }

    void H() {
        for (t3 t3Var : this.f5596a) {
            t3Var.P();
            t3Var.N();
        }
    }

    void I() {
        Iterator<t3> it = this.f5596a.iterator();
        while (it.hasNext()) {
            it.next().Q();
        }
    }

    void J() {
        x.c();
        Iterator<t3> it = this.f5596a.iterator();
        while (it.hasNext()) {
            q(it.next());
        }
    }

    void L(@o0 Map<t3, n0> map) {
        this.f5597b.clear();
        this.f5597b.putAll(map);
        for (Map.Entry<t3, n0> entry : this.f5597b.entrySet()) {
            t3 key = entry.getKey();
            n0 value = entry.getValue();
            key.Z(value.n());
            key.X(value.s());
            key.d0(value.t(), null);
            key.K();
        }
    }

    void N() {
        for (t3 t3Var : this.f5596a) {
            i iVar = this.f5598c.get(t3Var);
            Objects.requireNonNull(iVar);
            t3Var.b0(iVar);
        }
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void e(@o0 t3 t3Var) {
        x.c();
        if (F(t3Var)) {
            n0 n0VarE = E(t3Var);
            DeferrableSurface deferrableSurfaceX = x(t3Var);
            if (deferrableSurfaceX != null) {
                u(n0VarE, deferrableSurfaceX, t3Var.x());
            } else {
                n0VarE.m();
            }
        }
    }

    void g() {
        for (t3 t3Var : this.f5596a) {
            i iVar = this.f5598c.get(t3Var);
            Objects.requireNonNull(iVar);
            t3Var.b(iVar, null, null, t3Var.k(true, this.f5600e));
        }
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void k(@o0 t3 t3Var) {
        x.c();
        if (F(t3Var)) {
            return;
        }
        this.f5599d.put(t3Var, Boolean.TRUE);
        DeferrableSurface deferrableSurfaceX = x(t3Var);
        if (deferrableSurfaceX != null) {
            u(E(t3Var), deferrableSurfaceX, t3Var.x());
        }
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void q(@o0 t3 t3Var) {
        DeferrableSurface deferrableSurfaceX;
        x.c();
        n0 n0VarE = E(t3Var);
        if (F(t3Var) && (deferrableSurfaceX = x(t3Var)) != null) {
            u(n0VarE, deferrableSurfaceX, t3Var.x());
        }
    }

    r r() {
        return new a();
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void t(@o0 t3 t3Var) {
        x.c();
        if (F(t3Var)) {
            this.f5599d.put(t3Var, Boolean.FALSE);
            E(t3Var).m();
        }
    }

    @o0
    Set<t3> z() {
        return this.f5596a;
    }
}