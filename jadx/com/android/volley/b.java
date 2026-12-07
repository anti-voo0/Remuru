package com.android.volley;

import androidx.annotation.c1;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AsyncNetwork.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f72487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f72488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScheduledExecutorService f72489c;

    /* JADX INFO: compiled from: AsyncNetwork.java */
    class a implements InterfaceC0722b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f72490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f72491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicReference f72492c;

        a(AtomicReference atomicReference, CountDownLatch countDownLatch, AtomicReference atomicReference2) {
            this.f72490a = atomicReference;
            this.f72491b = countDownLatch;
            this.f72492c = atomicReference2;
        }

        @Override // com.android.volley.b.InterfaceC0722b
        public void a(VolleyError volleyError) {
            this.f72492c.set(volleyError);
            this.f72491b.countDown();
        }

        @Override // com.android.volley.b.InterfaceC0722b
        public void b(l lVar) {
            this.f72490a.set(lVar);
            this.f72491b.countDown();
        }
    }

    /* JADX INFO: renamed from: com.android.volley.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncNetwork.java */
    public interface InterfaceC0722b {
        void a(VolleyError volleyError);

        void b(l lVar);
    }

    protected b() {
    }

    @Override // com.android.volley.j
    public l a(n<?> nVar) throws VolleyError {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        e(nVar, new a(atomicReference, countDownLatch, atomicReference2));
        try {
            countDownLatch.await();
            if (atomicReference.get() != null) {
                return (l) atomicReference.get();
            }
            if (atomicReference2.get() != null) {
                throw ((VolleyError) atomicReference2.get());
            }
            throw new VolleyError("Neither response entry was set");
        } catch (InterruptedException e10) {
            t.d(e10, "while waiting for CountDownLatch", new Object[0]);
            Thread.currentThread().interrupt();
            throw new VolleyError(e10);
        }
    }

    protected ExecutorService b() {
        return this.f72487a;
    }

    protected ExecutorService c() {
        return this.f72488b;
    }

    protected ScheduledExecutorService d() {
        return this.f72489c;
    }

    public abstract void e(n<?> nVar, InterfaceC0722b interfaceC0722b);

    @c1({c1.a.LIBRARY_GROUP})
    public void f(ExecutorService executorService) {
        this.f72487a = executorService;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void g(ExecutorService executorService) {
        this.f72488b = executorService;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void h(ScheduledExecutorService scheduledExecutorService) {
        this.f72489c = scheduledExecutorService;
    }
}