package androidx.media3.common;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.m1;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: compiled from: ForwardingPlayer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class n0 implements m1 {

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private final m1 f48446f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    @androidx.annotation.b0("listeners")
    private final IdentityHashMap<m1.g, a> f48447g1 = new IdentityHashMap<>();

    /* JADX INFO: compiled from: ForwardingPlayer.java */
    private static final class a implements m1.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n0 f48448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m1.g f48449b;

        public a(n0 n0Var, m1.g gVar) {
            this.f48448a = n0Var;
            this.f48449b = gVar;
        }

        @Override // androidx.media3.common.m1.g
        public void D(boolean z10) {
            this.f48449b.p0(z10);
        }

        @Override // androidx.media3.common.m1.g
        public void F(boolean z10) {
            this.f48449b.F(z10);
        }

        @Override // androidx.media3.common.m1.g
        public void G(int i10, boolean z10) {
            this.f48449b.G(i10, z10);
        }

        @Override // androidx.media3.common.m1.g
        public void I(f1 f1Var) {
            this.f48449b.I(f1Var);
        }

        @Override // androidx.media3.common.m1.g
        public void J(PlaybackException playbackException) {
            this.f48449b.J(playbackException);
        }

        @Override // androidx.media3.common.m1.g
        public void L(m1.c cVar) {
            this.f48449b.L(cVar);
        }

        @Override // androidx.media3.common.m1.g
        public void M(m1 m1Var, m1.f fVar) {
            this.f48449b.M(this.f48448a, fVar);
        }

        @Override // androidx.media3.common.m1.g
        public void P(o4 o4Var, int i10) {
            this.f48449b.P(o4Var, i10);
        }

        @Override // androidx.media3.common.m1.g
        public void Q(long j10) {
            this.f48449b.Q(j10);
        }

        @Override // androidx.media3.common.m1.g
        public void R(x4 x4Var) {
            this.f48449b.R(x4Var);
        }

        @Override // androidx.media3.common.m1.g
        public void S(e0 e0Var) {
            this.f48449b.S(e0Var);
        }

        @Override // androidx.media3.common.m1.g
        public void U(boolean z10, int i10) {
            this.f48449b.U(z10, i10);
        }

        @Override // androidx.media3.common.m1.g
        public void X(m1.k kVar, m1.k kVar2, int i10) {
            this.f48449b.X(kVar, kVar2, i10);
        }

        @Override // androidx.media3.common.m1.g
        public void Y(boolean z10) {
            this.f48449b.Y(z10);
        }

        @Override // androidx.media3.common.m1.g
        public void a(b5 b5Var) {
            this.f48449b.a(b5Var);
        }

        @Override // androidx.media3.common.m1.g
        public void a0(int i10) {
            this.f48449b.a0(i10);
        }

        @Override // androidx.media3.common.m1.g
        public void b(int i10) {
            this.f48449b.b(i10);
        }

        @Override // androidx.media3.common.m1.g
        public void b0(int i10) {
            this.f48449b.b0(i10);
        }

        @Override // androidx.media3.common.m1.g
        public void d0(long j10) {
            this.f48449b.d0(j10);
        }

        @Override // androidx.media3.common.m1.g
        public void e(boolean z10) {
            this.f48449b.e(z10);
        }

        @Override // androidx.media3.common.m1.g
        public void e0(t4 t4Var) {
            this.f48449b.e0(t4Var);
        }

        @Override // androidx.media3.common.m1.g
        public void f0() {
            this.f48449b.f0();
        }

        @Override // androidx.media3.common.m1.g
        public void g0(@androidx.annotation.q0 z0 z0Var, int i10) {
            this.f48449b.g0(z0Var, i10);
        }

        @Override // androidx.media3.common.m1.g
        public void l0(int i10, int i11) {
            this.f48449b.l0(i10, i11);
        }

        @Override // androidx.media3.common.m1.g
        public void o0(int i10) {
            this.f48449b.o0(i10);
        }

        @Override // androidx.media3.common.m1.g
        public void onRepeatModeChanged(int i10) {
            this.f48449b.onRepeatModeChanged(i10);
        }

        @Override // androidx.media3.common.m1.g
        public void p0(boolean z10) {
            this.f48449b.p0(z10);
        }

        @Override // androidx.media3.common.m1.g
        public void q0(float f10) {
            this.f48449b.q0(f10);
        }

        @Override // androidx.media3.common.m1.g
        public void r(l1 l1Var) {
            this.f48449b.r(l1Var);
        }

        @Override // androidx.media3.common.m1.g
        public void r0(h hVar) {
            this.f48449b.r0(hVar);
        }

        @Override // androidx.media3.common.m1.g
        public void s(List<androidx.media3.common.text.a> list) {
            this.f48449b.s(list);
        }

        @Override // androidx.media3.common.m1.g
        public void w0(boolean z10, int i10) {
            this.f48449b.w0(z10, i10);
        }

        @Override // androidx.media3.common.m1.g
        public void x(androidx.media3.common.text.e eVar) {
            this.f48449b.x(eVar);
        }

        @Override // androidx.media3.common.m1.g
        public void x0(f1 f1Var) {
            this.f48449b.x0(f1Var);
        }

        @Override // androidx.media3.common.m1.g
        public void y0(@androidx.annotation.q0 PlaybackException playbackException) {
            this.f48449b.y0(playbackException);
        }

        @Override // androidx.media3.common.m1.g
        public void z(g1 g1Var) {
            this.f48449b.z(g1Var);
        }

        @Override // androidx.media3.common.m1.g
        public void z0(long j10) {
            this.f48449b.z0(j10);
        }
    }

    public n0(m1 m1Var) {
        this.f48446f1 = m1Var;
    }

    @Override // androidx.media3.common.m1
    public e0 A0() {
        return this.f48446f1.A0();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void B2(int i10) {
        this.f48446f1.B2(i10);
    }

    @Override // androidx.media3.common.m1
    public int C0() {
        return this.f48446f1.C0();
    }

    @Override // androidx.media3.common.m1
    public void C1(int i10) {
        this.f48446f1.C1(i10);
    }

    @Override // androidx.media3.common.m1
    public void D2() {
        this.f48446f1.D2();
    }

    @Override // androidx.media3.common.m1
    public void E(List<z0> list, boolean z10) {
        this.f48446f1.E(list, z10);
    }

    @Override // androidx.media3.common.m1
    public void E1(z0 z0Var) {
        this.f48446f1.E1(z0Var);
    }

    @Override // androidx.media3.common.m1
    public f1 E2() {
        return this.f48446f1.E2();
    }

    @Override // androidx.media3.common.m1
    public void F0(List<z0> list, int i10, long j10) {
        this.f48446f1.F0(list, i10, j10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.text.e F1() {
        return this.f48446f1.F1();
    }

    @Override // androidx.media3.common.m1
    public long F2() {
        return this.f48446f1.F2();
    }

    @Override // androidx.media3.common.m1
    public void G0(int i10) {
        this.f48446f1.G0(i10);
    }

    @Override // androidx.media3.common.m1
    public int G1() {
        return this.f48446f1.G1();
    }

    public m1 G2() {
        return this.f48446f1;
    }

    @Override // androidx.media3.common.m1
    public long H0() {
        return this.f48446f1.H0();
    }

    @Override // androidx.media3.common.m1
    public void H1(m1.g gVar) {
        synchronized (this.f48447g1) {
            a aVarRemove = this.f48447g1.remove(gVar);
            m1 m1Var = this.f48446f1;
            if (aVarRemove != null) {
                gVar = aVarRemove;
            }
            m1Var.H1(gVar);
        }
    }

    @Override // androidx.media3.common.m1
    public void I(int i10) {
        this.f48446f1.I(i10);
    }

    @Override // androidx.media3.common.m1
    public void J(@androidx.annotation.q0 SurfaceView surfaceView) {
        this.f48446f1.J(surfaceView);
    }

    @Override // androidx.media3.common.m1
    public boolean J0() {
        return this.f48446f1.J0();
    }

    @Override // androidx.media3.common.m1
    public f1 K0() {
        return this.f48446f1.K0();
    }

    @Override // androidx.media3.common.m1
    public boolean K1() {
        return this.f48446f1.K1();
    }

    @Override // androidx.media3.common.m1
    public void L(f1 f1Var) {
        this.f48446f1.L(f1Var);
    }

    @Override // androidx.media3.common.m1
    public void L1(m1.g gVar) {
        synchronized (this.f48447g1) {
            try {
                a aVar = this.f48447g1.get(gVar);
                if (aVar == null) {
                    aVar = new a(this, gVar);
                }
                this.f48446f1.L1(aVar);
                this.f48447g1.put(gVar, aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.common.m1
    public boolean M() {
        return this.f48446f1.M();
    }

    @Override // androidx.media3.common.m1
    public int M1() {
        return this.f48446f1.M1();
    }

    @Override // androidx.media3.common.m1
    public o4 N1() {
        return this.f48446f1.N1();
    }

    @Override // androidx.media3.common.m1
    public void O(int i10, int i11) {
        this.f48446f1.O(i10, i11);
    }

    @Override // androidx.media3.common.m1
    public void O0(t4 t4Var) {
        this.f48446f1.O0(t4Var);
    }

    @Override // androidx.media3.common.m1
    public Looper O1() {
        return this.f48446f1.O1();
    }

    @Override // androidx.media3.common.m1
    public void P(@androidx.annotation.q0 SurfaceHolder surfaceHolder) {
        this.f48446f1.P(surfaceHolder);
    }

    @Override // androidx.media3.common.m1
    public void Q0(int i10, int i11) {
        this.f48446f1.Q0(i10, i11);
    }

    @Override // androidx.media3.common.m1
    public void Q1() {
        this.f48446f1.Q1();
    }

    @Override // androidx.media3.common.m1
    public void R() {
        this.f48446f1.R();
    }

    @Override // androidx.media3.common.m1
    public void R1(@androidx.annotation.q0 TextureView textureView) {
        this.f48446f1.R1(textureView);
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public Object S() {
        return this.f48446f1.S();
    }

    @Override // androidx.media3.common.m1
    public boolean S0() {
        return this.f48446f1.S0();
    }

    @Override // androidx.media3.common.m1
    public void U(z0 z0Var) {
        this.f48446f1.U(z0Var);
    }

    @Override // androidx.media3.common.m1
    public void V() {
        this.f48446f1.V();
    }

    @Override // androidx.media3.common.m1
    public void V1(int i10, z0 z0Var) {
        this.f48446f1.V1(i10, z0Var);
    }

    @Override // androidx.media3.common.m1
    public x4 W() {
        return this.f48446f1.W();
    }

    @Override // androidx.media3.common.m1
    public long W0() {
        return this.f48446f1.W0();
    }

    @Override // androidx.media3.common.m1
    public void W1(int i10, long j10) {
        this.f48446f1.W1(i10, j10);
    }

    @Override // androidx.media3.common.m1
    public void X0() {
        this.f48446f1.X0();
    }

    @Override // androidx.media3.common.m1
    public m1.c X1() {
        return this.f48446f1.X1();
    }

    @Override // androidx.media3.common.m1
    public boolean Y() {
        return this.f48446f1.Y();
    }

    @Override // androidx.media3.common.m1
    public b5 Y1() {
        return this.f48446f1.Y1();
    }

    @Override // androidx.media3.common.m1
    public boolean a() {
        return this.f48446f1.a();
    }

    @Override // androidx.media3.common.m1
    public int a0() {
        return this.f48446f1.a0();
    }

    @Override // androidx.media3.common.m1
    public void a1(List<z0> list) {
        this.f48446f1.a1(list);
    }

    @Override // androidx.media3.common.m1
    public float a2() {
        return this.f48446f1.a2();
    }

    @Override // androidx.media3.common.m1
    public long b() {
        return this.f48446f1.b();
    }

    @Override // androidx.media3.common.m1
    public boolean b0(int i10) {
        return this.f48446f1.b0(i10);
    }

    @Override // androidx.media3.common.m1
    public long b1() {
        return this.f48446f1.b1();
    }

    @Override // androidx.media3.common.m1
    public void b2(int i10, int i11) {
        this.f48446f1.b2(i10, i11);
    }

    @Override // androidx.media3.common.m1
    public void c(l1 l1Var) {
        this.f48446f1.c(l1Var);
    }

    @Override // androidx.media3.common.m1
    public boolean c1() {
        return this.f48446f1.c1();
    }

    @Override // androidx.media3.common.m1
    public l1 d() {
        return this.f48446f1.d();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void d0(boolean z10) {
        this.f48446f1.d0(z10);
    }

    @Override // androidx.media3.common.m1
    public boolean d2() {
        return this.f48446f1.d2();
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public PlaybackException e() {
        return this.f48446f1.e();
    }

    @Override // androidx.media3.common.m1
    public void e1(boolean z10, int i10) {
        this.f48446f1.e1(z10, i10);
    }

    @Override // androidx.media3.common.m1
    public h f() {
        return this.f48446f1.f();
    }

    @Override // androidx.media3.common.m1
    public void f1() {
        this.f48446f1.f1();
    }

    @Override // androidx.media3.common.m1
    public void g(float f10) {
        this.f48446f1.g(f10);
    }

    @Override // androidx.media3.common.m1
    public void g0() {
        this.f48446f1.g0();
    }

    @Override // androidx.media3.common.m1
    public void g1(@androidx.annotation.q0 Surface surface) {
        this.f48446f1.g1(surface);
    }

    @Override // androidx.media3.common.m1
    public void g2() {
        this.f48446f1.g2();
    }

    @Override // androidx.media3.common.m1
    public int getPlaybackState() {
        return this.f48446f1.getPlaybackState();
    }

    @Override // androidx.media3.common.m1
    public int getRepeatMode() {
        return this.f48446f1.getRepeatMode();
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public z0 h1() {
        return this.f48446f1.h1();
    }

    @Override // androidx.media3.common.m1
    public long h2() {
        return this.f48446f1.h2();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void i0() {
        this.f48446f1.i0();
    }

    @Override // androidx.media3.common.m1
    public int i1() {
        return this.f48446f1.i1();
    }

    @Override // androidx.media3.common.m1
    public int j1() {
        return this.f48446f1.j1();
    }

    @Override // androidx.media3.common.m1
    public void j2(int i10, List<z0> list) {
        this.f48446f1.j2(i10, list);
    }

    @Override // androidx.media3.common.m1
    public void k(int i10, z0 z0Var) {
        this.f48446f1.k(i10, z0Var);
    }

    @Override // androidx.media3.common.m1
    public t4 k0() {
        return this.f48446f1.k0();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public boolean k1() {
        return this.f48446f1.k1();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public int k2() {
        return this.f48446f1.k2();
    }

    @Override // androidx.media3.common.m1
    public boolean l() {
        return this.f48446f1.l();
    }

    @Override // androidx.media3.common.m1
    public void l0(@androidx.annotation.q0 SurfaceHolder surfaceHolder) {
        this.f48446f1.l0(surfaceHolder);
    }

    @Override // androidx.media3.common.m1
    public void l1() {
        this.f48446f1.l1();
    }

    @Override // androidx.media3.common.m1
    public void m1() {
        this.f48446f1.m1();
    }

    @Override // androidx.media3.common.m1
    public long m2() {
        return this.f48446f1.m2();
    }

    @Override // androidx.media3.common.m1
    public int n0() {
        return this.f48446f1.n0();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void n1() {
        this.f48446f1.n1();
    }

    @Override // androidx.media3.common.m1
    public void n2(z0 z0Var, boolean z10) {
        this.f48446f1.n2(z0Var, z10);
    }

    @Override // androidx.media3.common.m1
    public long o0() {
        return this.f48446f1.o0();
    }

    @Override // androidx.media3.common.m1
    public void p(int i10, int i11, List<z0> list) {
        this.f48446f1.p(i10, i11, list);
    }

    @Override // androidx.media3.common.m1
    public boolean p0() {
        return this.f48446f1.p0();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public boolean p1() {
        return this.f48446f1.p1();
    }

    @Override // androidx.media3.common.m1
    public void pause() {
        this.f48446f1.pause();
    }

    @Override // androidx.media3.common.m1
    public void play() {
        this.f48446f1.play();
    }

    @Override // androidx.media3.common.m1
    public void prepare() {
        this.f48446f1.prepare();
    }

    @Override // androidx.media3.common.m1
    public void q0(boolean z10) {
        this.f48446f1.q0(z10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.util.v0 q1() {
        return this.f48446f1.q1();
    }

    @Override // androidx.media3.common.m1
    public void q2(z0 z0Var, long j10) {
        this.f48446f1.q2(z0Var, j10);
    }

    @Override // androidx.media3.common.m1
    public void r(float f10) {
        this.f48446f1.r(f10);
    }

    @Override // androidx.media3.common.m1
    public void release() {
        this.f48446f1.release();
    }

    @Override // androidx.media3.common.m1
    public int s() {
        return this.f48446f1.s();
    }

    @Override // androidx.media3.common.m1
    public z0 s0(int i10) {
        return this.f48446f1.s0(i10);
    }

    @Override // androidx.media3.common.m1
    public void s1(int i10) {
        this.f48446f1.s1(i10);
    }

    @Override // androidx.media3.common.m1
    public int s2() {
        return this.f48446f1.s2();
    }

    @Override // androidx.media3.common.m1
    public void seekTo(long j10) {
        this.f48446f1.seekTo(j10);
    }

    @Override // androidx.media3.common.m1
    public void setRepeatMode(int i10) {
        this.f48446f1.setRepeatMode(i10);
    }

    @Override // androidx.media3.common.m1
    public void stop() {
        this.f48446f1.stop();
    }

    @Override // androidx.media3.common.m1
    public long t0() {
        return this.f48446f1.t0();
    }

    @Override // androidx.media3.common.m1
    public int t1() {
        return this.f48446f1.t1();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public int t2() {
        return this.f48446f1.t2();
    }

    @Override // androidx.media3.common.m1
    public void v(@androidx.annotation.q0 Surface surface) {
        this.f48446f1.v(surface);
    }

    @Override // androidx.media3.common.m1
    public void v2(@androidx.annotation.q0 SurfaceView surfaceView) {
        this.f48446f1.v2(surfaceView);
    }

    @Override // androidx.media3.common.m1
    public boolean w() {
        return this.f48446f1.w();
    }

    @Override // androidx.media3.common.m1
    public long w0() {
        return this.f48446f1.w0();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public int w1() {
        return this.f48446f1.w1();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public boolean w2() {
        return this.f48446f1.w2();
    }

    @Override // androidx.media3.common.m1
    public long x() {
        return this.f48446f1.x();
    }

    @Override // androidx.media3.common.m1
    public int x0() {
        return this.f48446f1.x0();
    }

    @Override // androidx.media3.common.m1
    public void x1() {
        this.f48446f1.x1();
    }

    @Override // androidx.media3.common.m1
    public void x2(int i10, int i11, int i12) {
        this.f48446f1.x2(i10, i11, i12);
    }

    @Override // androidx.media3.common.m1
    public void y0(@androidx.annotation.q0 TextureView textureView) {
        this.f48446f1.y0(textureView);
    }

    @Override // androidx.media3.common.m1
    public void y2(List<z0> list) {
        this.f48446f1.y2(list);
    }

    @Override // androidx.media3.common.m1
    public void z0(h hVar, boolean z10) {
        this.f48446f1.z0(hVar, z10);
    }

    @Override // androidx.media3.common.m1
    public void z1(boolean z10) {
        this.f48446f1.z1(z10);
    }

    @Override // androidx.media3.common.m1
    public boolean z2() {
        return this.f48446f1.z2();
    }
}