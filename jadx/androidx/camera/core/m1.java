package androidx.camera.core;

import androidx.camera.core.m1;
import androidx.camera.core.z0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
final class m1 extends k1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Executor f5158u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f5159v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    @androidx.annotation.m1
    c2 f5160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private b f5161x;

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f5162a;

        a(b bVar) {
            this.f5162a = bVar;
        }

        public void a(Void r12) {
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            this.f5162a.close();
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public /* bridge */ /* synthetic */ void onSuccess(Void r12) {
        }
    }

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    static class b extends z0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final WeakReference<m1> f5164d;

        b(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.o0 m1 m1Var) {
            super(c2Var);
            this.f5164d = new WeakReference<>(m1Var);
            a(new z0.a() { // from class: androidx.camera.core.n1
                @Override // androidx.camera.core.z0.a
                public final void d(c2 c2Var2) {
                    m1.b.c(this.f5184a, c2Var2);
                }
            });
        }

        public static /* synthetic */ void c(b bVar, c2 c2Var) {
            final m1 m1Var = bVar.f5164d.get();
            if (m1Var != null) {
                m1Var.f5158u.execute(new Runnable() { // from class: androidx.camera.core.o1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1Var.x();
                    }
                });
            }
        }
    }

    m1(Executor executor) {
        this.f5158u = executor;
    }

    @Override // androidx.camera.core.k1
    @androidx.annotation.q0
    c2 d(@androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var) {
        return w1Var.e();
    }

    @Override // androidx.camera.core.k1
    void g() {
        synchronized (this.f5159v) {
            try {
                c2 c2Var = this.f5160w;
                if (c2Var != null) {
                    c2Var.close();
                    this.f5160w = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.k1
    void m(@androidx.annotation.o0 c2 c2Var) {
        synchronized (this.f5159v) {
            try {
                if (!this.f5117s) {
                    c2Var.close();
                    return;
                }
                if (this.f5161x == null) {
                    b bVar = new b(c2Var, this);
                    this.f5161x = bVar;
                    androidx.camera.core.impl.utils.futures.n.j(e(bVar), new a(bVar), androidx.camera.core.impl.utils.executor.c.b());
                } else {
                    if (c2Var.l2().d() <= this.f5161x.l2().d()) {
                        c2Var.close();
                    } else {
                        c2 c2Var2 = this.f5160w;
                        if (c2Var2 != null) {
                            c2Var2.close();
                        }
                        this.f5160w = c2Var;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        synchronized (this.f5159v) {
            try {
                this.f5161x = null;
                c2 c2Var = this.f5160w;
                if (c2Var != null) {
                    this.f5160w = null;
                    m(c2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}