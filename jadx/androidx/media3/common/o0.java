package androidx.media3.common;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.g1;
import androidx.media3.common.g4;
import androidx.media3.common.m1;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ForwardingSimpleBasePlayer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class o0 extends g4 {

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private final m1.g f48474o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private m1 f48475p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private b f48476q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private g1 f48477r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f48478s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private int f48479t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private long f48480u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f48481v1;

    /* JADX INFO: compiled from: ForwardingSimpleBasePlayer.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g4.b f48482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g4.b f48483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final g4.b f48484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g4.b f48485d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g4.b f48486e;

        public b(final m1 m1Var) {
            Objects.requireNonNull(m1Var);
            this.f48482a = new g4.b(new g4.g() { // from class: androidx.media3.common.p0
                @Override // androidx.media3.common.g4.g
                public final long get() {
                    return m1Var.b1();
                }
            });
            this.f48483b = new g4.b(new g4.g() { // from class: androidx.media3.common.q0
                @Override // androidx.media3.common.g4.g
                public final long get() {
                    return m1Var.m2();
                }
            });
            this.f48484c = new g4.b(new g4.g() { // from class: androidx.media3.common.r0
                @Override // androidx.media3.common.g4.g
                public final long get() {
                    return m1Var.h2();
                }
            });
            this.f48485d = new g4.b(new g4.g() { // from class: androidx.media3.common.s0
                @Override // androidx.media3.common.g4.g
                public final long get() {
                    return m1Var.W0();
                }
            });
            this.f48486e = new g4.b(new g4.g() { // from class: androidx.media3.common.t0
                @Override // androidx.media3.common.g4.g
                public final long get() {
                    return m1Var.x();
                }
            });
        }

        public void a(long j10, long j11) {
            this.f48482a.e(j10);
            this.f48483b.e(j10);
            this.f48484c.e(j11);
            this.f48485d.e(j11);
            this.f48486e.e(0L);
        }
    }

    /* JADX INFO: compiled from: ForwardingSimpleBasePlayer.java */
    private class c implements m1.g {
        private c() {
        }

        @Override // androidx.media3.common.m1.g
        public void M(m1 m1Var, m1.f fVar) {
            o0.this.c5();
        }

        @Override // androidx.media3.common.m1.g
        public void U(boolean z10, int i10) {
            o0.this.f48478s1 = i10;
        }

        @Override // androidx.media3.common.m1.g
        public void X(m1.k kVar, m1.k kVar2, int i10) {
            o0.this.f48479t1 = i10;
            o0.this.f48480u1 = kVar2.f48436g;
            o0.this.f48476q1.a(kVar.f48436g, kVar.f48437h);
            o0 o0Var = o0.this;
            o0Var.f48476q1 = new b(o0Var.f48475p1);
        }

        @Override // androidx.media3.common.m1.g
        public void f0() {
            o0.this.f48481v1 = true;
        }

        @Override // androidx.media3.common.m1.g
        public void z(g1 g1Var) {
            o0.this.f48477r1 = g1Var;
        }
    }

    public o0(m1 m1Var) {
        super(m1Var.O1());
        v5(m1Var);
        c cVar = new c();
        this.f48474o1 = cVar;
        m1Var.L1(cVar);
    }

    @xc.d({"this.player", "lastTimedMetadata", "playWhenReadyChangeReason", "pendingDiscontinuityReason", "livePositionSuppliers"})
    private void v5(m1 m1Var) {
        this.f48475p1 = m1Var;
        this.f48477r1 = new g1(z.f49203b, new g1.a[0]);
        this.f48478s1 = 1;
        this.f48479t1 = 5;
        this.f48476q1 = new b(m1Var);
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> E4(int i10, List<z0> list) {
        if (list.size() == 1) {
            this.f48475p1.V1(i10, list.get(0));
        } else {
            this.f48475p1.j2(i10, list);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> F4(@androidx.annotation.q0 Object obj) {
        if (obj instanceof SurfaceView) {
            this.f48475p1.v2((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.f48475p1.y0((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.f48475p1.l0((SurfaceHolder) obj);
        } else if (obj instanceof Surface) {
            this.f48475p1.g1((Surface) obj);
        } else {
            if (obj != null) {
                throw new IllegalStateException();
            }
            this.f48475p1.g2();
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> G4(int i10) {
        if (this.f48475p1.b0(34)) {
            this.f48475p1.C1(i10);
        } else {
            this.f48475p1.n1();
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> H4(int i10) {
        if (this.f48475p1.b0(34)) {
            this.f48475p1.I(i10);
        } else {
            this.f48475p1.i0();
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> I4(int i10, int i11, int i12) {
        if (i11 == i10 + 1) {
            this.f48475p1.Q0(i10, i12);
        } else {
            this.f48475p1.x2(i10, i11, i12);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> J4() {
        this.f48475p1.prepare();
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> K4() {
        this.f48475p1.release();
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> L4(int i10, int i11) {
        if (i11 == i10 + 1) {
            this.f48475p1.s1(i10);
        } else {
            this.f48475p1.O(i10, i11);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> M4(int i10, int i11, List<z0> list) {
        if (i11 == i10 + 1 && list.size() == 1) {
            this.f48475p1.k(i10, list.get(0));
        } else {
            this.f48475p1.p(i10, i11, list);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> N4(int i10, long j10, int i11) {
        switch (i11) {
            case 4:
                this.f48475p1.m1();
                break;
            case 5:
                this.f48475p1.seekTo(j10);
                break;
            case 6:
                this.f48475p1.l1();
                break;
            case 7:
                this.f48475p1.x1();
                break;
            case 8:
                this.f48475p1.V();
                break;
            case 9:
                this.f48475p1.Q1();
                break;
            case 10:
                if (i10 != -1) {
                    this.f48475p1.W1(i10, j10);
                }
                break;
            case 11:
                this.f48475p1.D2();
                break;
            case 12:
                this.f48475p1.X0();
                break;
            default:
                throw new IllegalStateException();
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> O4(h hVar, boolean z10) {
        this.f48475p1.z0(hVar, z10);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> P4(boolean z10, int i10) {
        if (this.f48475p1.b0(34)) {
            this.f48475p1.e1(z10, i10);
        } else {
            this.f48475p1.d0(z10);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> Q4(int i10, int i11) {
        if (this.f48475p1.b0(33)) {
            this.f48475p1.b2(i10, i11);
        } else {
            this.f48475p1.B2(i10);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> R4(List<z0> list, int i10, long j10) {
        boolean z10 = list.size() == 1 && this.f48475p1.b0(31);
        if (i10 == -1) {
            if (z10) {
                this.f48475p1.U(list.get(0));
            } else {
                this.f48475p1.a1(list);
            }
        } else if (z10) {
            this.f48475p1.q2(list.get(0), j10);
        } else {
            this.f48475p1.F0(list, i10, j10);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> S4(boolean z10) {
        this.f48475p1.z1(z10);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> T4(l1 l1Var) {
        this.f48475p1.c(l1Var);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> U4(f1 f1Var) {
        this.f48475p1.L(f1Var);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> V4(int i10) {
        this.f48475p1.setRepeatMode(i10);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> W4(boolean z10) {
        this.f48475p1.q0(z10);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> X4(t4 t4Var) {
        this.f48475p1.O0(t4Var);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> Y4(Object obj) {
        if (obj instanceof SurfaceView) {
            this.f48475p1.J((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.f48475p1.R1((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.f48475p1.P((SurfaceHolder) obj);
        } else {
            if (!(obj instanceof Surface)) {
                throw new IllegalStateException();
            }
            this.f48475p1.v((Surface) obj);
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected final com.google.common.util.concurrent.t1<?> Z4(float f10) {
        this.f48475p1.g(f10);
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> a5(float f10, int i10) {
        if (i10 == 0) {
            this.f48475p1.g(f10);
        } else if (i10 == 1) {
            this.f48475p1.g0();
        } else {
            if (i10 != 2) {
                throw new IllegalStateException(android.support.v4.media.a.a("Unknown volume operation type: ", i10));
            }
            this.f48475p1.R();
        }
        return com.google.common.util.concurrent.h1.p();
    }

    @Override // androidx.media3.common.g4
    protected com.google.common.util.concurrent.t1<?> b5() {
        this.f48475p1.stop();
        return com.google.common.util.concurrent.h1.p();
    }

    protected final m1 u5() {
        return this.f48475p1;
    }

    protected final void w5(m1 m1Var) {
        m1 m1Var2 = this.f48475p1;
        if (m1Var2 == m1Var) {
            return;
        }
        if (m1Var.O1() != m1Var2.O1()) {
            throw new IllegalArgumentException("Trying to swap players with non-matching loopers.");
        }
        m1Var2.H1(this.f48474o1);
        m1Var.L1(this.f48474o1);
        v5(m1Var);
        this.f48480u1 = m1Var.b1();
        c5();
    }

    @Override // androidx.media3.common.g4
    protected g4.h z4() {
        g4.h.a aVar = new g4.h.a();
        b bVar = this.f48476q1;
        if (this.f48475p1.b0(16)) {
            aVar.U(bVar.f48483b);
            aVar.W(bVar.f48482a);
        }
        if (this.f48475p1.b0(21)) {
            aVar.X(this.f48475p1.f());
        }
        aVar.Y(this.f48475p1.s());
        aVar.Z(this.f48475p1.X1());
        if (this.f48475p1.b0(16)) {
            aVar.a0(bVar.f48485d);
            aVar.c0(bVar.f48484c);
            if (this.f48475p1.b0(17)) {
                aVar.d0(this.f48475p1.a0(), this.f48475p1.C0());
            }
        }
        if (this.f48475p1.b0(28)) {
            aVar.e0(this.f48475p1.F1());
        }
        if (this.f48475p1.b0(17)) {
            aVar.f0(this.f48475p1.s2());
        }
        aVar.g0(this.f48475p1.A0());
        if (this.f48475p1.b0(23)) {
            aVar.h0(this.f48475p1.n0());
            aVar.i0(this.f48475p1.S0());
        }
        aVar.j0(this.f48475p1.a());
        aVar.k0(this.f48475p1.t0());
        if (this.f48481v1) {
            aVar.l0(true);
            this.f48481v1 = false;
        }
        aVar.n0(this.f48475p1.d());
        aVar.o0(this.f48475p1.getPlaybackState());
        aVar.p0(this.f48475p1.M1());
        aVar.q0(this.f48475p1.e());
        if (this.f48475p1.b0(17)) {
            aVar.r0(this.f48475p1.N1(), this.f48475p1.b0(30) ? this.f48475p1.W() : x4.f49176b, this.f48475p1.b0(18) ? this.f48475p1.E2() : null);
        }
        if (this.f48475p1.b0(18)) {
            aVar.t0(this.f48475p1.K0());
        }
        aVar.m0(this.f48475p1.p0(), this.f48478s1);
        long j10 = this.f48480u1;
        if (j10 != z.f49203b) {
            aVar.u0(this.f48479t1, j10);
            this.f48480u1 = z.f49203b;
        }
        aVar.v0(this.f48475p1.getRepeatMode());
        aVar.w0(this.f48475p1.F2());
        aVar.x0(this.f48475p1.H0());
        aVar.y0(this.f48475p1.z2());
        aVar.z0(this.f48475p1.q1());
        aVar.A0(this.f48477r1);
        if (this.f48475p1.b0(16)) {
            aVar.B0(bVar.f48486e);
        }
        aVar.C0(this.f48475p1.k0());
        aVar.E0(this.f48475p1.Y1());
        if (this.f48475p1.b0(22)) {
            aVar.F0(this.f48475p1.a2());
        }
        return aVar.S();
    }
}