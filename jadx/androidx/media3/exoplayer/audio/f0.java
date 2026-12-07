package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.f0;

/* JADX INFO: compiled from: AudioRendererEventListener.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface f0 {

    /* JADX INFO: compiled from: AudioRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final Handler f50902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private final f0 f50903b;

        public a(@androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var) {
            if (f0Var != null) {
                handler.getClass();
            } else {
                handler = null;
            }
            this.f50902a = handler;
            this.f50903b = f0Var;
        }

        public static /* synthetic */ void a(a aVar, boolean z10) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.e(z10);
        }

        public static /* synthetic */ void b(a aVar, int i10, long j10, long j11) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.C(i10, j10, j11);
        }

        public static /* synthetic */ void c(a aVar, androidx.media3.exoplayer.e eVar) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.j(eVar);
        }

        public static void d(a aVar, androidx.media3.exoplayer.e eVar) {
            aVar.getClass();
            synchronized (eVar) {
            }
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.m(eVar);
        }

        public static /* synthetic */ void e(a aVar, androidx.media3.exoplayer.c cVar) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.y(cVar);
        }

        public static /* synthetic */ void f(a aVar, long j10) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.t(j10);
        }

        public static /* synthetic */ void g(a aVar, AudioSink.a aVar2) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.d(aVar2);
        }

        public static /* synthetic */ void h(a aVar, Exception exc) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.o(exc);
        }

        public static /* synthetic */ void i(a aVar, androidx.media3.common.m0 m0Var, androidx.media3.exoplayer.f fVar) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.l(m0Var, fVar);
        }

        public static /* synthetic */ void j(a aVar, AudioSink.a aVar2) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.c(aVar2);
        }

        public static /* synthetic */ void k(a aVar, int i10) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.b(i10);
        }

        public static /* synthetic */ void l(a aVar, Exception exc) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.f(exc);
        }

        public static /* synthetic */ void m(a aVar, String str, long j10, long j11) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.i(str, j10, j11);
        }

        public static /* synthetic */ void n(a aVar, String str) {
            f0 f0Var = aVar.f50903b;
            androidx.media3.common.util.r1.o(f0Var);
            f0Var.h(str);
        }

        public void A(final boolean z10) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.a(this.f50837a, z10);
                    }
                });
            }
        }

        public void B(final int i10, final long j10, final long j11) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.b(this.f51175a, i10, j10, j11);
                    }
                });
            }
        }

        public void o(final Exception exc) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.h(this.f51193a, exc);
                    }
                });
            }
        }

        public void p(final androidx.media3.exoplayer.c cVar) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.e(this.f51141a, cVar);
                    }
                });
            }
        }

        public void q(final int i10) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.k(this.f51137a, i10);
                    }
                });
            }
        }

        public void r(final Exception exc) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.l(this.f50832a, exc);
                    }
                });
            }
        }

        public void s(final AudioSink.a aVar) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.j(this.f51180a, aVar);
                    }
                });
            }
        }

        public void t(final AudioSink.a aVar) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.g(this.f51191a, aVar);
                    }
                });
            }
        }

        public void u(final String str, final long j10, final long j11) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.m(this.f50840a, str, j10, j11);
                    }
                });
            }
        }

        public void v(final String str) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.n(this.f50863a, str);
                    }
                });
            }
        }

        public void w(final androidx.media3.exoplayer.e eVar) {
            synchronized (eVar) {
            }
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.d(this.f51144a, eVar);
                    }
                });
            }
        }

        public void x(final androidx.media3.exoplayer.e eVar) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.c(this.f51133a, eVar);
                    }
                });
            }
        }

        public void y(final androidx.media3.common.m0 m0Var, @androidx.annotation.q0 final androidx.media3.exoplayer.f fVar) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.i(this.f50834a, m0Var, fVar);
                    }
                });
            }
        }

        public void z(final long j10) {
            Handler handler = this.f50902a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.a.f(this.f51147a, j10);
                    }
                });
            }
        }
    }

    default void C(int i10, long j10, long j11) {
    }

    default void b(int i10) {
    }

    default void c(AudioSink.a aVar) {
    }

    default void d(AudioSink.a aVar) {
    }

    default void e(boolean z10) {
    }

    default void f(Exception exc) {
    }

    default void h(String str) {
    }

    default void i(String str, long j10, long j11) {
    }

    default void j(androidx.media3.exoplayer.e eVar) {
    }

    default void l(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar) {
    }

    default void m(androidx.media3.exoplayer.e eVar) {
    }

    default void o(Exception exc) {
    }

    default void t(long j10) {
    }

    default void y(androidx.media3.exoplayer.c cVar) {
    }
}