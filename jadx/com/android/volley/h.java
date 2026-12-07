package com.android.volley;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExecutorDelivery.java */
/* JADX INFO: loaded from: classes3.dex */
public class h implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f72560a;

    /* JADX INFO: compiled from: ExecutorDelivery.java */
    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f72561a;

        a(Handler handler) {
            this.f72561a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f72561a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: ExecutorDelivery.java */
    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f72563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f72564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f72565c;

        public b(n nVar, q qVar, Runnable runnable) {
            this.f72563a = nVar;
            this.f72564b = qVar;
            this.f72565c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f72563a.isCanceled()) {
                this.f72563a.finish("canceled-at-delivery");
                return;
            }
            if (this.f72564b.b()) {
                this.f72563a.deliverResponse(this.f72564b.f72606a);
            } else {
                this.f72563a.deliverError(this.f72564b.f72608c);
            }
            if (this.f72564b.f72609d) {
                this.f72563a.addMarker("intermediate-response");
            } else {
                this.f72563a.finish("done");
            }
            Runnable runnable = this.f72565c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public h(Handler handler) {
        this.f72560a = new a(handler);
    }

    @Override // com.android.volley.r
    public void a(n<?> nVar, q<?> qVar) {
        b(nVar, qVar, null);
    }

    @Override // com.android.volley.r
    public void b(n<?> nVar, q<?> qVar, Runnable runnable) {
        nVar.markDelivered();
        nVar.addMarker("post-response");
        this.f72560a.execute(new b(nVar, qVar, runnable));
    }

    @Override // com.android.volley.r
    public void c(n<?> nVar, VolleyError volleyError) {
        nVar.addMarker("post-error");
        this.f72560a.execute(new b(nVar, q.a(volleyError), null));
    }

    public h(Executor executor) {
        this.f72560a = executor;
    }
}