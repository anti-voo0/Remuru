package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.source.s0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: DrmSessionEventListener.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface q {

    /* JADX INFO: compiled from: DrmSessionEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final s0.b f51748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0439a> f51749c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrmSessionEventListener.java */
        private static final class C0439a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f51750a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public q f51751b;

            public C0439a(Handler handler, q qVar) {
                this.f51750a = handler;
                this.f51751b = qVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void f(a aVar, q qVar, n0 n0Var) {
            int i10 = aVar.f51747a;
            qVar.getClass();
            qVar.i0(aVar.f51747a, aVar.f51748b, n0Var);
        }

        public void g(Handler handler, q qVar) {
            handler.getClass();
            qVar.getClass();
            this.f51749c.add(new C0439a(handler, qVar));
        }

        public void h(final n0 n0Var) {
            for (C0439a c0439a : this.f51749c) {
                final q qVar = c0439a.f51751b;
                r1.a2(c0439a.f51750a, new Runnable() { // from class: androidx.media3.exoplayer.drm.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a.f(this.f51730a, qVar, n0Var);
                    }
                });
            }
        }

        public void i() {
            for (C0439a c0439a : this.f51749c) {
                final q qVar = c0439a.f51751b;
                r1.a2(c0439a.f51750a, new Runnable() { // from class: androidx.media3.exoplayer.drm.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a aVar = this.f51713a;
                        qVar.m0(aVar.f51747a, aVar.f51748b);
                    }
                });
            }
        }

        public void j() {
            for (C0439a c0439a : this.f51749c) {
                final q qVar = c0439a.f51751b;
                r1.a2(c0439a.f51750a, new Runnable() { // from class: androidx.media3.exoplayer.drm.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a aVar = this.f51724a;
                        qVar.t0(aVar.f51747a, aVar.f51748b);
                    }
                });
            }
        }

        public void k(final int i10) {
            for (C0439a c0439a : this.f51749c) {
                final q qVar = c0439a.f51751b;
                r1.a2(c0439a.f51750a, new Runnable() { // from class: androidx.media3.exoplayer.drm.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a aVar = this.f51737a;
                        qVar.k0(aVar.f51747a, aVar.f51748b, i10);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0439a c0439a : this.f51749c) {
                final q qVar = c0439a.f51751b;
                r1.a2(c0439a.f51750a, new Runnable() { // from class: androidx.media3.exoplayer.drm.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a aVar = this.f51710a;
                        qVar.n0(aVar.f51747a, aVar.f51748b, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0439a c0439a : this.f51749c) {
                final q qVar = c0439a.f51751b;
                r1.a2(c0439a.f51750a, new Runnable() { // from class: androidx.media3.exoplayer.drm.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a aVar = this.f51741a;
                        qVar.V(aVar.f51747a, aVar.f51748b);
                    }
                });
            }
        }

        public void n(q qVar) {
            for (C0439a c0439a : this.f51749c) {
                if (c0439a.f51751b == qVar) {
                    this.f51749c.remove(c0439a);
                }
            }
        }

        @androidx.annotation.j
        public a o(int i10, @androidx.annotation.q0 s0.b bVar) {
            return new a(this.f51749c, i10, bVar);
        }

        private a(CopyOnWriteArrayList<C0439a> copyOnWriteArrayList, int i10, @androidx.annotation.q0 s0.b bVar) {
            this.f51749c = copyOnWriteArrayList;
            this.f51747a = i10;
            this.f51748b = bVar;
        }
    }

    default void V(int i10, @androidx.annotation.q0 s0.b bVar) {
    }

    default void i0(int i10, @androidx.annotation.q0 s0.b bVar, n0 n0Var) {
    }

    default void k0(int i10, @androidx.annotation.q0 s0.b bVar, int i11) {
    }

    default void m0(int i10, @androidx.annotation.q0 s0.b bVar) {
    }

    default void n0(int i10, @androidx.annotation.q0 s0.b bVar, Exception exc) {
    }

    default void t0(int i10, @androidx.annotation.q0 s0.b bVar) {
    }

    @Deprecated
    default void y(int i10, @androidx.annotation.q0 s0.b bVar) {
    }
}