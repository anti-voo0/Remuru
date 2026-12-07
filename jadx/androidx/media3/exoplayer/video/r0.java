package androidx.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.b5;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.video.r0;

/* JADX INFO: compiled from: VideoRendererEventListener.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface r0 {

    /* JADX INFO: compiled from: VideoRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final Handler f54851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private final r0 f54852b;

        public a(@androidx.annotation.q0 Handler handler, @androidx.annotation.q0 r0 r0Var) {
            if (r0Var != null) {
                handler.getClass();
            } else {
                handler = null;
            }
            this.f54851a = handler;
            this.f54852b = r0Var;
        }

        public static /* synthetic */ void a(a aVar, String str, long j10, long j11) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.q(str, j10, j11);
        }

        public static /* synthetic */ void b(a aVar, Exception exc) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.u(exc);
        }

        public static /* synthetic */ void c(a aVar, int i10, long j10) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.n(i10, j10);
        }

        public static void d(a aVar, androidx.media3.exoplayer.e eVar) {
            aVar.getClass();
            synchronized (eVar) {
            }
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.B(eVar);
        }

        public static /* synthetic */ void e(a aVar, androidx.media3.exoplayer.e eVar) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.k(eVar);
        }

        public static /* synthetic */ void f(a aVar, b5 b5Var) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.a(b5Var);
        }

        public static /* synthetic */ void g(a aVar, long j10, int i10) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.p(j10, i10);
        }

        public static /* synthetic */ void h(a aVar, androidx.media3.common.m0 m0Var, androidx.media3.exoplayer.f fVar) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.A(m0Var, fVar);
        }

        public static /* synthetic */ void i(a aVar, String str) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.g(str);
        }

        public static /* synthetic */ void j(a aVar, Object obj, long j10) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.w(obj, j10);
        }

        public static /* synthetic */ void k(a aVar, androidx.media3.exoplayer.c cVar) {
            r0 r0Var = aVar.f54852b;
            r1.o(r0Var);
            r0Var.r(cVar);
        }

        public void l(final String str, final long j10, final long j11) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.a(this.f54684a, str, j10, j11);
                    }
                });
            }
        }

        public void m(final String str) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.i(this.f54689a, str);
                    }
                });
            }
        }

        public void n(final androidx.media3.exoplayer.e eVar) {
            synchronized (eVar) {
            }
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.d(this.f54844a, eVar);
                    }
                });
            }
        }

        public void o(final int i10, final long j10) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.c(this.f54711a, i10, j10);
                    }
                });
            }
        }

        public void p(final androidx.media3.exoplayer.e eVar) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.e(this.f54837a, eVar);
                    }
                });
            }
        }

        public void q(final androidx.media3.common.m0 m0Var, @androidx.annotation.q0 final androidx.media3.exoplayer.f fVar) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.h(this.f54840a, m0Var, fVar);
                    }
                });
            }
        }

        public void r(final Object obj) {
            if (this.f54851a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f54851a.post(new Runnable() { // from class: androidx.media3.exoplayer.video.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.j(this.f54766a, obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void s(final long j10, final int i10) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.g(this.f54770a, j10, i10);
                    }
                });
            }
        }

        public void t(final Exception exc) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.b(this.f54832a, exc);
                    }
                });
            }
        }

        public void u(final androidx.media3.exoplayer.c cVar) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.k(this.f54848a, cVar);
                    }
                });
            }
        }

        public void v(final b5 b5Var) {
            Handler handler = this.f54851a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.a.f(this.f54693a, b5Var);
                    }
                });
            }
        }
    }

    default void A(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar) {
    }

    default void B(androidx.media3.exoplayer.e eVar) {
    }

    default void a(b5 b5Var) {
    }

    default void g(String str) {
    }

    default void k(androidx.media3.exoplayer.e eVar) {
    }

    default void n(int i10, long j10) {
    }

    default void p(long j10, int i10) {
    }

    default void q(String str, long j10, long j11) {
    }

    default void r(androidx.media3.exoplayer.c cVar) {
    }

    default void u(Exception exc) {
    }

    default void w(Object obj, long j10) {
    }
}