package androidx.media3.exoplayer.video;

import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.common.b5;
import androidx.media3.common.m0;
import androidx.media3.common.util.e1;
import androidx.media3.common.util.v0;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.VideoSink;
import androidx.media3.exoplayer.video.f0;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultVideoSink.java */
/* JADX INFO: loaded from: classes3.dex */
final class f implements VideoSink {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f54659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f54660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f0 f54661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Queue<VideoSink.d> f54662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private Surface f54663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.media3.common.m0 f54664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f54665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private VideoSink.c f54666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Executor f54667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private u f54668o;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultVideoSink.java */
    final class b implements f0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.media3.common.m0 f54669a;

        private b() {
        }

        @Override // androidx.media3.exoplayer.video.f0.a
        public void a(final b5 b5Var) {
            m0.b bVar = new m0.b();
            bVar.H0(b5Var.f47842a);
            bVar.i0(b5Var.f47843b);
            bVar.A0("video/raw");
            this.f54669a = bVar.Q();
            f.this.f54667n.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.i
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.f54666m.a(b5Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.f0.a
        public void b(long j10, long j11, boolean z10) {
            if (z10 && f.this.f54663j != null) {
                f.this.f54667n.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.this.f54666m.onFirstFrameRendered();
                    }
                });
            }
            androidx.media3.common.m0 m0VarQ = this.f54669a;
            if (m0VarQ == null) {
                m0VarQ = new m0.b().Q();
            }
            f.this.f54668o.j(j11, j10, m0VarQ, null);
            ((VideoSink.d) f.this.f54662i.remove()).b(j10);
        }

        @Override // androidx.media3.exoplayer.video.f0.a
        public void c() {
            f.this.f54667n.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.h
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.f54666m.j();
                }
            });
            ((VideoSink.d) f.this.f54662i.remove()).a();
        }
    }

    public f(v vVar, w wVar, androidx.media3.common.util.k kVar) {
        this.f54659f = vVar;
        this.f54660g = wVar;
        vVar.n(kVar);
        this.f54661h = new f0(new b(), vVar, wVar);
        this.f54662i = new ArrayDeque();
        this.f54664k = new m0.b().Q();
        this.f54665l = -9223372036854775807L;
        this.f54666m = VideoSink.c.f54637a;
        this.f54667n = new c();
        this.f54668o = new d();
    }

    private static /* synthetic */ void G(Runnable runnable) {
    }

    private static /* synthetic */ void H(long j10, long j11, androidx.media3.common.m0 m0Var, MediaFormat mediaFormat) {
    }

    public static /* synthetic */ void a(Runnable runnable) {
    }

    public static /* synthetic */ void i(long j10, long j11, androidx.media3.common.m0 m0Var, MediaFormat mediaFormat) {
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void A() {
        this.f54663j = null;
        this.f54659f.p(null);
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void B(boolean z10) {
        if (z10) {
            this.f54659f.l();
        }
        this.f54660g.d();
        this.f54661h.b();
        this.f54662i.clear();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void C(boolean z10) {
        this.f54659f.f(z10);
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public boolean b() {
        return this.f54661h.d();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public boolean b0() {
        return true;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public Surface c() {
        Surface surface = this.f54663j;
        surface.getClass();
        return surface;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void e() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void f(long j10, long j11) throws VideoSink.VideoSinkException {
        try {
            this.f54661h.j(j10, j11);
        } catch (ExoPlaybackException e10) {
            throw new VideoSink.VideoSinkException(e10, this.f54664k);
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void g() {
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void h(u uVar) {
        this.f54668o = uVar;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void l() {
        this.f54661h.l();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public boolean m(androidx.media3.common.m0 m0Var) {
        return true;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void n() {
        this.f54659f.a();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void o(Surface surface, v0 v0Var) {
        this.f54663j = surface;
        this.f54659f.p(surface);
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void p() {
        this.f54660g.d();
        this.f54659f.j();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void q(List<androidx.media3.common.f0> list) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void r(float f10) {
        this.f54659f.q(f10);
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void release() {
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void s() {
        this.f54660g.d();
        this.f54659f.i();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void t(int i10) {
        this.f54659f.m(i10);
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public boolean u(Bitmap bitmap, e1 e1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void v(VideoSink.c cVar, Executor executor) {
        this.f54666m = cVar;
        this.f54667n = executor;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void w(int i10, androidx.media3.common.m0 m0Var, long j10, int i11, List<androidx.media3.common.f0> list) {
        com.google.common.base.j0.g0(list.isEmpty());
        int i12 = m0Var.f48335w;
        androidx.media3.common.m0 m0Var2 = this.f54664k;
        if (i12 != m0Var2.f48335w || m0Var.f48336x != m0Var2.f48336x) {
            this.f54661h.i(i12, m0Var.f48336x);
        }
        float f10 = m0Var.A;
        if (f10 != this.f54664k.A) {
            this.f54659f.o(f10);
        }
        this.f54664k = m0Var;
        if (j10 != this.f54665l) {
            this.f54661h.h(i11, j10);
            this.f54665l = j10;
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public boolean x(long j10, VideoSink.d dVar) {
        this.f54662i.add(dVar);
        this.f54661h.g(j10);
        this.f54667n.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f54657a.f54666m.k();
            }
        });
        return true;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public void y(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink
    public boolean z(boolean z10) {
        return this.f54659f.e(z10);
    }
}