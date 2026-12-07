package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.audio.c;
import androidx.media3.common.e0;
import androidx.media3.common.f1;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.t4;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.common.util.b0;
import androidx.media3.common.util.g;
import androidx.media3.common.util.y0;
import androidx.media3.common.z4;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.c;
import androidx.media3.exoplayer.e5;
import androidx.media3.exoplayer.f6;
import androidx.media3.exoplayer.h6;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.r3;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.source.s1;
import androidx.media3.exoplayer.v2;
import androidx.media3.exoplayer.v4;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.k6;
import com.google.common.collect.mb;
import com.google.common.collect.y6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: ExoPlayerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
final class v2 extends androidx.media3.common.n implements ExoPlayer {
    private static final String N2 = "ExoPlayerImpl";
    private final androidx.media3.common.util.k A1;
    private int A2;
    private final d B1;

    @androidx.annotation.q0
    private PriorityTaskManager B2;
    private final e C1;
    private boolean C2;
    private final androidx.media3.common.audio.c D1;
    private boolean D2;

    @androidx.annotation.q0
    private final f6 E1;
    private androidx.media3.common.e0 E2;
    private final androidx.media3.common.util.x1 F1;
    private androidx.media3.common.b5 F2;
    private final androidx.media3.common.util.c2 G1;
    private long G2;
    private final long H1;
    private long H2;

    @androidx.annotation.q0
    private final h6 I1;
    private long I2;
    private final androidx.media3.common.util.g<Integer> J1;
    private androidx.media3.common.f1 J2;
    private final androidx.media3.common.util.y0 K1;
    private c5 K2;

    @androidx.annotation.q0
    private final g L1;
    private int L2;
    private final c M1;
    private long M2;
    private final c N1;
    private int O1;
    private boolean P1;
    private int Q1;
    private int R1;
    private boolean S1;
    private boolean T1;
    private boolean U1;

    @androidx.annotation.q0
    private y6<Integer> V1;
    private n5 W1;
    private o5 X1;
    private androidx.media3.exoplayer.source.s1 Y1;
    private ExoPlayer.c Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private boolean f54497a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private m1.c f54498b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private androidx.media3.common.f1 f54499c2;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private androidx.media3.common.f1 f54500d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.m0 f54501e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.m0 f54502f2;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    final androidx.media3.exoplayer.trackselection.f0 f54503g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    @androidx.annotation.q0
    private Object f54504g2;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    final m1.c f54505h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    @androidx.annotation.q0
    private Surface f54506h2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final androidx.media3.common.util.p f54507i1 = new androidx.media3.common.util.p();

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @androidx.annotation.q0
    private SurfaceHolder f54508i2;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private final Context f54509j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    @androidx.annotation.q0
    private SphericalGLSurfaceView f54510j2;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final androidx.media3.common.m1 f54511k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private boolean f54512k2;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private final h5[] f54513l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    @androidx.annotation.q0
    private TextureView f54514l2;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private final h5[] f54515m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private int f54516m2;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private final androidx.media3.exoplayer.trackselection.e0 f54517n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private int f54518n2;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private final androidx.media3.common.util.x f54519o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private androidx.media3.common.util.v0 f54520o2;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final r3.f f54521p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.e f54522p2;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private final r3 f54523q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.e f54524q2;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private final androidx.media3.common.util.b0<m1.g> f54525r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private androidx.media3.common.h f54526r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private final CopyOnWriteArraySet<ExoPlayer.a> f54527s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private float f54528s2;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private final o4.b f54529t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private float f54530t2;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private final List<f> f54531u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private boolean f54532u2;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final boolean f54533v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private androidx.media3.common.text.e f54534v2;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private final s0.a f54535w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.video.u f54536w2;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final androidx.media3.exoplayer.analytics.a f54537x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.video.spherical.a f54538x2;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final Looper f54539y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f54540y2;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.d f54541z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f54542z2;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    @androidx.annotation.x0(31)
    static final class b {
        private b() {
        }

