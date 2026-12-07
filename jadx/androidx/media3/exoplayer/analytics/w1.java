package androidx.media3.exoplayer.analytics;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.b5;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.t4;
import androidx.media3.common.util.b0;
import androidx.media3.common.x4;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.b;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.google.common.collect.n7;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: DefaultAnalyticsCollector.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class w1 implements androidx.media3.exoplayer.analytics.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.common.util.k f50675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o4.b f50676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o4.d f50677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f50678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray<b.C0437b> f50679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.common.util.b0<b> f50680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.media3.common.m1 f50681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.media3.common.util.x f50682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f50683i;

    /* JADX INFO: compiled from: DefaultAnalyticsCollector.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o4.b f50684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k6<s0.b> f50685b = k6.I();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m6<s0.b, o4> f50686c = m6.r();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private s0.b f50687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s0.b f50688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private s0.b f50689f;

        public a(o4.b bVar) {
            this.f50684a = bVar;
        }

        private void b(m6.b<s0.b, o4> bVar, @androidx.annotation.q0 s0.b bVar2, o4 o4Var) {
            if (bVar2 == null) {
                return;
            }
            if (o4Var.i(bVar2.f53722a) != -1) {
                bVar.i(bVar2, o4Var);
                return;
            }
            o4 o4Var2 = this.f50686c.get(bVar2);
            if (o4Var2 != null) {
                bVar.i(bVar2, o4Var2);
            }
        }

        @androidx.annotation.q0
        private static s0.b c(androidx.media3.common.m1 m1Var, k6<s0.b> k6Var, @androidx.annotation.q0 s0.b bVar, o4.b bVar2) {
            o4 o4VarN1 = m1Var.N1();
            int iX0 = m1Var.x0();
            Object objV = o4VarN1.z() ? null : o4VarN1.v(iX0);
            int iF = (m1Var.w() || o4VarN1.z()) ? -1 : o4VarN1.n(iX0, bVar2, false).f(androidx.media3.common.util.r1.N1(m1Var.b1()) - bVar2.f48503e);
            for (int i10 = 0; i10 < k6Var.size(); i10++) {
                s0.b bVar3 = k6Var.get(i10);
                if (i(bVar3, objV, m1Var.w(), m1Var.a0(), m1Var.C0(), iF)) {
                    return bVar3;
                }
            }
            if (k6Var.isEmpty() && bVar != null && i(bVar, objV, m1Var.w(), m1Var.a0(), m1Var.C0(), iF)) {
                return bVar;
            }
            return null;
        }

        private static boolean i(s0.b bVar, @androidx.annotation.q0 Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f53722a.equals(obj)) {
                return false;
            }
            if (z10 && bVar.f53723b == i10 && bVar.f53724c == i11) {
                return true;
            }
            return !z10 && bVar.f53723b == -1 && bVar.f53726e == i12;
        }

        private void m(o4 o4Var) {
            m6.b<s0.b, o4> bVar = new m6.b<>();
            if (this.f50685b.isEmpty()) {
                b(bVar, this.f50688e, o4Var);
                if (!Objects.equals(this.f50689f, this.f50688e)) {
                    b(bVar, this.f50689f, o4Var);
                }
                if (!Objects.equals(this.f50687d, this.f50688e) && !Objects.equals(this.f50687d, this.f50689f)) {
                    b(bVar, this.f50687d, o4Var);
                }
            } else {
                for (int i10 = 0; i10 < this.f50685b.size(); i10++) {
                    b(bVar, this.f50685b.get(i10), o4Var);
                }
                if (!this.f50685b.contains(this.f50687d)) {
                    b(bVar, this.f50687d, o4Var);
                }
            }
            this.f50686c = bVar.d();
        }

        @androidx.annotation.q0
        public s0.b d() {
            return this.f50687d;
        }

        @androidx.annotation.q0
        public s0.b e() {
            if (this.f50685b.isEmpty()) {
                return null;
            }
            return (s0.b) n7.w(this.f50685b);
        }

        @androidx.annotation.q0
        public o4 f(s0.b bVar) {
            return this.f50686c.get(bVar);
        }

        @androidx.annotation.q0
        public s0.b g() {
            return this.f50688e;
        }

        @androidx.annotation.q0
        public s0.b h() {
            return this.f50689f;
        }

        public void j(androidx.media3.common.m1 m1Var) {
            this.f50687d = c(m1Var, this.f50685b, this.f50688e, this.f50684a);
        }

        public void k(List<s0.b> list, @androidx.annotation.q0 s0.b bVar, androidx.media3.common.m1 m1Var) {
            this.f50685b = k6.z(list);
            if (!list.isEmpty()) {
                this.f50688e = list.get(0);
                bVar.getClass();
                this.f50689f = bVar;
            }
            if (this.f50687d == null) {
                this.f50687d = c(m1Var, this.f50685b, this.f50688e, this.f50684a);
            }
            m(m1Var.N1());
        }

        public void l(androidx.media3.common.m1 m1Var) {
            this.f50687d = c(m1Var, this.f50685b, this.f50688e, this.f50684a);
            m(m1Var.N1());
        }
    }

    public w1(androidx.media3.common.util.k kVar) {
        kVar.getClass();
        this.f50675a = kVar;
        this.f50680f = new androidx.media3.common.util.b0<>(androidx.media3.common.util.r1.s0());
        o4.b bVar = new o4.b();
        this.f50676b = bVar;
        this.f50677c = new o4.d();
        this.f50678d = new a(bVar);
        this.f50679e = new SparseArray<>();
    }

    public static /* synthetic */ void C0(b.C0437b c0437b, String str, long j10, long j11, b bVar) {
        bVar.getClass();
        bVar.z0(c0437b, str, j11, j10);
    }

    public static /* synthetic */ void D0(b.C0437b c0437b, int i10, b bVar) {
        bVar.getClass();
        bVar.p(c0437b, i10);
    }

    public static /* synthetic */ void D1(b.C0437b c0437b, androidx.media3.exoplayer.drm.n0 n0Var, b bVar) {
        bVar.getClass();
        bVar.Y(c0437b, n0Var);
    }

    public static /* synthetic */ void O0(b.C0437b c0437b, b5 b5Var, b bVar) {
        bVar.H(c0437b, b5Var);
        int i10 = b5Var.f47842a;
    }

    private b.C0437b V1(@androidx.annotation.q0 s0.b bVar) {
        this.f50681g.getClass();
        o4 o4VarF = bVar == null ? null : this.f50678d.f(bVar);
        if (bVar != null && o4VarF != null) {
            return U1(o4VarF, o4VarF.o(bVar.f53722a, this.f50676b).f48501c, bVar);
        }
        int iS2 = this.f50681g.s2();
        o4 o4VarN1 = this.f50681g.N1();
        if (iS2 >= o4VarN1.y()) {
            o4VarN1 = o4.f48490a;
        }
        return U1(o4VarN1, iS2, null);
    }

    private b.C0437b W1() {
        return V1(this.f50678d.e());
    }

    private b.C0437b X1(int i10, @androidx.annotation.q0 s0.b bVar) {
        this.f50681g.getClass();
        if (bVar != null) {
            return this.f50678d.f(bVar) != null ? V1(bVar) : U1(o4.f48490a, i10, bVar);
        }
        o4 o4VarN1 = this.f50681g.N1();
        if (i10 >= o4VarN1.y()) {
            o4VarN1 = o4.f48490a;
        }
        return U1(o4VarN1, i10, null);
    }

    private b.C0437b Y1() {
        return V1(this.f50678d.g());
    }

    private b.C0437b Z1() {
        return V1(this.f50678d.h());
    }

    private b.C0437b a2(@androidx.annotation.q0 PlaybackException playbackException) {
        s0.b bVar;
        return (!(playbackException instanceof ExoPlaybackException) || (bVar = ((ExoPlaybackException) playbackException).U2) == null) ? T1() : V1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b2() {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 1028, new b0.a() { // from class: androidx.media3.exoplayer.analytics.e
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
        this.f50680f.n();
    }

    public static /* synthetic */ void e1(b.C0437b c0437b, boolean z10, b bVar) {
        bVar.getClass();
        bVar.P(c0437b, z10);
    }

    public static /* synthetic */ void n1(b.C0437b c0437b, int i10, m1.k kVar, m1.k kVar2, b bVar) {
        bVar.getClass();
        bVar.d0(c0437b, kVar, kVar2, i10);
    }

    public static /* synthetic */ void z1(b.C0437b c0437b, String str, long j10, long j11, b bVar) {
        bVar.getClass();
        bVar.i(c0437b, str, j11, j10);
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void A(final androidx.media3.common.m0 m0Var, @androidx.annotation.q0 final androidx.media3.exoplayer.f fVar) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1017, new b0.a() { // from class: androidx.media3.exoplayer.analytics.w0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).E0(c0437bZ1, m0Var, fVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void B(final androidx.media3.exoplayer.e eVar) {
        final b.C0437b c0437bY1 = Y1();
        c2(c0437bY1, 1020, new b0.a() { // from class: androidx.media3.exoplayer.analytics.u0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).W(c0437bY1, eVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void C(final int i10, final long j10, final long j11) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1011, new b0.a() { // from class: androidx.media3.exoplayer.analytics.q
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).j0(c0437bZ1, i10, j10, j11);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void D(boolean z10) {
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void E(List<s0.b> list, @androidx.annotation.q0 s0.b bVar) {
        a aVar = this.f50678d;
        androidx.media3.common.m1 m1Var = this.f50681g;
        m1Var.getClass();
        aVar.k(list, bVar, m1Var);
    }

    @Override // androidx.media3.common.m1.g
    public final void F(final boolean z10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 9, new b0.a() { // from class: androidx.media3.exoplayer.analytics.r1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).t(c0437bT1, z10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void G(final int i10, final boolean z10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 30, new b0.a() { // from class: androidx.media3.exoplayer.analytics.f0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.a1
    public final void H(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var, final IOException iOException, final boolean z10) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1003, new b0.a() { // from class: androidx.media3.exoplayer.analytics.r
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).h0(c0437bX1, c0Var, g0Var, iOException, z10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void I(final androidx.media3.common.f1 f1Var) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 14, new b0.a() { // from class: androidx.media3.exoplayer.analytics.q1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void J(final PlaybackException playbackException) {
        final b.C0437b c0437bA2 = a2(playbackException);
        c2(c0437bA2, 10, new b0.a() { // from class: androidx.media3.exoplayer.analytics.n0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).U(c0437bA2, playbackException);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.a1
    public final void K(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1002, new b0.a() { // from class: androidx.media3.exoplayer.analytics.m0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void L(final m1.c cVar) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 13, new b0.a() { // from class: androidx.media3.exoplayer.analytics.j
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void M(androidx.media3.common.m1 m1Var, m1.f fVar) {
    }

    @Override // androidx.media3.exoplayer.source.a1
    public final void N(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.g0 g0Var) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1004, new b0.a() { // from class: androidx.media3.exoplayer.analytics.j0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).K(c0437bX1, g0Var);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    @androidx.annotation.i
    public void O(b bVar) {
        bVar.getClass();
        this.f50680f.c(bVar);
    }

    @Override // androidx.media3.common.m1.g
    public final void P(o4 o4Var, final int i10) {
        a aVar = this.f50678d;
        androidx.media3.common.m1 m1Var = this.f50681g;
        m1Var.getClass();
        aVar.l(m1Var);
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 0, new b0.a() { // from class: androidx.media3.exoplayer.analytics.k
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).a0(c0437bT1, i10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void Q(final long j10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 17, new b0.a() { // from class: androidx.media3.exoplayer.analytics.g
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void R(final x4 x4Var) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 2, new b0.a() { // from class: androidx.media3.exoplayer.analytics.y
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).F(c0437bT1, x4Var);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void S(final androidx.media3.common.e0 e0Var) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 29, new b0.a() { // from class: androidx.media3.exoplayer.analytics.r0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    @androidx.annotation.i
    public void T(b bVar) {
        this.f50680f.o(bVar);
    }

    protected final b.C0437b T1() {
        return V1(this.f50678d.d());
    }

    @Override // androidx.media3.common.m1.g
    public final void U(final boolean z10, final int i10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 5, new b0.a() { // from class: androidx.media3.exoplayer.analytics.g0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).d(c0437bT1, z10, i10);
            }
        });
    }

    @xc.m({"player"})
    protected final b.C0437b U1(o4 o4Var, int i10, @androidx.annotation.q0 s0.b bVar) {
        s0.b bVar2 = o4Var.z() ? null : bVar;
        long jElapsedRealtime = this.f50675a.elapsedRealtime();
        boolean z10 = o4Var.equals(this.f50681g.N1()) && i10 == this.f50681g.s2();
        long jQ2 = 0;
        if (bVar2 == null || !bVar2.c()) {
            if (z10) {
                jQ2 = this.f50681g.h2();
            } else if (!o4Var.z()) {
                jQ2 = androidx.media3.common.util.r1.Q2(o4Var.x(i10, this.f50677c, 0L).f48531l);
            }
        } else if (z10 && this.f50681g.a0() == bVar2.f53723b && this.f50681g.C0() == bVar2.f53724c) {
            jQ2 = this.f50681g.b1();
        }
        return new b.C0437b(jElapsedRealtime, o4Var, i10, bVar2, jQ2, this.f50681g.N1(), this.f50681g.s2(), this.f50678d.d(), this.f50681g.b1(), this.f50681g.x());
    }

    @Override // androidx.media3.exoplayer.drm.q
    public final void V(int i10, @androidx.annotation.q0 s0.b bVar) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1027, new b0.a() { // from class: androidx.media3.exoplayer.analytics.o1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).e(c0437bX1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    @androidx.annotation.i
    public void W(final androidx.media3.common.m1 m1Var, Looper looper) {
        com.google.common.base.j0.g0(this.f50681g == null || this.f50678d.f50685b.isEmpty());
        m1Var.getClass();
        this.f50681g = m1Var;
        this.f50682h = this.f50675a.c(looper, null);
        this.f50680f = this.f50680f.f(looper, this.f50675a, new b0.b() { // from class: androidx.media3.exoplayer.analytics.s
            @Override // androidx.media3.common.util.b0.b
            public final void a(Object obj, androidx.media3.common.i0 i0Var) {
                b bVar = (b) obj;
                bVar.L(m1Var, new b.c(i0Var, this.f50642a.f50679e));
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void X(final m1.k kVar, final m1.k kVar2, final int i10) {
        if (i10 == 1) {
            this.f50683i = false;
        }
        a aVar = this.f50678d;
        androidx.media3.common.m1 m1Var = this.f50681g;
        m1Var.getClass();
        aVar.j(m1Var);
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 11, new b0.a() { // from class: androidx.media3.exoplayer.analytics.e1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                w1.n1(c0437bT1, i10, kVar, kVar2, (b) obj);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void Y(final boolean z10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 7, new b0.a() { // from class: androidx.media3.exoplayer.analytics.x
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).b(c0437bT1, z10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.a1
    public final void Z(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.g0 g0Var) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1005, new b0.a() { // from class: androidx.media3.exoplayer.analytics.k1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).A(c0437bX1, g0Var);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void a(final b5 b5Var) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 25, new b0.a() { // from class: androidx.media3.exoplayer.analytics.b1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                w1.O0(c0437bZ1, b5Var, (b) obj);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void a0(final int i10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 6, new b0.a() { // from class: androidx.media3.exoplayer.analytics.b0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).z(c0437bT1, i10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void b(final int i10) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 21, new b0.a() { // from class: androidx.media3.exoplayer.analytics.z0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).v(c0437bZ1, i10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void b0(final int i10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 4, new b0.a() { // from class: androidx.media3.exoplayer.analytics.p0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).u(c0437bT1, i10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public void c(final AudioSink.a aVar) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1031, new b0.a() { // from class: androidx.media3.exoplayer.analytics.x0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).l0(c0437bZ1, aVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void c0() {
        if (this.f50683i) {
            return;
        }
        final b.C0437b c0437bT1 = T1();
        this.f50683i = true;
        c2(c0437bT1, -1, new b0.a() { // from class: androidx.media3.exoplayer.analytics.c1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    protected final void c2(b.C0437b c0437b, int i10, b0.a<b> aVar) {
        this.f50679e.put(i10, c0437b);
        this.f50680f.p(i10, aVar);
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public void d(final AudioSink.a aVar) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1032, new b0.a() { // from class: androidx.media3.exoplayer.analytics.n1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).y(c0437bZ1, aVar);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void d0(final long j10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 16, new b0.a() { // from class: androidx.media3.exoplayer.analytics.t1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Deprecated
    public void d2(boolean z10) {
        this.f50680f.r(z10);
    }

    @Override // androidx.media3.common.m1.g
    public final void e(final boolean z10) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 23, new b0.a() { // from class: androidx.media3.exoplayer.analytics.m
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).T(c0437bZ1, z10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void e0(final t4 t4Var) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 19, new b0.a() { // from class: androidx.media3.exoplayer.analytics.d
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void f(final Exception exc) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1014, new b0.a() { // from class: androidx.media3.exoplayer.analytics.p1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void f0() {
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void g(final String str) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1019, new b0.a() { // from class: androidx.media3.exoplayer.analytics.c0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).n0(c0437bZ1, str);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void g0(@androidx.annotation.q0 final androidx.media3.common.z0 z0Var, final int i10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 1, new b0.a() { // from class: androidx.media3.exoplayer.analytics.l
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).l(c0437bT1, z0Var, i10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void h(final String str) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1012, new b0.a() { // from class: androidx.media3.exoplayer.analytics.i
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).m0(c0437bZ1, str);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.a1
    public final void h0(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var, final int i11) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1000, new b0.a() { // from class: androidx.media3.exoplayer.analytics.u1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void i(final String str, final long j10, final long j11) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1008, new b0.a() { // from class: androidx.media3.exoplayer.analytics.a0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                w1.z1(c0437bZ1, str, j11, j10, (b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.q
    public void i0(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.drm.n0 n0Var) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1023, new b0.a() { // from class: androidx.media3.exoplayer.analytics.z
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                w1.D1(c0437bX1, n0Var, (b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void j(final androidx.media3.exoplayer.e eVar) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1007, new b0.a() { // from class: androidx.media3.exoplayer.analytics.f
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).m(c0437bZ1, eVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public void j0(final int i10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 1034, new b0.a() { // from class: androidx.media3.exoplayer.analytics.k0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).q(c0437bT1, i10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void k(final androidx.media3.exoplayer.e eVar) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1015, new b0.a() { // from class: androidx.media3.exoplayer.analytics.g1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).e0(c0437bZ1, eVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.q
    public final void k0(int i10, @androidx.annotation.q0 s0.b bVar, final int i11) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1022, new b0.a() { // from class: androidx.media3.exoplayer.analytics.q0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                w1.D0(c0437bX1, i11, (b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void l(final androidx.media3.common.m0 m0Var, @androidx.annotation.q0 final androidx.media3.exoplayer.f fVar) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1009, new b0.a() { // from class: androidx.media3.exoplayer.analytics.d1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).w(c0437bZ1, m0Var, fVar);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void l0(final int i10, final int i11) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 24, new b0.a() { // from class: androidx.media3.exoplayer.analytics.s1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).n(c0437bZ1, i10, i11);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void m(final androidx.media3.exoplayer.e eVar) {
        final b.C0437b c0437bY1 = Y1();
        c2(c0437bY1, 1013, new b0.a() { // from class: androidx.media3.exoplayer.analytics.o0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).b0(c0437bY1, eVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.q
    public final void m0(int i10, @androidx.annotation.q0 s0.b bVar) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1026, new b0.a() { // from class: androidx.media3.exoplayer.analytics.s0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).o0(c0437bX1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void n(final int i10, final long j10) {
        final b.C0437b c0437bY1 = Y1();
        c2(c0437bY1, 1018, new b0.a() { // from class: androidx.media3.exoplayer.analytics.d0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).C(c0437bY1, i10, j10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.q
    public final void n0(int i10, @androidx.annotation.q0 s0.b bVar, final Exception exc) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1024, new b0.a() { // from class: androidx.media3.exoplayer.analytics.t0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).k(c0437bX1, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void o(final Exception exc) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1029, new b0.a() { // from class: androidx.media3.exoplayer.analytics.l1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void o0(int i10) {
    }

    @Override // androidx.media3.common.m1.g
    public final void onRepeatModeChanged(final int i10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 8, new b0.a() { // from class: androidx.media3.exoplayer.analytics.i1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).x0(c0437bT1, i10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void p(final long j10, final int i10) {
        final b.C0437b c0437bY1 = Y1();
        c2(c0437bY1, 1021, new b0.a() { // from class: androidx.media3.exoplayer.analytics.l0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void p0(final boolean z10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 3, new b0.a() { // from class: androidx.media3.exoplayer.analytics.h
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                w1.e1(c0437bT1, z10, (b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void q(final String str, final long j10, final long j11) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1016, new b0.a() { // from class: androidx.media3.exoplayer.analytics.m1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                w1.C0(c0437bZ1, str, j11, j10, (b) obj);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void q0(final float f10) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 22, new b0.a() { // from class: androidx.media3.exoplayer.analytics.o
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).g0(c0437bZ1, f10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void r(final androidx.media3.common.l1 l1Var) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 12, new b0.a() { // from class: androidx.media3.exoplayer.analytics.c
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).x(c0437bT1, l1Var);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void r0(final androidx.media3.common.h hVar) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 20, new b0.a() { // from class: androidx.media3.exoplayer.analytics.u
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).Z(c0437bZ1, hVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    @androidx.annotation.i
    public void release() {
        androidx.media3.common.util.x xVar = this.f50682h;
        xVar.getClass();
        xVar.l(new Runnable() { // from class: androidx.media3.exoplayer.analytics.h1
            @Override // java.lang.Runnable
            public final void run() {
                this.f50489a.b2();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void s(final List<androidx.media3.common.text.a> list) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 27, new b0.a() { // from class: androidx.media3.exoplayer.analytics.i0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.a1
    public final void s0(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1001, new b0.a() { // from class: androidx.media3.exoplayer.analytics.v0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void t(final long j10) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1010, new b0.a() { // from class: androidx.media3.exoplayer.analytics.w
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).i0(c0437bZ1, j10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.q
    public final void t0(int i10, @androidx.annotation.q0 s0.b bVar) {
        final b.C0437b c0437bX1 = X1(i10, bVar);
        c2(c0437bX1, 1025, new b0.a() { // from class: androidx.media3.exoplayer.analytics.y0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).E(c0437bX1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void u(final Exception exc) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1030, new b0.a() { // from class: androidx.media3.exoplayer.analytics.p
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public void u0(final int i10, final int i11, final boolean z10) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 1033, new b0.a() { // from class: androidx.media3.exoplayer.analytics.h0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).q0(c0437bZ1, i10, i11, z10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.upstream.d.a
    public final void v(final int i10, final long j10, final long j11) {
        final b.C0437b c0437bW1 = W1();
        c2(c0437bW1, 1006, new b0.a() { // from class: androidx.media3.exoplayer.analytics.n
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).f(c0437bW1, i10, j10, j11);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.a
    public final void w(final Object obj, final long j10) {
        final b.C0437b c0437bZ1 = Z1();
        c2(c0437bZ1, 26, new b0.a() { // from class: androidx.media3.exoplayer.analytics.j1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj2) {
                ((b) obj2).O(c0437bZ1, obj, j10);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void w0(final boolean z10, final int i10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, -1, new b0.a() { // from class: androidx.media3.exoplayer.analytics.t
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void x(final androidx.media3.common.text.e eVar) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 27, new b0.a() { // from class: androidx.media3.exoplayer.analytics.f1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void x0(final androidx.media3.common.f1 f1Var) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 15, new b0.a() { // from class: androidx.media3.exoplayer.analytics.a1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void y0(@androidx.annotation.q0 final PlaybackException playbackException) {
        final b.C0437b c0437bA2 = a2(playbackException);
        c2(c0437bA2, 10, new b0.a() { // from class: androidx.media3.exoplayer.analytics.e0
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public final void z(final androidx.media3.common.g1 g1Var) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 28, new b0.a() { // from class: androidx.media3.exoplayer.analytics.v
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).R(c0437bT1, g1Var);
            }
        });
    }

    @Override // androidx.media3.common.m1.g
    public void z0(final long j10) {
        final b.C0437b c0437bT1 = T1();
        c2(c0437bT1, 18, new b0.a() { // from class: androidx.media3.exoplayer.analytics.v1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }
}