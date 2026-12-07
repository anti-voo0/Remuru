package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MediaSourceEventListener.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface a1 {

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f52913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final s0.b f52914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0446a> f52915c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.source.a1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaSourceEventListener.java */
        private static final class C0446a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f52916a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public a1 f52917b;

            public C0446a(Handler handler, a1 a1Var) {
                this.f52916a = handler;
                this.f52917b = a1Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public void A(a1 a1Var) {
            for (C0446a c0446a : this.f52915c) {
                if (c0446a.f52917b == a1Var) {
                    this.f52915c.remove(c0446a);
                }
            }
        }

        public void B(int i10, long j10, long j11) {
            C(new g0(1, i10, null, 3, null, androidx.media3.common.util.r1.Q2(j10), androidx.media3.common.util.r1.Q2(j11)));
        }

        public void C(final g0 g0Var) {
            final s0.b bVar = this.f52914b;
            bVar.getClass();
            i(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.y0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    a1 a1Var = (a1) obj;
                    a1Var.Z(this.f53851a.f52913a, bVar, g0Var);
                }
            });
        }

        @androidx.annotation.j
        public a D(int i10, @androidx.annotation.q0 s0.b bVar) {
            return new a(this.f52915c, i10, bVar);
        }

        @androidx.annotation.j
        @Deprecated
        public a E(int i10, @androidx.annotation.q0 s0.b bVar, long j10) {
            return new a(this.f52915c, i10, bVar);
        }

        public void h(Handler handler, a1 a1Var) {
            handler.getClass();
            a1Var.getClass();
            this.f52915c.add(new C0446a(handler, a1Var));
        }

        public void i(final androidx.media3.common.util.r<a1> rVar) {
            for (C0446a c0446a : this.f52915c) {
                final a1 a1Var = c0446a.f52917b;
                androidx.media3.common.util.r1.a2(c0446a.f52916a, new Runnable() { // from class: androidx.media3.exoplayer.source.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        rVar.accept(a1Var);
                    }
                });
            }
        }

        public void j(int i10, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i11, @androidx.annotation.q0 Object obj, long j10) {
            k(new g0(1, i10, m0Var, i11, obj, androidx.media3.common.util.r1.Q2(j10), -9223372036854775807L));
        }

        public void k(final g0 g0Var) {
            i(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.t0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    a1.a aVar = this.f53733a;
                    ((a1) obj).N(aVar.f52913a, aVar.f52914b, g0Var);
                }
            });
        }

        public void l(c0 c0Var, int i10) {
            m(c0Var, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void m(c0 c0Var, int i10, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i12, @androidx.annotation.q0 Object obj, long j10, long j11) {
            n(c0Var, new g0(i10, i11, m0Var, i12, obj, androidx.media3.common.util.r1.Q2(j10), androidx.media3.common.util.r1.Q2(j11)));
        }

        public void n(final c0 c0Var, final g0 g0Var) {
            i(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.x0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    a1.a aVar = this.f53841a;
                    ((a1) obj).K(aVar.f52913a, aVar.f52914b, c0Var, g0Var);
                }
            });
        }

        public void o(c0 c0Var, int i10) {
            p(c0Var, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void p(c0 c0Var, int i10, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i12, @androidx.annotation.q0 Object obj, long j10, long j11) {
            q(c0Var, new g0(i10, i11, m0Var, i12, obj, androidx.media3.common.util.r1.Q2(j10), androidx.media3.common.util.r1.Q2(j11)));
        }

        public void q(final c0 c0Var, final g0 g0Var) {
            i(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.v0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    a1.a aVar = this.f53772a;
                    ((a1) obj).s0(aVar.f52913a, aVar.f52914b, c0Var, g0Var);
                }
            });
        }

        public void r(c0 c0Var, int i10, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i12, @androidx.annotation.q0 Object obj, long j10, long j11, IOException iOException, boolean z10) {
            t(c0Var, new g0(i10, i11, m0Var, i12, obj, androidx.media3.common.util.r1.Q2(j10), androidx.media3.common.util.r1.Q2(j11)), iOException, z10);
        }

        public void s(c0 c0Var, int i10, IOException iOException, boolean z10) {
            r(c0Var, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public void t(final c0 c0Var, final g0 g0Var, final IOException iOException, final boolean z10) {
            i(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.w0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    a1.a aVar = this.f53815a;
                    ((a1) obj).H(aVar.f52913a, aVar.f52914b, c0Var, g0Var, iOException, z10);
                }
            });
        }

        @Deprecated
        public void u(c0 c0Var, int i10) {
            v(c0Var, i10, 0);
        }

        public void v(c0 c0Var, int i10, int i11) {
            x(c0Var, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i11);
        }

        @Deprecated
        public void w(c0 c0Var, int i10, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i12, @androidx.annotation.q0 Object obj, long j10, long j11) {
            y(c0Var, new g0(i10, i11, m0Var, i12, obj, androidx.media3.common.util.r1.Q2(j10), androidx.media3.common.util.r1.Q2(j11)));
        }

        public void x(c0 c0Var, int i10, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i12, @androidx.annotation.q0 Object obj, long j10, long j11, int i13) {
            z(c0Var, new g0(i10, i11, m0Var, i12, obj, androidx.media3.common.util.r1.Q2(j10), androidx.media3.common.util.r1.Q2(j11)), i13);
        }

        @Deprecated
        public void y(c0 c0Var, g0 g0Var) {
            z(c0Var, g0Var, 0);
        }

        public void z(final c0 c0Var, final g0 g0Var, final int i10) {
            i(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.u0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    a1.a aVar = this.f53752a;
                    ((a1) obj).h0(aVar.f52913a, aVar.f52914b, c0Var, g0Var, i10);
                }
            });
        }

        private a(CopyOnWriteArrayList<C0446a> copyOnWriteArrayList, int i10, @androidx.annotation.q0 s0.b bVar) {
            this.f52915c = copyOnWriteArrayList;
            this.f52913a = i10;
            this.f52914b = bVar;
        }
    }

    default void H(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var, IOException iOException, boolean z10) {
    }

    default void K(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var) {
    }

    default void N(int i10, @androidx.annotation.q0 s0.b bVar, g0 g0Var) {
    }

    default void Z(int i10, s0.b bVar, g0 g0Var) {
    }

    default void h0(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var, int i11) {
    }

    default void s0(int i10, @androidx.annotation.q0 s0.b bVar, c0 c0Var, g0 g0Var) {
    }
}