        public static /* synthetic */ void a(Context context, boolean z10, v2 v2Var, androidx.media3.exoplayer.analytics.j4 j4Var) {
            androidx.media3.exoplayer.analytics.f4 f4VarL0 = androidx.media3.exoplayer.analytics.f4.L0(context);
            if (f4VarL0 == null) {
                androidx.media3.common.util.c0.n("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return;
            }
            if (z10) {
                v2Var.P1(f4VarL0);
            }
            j4Var.b(f4VarL0.S0());
        }

        public static void b(final Context context, final v2 v2Var, final boolean z10, final androidx.media3.exoplayer.analytics.j4 j4Var) {
            v2Var.B().c(v2Var.r2(), null).l(new Runnable() { // from class: androidx.media3.exoplayer.w2
                @Override // java.lang.Runnable
                public final void run() {
                    v2.b.a(context, z10, v2Var, j4Var);
                }
            });
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<androidx.media3.exoplayer.d, List<String>> f54544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.media3.exoplayer.c f54545c;

        /* JADX INFO: Access modifiers changed from: private */
        public void d(androidx.media3.exoplayer.d dVar, List<String> list) {
            this.f54544b.put(dVar, list);
            h();
            dVar.a(e(this.f54545c, list));
        }

        private androidx.media3.exoplayer.c e(androidx.media3.exoplayer.c cVar, List<String> list) {
            c.b bVarC = cVar.c();
            HashSet hashSet = new HashSet(list);
            for (String str : cVar.f()) {
                if (!hashSet.contains(str)) {
                    bVarC.b(str);
                }
            }
            return bVarC.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(androidx.media3.exoplayer.c cVar) {
            for (Map.Entry entry : new HashMap(this.f54544b).entrySet()) {
                androidx.media3.exoplayer.d dVar = (androidx.media3.exoplayer.d) entry.getKey();
                List<String> list = (List) entry.getValue();
                androidx.media3.exoplayer.c cVarE = e(cVar, list);
                if (!cVarE.equals(e(this.f54545c, list))) {
                    dVar.a(cVarE);
                }
            }
            this.f54545c = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(androidx.media3.exoplayer.d dVar) {
            if (this.f54544b.remove(dVar) != null) {
                h();
            }
        }

        private void h() {
            y6.a aVarS = y6.s();
            Iterator<List<String>> it = this.f54544b.values().iterator();
            while (it.hasNext()) {
                aVarS.c(it.next());
            }
            v2.this.L4(this.f54543a, 22, aVarS.e());
        }

        private c(int i10) {
            this.f54543a = i10;
            this.f54544b = new HashMap();
            this.f54545c = androidx.media3.exoplayer.c.f51271b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    final class d implements androidx.media3.exoplayer.video.r0, androidx.media3.exoplayer.audio.f0, androidx.media3.exoplayer.text.h, androidx.media3.exoplayer.metadata.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, c.InterfaceC0427c, f6.b, ExoPlayer.a, y0.b {
        private d() {
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void A(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar) {
            v2.this.f54501e2 = m0Var;
            v2.this.f54537x1.A(m0Var, fVar);
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void B(androidx.media3.exoplayer.e eVar) {
            v2.this.f54537x1.B(eVar);
            v2.this.f54501e2 = null;
            v2.this.f54522p2 = null;
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void C(int i10, long j10, long j11) {
            v2.this.f54537x1.C(i10, j10, j11);
        }

        @Override // androidx.media3.common.util.y0.b
        public void D(StuckPlayerException stuckPlayerException) {
            v2.this.T4(ExoPlaybackException.q(stuckPlayerException, 1003));
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void F(boolean z10) {
            v2.this.Z4();
        }

        @Override // androidx.media3.exoplayer.f6.b
        public void G(int i10) {
            final androidx.media3.common.e0 e0VarN4 = v2.n4(v2.this.E1);
            if (e0VarN4.equals(v2.this.E2)) {
                return;
            }
            v2.this.E2 = e0VarN4;
            v2.this.f54525r1.p(29, new b0.a() { // from class: androidx.media3.exoplayer.f3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).S(e0VarN4);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void H(Surface surface) {
            v2.this.S4(null);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void I(Surface surface) {
            v2.this.S4(surface);
        }

        @Override // androidx.media3.exoplayer.f6.b
        public void J(final int i10, final boolean z10) {
            v2.this.f54525r1.p(30, new b0.a() { // from class: androidx.media3.exoplayer.g3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).G(i10, z10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void a(final androidx.media3.common.b5 b5Var) {
            v2.this.F2 = b5Var;
            v2.this.f54525r1.p(25, new b0.a() { // from class: androidx.media3.exoplayer.e3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).a(b5Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void b(final int i10) {
            v2.this.J1.h(new com.google.common.base.t() { // from class: androidx.media3.exoplayer.y2
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    return Integer.valueOf(i10);
                }
            }, new com.google.common.base.t() { // from class: androidx.media3.exoplayer.z2
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    return Integer.valueOf(i10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void c(AudioSink.a aVar) {
            v2.this.f54537x1.c(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void d(AudioSink.a aVar) {
            v2.this.f54537x1.d(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void e(final boolean z10) {
            if (v2.this.f54532u2 == z10) {
                return;
            }
            v2.this.f54532u2 = z10;
            v2.this.f54525r1.p(23, new b0.a() { // from class: androidx.media3.exoplayer.c3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).e(z10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void f(Exception exc) {
            v2.this.f54537x1.f(exc);
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void g(String str) {
            v2.this.f54537x1.g(str);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void h(String str) {
            v2.this.f54537x1.h(str);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void i(String str, long j10, long j11) {
            v2.this.f54537x1.i(str, j10, j11);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void j(androidx.media3.exoplayer.e eVar) {
            v2.this.f54524q2 = eVar;
            v2.this.f54537x1.j(eVar);
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void k(androidx.media3.exoplayer.e eVar) {
            v2.this.f54522p2 = eVar;
            v2.this.f54537x1.k(eVar);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void l(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar) {
            v2.this.f54502f2 = m0Var;
            v2.this.f54537x1.l(m0Var, fVar);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void m(androidx.media3.exoplayer.e eVar) {
            v2.this.f54537x1.m(eVar);
            v2.this.f54502f2 = null;
            v2.this.f54524q2 = null;
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void n(int i10, long j10) {
            v2.this.f54537x1.n(i10, j10);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void o(Exception exc) {
            v2.this.f54537x1.o(exc);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            v2.this.Q4(surfaceTexture);
            v2.this.D4(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            v2.this.S4(null);
            v2.this.D4(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            v2.this.D4(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void p(long j10, int i10) {
            v2.this.f54537x1.p(j10, i10);
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void q(String str, long j10, long j11) {
            v2.this.f54537x1.q(str, j10, j11);
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void r(androidx.media3.exoplayer.c cVar) {
            v2.this.N1.f(cVar);
        }

        @Override // androidx.media3.exoplayer.text.h
        public void s(final List<androidx.media3.common.text.a> list) {
            v2.this.f54525r1.p(27, new b0.a() { // from class: androidx.media3.exoplayer.d3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).s(list);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            v2.this.D4(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (v2.this.f54512k2) {
                v2.this.S4(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (v2.this.f54512k2) {
                v2.this.S4(null);
            }
            v2.this.D4(0, 0);
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void t(long j10) {
            v2.this.f54537x1.t(j10);
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void u(Exception exc) {
            v2.this.f54537x1.u(exc);
        }

        @Override // androidx.media3.common.audio.c.InterfaceC0427c
        public void v() {
            v2.this.W4(false, 3);
        }

        @Override // androidx.media3.exoplayer.video.r0
        public void w(Object obj, long j10) {
            v2.this.f54537x1.w(obj, j10);
            if (v2.this.f54504g2 == obj) {
                v2.this.f54525r1.p(26, new androidx.media3.common.d2());
            }
        }

        @Override // androidx.media3.exoplayer.text.h
        public void x(final androidx.media3.common.text.e eVar) {
            v2.this.f54534v2 = eVar;
            v2.this.f54525r1.p(27, new b0.a() { // from class: androidx.media3.exoplayer.x2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).x(eVar);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.f0
        public void y(androidx.media3.exoplayer.c cVar) {
            v2.this.M1.f(cVar);
        }

        @Override // androidx.media3.exoplayer.metadata.b
        public void z(final androidx.media3.common.g1 g1Var) {
            v2 v2Var = v2.this;
            f1.b bVarB = v2Var.J2.b();
            bVarB.O(g1Var);
            v2Var.J2 = bVarB.L();
            androidx.media3.common.f1 f1VarK4 = v2.this.k4();
            if (!f1VarK4.equals(v2.this.f54499c2)) {
                v2.this.f54499c2 = f1VarK4;
                v2.this.f54525r1.l(14, new b0.a() { // from class: androidx.media3.exoplayer.a3
                    @Override // androidx.media3.common.util.b0.a
                    public final void invoke(Object obj) {
                        ((m1.g) obj).I(v2.this.f54499c2);
                    }
                });
            }
            v2.this.f54525r1.l(28, new b0.a() { // from class: androidx.media3.exoplayer.b3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).z(g1Var);
                }
            });
            v2.this.f54525r1.i();
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class e implements androidx.media3.exoplayer.video.u, androidx.media3.exoplayer.video.spherical.a, e5.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f54548e = 7;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f54549f = 8;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f54550g = 10000;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.video.u f54551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.video.spherical.a f54552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.video.u f54553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.video.spherical.a f54554d;

        private e() {
        }

        @Override // androidx.media3.exoplayer.video.spherical.a
        public void a(long j10, float[] fArr) {
            androidx.media3.exoplayer.video.spherical.a aVar = this.f54554d;
            if (aVar != null) {
                aVar.a(j10, fArr);
            }
            androidx.media3.exoplayer.video.spherical.a aVar2 = this.f54552b;
            if (aVar2 != null) {
                aVar2.a(j10, fArr);
            }
        }

        @Override // androidx.media3.exoplayer.video.spherical.a
        public void c() {
            androidx.media3.exoplayer.video.spherical.a aVar = this.f54554d;
            if (aVar != null) {
                aVar.c();
            }
            androidx.media3.exoplayer.video.spherical.a aVar2 = this.f54552b;
            if (aVar2 != null) {
                aVar2.c();
            }
        }

        @Override // androidx.media3.exoplayer.video.u
        public void j(long j10, long j11, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaFormat mediaFormat) {
            long j12;
            long j13;
            androidx.media3.common.m0 m0Var2;
            MediaFormat mediaFormat2;
            androidx.media3.exoplayer.video.u uVar = this.f54553c;
            if (uVar != null) {
                uVar.j(j10, j11, m0Var, mediaFormat);
                mediaFormat2 = mediaFormat;
                m0Var2 = m0Var;
                j13 = j11;
                j12 = j10;
            } else {
                j12 = j10;
                j13 = j11;
                m0Var2 = m0Var;
                mediaFormat2 = mediaFormat;
            }
            androidx.media3.exoplayer.video.u uVar2 = this.f54551a;
            if (uVar2 != null) {
                uVar2.j(j12, j13, m0Var2, mediaFormat2);
            }
        }

        @Override // androidx.media3.exoplayer.e5.b
        public void o(int i10, @androidx.annotation.q0 Object obj) {
            if (i10 == 7) {
                this.f54551a = (androidx.media3.exoplayer.video.u) obj;
                return;
            }
            if (i10 == 8) {
                this.f54552b = (androidx.media3.exoplayer.video.spherical.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f54553c = null;
                this.f54554d = null;
            } else {
                this.f54553c = sphericalGLSurfaceView.f();
                this.f54554d = sphericalGLSurfaceView.e();
            }
        }

        e(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class f implements h4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f54555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.source.s0 f54556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.media3.common.o4 f54557c;

        public f(Object obj, androidx.media3.exoplayer.source.f0 f0Var) {
            this.f54555a = obj;
            this.f54556b = f0Var;
            this.f54557c = f0Var.U0();
        }

        @Override // androidx.media3.exoplayer.h4
        public Object a() {
            return this.f54555a;
        }

        @Override // androidx.media3.exoplayer.h4
        public androidx.media3.common.o4 b() {
            return this.f54557c;
        }

        public void d(androidx.media3.common.o4 o4Var) {
            this.f54557c = o4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    @androidx.annotation.x0(34)
    final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<Context> f54558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final IntConsumer f54559b;

        /* JADX INFO: Access modifiers changed from: private */
        public void c(int i10) {
            if (v2.this.D2) {
                return;
            }
            v2.this.L4(1, 19, Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            Context context = this.f54558a.get();
            if (context == null) {
                return;
            }
            context.unregisterDeviceIdChangeListener(this.f54559b);
        }

        private g(Context context) {
            this.f54558a = new WeakReference<>(context);
            IntConsumer intConsumer = new IntConsumer() { // from class: androidx.media3.exoplayer.j3
                @Override // java.util.function.IntConsumer
                public final void accept(int i10) {
                    this.f52097a.c(i10);
                }
            };
            this.f54559b = intConsumer;
            context.registerDeviceIdChangeListener(new k3(v2.this.A1.c(v2.this.f54539y1, null)), intConsumer);
        }
    }

    static {
        androidx.media3.common.e1.a("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public v2(ExoPlayer.b bVar, @androidx.annotation.q0 androidx.media3.common.m1 m1Var) {
        Looper looper;
        androidx.media3.common.util.k kVar;
        try {
            androidx.media3.common.util.c0.h("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + androidx.media3.common.util.r1.f48987e + "]");
            this.f54509j1 = bVar.f50275a.getApplicationContext();
            this.f54537x1 = bVar.f50283i.apply(bVar.f50276b);
            this.A2 = bVar.f50286l;
            this.B2 = bVar.f50287m;
            this.f54526r2 = bVar.f50288n;
            this.f54516m2 = bVar.f50295u;
            this.f54518n2 = bVar.f50296v;
            this.f54532u2 = bVar.f50293s;
            this.H1 = bVar.E;
            d dVar = new d();
            this.B1 = dVar;
            this.C1 = new e();
            Handler handler = new Handler(bVar.f50285k);
            m5 m5Var = bVar.f50278d.get();
            h5[] h5VarArrB = m5Var.b(handler, dVar, dVar, dVar, dVar);
            this.f54513l1 = h5VarArrB;
            com.google.common.base.j0.g0(h5VarArrB.length > 0);
            this.f54515m1 = new h5[h5VarArrB.length];
            int i10 = 0;
            while (true) {
                h5[] h5VarArr = this.f54515m1;
                if (i10 >= h5VarArr.length) {
                    break;
                }
                h5 h5Var = this.f54513l1[i10];
                d dVar2 = this.B1;
                Handler handler2 = handler;
                handler = handler2;
                h5VarArr[i10] = m5Var.a(h5Var, handler2, dVar2, dVar2, dVar2, dVar2);
                i10++;
            }
            androidx.media3.exoplayer.trackselection.e0 e0Var = bVar.f50280f.get();
            this.f54517n1 = e0Var;
            this.f54535w1 = bVar.f50279e.get();
            androidx.media3.exoplayer.upstream.d dVar3 = bVar.f50282h.get();
            this.f54541z1 = dVar3;
            this.f54533v1 = bVar.f50297w;
            this.X1 = bVar.f50298x;
            this.G2 = bVar.f50300z;
            this.H2 = bVar.A;
            this.I2 = bVar.B;
            this.W1 = bVar.f50299y;
            this.f54497a2 = bVar.J;
            Looper looper2 = bVar.f50285k;
            this.f54539y1 = looper2;
            androidx.media3.common.util.k kVar2 = bVar.f50276b;
            this.A1 = kVar2;
            androidx.media3.common.m1 m1Var2 = m1Var == null ? this : m1Var;
            this.f54511k1 = m1Var2;
            this.f54525r1 = new androidx.media3.common.util.b0<>(looper2, kVar2, new b0.b() { // from class: androidx.media3.exoplayer.d2
                @Override // androidx.media3.common.util.b0.b
                public final void a(Object obj, androidx.media3.common.i0 i0Var) {
                    ((m1.g) obj).M(this.f51301a.f54511k1, new m1.f(i0Var));
                }
            });
            this.f54527s1 = new CopyOnWriteArraySet<>();
            this.f54531u1 = new ArrayList();
            this.Y1 = new s1.a(0);
            this.Z1 = ExoPlayer.c.f50301b;
            h5[] h5VarArr2 = this.f54513l1;
            androidx.media3.exoplayer.trackselection.f0 f0Var = new androidx.media3.exoplayer.trackselection.f0(new k5[h5VarArr2.length], new androidx.media3.exoplayer.trackselection.v[h5VarArr2.length], androidx.media3.common.x4.f49176b, null);
            this.f54503g1 = f0Var;
            this.f54529t1 = new o4.b();
            m1.c.a aVar = new m1.c.a();
            aVar.c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            aVar.e(29, e0Var.h());
            aVar.e(23, bVar.f50294t);
            aVar.e(25, bVar.f50294t);
            aVar.e(33, bVar.f50294t);
            aVar.e(26, bVar.f50294t);
            aVar.e(34, bVar.f50294t);
            m1.c cVarF = aVar.f();
            this.f54505h1 = cVarF;
            m1.c.a aVar2 = new m1.c.a();
            aVar2.b(cVarF);
            aVar2.a(4);
            aVar2.a(10);
            this.f54498b2 = aVar2.f();
            this.f54519o1 = kVar2.c(looper2, null);
            r3.f fVar = new r3.f() { // from class: androidx.media3.exoplayer.e2
                @Override // androidx.media3.exoplayer.r3.f
                public final void a(r3.e eVar) {
                    v2 v2Var = this.f51820a;
                    v2Var.f54519o1.l(new Runnable() { // from class: androidx.media3.exoplayer.y1
                        @Override // java.lang.Runnable
                        public final void run() {
                            v2Var.z4(eVar);
                        }
                    });
                }
            };
            this.f54521p1 = fVar;
            this.K2 = c5.k(f0Var);
            this.f54537x1.W(m1Var2, looper2);
            androidx.media3.exoplayer.analytics.j4 j4Var = new androidx.media3.exoplayer.analytics.j4(bVar.O);
            r3 r3Var = new r3(this.f54509j1, this.f54513l1, this.f54515m1, e0Var, f0Var, bVar.f50281g.get(), dVar3, this.O1, this.P1, this.f54537x1, this.X1, bVar.C, bVar.D, this.f54497a2, bVar.P, looper2, kVar2, fVar, j4Var, bVar.L, this.Z1, this.C1, bVar.R);
            this.f54523q1 = r3Var;
            Looper looperR = r3Var.R();
            this.f54528s2 = 1.0f;
            this.O1 = 0;
            androidx.media3.common.f1 f1Var = androidx.media3.common.f1.Z0;
            this.f54499c2 = f1Var;
            this.f54500d2 = f1Var;
            this.J2 = f1Var;
            this.L2 = -1;
            this.f54534v2 = androidx.media3.common.text.e.f48734d;
            this.f54540y2 = true;
            L1(this.f54537x1);
            dVar3.c(new Handler(looper2), this.f54537x1);
            H(this.B1);
            long j10 = bVar.f50277c;
            if (j10 > 0) {
                r3Var.J(j10);
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                b.b(this.f54509j1, this, bVar.K, j4Var);
            }
            androidx.media3.common.util.g<Integer> gVar = new androidx.media3.common.util.g<>(0, looperR, looper2, kVar2, new g.a() { // from class: androidx.media3.exoplayer.f2
                @Override // androidx.media3.common.util.g.a
                public final void a(Object obj, Object obj2) {
                    this.f51877a.F4(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            Looper looper3 = looper2;
            this.J1 = gVar;
            gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.g2
                @Override // java.lang.Runnable
                public final void run() {
                    v2.b3(this.f51938a);
                }
            });
            androidx.media3.common.audio.c cVar = new androidx.media3.common.audio.c(bVar.f50275a, looperR, bVar.f50285k, this.B1, kVar2);
            this.D1 = cVar;
            cVar.d(bVar.f50292r);
            if (bVar.N) {
                h6 h6Var = bVar.Q;
                this.I1 = h6Var;
                h6Var.b(new h6.a() { // from class: androidx.media3.exoplayer.i2
                    @Override // androidx.media3.exoplayer.h6.a
                    public final void a(boolean z10) {
                        this.f52055a.G4(z10);
                    }
                }, this.f54509j1, looper3, looperR, kVar2);
                looper3 = looper3;
                looperR = looperR;
            } else {
                this.I1 = null;
            }
            if (bVar.f50294t) {
                Looper looper4 = looperR;
                looper = looper4;
                kVar = kVar2;
                this.E1 = new f6(bVar.f50275a, this.B1, this.f54526r2.g(), looper4, looper3, kVar2);
            } else {
                looper = looperR;
                kVar = kVar2;
                this.E1 = null;
            }
            int i12 = bVar.f50291q ? bVar.f50290p : (bVar.F == Integer.MAX_VALUE || bVar.G == Integer.MAX_VALUE || bVar.H == Integer.MAX_VALUE || bVar.I == Integer.MAX_VALUE) ? 0 : 1;
            androidx.media3.common.util.x1 x1Var = new androidx.media3.common.util.x1(bVar.f50275a, looper, kVar);
            this.F1 = x1Var;
            x1Var.f(i12 != 0);
            androidx.media3.common.util.c2 c2Var = new androidx.media3.common.util.c2(bVar.f50275a, looper, kVar);
            this.G1 = c2Var;
            c2Var.f(i12 == 2);
            this.E2 = androidx.media3.common.e0.f47856g;
            this.F2 = androidx.media3.common.b5.f47838h;
            this.f54520o2 = androidx.media3.common.util.v0.f49064c;
            this.L1 = i11 >= 34 ? new g(bVar.f50275a) : null;
            this.M1 = new c(1);
            this.N1 = new c(2);
            this.K1 = new androidx.media3.common.util.y0(this, this.B1, kVar, bVar.F, bVar.G, bVar.H, bVar.I);
            r3Var.H1(this.W1);
            r3Var.m1(this.f54526r2, bVar.f50289o);
            L4(1, 3, this.f54526r2);
            L4(2, 4, Integer.valueOf(this.f54516m2));
            L4(2, 5, Integer.valueOf(this.f54518n2));
            L4(1, 9, Boolean.valueOf(this.f54532u2));
            L4(6, 8, this.C1);
            L4(-1, 16, Integer.valueOf(this.A2));
            AudioOutputProvider audioOutputProvider = bVar.f50284j;
            if (audioOutputProvider != null) {
                L4(1, 20, audioOutputProvider);
            }
            this.f54507i1.g();
        } catch (Throwable th) {
            this.f54507i1.g();
            throw th;
        }
    }

    private static c5 A4(c5 c5Var, int i10) {
        c5 c5VarH = c5Var.h(i10);
        return (i10 == 1 || i10 == 4) ? c5VarH.b(false) : c5VarH;
    }

    private c5 B4(c5 c5Var, androidx.media3.common.o4 o4Var, @androidx.annotation.q0 Pair<Object, Long> pair) {
        com.google.common.base.j0.d(o4Var.z() || pair != null);
        androidx.media3.common.o4 o4Var2 = c5Var.f51278a;
        long jS4 = s4(c5Var);
        c5 c5VarJ = c5Var.j(o4Var);
        if (o4Var.z()) {
            s0.b bVarL = c5.l();
            long jN1 = androidx.media3.common.util.r1.N1(this.M2);
            c5 c5VarC = c5VarJ.d(bVarL, jN1, jN1, jN1, 0L, androidx.media3.exoplayer.source.f2.f53197e, this.f54503g1, k6.I()).c(bVarL);
            c5VarC.f51294q = c5VarC.f51296s;
            return c5VarC;
        }
        Object obj = c5VarJ.f51279b.f53722a;
        boolean zEquals = obj.equals(pair.first);
        s0.b bVar = !zEquals ? new s0.b(pair.first) : c5VarJ.f51279b;
        long jLongValue = ((Long) pair.second).longValue();
        long jN12 = androidx.media3.common.util.r1.N1(jS4);
        if (!o4Var2.z()) {
            jN12 -= o4Var2.o(obj, this.f54529t1).f48503e;
            if (zEquals && jN12 - jLongValue == 1 && jN12 == o4Var2.o(obj, this.f54529t1).f48502d) {
                jN12--;
            }
        }
        if (!zEquals || jLongValue < jN12) {
            s0.b bVar2 = bVar;
            com.google.common.base.j0.g0(!bVar2.c());
            c5 c5VarC2 = c5VarJ.d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? androidx.media3.exoplayer.source.f2.f53197e : c5VarJ.f51285h, !zEquals ? this.f54503g1 : c5VarJ.f51286i, !zEquals ? k6.I() : c5VarJ.f51287j).c(bVar2);
            c5VarC2.f51294q = jLongValue;
            return c5VarC2;
        }
        if (jLongValue != jN12) {
            s0.b bVar3 = bVar;
            com.google.common.base.j0.g0(!bVar3.c());
            long jMax = Math.max(0L, c5VarJ.f51295r - (jLongValue - jN12));
            long j10 = c5VarJ.f51294q;
            if (c5VarJ.f51288k.equals(c5VarJ.f51279b)) {
                j10 = jLongValue + jMax;
            }
            c5 c5VarD = c5VarJ.d(bVar3, jLongValue, jLongValue, jLongValue, jMax, c5VarJ.f51285h, c5VarJ.f51286i, c5VarJ.f51287j);
            c5VarD.f51294q = j10;
            return c5VarD;
        }
        int i10 = o4Var.i(c5VarJ.f51288k.f53722a);
        if (i10 != -1 && o4Var.n(i10, this.f54529t1, false).f48501c == o4Var.o(bVar.f53722a, this.f54529t1).f48501c) {
            return c5VarJ;
        }
        o4Var.o(bVar.f53722a, this.f54529t1);
        long jD = bVar.c() ? this.f54529t1.d(bVar.f53723b, bVar.f53724c) : this.f54529t1.f48502d;
        s0.b bVar4 = bVar;
        c5 c5VarC3 = c5VarJ.d(bVar4, c5VarJ.f51296s, c5VarJ.f51296s, c5VarJ.f51281d, jD - c5VarJ.f51296s, c5VarJ.f51285h, c5VarJ.f51286i, c5VarJ.f51287j).c(bVar4);
        c5VarC3.f51294q = jD;
        return c5VarC3;
    }

    @androidx.annotation.q0
    private Pair<Object, Long> C4(androidx.media3.common.o4 o4Var, int i10, long j10) {
        if (o4Var.z()) {
            this.L2 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.M2 = j10;
            return null;
        }
        if (i10 == -1 || i10 >= o4Var.y()) {
            i10 = o4Var.h(this.P1);
            j10 = androidx.media3.common.util.r1.Q2(o4Var.x(i10, this.f48445f1, 0L).f48531l);
        }
        return o4Var.s(this.f48445f1, this.f54529t1, i10, androidx.media3.common.util.r1.N1(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D4(final int i10, final int i11) {
        if (i10 == this.f54520o2.c() && i11 == this.f54520o2.b()) {
            return;
        }
        this.f54520o2 = new androidx.media3.common.util.v0(i10, i11);
        this.f54525r1.p(24, new b0.a() { // from class: androidx.media3.exoplayer.s1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).l0(i10, i11);
            }
        });
        L4(2, 14, new androidx.media3.common.util.v0(i10, i11));
    }

    private void E4() {
        c5 c5Var = this.K2;
        W4(c5Var.f51289l, c5Var.f51290m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F4(int i10, final int i11) {
        a5();
        L4(1, 10, Integer.valueOf(i11));
        L4(2, 10, Integer.valueOf(i11));
        this.f54525r1.p(21, new b0.a() { // from class: androidx.media3.exoplayer.k2
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).b(i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G4(boolean z10) {
        if (this.D2) {
            return;
        }
        if (!z10) {
            E4();
        } else if (this.K2.f51291n == 3) {
            E4();
        }
    }

    private long H4(androidx.media3.common.o4 o4Var, s0.b bVar, long j10) {
        o4Var.o(bVar.f53722a, this.f54529t1);
        return j10 + this.f54529t1.f48503e;
    }

    private c5 I4(c5 c5Var, int i10, int i11) {
        int iU4 = u4(c5Var);
        long jS4 = s4(c5Var);
        androidx.media3.common.o4 o4Var = c5Var.f51278a;
        this.Q1++;
        J4(i10, i11);
        androidx.media3.common.o4 o4VarO4 = o4();
        c5 c5VarB4 = B4(c5Var, o4VarO4, v4(o4Var, o4VarO4, iU4, jS4));
        int i12 = c5VarB4.f51282e;
        if (i12 != 1 && i12 != 4 && iU4 >= i10 && iU4 < i11) {
            if (r3.b1(this.f48445f1, this.f54529t1, this.O1, this.P1, c5Var.f51279b.f53722a, o4Var, o4VarO4) == -1) {
                c5VarB4 = A4(c5VarB4, 4);
            }
        }
        this.f54523q1.Q0(i10, i11, this.Y1);
        return c5VarB4;
    }

    private void J4(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f54531u1.remove(i12);
        }
        this.Y1 = this.Y1.g(i10, i11);
    }

    private void K4() {
        if (this.f54510j2 != null) {
            e5 e5VarQ4 = q4(this.C1);
            e5VarQ4.t(10000);
            e5VarQ4.q(null);
            e5VarQ4.n();
            this.f54510j2.j(this.B1);
            this.f54510j2 = null;
        }
        TextureView textureView = this.f54514l2;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.B1) {
                androidx.media3.common.util.c0.n("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f54514l2.setSurfaceTextureListener(null);
            }
            this.f54514l2 = null;
        }
        SurfaceHolder surfaceHolder = this.f54508i2;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.B1);
            this.f54508i2 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L4(int i10, int i11, @androidx.annotation.q0 Object obj) {
        for (h5 h5Var : this.f54513l1) {
            if (i10 == -1 || h5Var.h() == i10) {
                e5 e5VarQ4 = q4(h5Var);
                e5VarQ4.t(i11);
                e5VarQ4.q(obj);
                e5VarQ4.n();
            }
        }
        for (h5 h5Var2 : this.f54515m1) {
            if (h5Var2 != null && (i10 == -1 || h5Var2.h() == i10)) {
                e5 e5VarQ42 = q4(h5Var2);
                e5VarQ42.t(i11);
                e5VarQ42.q(obj);
                e5VarQ42.n();
            }
        }
    }

    private void M4(int i10, @androidx.annotation.q0 Object obj) {
        L4(-1, i10, obj);
    }

    private List<v4.c> N4(List<androidx.media3.exoplayer.source.s0> list, int i10) {
        this.f54531u1.clear();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            v4.c cVar = new v4.c(list.get(i11), this.f54533v1);
            arrayList.add(cVar);
            this.f54531u1.add(i11, new f(cVar.f54591b, cVar.f54590a));
        }
        this.Y1 = this.Y1.h(arrayList.size(), i10);
        return arrayList;
    }

    private void O4(List<androidx.media3.exoplayer.source.s0> list, int i10, long j10, boolean z10) {
        long j11;
        int iH;
        int i11;
        int iU4 = u4(this.K2);
        long jB1 = b1();
        this.Q1++;
        List<v4.c> listN4 = N4(list, i10);
        androidx.media3.common.o4 o4VarO4 = o4();
        if (!o4VarO4.z() && i10 >= o4VarO4.y()) {
            throw new IllegalSeekPositionException(o4VarO4, i10, j10);
        }
        if (z10) {
            j11 = -9223372036854775807L;
            iH = o4VarO4.h(this.P1);
        } else if (i10 == -1) {
            iH = iU4;
            j11 = jB1;
        } else {
            j11 = j10;
            iH = i10;
        }
        c5 c5VarB4 = B4(this.K2, o4VarO4, C4(o4VarO4, iH, j11));
        if (c5VarB4.f51282e == 1) {
            i11 = 1;
        } else {
            i11 = 4;
            if (!o4VarO4.z()) {
                if (iH == -1) {
                    i11 = c5VarB4.f51282e;
                } else if (iH < o4VarO4.y()) {
                    i11 = 2;
                }
            }
        }
        c5 c5VarA4 = A4(c5VarB4, i11);
        this.f54523q1.t1(listN4, iH, androidx.media3.common.util.r1.N1(j11), this.Y1);
        X4(c5VarA4, 0, (this.K2.f51279b.f53722a.equals(c5VarA4.f51279b.f53722a) || this.K2.f51278a.z()) ? false : true, 4, t4(c5VarA4), -1, false);
    }

    public static /* synthetic */ Integer P2(int i10, Integer num) {
        if (i10 == 0) {
            i10 = num.intValue();
        }
        return Integer.valueOf(i10);
    }

    private void P4(SurfaceHolder surfaceHolder) {
        this.f54512k2 = false;
        this.f54508i2 = surfaceHolder;
        surfaceHolder.addCallback(this.B1);
        Surface surface = this.f54508i2.getSurface();
        if (surface == null || !surface.isValid()) {
            D4(0, 0);
        } else {
            Rect surfaceFrame = this.f54508i2.getSurfaceFrame();
            D4(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q4(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        S4(surface);
        this.f54506h2 = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S4(@androidx.annotation.q0 Object obj) {
        Object obj2 = this.f54504g2;
        boolean z10 = (obj2 == null || obj2 == obj) ? false : true;
        boolean zR1 = this.f54523q1.R1(obj, z10 ? this.H1 : -9223372036854775807L);
        if (z10) {
            Object obj3 = this.f54504g2;
            Surface surface = this.f54506h2;
            if (obj3 == surface) {
                surface.release();
                this.f54506h2 = null;
            }
        }
        this.f54504g2 = obj;
        if (zR1) {
            return;
        }
        T4(ExoPlaybackException.q(new ExoTimeoutException(3), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T4(@androidx.annotation.q0 ExoPlaybackException exoPlaybackException) {
        c5 c5Var = this.K2;
        c5 c5VarC = c5Var.c(c5Var.f51279b);
        c5VarC.f51294q = c5VarC.f51296s;
        c5VarC.f51295r = 0L;
        c5 c5VarA4 = A4(c5VarC, 1);
        if (exoPlaybackException != null) {
            c5VarA4 = c5VarA4.f(exoPlaybackException);
        }
        this.Q1++;
        this.f54523q1.c2();
        X4(c5VarA4, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public static /* synthetic */ void U2(int i10, m1.k kVar, m1.k kVar2, m1.g gVar) {
        gVar.o0(i10);
        gVar.X(kVar, kVar2, i10);
    }

    private void U4() {
        m1.c cVar = this.f54498b2;
        m1.c cVarG0 = androidx.media3.common.util.r1.g0(this.f54511k1, this.f54505h1);
        this.f54498b2 = cVarG0;
        if (cVarG0.equals(cVar)) {
            return;
        }
        this.f54525r1.l(13, new b0.a() { // from class: androidx.media3.exoplayer.n2
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).L(this.f52377a.f54498b2);
            }
        });
    }

    private void V4(int i10, int i11, List<androidx.media3.common.z0> list) {
        this.Q1++;
        this.f54523q1.h2(i10, i11, list);
        for (int i12 = i10; i12 < i11; i12++) {
            f fVar = this.f54531u1.get(i12);
            fVar.d(androidx.media3.exoplayer.source.b2.D(fVar.b(), list.get(i12 - i10)));
        }
        X4(this.K2.j(o4()), 0, false, 4, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W4(boolean z10, int i10) {
        int iM4 = m4(z10);
        c5 c5VarA = this.K2;
        if (c5VarA.f51289l == z10 && c5VarA.f51291n == iM4 && c5VarA.f51290m == i10) {
            return;
        }
        this.Q1++;
        if (c5VarA.f51293p) {
            c5VarA = c5VarA.a();
        }
        c5 c5VarE = c5VarA.e(z10, i10, iM4);
        this.f54523q1.x1(z10, i10, iM4);
        X4(c5VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void X4(final c5 c5Var, final int i10, boolean z10, final int i11, long j10, int i12, boolean z11) {
        c5 c5Var2 = this.K2;
        this.K2 = c5Var;
        boolean zEquals = c5Var2.f51278a.equals(c5Var.f51278a);
        Pair<Boolean, Integer> pairR4 = r4(c5Var, c5Var2, z10, i11, !zEquals, z11);
        boolean zBooleanValue = ((Boolean) pairR4.first).booleanValue();
        final int iIntValue = ((Integer) pairR4.second).intValue();
        if (zBooleanValue) {
            z0Var = c5Var.f51278a.z() ? null : c5Var.f51278a.x(c5Var.f51278a.o(c5Var.f51279b.f53722a, this.f54529t1).f48501c, this.f48445f1, 0L).f48522c;
            this.J2 = androidx.media3.common.f1.Z0;
        }
        if (zBooleanValue || !c5Var2.f51287j.equals(c5Var.f51287j)) {
            f1.b bVarB = this.J2.b();
            bVarB.P(c5Var.f51287j);
            this.J2 = bVarB.L();
        }
        androidx.media3.common.f1 f1VarK4 = k4();
        boolean zEquals2 = f1VarK4.equals(this.f54499c2);
        this.f54499c2 = f1VarK4;
        boolean z12 = c5Var2.f51289l != c5Var.f51289l;
        boolean z13 = c5Var2.f51282e != c5Var.f51282e;
        if (z13 || z12) {
            Z4();
        }
        boolean z14 = c5Var2.f51284g;
        boolean z15 = c5Var.f51284g;
        boolean z16 = z14 != z15;
        if (z16) {
            Y4(z15);
        }
        if (!zEquals) {
            this.f54525r1.l(0, new b0.a() { // from class: androidx.media3.exoplayer.l1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    m1.g gVar = (m1.g) obj;
                    gVar.P(c5Var.f51278a, i10);
                }
            });
        }
        if (z10) {
            final m1.k kVarX4 = x4(i11, c5Var2, i12);
            final m1.k kVarW4 = w4(j10);
            this.f54525r1.l(11, new b0.a() { // from class: androidx.media3.exoplayer.q2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    v2.U2(i11, kVarX4, kVarW4, (m1.g) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f54525r1.l(1, new b0.a() { // from class: androidx.media3.exoplayer.r2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).g0(z0Var, iIntValue);
                }
            });
        }
        if (c5Var2.f51283f != c5Var.f51283f) {
            this.f54525r1.l(10, new b0.a() { // from class: androidx.media3.exoplayer.s2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).y0(c5Var.f51283f);
                }
            });
            if (c5Var.f51283f != null) {
                this.f54525r1.l(10, new b0.a() { // from class: androidx.media3.exoplayer.t2
                    @Override // androidx.media3.common.util.b0.a
                    public final void invoke(Object obj) {
                        ((m1.g) obj).J(c5Var.f51283f);
                    }
                });
            }
        }
        androidx.media3.exoplayer.trackselection.f0 f0Var = c5Var2.f51286i;
        androidx.media3.exoplayer.trackselection.f0 f0Var2 = c5Var.f51286i;
        if (f0Var != f0Var2) {
            this.f54517n1.i(f0Var2.f53933e);
            this.f54525r1.l(2, new b0.a() { // from class: androidx.media3.exoplayer.u2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).R(c5Var.f51286i.f53932d);
                }
            });
        }
        if (!zEquals2) {
            final androidx.media3.common.f1 f1Var = this.f54499c2;
            this.f54525r1.l(14, new b0.a() { // from class: androidx.media3.exoplayer.m1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).I(f1Var);
                }
            });
        }
        if (z16) {
            this.f54525r1.l(3, new b0.a() { // from class: androidx.media3.exoplayer.n1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    v2.o3(c5Var, (m1.g) obj);
                }
            });
        }
        if (z13 || z12) {
            this.f54525r1.l(-1, new b0.a() { // from class: androidx.media3.exoplayer.o1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    c5 c5Var3 = c5Var;
                    ((m1.g) obj).w0(c5Var3.f51289l, c5Var3.f51282e);
                }
            });
        }
        if (z13) {
            this.f54525r1.l(4, new b0.a() { // from class: androidx.media3.exoplayer.p1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).b0(c5Var.f51282e);
                }
            });
        }
        if (z12 || c5Var2.f51290m != c5Var.f51290m) {
            this.f54525r1.l(5, new b0.a() { // from class: androidx.media3.exoplayer.w1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    c5 c5Var3 = c5Var;
                    ((m1.g) obj).U(c5Var3.f51289l, c5Var3.f51290m);
                }
            });
        }
        if (c5Var2.f51291n != c5Var.f51291n) {
            this.f54525r1.l(6, new b0.a() { // from class: androidx.media3.exoplayer.h2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).a0(c5Var.f51291n);
                }
            });
        }
        if (c5Var2.n() != c5Var.n()) {
            this.f54525r1.l(7, new b0.a() { // from class: androidx.media3.exoplayer.o2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).Y(c5Var.n());
                }
            });
        }
        if (!c5Var2.f51292o.equals(c5Var.f51292o)) {
            this.f54525r1.l(12, new b0.a() { // from class: androidx.media3.exoplayer.p2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).r(c5Var.f51292o);
                }
            });
        }
        U4();
        this.f54525r1.i();
        if (c5Var2.f51293p != c5Var.f51293p) {
            Iterator<ExoPlayer.a> it = this.f54527s1.iterator();
            while (it.hasNext()) {
                it.next().F(c5Var.f51293p);
            }
        }
    }

    private void Y4(boolean z10) {
        PriorityTaskManager priorityTaskManager = this.B2;
        if (priorityTaskManager != null) {
            if (z10 && !this.C2) {
                priorityTaskManager.a(this.A2);
                this.C2 = true;
            } else {
                if (z10 || !this.C2) {
                    return;
                }
                priorityTaskManager.e(this.A2);
                this.C2 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z4() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.F1.g(p0() && !V0());
                this.G1.g(p0());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.F1.g(false);
        this.G1.g(false);
    }

    private void a5() {
        this.f54507i1.c();
        if (Thread.currentThread() != this.f54539y1.getThread()) {
            String strV = androidx.media3.common.util.r1.V("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.f54539y1.getThread().getName());
            if (this.f54540y2) {
                throw new IllegalStateException(strV);
            }
            androidx.media3.common.util.c0.o("ExoPlayerImpl", strV, this.f54542z2 ? null : new IllegalStateException());
            this.f54542z2 = true;
        }
    }

    public static /* synthetic */ void b3(v2 v2Var) {
        int iY = androidx.media3.common.util.r1.Y(v2Var.f54509j1);
        if (((Integer) v2Var.J1.d()).intValue() != iY) {
            v2Var.J1.g(Integer.valueOf(iY));
            v2Var.L4(1, 10, Integer.valueOf(iY));
            v2Var.L4(2, 10, Integer.valueOf(iY));
        }
    }

    private static androidx.media3.common.t4 h4(androidx.media3.common.t4 t4Var, y6<Integer> y6Var) {
        t4.c cVarM = t4Var.M();
        mb<Integer> it = y6Var.iterator();
        while (it.hasNext()) {
            cVarM.E0(it.next().intValue(), true);
        }
        return cVarM.K();
    }

    private List<v4.c> i4(int i10, List<androidx.media3.exoplayer.source.s0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            v4.c cVar = new v4.c(list.get(i11), this.f54533v1);
            arrayList.add(cVar);
            this.f54531u1.add(i11 + i10, new f(cVar.f54591b, cVar.f54590a));
        }
        this.Y1 = this.Y1.i(i10, arrayList.size());
        return arrayList;
    }

    private c5 j4(c5 c5Var, int i10, List<androidx.media3.exoplayer.source.s0> list) {
        androidx.media3.common.o4 o4Var = c5Var.f51278a;
        this.Q1++;
        List<v4.c> listI4 = i4(i10, list);
        androidx.media3.common.o4 o4VarO4 = o4();
        c5 c5VarB4 = B4(c5Var, o4VarO4, v4(o4Var, o4VarO4, u4(c5Var), s4(c5Var)));
        this.f54523q1.v(i10, listI4, this.Y1);
        return c5VarB4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.media3.common.f1 k4() {
        androidx.media3.common.o4 o4VarN1 = N1();
        if (o4VarN1.z()) {
            return this.J2;
        }
        androidx.media3.common.z0 z0Var = o4VarN1.x(s2(), this.f48445f1, 0L).f48522c;
        f1.b bVarB = this.J2.b();
        bVarB.N(z0Var.f49340e);
        return bVarB.L();
    }

    private boolean l4(int i10, int i11, List<androidx.media3.common.z0> list) {
        if (i11 - i10 != list.size()) {
            return false;
        }
        for (int i12 = i10; i12 < i11; i12++) {
            if (!this.f54531u1.get(i12).f54556b.R(list.get(i12 - i10))) {
                return false;
            }
        }
        return true;
    }

    private int m4(boolean z10) {
        if (this.U1) {
            return 4;
        }
        h6 h6Var = this.I1;
        if (h6Var == null || h6Var.a()) {
            return (this.K2.f51291n != 1 || z10) ? 0 : 1;
        }
        return 3;
    }

    public static /* synthetic */ Integer n3(v2 v2Var, int i10, Integer num) {
        if (i10 != 0) {
            v2Var.getClass();
        } else {
            i10 = androidx.media3.common.util.r1.Y(v2Var.f54509j1);
        }
        return Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static androidx.media3.common.e0 n4(@androidx.annotation.q0 f6 f6Var) {
        e0.b bVar = new e0.b(0);
        bVar.g(f6Var != null ? f6Var.u() : 0);
        bVar.f(f6Var != null ? f6Var.t() : 0);
        return bVar.e();
    }

    public static /* synthetic */ void o3(c5 c5Var, m1.g gVar) {
        gVar.D(c5Var.f51284g);
        gVar.p0(c5Var.f51284g);
    }

    private androidx.media3.common.o4 o4() {
        return new f5(this.f54531u1, this.Y1);
    }

    private List<androidx.media3.exoplayer.source.s0> p4(List<androidx.media3.common.z0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f54535w1.h(list.get(i10)));
        }
        return arrayList;
    }

    private e5 q4(e5.b bVar) {
        int iU4 = u4(this.K2);
        r3 r3Var = this.f54523q1;
        androidx.media3.common.o4 o4Var = this.K2.f51278a;
        if (iU4 == -1) {
            iU4 = 0;
        }
        return new e5(r3Var, bVar, o4Var, iU4, this.A1, r3Var.R());
    }

    private Pair<Boolean, Integer> r4(c5 c5Var, c5 c5Var2, boolean z10, int i10, boolean z11, boolean z12) {
        androidx.media3.common.o4 o4Var = c5Var2.f51278a;
        androidx.media3.common.o4 o4Var2 = c5Var.f51278a;
        if (o4Var2.z() && o4Var.z()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (o4Var2.z() != o4Var.z()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (o4Var.x(o4Var.o(c5Var2.f51279b.f53722a, this.f54529t1).f48501c, this.f48445f1, 0L).f48520a.equals(o4Var2.x(o4Var2.o(c5Var.f51279b.f53722a, this.f54529t1).f48501c, this.f48445f1, 0L).f48520a)) {
            return (z10 && i10 == 0 && c5Var2.f51279b.f53725d < c5Var.f51279b.f53725d) ? new Pair<>(Boolean.TRUE, 0) : (z10 && i10 == 1 && z12) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i11));
    }

    private long s4(c5 c5Var) {
        if (!c5Var.f51279b.c()) {
            return androidx.media3.common.util.r1.Q2(t4(c5Var));
        }
        c5Var.f51278a.o(c5Var.f51279b.f53722a, this.f54529t1);
        if (c5Var.f51280c == -9223372036854775807L) {
            return androidx.media3.common.util.r1.Q2(c5Var.f51278a.x(u4(c5Var), this.f48445f1, 0L).f48531l);
        }
        return androidx.media3.common.util.r1.Q2(c5Var.f51280c) + androidx.media3.common.util.r1.Q2(this.f54529t1.f48503e);
    }

    private long t4(c5 c5Var) {
        if (c5Var.f51278a.z()) {
            return androidx.media3.common.util.r1.N1(this.M2);
        }
        long jM = c5Var.f51293p ? c5Var.m() : c5Var.f51296s;
        return c5Var.f51279b.c() ? jM : H4(c5Var.f51278a, c5Var.f51279b, jM);
    }

    private int u4(c5 c5Var) {
        return c5Var.f51278a.z() ? this.L2 : c5Var.f51278a.o(c5Var.f51279b.f53722a, this.f54529t1).f48501c;
    }

    @androidx.annotation.q0
    private Pair<Object, Long> v4(androidx.media3.common.o4 o4Var, androidx.media3.common.o4 o4Var2, int i10, long j10) {
        if (o4Var.z() || o4Var2.z()) {
            boolean z10 = !o4Var.z() && o4Var2.z();
            return C4(o4Var2, z10 ? -1 : i10, z10 ? -9223372036854775807L : j10);
        }
        Pair<Object, Long> pairS = o4Var.s(this.f48445f1, this.f54529t1, i10, androidx.media3.common.util.r1.N1(j10));
        Object obj = pairS.first;
        if (o4Var2.i(obj) != -1) {
            return pairS;
        }
        int iB1 = r3.b1(this.f48445f1, this.f54529t1, this.O1, this.P1, obj, o4Var, o4Var2);
        return iB1 != -1 ? C4(o4Var2, iB1, androidx.media3.common.util.r1.Q2(o4Var2.x(iB1, this.f48445f1, 0L).f48531l)) : C4(o4Var2, -1, -9223372036854775807L);
    }

    private m1.k w4(long j10) {
        Object obj;
        androidx.media3.common.z0 z0Var;
        Object obj2;
        int iS2 = s2();
        int iX0 = x0();
        if (this.K2.f51278a.z()) {
            obj = null;
            z0Var = null;
            obj2 = null;
        } else {
            c5 c5Var = this.K2;
            Object obj3 = c5Var.f51279b.f53722a;
            c5Var.f51278a.o(obj3, this.f54529t1);
            iX0 = this.K2.f51278a.i(obj3);
            obj2 = obj3;
            obj = this.K2.f51278a.x(iS2, this.f48445f1, 0L).f48520a;
            z0Var = this.f48445f1.f48522c;
        }
        int i10 = iX0;
        long jQ2 = androidx.media3.common.util.r1.Q2(j10);
        long jQ22 = this.K2.f51279b.c() ? androidx.media3.common.util.r1.Q2(y4(this.K2)) : jQ2;
        s0.b bVar = this.K2.f51279b;
        return new m1.k(obj, iS2, z0Var, obj2, i10, jQ2, jQ22, bVar.f53723b, bVar.f53724c);
    }

    private m1.k x4(int i10, c5 c5Var, int i11) {
        int i12;
        int i13;
        Object obj;
        androidx.media3.common.z0 z0Var;
        Object obj2;
        long jY4;
        long jY42;
        o4.b bVar = new o4.b();
        if (c5Var.f51278a.z()) {
            i12 = i11;
            i13 = i12;
            obj = null;
            z0Var = null;
            obj2 = null;
        } else {
            Object obj3 = c5Var.f51279b.f53722a;
            c5Var.f51278a.o(obj3, bVar);
            int i14 = bVar.f48501c;
            int i15 = c5Var.f51278a.i(obj3);
            Object obj4 = c5Var.f51278a.x(i14, this.f48445f1, 0L).f48520a;
            z0Var = this.f48445f1.f48522c;
            obj2 = obj3;
            i13 = i15;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            if (c5Var.f51279b.c()) {
                s0.b bVar2 = c5Var.f51279b;
                jY4 = bVar.d(bVar2.f53723b, bVar2.f53724c);
                jY42 = y4(c5Var);
            } else {
                jY4 = c5Var.f51279b.f53726e != -1 ? y4(this.K2) : bVar.f48503e + bVar.f48502d;
                jY42 = jY4;
            }
        } else if (c5Var.f51279b.c()) {
            jY4 = c5Var.f51296s;
            jY42 = y4(c5Var);
        } else {
            jY4 = bVar.f48503e + c5Var.f51296s;
            jY42 = jY4;
        }
        long jQ2 = androidx.media3.common.util.r1.Q2(jY4);
        long jQ22 = androidx.media3.common.util.r1.Q2(jY42);
        s0.b bVar3 = c5Var.f51279b;
        return new m1.k(obj, i12, z0Var, obj2, i13, jQ2, jQ22, bVar3.f53723b, bVar3.f53724c);
    }

    private static long y4(c5 c5Var) {
        o4.d dVar = new o4.d();
        o4.b bVar = new o4.b();
        c5Var.f51278a.o(c5Var.f51279b.f53722a, bVar);
        long j10 = c5Var.f51280c;
        return j10 == -9223372036854775807L ? c5Var.f51278a.x(bVar.f48501c, dVar, 0L).f48531l : bVar.f48503e + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z4(r3.e eVar) {
        int i10;
        long j10;
        boolean z10;
        long jH4;
        int i11 = this.Q1 - eVar.f52797c;
        this.Q1 = i11;
        boolean z11 = true;
        if (eVar.f52798d) {
            this.R1 = eVar.f52799e;
            this.S1 = true;
        }
        if (i11 == 0) {
            androidx.media3.common.o4 o4Var = eVar.f52796b.f51278a;
            int iS2 = -1;
            if (!this.K2.f51278a.z() && o4Var.z()) {
                this.L2 = -1;
                this.M2 = 0L;
            }
            if (!o4Var.z()) {
                List<androidx.media3.common.o4> listQ = ((f5) o4Var).Q();
                com.google.common.base.j0.g0(listQ.size() == this.f54531u1.size());
                for (int i12 = 0; i12 < listQ.size(); i12++) {
                    this.f54531u1.get(i12).d(listQ.get(i12));
                }
            }
            long j11 = -9223372036854775807L;
            if (this.S1) {
                boolean z12 = eVar.f52796b.f51278a.z() && this.K2.f51278a.z();
                boolean zEquals = eVar.f52796b.f51279b.equals(this.K2.f51279b);
                boolean z13 = eVar.f52796b.f51281d == this.K2.f51296s;
                if (z12 || (zEquals && z13)) {
                    z11 = false;
                }
                if (z11) {
                    iS2 = s2();
                    if (o4Var.z() || eVar.f52796b.f51279b.c()) {
                        jH4 = eVar.f52796b.f51281d;
                    } else {
                        c5 c5Var = eVar.f52796b;
                        jH4 = H4(o4Var, c5Var.f51279b, c5Var.f51281d);
                    }
                    j11 = jH4;
                }
                z10 = z11;
                long j12 = j11;
                i10 = iS2;
                j10 = j12;
            } else {
                i10 = -1;
                j10 = -9223372036854775807L;
                z10 = false;
            }
            this.S1 = false;
            X4(eVar.f52796b, 1, z10, this.R1, j10, i10, false);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void A(androidx.media3.exoplayer.c cVar) {
        a5();
        cVar.getClass();
        L4(2, 21, cVar);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.e0 A0() {
        a5();
        return this.E2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int A1() {
        a5();
        return this.f54518n2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void A2(androidx.media3.exoplayer.video.spherical.a aVar) {
        a5();
        this.f54538x2 = aVar;
        e5 e5VarQ4 = q4(this.C1);
        e5VarQ4.t(8);
        e5VarQ4.q(aVar);
        e5VarQ4.n();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.common.util.k B() {
        return this.A1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void B0(ExoPlayer.a aVar) {
        a5();
        this.f54527s1.remove(aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public androidx.media3.common.m0 B1() {
        a5();
        return this.f54501e2;
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void B2(int i10) {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.C(i10, 1);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.trackselection.e0 C() {
        a5();
        return this.f54517n1;
    }

    @Override // androidx.media3.common.m1
    public int C0() {
        a5();
        if (w()) {
            return this.K2.f51279b.f53724c;
        }
        return -1;
    }

    @Override // androidx.media3.common.m1
    public void C1(int i10) {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.r(i10);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void C2(androidx.media3.exoplayer.source.s0 s0Var) {
        a5();
        D0(Collections.singletonList(s0Var));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void D(final long j10) {
        a5();
        com.google.common.base.j0.d(j10 > 0);
        if (this.G2 == j10) {
            return;
        }
        this.G2 = j10;
        this.f54525r1.p(16, new b0.a() { // from class: androidx.media3.exoplayer.x1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).d0(j10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void D0(List<androidx.media3.exoplayer.source.s0> list) {
        a5();
        u0(this.f54531u1.size(), list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void D1(List<androidx.media3.exoplayer.source.s0> list, boolean z10) {
        a5();
        O4(list, -1, -9223372036854775807L, z10);
    }

    @Override // androidx.media3.common.m1
    public void E(List<androidx.media3.common.z0> list, boolean z10) {
        a5();
        D1(p4(list), z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void E0(androidx.media3.exoplayer.source.s0 s0Var) {
        a5();
        o2(s0Var);
        prepare();
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.f1 E2() {
        a5();
        return this.f54499c2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void F(@androidx.annotation.q0 o5 o5Var) {
        a5();
        if (o5Var == null) {
            o5Var = o5.f52412g;
        }
        if (this.X1.equals(o5Var)) {
            return;
        }
        this.X1 = o5Var;
        this.f54523q1.J1(o5Var);
    }

    @Override // androidx.media3.common.m1
    public void F0(List<androidx.media3.common.z0> list, int i10, long j10) {
        a5();
        e0(p4(list), i10, j10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.text.e F1() {
        a5();
        return this.f54534v2;
    }

    @Override // androidx.media3.common.m1
    public long F2() {
        a5();
        return this.G2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void G(androidx.media3.exoplayer.source.s0 s0Var, boolean z10) {
        a5();
        D1(Collections.singletonList(s0Var), z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void H(ExoPlayer.a aVar) {
        this.f54527s1.add(aVar);
    }

    @Override // androidx.media3.common.m1
    public long H0() {
        a5();
        return this.H2;
    }

    @Override // androidx.media3.common.m1
    public void H1(m1.g gVar) {
        a5();
        androidx.media3.common.util.b0<m1.g> b0Var = this.f54525r1;
        gVar.getClass();
        b0Var.o(gVar);
    }

    @Override // androidx.media3.common.m1
    public void I(int i10) {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.w(i10);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public androidx.media3.exoplayer.e I0() {
        a5();
        return this.f54522p2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void I1(boolean z10) {
        a5();
        if (this.D2) {
            return;
        }
        this.D1.d(z10);
    }

    @Override // androidx.media3.common.m1
    public void J(@androidx.annotation.q0 SurfaceView surfaceView) {
        a5();
        if (surfaceView instanceof androidx.media3.exoplayer.video.t) {
            K4();
            S4(surfaceView);
            P4(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                P(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            K4();
            this.f54510j2 = (SphericalGLSurfaceView) surfaceView;
            e5 e5VarQ4 = q4(this.C1);
            e5VarQ4.t(10000);
            e5VarQ4.q(this.f54510j2);
            e5VarQ4.n();
            this.f54510j2.d(this.B1);
            S4(this.f54510j2.g());
            P4(surfaceView.getHolder());
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void J1(int i10) {
        a5();
        if (this.f54518n2 == i10) {
            return;
        }
        this.f54518n2 = i10;
        L4(2, 5, Integer.valueOf(i10));
    }

    @Override // androidx.media3.common.n
    protected void J2(int i10, long j10, int i11, boolean z10) {
        a5();
        if (i10 == -1) {
            return;
        }
        com.google.common.base.j0.d(i10 >= 0);
        androidx.media3.common.o4 o4Var = this.K2.f51278a;
        if (o4Var.z() || i10 < o4Var.y()) {
            this.f54537x1.c0();
            this.Q1++;
            if (w()) {
                androidx.media3.common.util.c0.n("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                r3.e eVar = new r3.e(this.K2);
                eVar.b(1);
                this.f54521p1.a(eVar);
                return;
            }
            c5 c5VarH = this.K2;
            int i12 = c5VarH.f51282e;
            if (i12 == 3 || (i12 == 4 && !o4Var.z())) {
                c5VarH = this.K2.h(2);
            }
            int iS2 = s2();
            c5 c5VarB4 = B4(c5VarH, o4Var, C4(o4Var, i10, j10));
            this.f54523q1.d1(o4Var, i10, androidx.media3.common.util.r1.N1(j10));
            X4(c5VarB4, 0, true, 1, t4(c5VarB4), iS2, z10);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void K(androidx.media3.exoplayer.source.s0 s0Var, long j10) {
        a5();
        e0(Collections.singletonList(s0Var), 0, j10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.f1 K0() {
        a5();
        return this.f54500d2;
    }

    @Override // androidx.media3.common.m1
    public void L(androidx.media3.common.f1 f1Var) {
        a5();
        f1Var.getClass();
        if (f1Var.equals(this.f54500d2)) {
            return;
        }
        this.f54500d2 = f1Var;
        this.f54525r1.p(15, new b0.a() { // from class: androidx.media3.exoplayer.a2
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).x0(this.f50312a.f54500d2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void L0(androidx.media3.exoplayer.source.s0 s0Var, boolean z10, boolean z11) {
        a5();
        G(s0Var, z10);
        prepare();
    }

    @Override // androidx.media3.common.m1
    public void L1(m1.g gVar) {
        androidx.media3.common.util.b0<m1.g> b0Var = this.f54525r1;
        gVar.getClass();
        b0Var.c(gVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void M0(n5 n5Var) {
        a5();
        if (this.W1.equals(n5Var)) {
            return;
        }
        n5 n5Var2 = this.W1;
        this.W1 = n5Var;
        this.f54523q1.H1(n5Var);
        if (this.U1 && this.f54517n1.h() && !n5Var2.f52382a.equals(n5Var.f52382a)) {
            androidx.media3.common.t4 t4VarH4 = h4(k0(), n5Var.f52382a);
            if (t4VarH4.equals(this.f54517n1.c())) {
                return;
            }
            this.f54517n1.m(t4VarH4);
        }
    }

    @Override // androidx.media3.common.m1
    public int M1() {
        a5();
        return this.K2.f51291n;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void N(androidx.media3.exoplayer.c cVar) {
        a5();
        cVar.getClass();
        L4(1, 21, cVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void N0(@androidx.annotation.q0 PriorityTaskManager priorityTaskManager) {
        a5();
        if (Objects.equals(this.B2, priorityTaskManager)) {
            return;
        }
        if (this.C2) {
            PriorityTaskManager priorityTaskManager2 = this.B2;
            priorityTaskManager2.getClass();
            priorityTaskManager2.e(this.A2);
        }
        if (priorityTaskManager == null || !a()) {
            this.C2 = false;
        } else {
            priorityTaskManager.a(this.A2);
            this.C2 = true;
        }
        this.B2 = priorityTaskManager;
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.o4 N1() {
        a5();
        return this.K2.f51278a;
    }

    @Override // androidx.media3.common.m1
    public void O(int i10, int i11) {
        a5();
        com.google.common.base.j0.d(i10 >= 0 && i11 >= i10);
        int size = this.f54531u1.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        c5 c5VarI4 = I4(this.K2, i10, iMin);
        X4(c5VarI4, 0, !c5VarI4.f51279b.f53722a.equals(this.K2.f51279b.f53722a), 4, t4(c5VarI4), -1, false);
    }

    @Override // androidx.media3.common.m1
    public void O0(final androidx.media3.common.t4 t4Var) {
        androidx.media3.common.t4 t4VarH4;
        a5();
        if (this.f54517n1.h()) {
            androidx.media3.common.t4 t4VarK0 = k0();
            if (this.U1) {
                this.V1 = t4Var.I;
                t4VarH4 = h4(t4Var, this.W1.f52382a);
            } else {
                t4VarH4 = t4Var;
            }
            if (!t4VarH4.equals(this.f54517n1.c())) {
                this.f54517n1.m(t4VarH4);
            }
            if (t4VarK0.equals(t4Var)) {
                return;
            }
            this.f54525r1.p(19, new b0.a() { // from class: androidx.media3.exoplayer.m2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).e0(t4Var);
                }
            });
        }
    }

    @Override // androidx.media3.common.m1
    public Looper O1() {
        return this.f54539y1;
    }

    @Override // androidx.media3.common.m1
    public void P(@androidx.annotation.q0 SurfaceHolder surfaceHolder) {
        a5();
        if (surfaceHolder == null) {
            g2();
            return;
        }
        K4();
        this.f54512k2 = true;
        this.f54508i2 = surfaceHolder;
        surfaceHolder.addCallback(this.B1);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            S4(null);
            D4(0, 0);
        } else {
            S4(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            D4(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public o5 P0() {
        a5();
        return this.X1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void P1(androidx.media3.exoplayer.analytics.b bVar) {
        androidx.media3.exoplayer.analytics.a aVar = this.f54537x1;
        bVar.getClass();
        aVar.O(bVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public n5 Q() {
        a5();
        return this.W1;
    }

    @Override // androidx.media3.common.m1
    public void R() {
        a5();
        if (this.f54528s2 == 0.0f) {
            float f10 = this.f54530t2;
            if (f10 != 0.0f) {
                g(f10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.analytics.a R0() {
        a5();
        return this.f54537x1;
    }

    @Override // androidx.media3.common.m1
    public void R1(@androidx.annotation.q0 TextureView textureView) {
        a5();
        if (textureView == null) {
            g2();
            return;
        }
        K4();
        this.f54514l2 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            androidx.media3.common.util.c0.n("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.B1);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            S4(null);
            D4(0, 0);
        } else {
            Q4(surfaceTexture);
            D4(textureView.getWidth(), textureView.getHeight());
        }
    }

    void R4(boolean z10) {
        this.f54540y2 = z10;
        this.f54525r1.r(z10);
        androidx.media3.exoplayer.analytics.a aVar = this.f54537x1;
        if (aVar instanceof androidx.media3.exoplayer.analytics.w1) {
            ((androidx.media3.exoplayer.analytics.w1) aVar).d2(z10);
        }
    }

    @Override // androidx.media3.common.m1
    public boolean S0() {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            return f6Var.x();
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.trackselection.c0 S1() {
        a5();
        return new androidx.media3.exoplayer.trackselection.c0(this.K2.f51286i.f53931c);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void T(androidx.media3.exoplayer.analytics.b bVar) {
        a5();
        androidx.media3.exoplayer.analytics.a aVar = this.f54537x1;
        bVar.getClass();
        aVar.T(bVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void T0(androidx.media3.exoplayer.video.spherical.a aVar) {
        a5();
        if (this.f54538x2 != aVar) {
            return;
        }
        e5 e5VarQ4 = q4(this.C1);
        e5VarQ4.t(8);
        e5VarQ4.q(null);
        e5VarQ4.n();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int T1(int i10) {
        a5();
        return this.f54513l1[i10].h();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int U0() {
        a5();
        return this.f54516m2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean U1() {
        a5();
        return this.f54497a2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean V0() {
        a5();
        return this.K2.f51293p;
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.x4 W() {
        a5();
        return this.K2.f51286i.f53932d;
    }

    @Override // androidx.media3.common.m1
    public long W0() {
        a5();
        if (this.K2.f51278a.z()) {
            return this.M2;
        }
        c5 c5Var = this.K2;
        if (c5Var.f51288k.f53725d != c5Var.f51279b.f53725d) {
            return androidx.media3.common.util.r1.Q2(c5Var.f51278a.x(s2(), this.f48445f1, 0L).f48532m);
        }
        long j10 = c5Var.f51294q;
        if (this.K2.f51288k.c()) {
            c5 c5Var2 = this.K2;
            o4.b bVarO = c5Var2.f51278a.o(c5Var2.f51288k.f53722a, this.f54529t1);
            long jH = bVarO.h(this.K2.f51288k.f53723b);
            j10 = jH == Long.MIN_VALUE ? bVarO.f48502d : jH;
        }
        c5 c5Var3 = this.K2;
        return androidx.media3.common.util.r1.Q2(H4(c5Var3.f51278a, c5Var3.f51288k, j10));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void X(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        a5();
        L4(1, 12, audioDeviceInfo);
    }

    @Override // androidx.media3.common.m1
    public m1.c X1() {
        a5();
        return this.f54498b2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public androidx.media3.exoplayer.e Y0() {
        a5();
        return this.f54524q2;
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.b5 Y1() {
        a5();
        return this.F2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void Z(final long j10) {
        a5();
        com.google.common.base.j0.d(j10 >= 0);
        if (this.I2 == j10) {
            return;
        }
        this.I2 = j10;
        this.f54525r1.p(18, new b0.a() { // from class: androidx.media3.exoplayer.c2
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).z0(j10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void Z0(int i10) {
        a5();
        if (this.A2 == i10) {
            return;
        }
        if (this.C2) {
            PriorityTaskManager priorityTaskManager = this.B2;
            priorityTaskManager.getClass();
            priorityTaskManager.a(i10);
            priorityTaskManager.e(this.A2);
        }
        this.A2 = i10;
        L4(-1, 16, Integer.valueOf(i10));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void Z1(final long j10) {
        a5();
        com.google.common.base.j0.d(j10 > 0);
        if (this.H2 == j10) {
            return;
        }
        this.H2 = j10;
        this.f54525r1.p(17, new b0.a() { // from class: androidx.media3.exoplayer.j2
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).Q(j10);
            }
        });
    }

    @Override // androidx.media3.common.m1
    public boolean a() {
        a5();
        return this.K2.f51284g;
    }

    @Override // androidx.media3.common.m1
    public int a0() {
        a5();
        if (w()) {
            return this.K2.f51279b.f53723b;
        }
        return -1;
    }

    @Override // androidx.media3.common.m1
    public float a2() {
        a5();
        return this.f54528s2;
    }

    @Override // androidx.media3.common.m1
    public long b() {
        a5();
        if (!w()) {
            return w0();
        }
        c5 c5Var = this.K2;
        s0.b bVar = c5Var.f51279b;
        c5Var.f51278a.o(bVar.f53722a, this.f54529t1);
        return androidx.media3.common.util.r1.Q2(this.f54529t1.d(bVar.f53723b, bVar.f53724c));
    }

    @Override // androidx.media3.common.m1
    public long b1() {
        a5();
        return androidx.media3.common.util.r1.Q2(t4(this.K2));
    }

    @Override // androidx.media3.common.m1
    public void b2(int i10, int i11) {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.C(i10, i11);
        }
    }

    @Override // androidx.media3.common.m1
    public void c(androidx.media3.common.l1 l1Var) {
        a5();
        if (l1Var == null) {
            l1Var = androidx.media3.common.l1.f48271d;
        }
        if (this.K2.f51292o.equals(l1Var)) {
            return;
        }
        c5 c5VarG = this.K2.g(l1Var);
        this.Q1++;
        this.f54523q1.z1(l1Var);
        X4(c5VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void c0(boolean z10) {
        a5();
        if (this.f54497a2 == z10) {
            return;
        }
        this.f54497a2 = z10;
        this.f54523q1.v1(z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void c2(androidx.media3.exoplayer.d dVar, List<String> list) {
        a5();
        dVar.getClass();
        list.getClass();
        this.N1.d(dVar, list);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.l1 d() {
        a5();
        return this.K2.f51292o;
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void d0(boolean z10) {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.A(z10, 1);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void d1(androidx.media3.exoplayer.d dVar) {
        a5();
        dVar.getClass();
        this.N1.g(dVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void e0(List<androidx.media3.exoplayer.source.s0> list, int i10, long j10) {
        a5();
        O4(list, i10, j10, false);
    }

    @Override // androidx.media3.common.m1
    public void e1(boolean z10, int i10) {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.A(z10, i10);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public h5 e2(int i10) {
        a5();
        return this.f54515m1[i10];
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.h f() {
        a5();
        return this.f54526r2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.source.f2 f0() {
        a5();
        return this.K2.f51285h;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public ExoPlayer.c f2() {
        return this.Z1;
    }

    @Override // androidx.media3.common.m1
    public void g(float f10) {
        a5();
        final float fW = androidx.media3.common.util.r1.w(f10, 0.0f, 1.0f);
        float f11 = this.f54528s2;
        if (f11 == fW) {
            return;
        }
        if (fW != 0.0f) {
            f11 = fW;
        }
        this.f54530t2 = f11;
        this.f54528s2 = fW;
        this.f54523q1.T1(fW);
        this.f54525r1.p(22, new b0.a() { // from class: androidx.media3.exoplayer.r1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).q0(fW);
            }
        });
    }

    @Override // androidx.media3.common.m1
    public void g0() {
        a5();
        if (this.f54528s2 != 0.0f) {
            g(0.0f);
        }
    }

    @Override // androidx.media3.common.m1
    public void g1(@androidx.annotation.q0 Surface surface) {
        a5();
        if (surface == null || surface != this.f54504g2) {
            return;
        }
        g2();
    }

    @Override // androidx.media3.common.m1
    public void g2() {
        a5();
        K4();
        S4(null);
        D4(0, 0);
    }

    @Override // androidx.media3.common.m1
    public int getPlaybackState() {
        a5();
        return this.K2.f51282e;
    }

    @Override // androidx.media3.common.m1
    public int getRepeatMode() {
        a5();
        return this.O1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void h(androidx.media3.exoplayer.video.u uVar) {
        a5();
        this.f54536w2 = uVar;
        e5 e5VarQ4 = q4(this.C1);
        e5VarQ4.t(7);
        e5VarQ4.q(uVar);
        e5VarQ4.n();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean h0() {
        a5();
        return this.D2;
    }

    @Override // androidx.media3.common.m1
    public long h2() {
        a5();
        return s4(this.K2);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void i(int i10) {
        a5();
        this.f54516m2 = i10;
        L4(2, 4, Integer.valueOf(i10));
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void i0() {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.w(1);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public androidx.media3.common.m0 i2() {
        a5();
        return this.f54502f2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        a5();
        return this.U1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void j(int i10) {
        a5();
        L4(1, 19, Integer.valueOf(i10));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void j0(androidx.media3.exoplayer.d dVar, List<String> list) {
        a5();
        dVar.getClass();
        list.getClass();
        this.M1.d(dVar, list);
    }

    @Override // androidx.media3.common.m1
    public void j2(int i10, List<androidx.media3.common.z0> list) {
        a5();
        u0(i10, p4(list));
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.t4 k0() {
        a5();
        androidx.media3.common.t4 t4VarC = this.f54517n1.c();
        return this.U1 ? t4VarC.M().V(this.V1).K() : t4VarC;
    }

    @Override // androidx.media3.common.m1
    public void l0(@androidx.annotation.q0 SurfaceHolder surfaceHolder) {
        a5();
        if (surfaceHolder == null || surfaceHolder != this.f54508i2) {
            return;
        }
        g2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void l2(int i10, androidx.media3.exoplayer.source.s0 s0Var) {
        a5();
        u0(i10, Collections.singletonList(s0Var));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean m() {
        a5();
        return this.f54532u2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void m0() {
        a5();
        n(new androidx.media3.common.m(0, 0.0f));
    }

    @Override // androidx.media3.common.m1
    public long m2() {
        a5();
        if (!w()) {
            return W0();
        }
        c5 c5Var = this.K2;
        return c5Var.f51288k.equals(c5Var.f51279b) ? androidx.media3.common.util.r1.Q2(this.K2.f51294q) : b();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void n(androidx.media3.common.m mVar) {
        a5();
        L4(1, 6, mVar);
    }

    @Override // androidx.media3.common.m1
    public int n0() {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            return f6Var.v();
        }
        return 0;
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void n1() {
        a5();
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.r(1);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void o(final int i10) {
        a5();
        if (((Integer) this.J1.d()).intValue() == i10) {
            return;
        }
        this.J1.h(new com.google.common.base.t() { // from class: androidx.media3.exoplayer.t1
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return v2.P2(i10, (Integer) obj);
            }
        }, new com.google.common.base.t() { // from class: androidx.media3.exoplayer.u1
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return v2.n3(this.f54064a, i10, (Integer) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void o1(boolean z10) {
        a5();
        if (this.T1 != z10) {
            this.T1 = z10;
            if (this.f54523q1.o1(z10)) {
                return;
            }
            T4(ExoPlaybackException.q(new ExoTimeoutException(2), 1003));
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void o2(androidx.media3.exoplayer.source.s0 s0Var) {
        a5();
        v1(Collections.singletonList(s0Var));
    }

    @Override // androidx.media3.common.m1
    public void p(int i10, int i11, List<androidx.media3.common.z0> list) {
        a5();
        com.google.common.base.j0.d(i10 >= 0 && i11 >= i10);
        int size = this.f54531u1.size();
        if (i10 > size) {
            return;
        }
        int iMin = Math.min(i11, size);
        if (l4(i10, iMin, list)) {
            V4(i10, iMin, list);
            return;
        }
        List<androidx.media3.exoplayer.source.s0> listP4 = p4(list);
        if (this.K2.f51278a.z()) {
            D1(listP4, this.L2 == -1);
        } else {
            c5 c5VarI4 = I4(j4(this.K2, iMin, listP4), i10, iMin);
            X4(c5VarI4, 0, !c5VarI4.f51279b.f53722a.equals(this.K2.f51279b.f53722a), 4, t4(c5VarI4), -1, false);
        }
    }

    @Override // androidx.media3.common.m1
    public boolean p0() {
        a5();
        return this.K2.f51289l;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void p2(androidx.media3.exoplayer.video.u uVar) {
        a5();
        if (this.f54536w2 != uVar) {
            return;
        }
        e5 e5VarQ4 = q4(this.C1);
        e5VarQ4.t(7);
        e5VarQ4.q(null);
        e5VarQ4.n();
    }

    @Override // androidx.media3.common.m1
    public void prepare() {
        a5();
        c5 c5Var = this.K2;
        if (c5Var.f51282e != 1) {
            return;
        }
        c5 c5VarF = c5Var.f(null);
        c5 c5VarA4 = A4(c5VarF, c5VarF.f51278a.z() ? 4 : 2);
        this.Q1++;
        this.f54523q1.K0();
        X4(c5VarA4, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void q(List<androidx.media3.common.f0> list) {
        a5();
        try {
            Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(z4.b.class);
            L4(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            throw new IllegalStateException("Could not find required lib-effect dependencies.", e10);
        }
    }

    @Override // androidx.media3.common.m1
    public void q0(final boolean z10) {
        a5();
        if (this.P1 != z10) {
            this.P1 = z10;
            this.f54523q1.L1(z10);
            this.f54525r1.l(9, new b0.a() { // from class: androidx.media3.exoplayer.b2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).F(z10);
                }
            });
            U4();
            this.f54525r1.i();
        }
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.util.v0 q1() {
        a5();
        return this.f54520o2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int r0() {
        a5();
        return this.f54513l1.length;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void r1(ExoPlayer.c cVar) {
        a5();
        if (this.Z1.equals(cVar)) {
            return;
        }
        this.Z1 = cVar;
        this.f54523q1.B1(cVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Looper r2() {
        return this.f54523q1.R();
    }

    @Override // androidx.media3.common.m1
    public void release() {
        androidx.media3.common.util.c0.h("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + androidx.media3.common.util.r1.f48987e + "] [" + androidx.media3.common.e1.b() + "]");
        a5();
        this.D1.d(false);
        f6 f6Var = this.E1;
        if (f6Var != null) {
            f6Var.z();
        }
        this.F1.g(false);
        this.G1.g(false);
        h6 h6Var = this.I1;
        if (h6Var != null) {
            h6Var.e();
        }
        g gVar = this.L1;
        if (gVar != null && Build.VERSION.SDK_INT >= 34) {
            gVar.d();
        }
        this.K1.j();
        if (!this.f54523q1.M0()) {
            this.f54525r1.p(10, new v1());
        }
        this.f54525r1.n();
        this.f54519o1.f(null);
        this.f54541z1.a(this.f54537x1);
        c5 c5Var = this.K2;
        if (c5Var.f51293p) {
            this.K2 = c5Var.a();
        }
        c5 c5VarA4 = A4(this.K2, 1);
        this.K2 = c5VarA4;
        c5 c5VarC = c5VarA4.c(c5VarA4.f51279b);
        this.K2 = c5VarC;
        c5VarC.f51294q = c5VarC.f51296s;
        this.K2.f51295r = 0L;
        this.f54537x1.release();
        K4();
        Surface surface = this.f54506h2;
        if (surface != null) {
            surface.release();
            this.f54506h2 = null;
        }
        if (this.C2) {
            PriorityTaskManager priorityTaskManager = this.B2;
            priorityTaskManager.getClass();
            priorityTaskManager.e(this.A2);
            this.C2 = false;
        }
        this.f54534v2 = androidx.media3.common.text.e.f48734d;
        this.D2 = true;
    }

    @Override // androidx.media3.common.m1
    public int s() {
        a5();
        return ((Integer) this.J1.d()).intValue();
    }

    @Override // androidx.media3.common.m1
    public int s2() {
        a5();
        int iU4 = u4(this.K2);
        if (iU4 == -1) {
            return 0;
        }
        return iU4;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(@androidx.annotation.q0 ImageOutput imageOutput) {
        a5();
        L4(4, 15, imageOutput);
    }

    @Override // androidx.media3.common.m1
    public void setRepeatMode(final int i10) {
        a5();
        if (this.O1 != i10) {
            this.O1 = i10;
            this.f54523q1.D1(i10);
            this.f54525r1.l(8, new b0.a() { // from class: androidx.media3.exoplayer.z1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).onRepeatModeChanged(i10);
                }
            });
            U4();
            this.f54525r1.i();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z10) {
        androidx.media3.common.t4 t4VarK;
        a5();
        if (z10 == this.U1) {
            return;
        }
        this.U1 = z10;
        if (!this.W1.f52382a.isEmpty() && this.f54517n1.h()) {
            androidx.media3.common.t4 t4VarC = this.f54517n1.c();
            if (z10) {
                this.V1 = t4VarC.I;
                t4VarK = h4(t4VarC, this.W1.f52382a);
            } else {
                t4VarK = t4VarC.M().V(this.V1).K();
                this.V1 = null;
            }
            if (!t4VarK.equals(t4VarC)) {
                this.f54517n1.m(t4VarK);
            }
        }
        this.f54523q1.F1(z10);
        E4();
    }

    @Override // androidx.media3.common.m1
    public void stop() {
        a5();
        T4(null);
        this.f54534v2 = new androidx.media3.common.text.e(k6.I(), this.K2.f51296s);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void t(final boolean z10) {
        a5();
        if (this.f54532u2 == z10) {
            return;
        }
        this.f54532u2 = z10;
        L4(1, 9, Boolean.valueOf(z10));
        this.f54525r1.p(23, new b0.a() { // from class: androidx.media3.exoplayer.q1
            @Override // androidx.media3.common.util.b0.a
            public final void invoke(Object obj) {
                ((m1.g) obj).e(z10);
            }
        });
    }

    @Override // androidx.media3.common.m1
    public long t0() {
        a5();
        return this.I2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean u() {
        a5();
        for (k5 k5Var : this.K2.f51286i.f53930b) {
            if (k5Var != null && k5Var.f52113b) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void u0(int i10, List<androidx.media3.exoplayer.source.s0> list) {
        a5();
        com.google.common.base.j0.d(i10 >= 0);
        int iMin = Math.min(i10, this.f54531u1.size());
        if (this.K2.f51278a.z()) {
            D1(list, this.L2 == -1);
        } else {
            X4(j4(this.K2, iMin, list), 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void u1(androidx.media3.exoplayer.d dVar) {
        a5();
        dVar.getClass();
        this.M1.g(dVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void u2(int i10) {
        a5();
        if (i10 == 0) {
            this.F1.f(false);
            this.G1.f(false);
        } else if (i10 == 1) {
            this.F1.f(true);
            this.G1.f(false);
        } else {
            if (i10 != 2) {
                return;
            }
            this.F1.f(true);
            this.G1.f(true);
        }
    }

    @Override // androidx.media3.common.m1
    public void v(@androidx.annotation.q0 Surface surface) {
        a5();
        K4();
        S4(surface);
        int i10 = surface == null ? 0 : -1;
        D4(i10, i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public h5 v0(int i10) {
        a5();
        return this.f54513l1[i10];
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void v1(List<androidx.media3.exoplayer.source.s0> list) {
        a5();
        D1(list, true);
    }

    @Override // androidx.media3.common.m1
    public void v2(@androidx.annotation.q0 SurfaceView surfaceView) {
        a5();
        l0(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // androidx.media3.common.m1
    public boolean w() {
        a5();
        return this.K2.f51279b.c();
    }

    @Override // androidx.media3.common.m1
    public long x() {
        a5();
        return androidx.media3.common.util.r1.Q2(this.K2.f51295r);
    }

    @Override // androidx.media3.common.m1
    public int x0() {
        a5();
        if (!this.K2.f51278a.z()) {
            c5 c5Var = this.K2;
            return c5Var.f51278a.i(c5Var.f51279b.f53722a);
        }
        int i10 = this.L2;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    @Override // androidx.media3.common.m1
    public void x2(int i10, int i11, int i12) {
        a5();
        com.google.common.base.j0.d(i10 >= 0 && i10 <= i11 && i12 >= 0);
        int size = this.f54531u1.size();
        int iMin = Math.min(i11, size);
        int iMin2 = Math.min(i12, size - (iMin - i10));
        if (i10 >= size || i10 == iMin || i10 == iMin2) {
            return;
        }
        androidx.media3.common.o4 o4VarN1 = N1();
        this.Q1++;
        androidx.media3.common.util.r1.M1(this.f54531u1, i10, iMin, iMin2);
        this.Y1 = this.Y1.f(i10, iMin, iMin2);
        androidx.media3.common.o4 o4VarO4 = o4();
        c5 c5Var = this.K2;
        c5 c5VarB4 = B4(c5Var, o4VarO4, v4(o4VarN1, o4VarO4, u4(c5Var), s4(this.K2)));
        this.f54523q1.F0(i10, iMin, iMin2, this.Y1);
        X4(c5VarB4, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.source.s1 y() {
        a5();
        return this.Y1;
    }

    @Override // androidx.media3.common.m1
    public void y0(@androidx.annotation.q0 TextureView textureView) {
        a5();
        if (textureView == null || textureView != this.f54514l2) {
            return;
        }
        g2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public e5 y1(e5.b bVar) {
        a5();
        return q4(bVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void z(androidx.media3.exoplayer.source.s1 s1Var) {
        a5();
        com.google.common.base.j0.d(s1Var.getLength() == this.f54531u1.size());
        this.Y1 = s1Var;
        androidx.media3.common.o4 o4VarO4 = o4();
        c5 c5VarB4 = B4(this.K2, o4VarO4, C4(o4VarO4, s2(), b1()));
        this.Q1++;
        this.f54523q1.N1(s1Var);
        X4(c5VarB4, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.common.m1
    public void z0(final androidx.media3.common.h hVar, boolean z10) {
        a5();
        if (this.D2) {
            return;
        }
        if (!Objects.equals(this.f54526r2, hVar)) {
            this.f54526r2 = hVar;
            L4(1, 3, hVar);
            f6 f6Var = this.E1;
            if (f6Var != null) {
                f6Var.B(hVar.g());
            }
            this.f54525r1.l(20, new b0.a() { // from class: androidx.media3.exoplayer.l2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).r0(hVar);
                }
            });
        }
        this.f54523q1.m1(this.f54526r2, z10);
        this.f54525r1.i();
    }

    @Override // androidx.media3.common.m1
    public void z1(boolean z10) {
        a5();
        W4(z10, 1);
    }

    @Override // androidx.media3.common.m1
    public boolean z2() {
        a5();
        return this.P1;
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public ExoPlaybackException e() {
        a5();
        return this.K2.f51283f;
    }
}