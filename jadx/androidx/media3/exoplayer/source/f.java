package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.o4;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: CompositeMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class f<T> extends androidx.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<T, b<T>> f53173h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private Handler f53174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.datasource.m1 f53175j;

    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private final class a implements a1, androidx.media3.exoplayer.drm.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.media3.common.util.g1
        private final T f53176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a1.a f53177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q.a f53178c;

        public a(@androidx.media3.common.util.g1 T t10) {
            this.f53177b = f.this.a0(null);
            this.f53178c = f.this.U(null);
            this.f53176a = t10;
        }

        private boolean a(int i10, @androidx.annotation.q0 s0.b bVar) {
            s0.b bVarY0;
            if (bVar != null) {
                bVarY0 = f.this.y0(this.f53176a, bVar);
                if (bVarY0 == null) {
                    return false;
                }
            } else {
                bVarY0 = null;
            }
            int iA0 = f.this.A0(this.f53176a, i10);
            a1.a aVar = this.f53177b;
            if (aVar.f52913a != iA0 || !Objects.equals(aVar.f52914b, bVarY0)) {
                this.f53177b = f.this.X(iA0, bVarY0);
            }
            q.a aVar2 = this.f53178c;
            if (aVar2.f51747a == iA0 && Objects.equals(aVar2.f51748b, bVarY0)) {
                return true;
            }
            this.f53178c = f.this.S(iA0, bVarY0);
            return true;
        }

        private g0 b(g0 g0Var, @androidx.annotation.q0 s0.b bVar) {
            long jZ0 = f.this.z0(this.f53176a, g0Var.f53211f, bVar);
            long jZ02 = f.this.z0(this.f53176a, g0Var.f53212g, bVar);
            return (jZ0 == g0Var.f53211f && jZ02 == g0Var.f53212g) ? g0Var : new g0(g0Var.f53206a, g0Var.f53207b, g0Var.f53208c, g0Var.f53209d, g0Var.f53210e, jZ0, jZ02);
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void H(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var, IOException iOException, boolean z10) {
            if (a(i10, bVar)) {
                this.f53177b.t(c0Var, b(g0Var, bVar), iOException, z10);
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void K(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var) {
            if (a(i10, bVar)) {
                this.f53177b.n(c0Var, b(g0Var, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void N(int i10, @androidx.annotation.q0 s0.b bVar, g0 g0Var) {
            if (a(i10, bVar)) {
                this.f53177b.k(b(g0Var, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void V(int i10, @androidx.annotation.q0 s0.b bVar) {
            if (a(i10, bVar)) {
                this.f53178c.m();
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void Z(int i10, @androidx.annotation.q0 s0.b bVar, g0 g0Var) {
            if (a(i10, bVar)) {
                this.f53177b.C(b(g0Var, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void h0(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var, int i11) {
            if (a(i10, bVar)) {
                this.f53177b.z(c0Var, b(g0Var, bVar), i11);
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void i0(int i10, @androidx.annotation.q0 s0.b bVar, androidx.media3.exoplayer.drm.n0 n0Var) {
            if (a(i10, bVar)) {
                this.f53178c.h(n0Var);
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void k0(int i10, @androidx.annotation.q0 s0.b bVar, int i11) {
            if (a(i10, bVar)) {
                this.f53178c.k(i11);
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void m0(int i10, @androidx.annotation.q0 s0.b bVar) {
            if (a(i10, bVar)) {
                this.f53178c.i();
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void n0(int i10, @androidx.annotation.q0 s0.b bVar, Exception exc) {
            if (a(i10, bVar)) {
                this.f53178c.l(exc);
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void s0(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var) {
            if (a(i10, bVar)) {
                this.f53177b.q(c0Var, b(g0Var, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void t0(int i10, @androidx.annotation.q0 s0.b bVar) {
            if (a(i10, bVar)) {
                this.f53178c.j();
            }
        }
    }

    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s0 f53180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s0.c f53181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f<T>.a f53182c;

        public b(s0 s0Var, s0.c cVar, f<T>.a aVar) {
            this.f53180a = s0Var;
            this.f53181b = cVar;
            this.f53182c = aVar;
        }
    }

    protected f() {
    }

    protected int A0(@androidx.media3.common.util.g1 T t10, int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void B0(@androidx.media3.common.util.g1 T t10, s0 s0Var, o4 o4Var);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void C0(@androidx.media3.common.util.g1 final T t10, s0 s0Var) {
        com.google.common.base.j0.d(!this.f53173h.containsKey(t10));
        s0.c cVar = new s0.c() { // from class: androidx.media3.exoplayer.source.e
            @Override // androidx.media3.exoplayer.source.s0.c
            public final void G(s0 s0Var2, o4 o4Var) {
                this.f53162a.B0(t10, s0Var2, o4Var);
            }
        };
        a aVar = new a(t10);
        this.f53173h.put(t10, new b<>(s0Var, cVar, aVar));
        Handler handler = this.f53174i;
        handler.getClass();
        s0Var.a(handler, aVar);
        Handler handler2 = this.f53174i;
        handler2.getClass();
        s0Var.e(handler2, aVar);
        s0Var.I(cVar, this.f53175j, f0());
        if (g0()) {
            return;
        }
        s0Var.P(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void D0(@androidx.media3.common.util.g1 T t10) {
        b<T> bVarRemove = this.f53173h.remove(t10);
        bVarRemove.getClass();
        bVarRemove.f53180a.s(bVarRemove.f53181b);
        bVarRemove.f53180a.z(bVarRemove.f53182c);
        bVarRemove.f53180a.F(bVarRemove.f53182c);
    }

    @Override // androidx.media3.exoplayer.source.a
    @androidx.annotation.i
    protected void d0() {
        for (b<T> bVar : this.f53173h.values()) {
            bVar.f53180a.P(bVar.f53181b);
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    @androidx.annotation.i
    protected void e0() {
        for (b<T> bVar : this.f53173h.values()) {
            bVar.f53180a.L(bVar.f53181b);
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    @androidx.annotation.i
    protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        this.f53175j = m1Var;
        this.f53174i = androidx.media3.common.util.r1.J();
    }

    @Override // androidx.media3.exoplayer.source.a
    @androidx.annotation.i
    protected void q0() {
        for (b<T> bVar : this.f53173h.values()) {
            bVar.f53180a.s(bVar.f53181b);
            bVar.f53180a.z(bVar.f53182c);
            bVar.f53180a.F(bVar.f53182c);
        }
        this.f53173h.clear();
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.annotation.i
    public void v() throws IOException {
        Iterator<b<T>> it = this.f53173h.values().iterator();
        while (it.hasNext()) {
            it.next().f53180a.v();
        }
    }

    protected final void w0(@androidx.media3.common.util.g1 T t10) {
        b<T> bVar = this.f53173h.get(t10);
        bVar.getClass();
        bVar.f53180a.P(bVar.f53181b);
    }

    protected final void x0(@androidx.media3.common.util.g1 T t10) {
        b<T> bVar = this.f53173h.get(t10);
        bVar.getClass();
        bVar.f53180a.L(bVar.f53181b);
    }

    @androidx.annotation.q0
    protected s0.b y0(@androidx.media3.common.util.g1 T t10, s0.b bVar) {
        return bVar;
    }

    protected long z0(@androidx.media3.common.util.g1 T t10, long j10, @androidx.annotation.q0 s0.b bVar) {
        return j10;
    }
}