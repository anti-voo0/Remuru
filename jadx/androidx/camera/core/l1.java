package androidx.camera.core;

/* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
final class l1 extends k1 {

    /* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c2 f5130a;

        a(c2 c2Var) {
            this.f5130a = c2Var;
        }

        public void a(Void r12) {
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            this.f5130a.close();
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public /* bridge */ /* synthetic */ void onSuccess(Void r12) {
        }
    }

    l1() {
    }

    @Override // androidx.camera.core.k1
    @androidx.annotation.q0
    c2 d(@androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var) {
        return w1Var.c();
    }

    @Override // androidx.camera.core.k1
    void g() {
    }

    @Override // androidx.camera.core.k1
    void m(@androidx.annotation.o0 c2 c2Var) {
        androidx.camera.core.impl.utils.futures.n.j(e(c2Var), new a(c2Var), androidx.camera.core.impl.utils.executor.c.b());
    }
}