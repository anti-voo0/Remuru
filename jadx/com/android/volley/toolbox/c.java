package com.android.volley.toolbox;

import androidx.annotation.c1;
import androidx.annotation.q0;
import com.android.volley.AuthFailureError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AsyncHttpStack.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f72640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f72641b;

    /* JADX INFO: compiled from: AsyncHttpStack.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f72642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f72643b;

        a(AtomicReference atomicReference, CountDownLatch countDownLatch) {
            this.f72642a = atomicReference;
            this.f72643b = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.volley.toolbox.c.b
        public void a(IOException iOException) {
            this.f72642a.set(new C0728c(null, iOException, 0 == true ? 1 : 0, 0 == true ? 1 : 0));
            this.f72643b.countDown();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.volley.toolbox.c.b
        public void b(AuthFailureError authFailureError) {
            this.f72642a.set(new C0728c(null, 0 == true ? 1 : 0, authFailureError, 0 == true ? 1 : 0));
            this.f72643b.countDown();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.volley.toolbox.c.b
        public void c(n nVar) {
            this.f72642a.set(new C0728c(nVar, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0));
            this.f72643b.countDown();
        }
    }

    /* JADX INFO: compiled from: AsyncHttpStack.java */
    public interface b {
        void a(IOException iOException);

        void b(AuthFailureError authFailureError);

        void c(n nVar);
    }

    /* JADX INFO: renamed from: com.android.volley.toolbox.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncHttpStack.java */
    private static class C0728c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        n f72645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IOException f72646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AuthFailureError f72647c;

        /* synthetic */ C0728c(n nVar, IOException iOException, AuthFailureError authFailureError, a aVar) {
            this(nVar, iOException, authFailureError);
        }

        private C0728c(@q0 n nVar, @q0 IOException iOException, @q0 AuthFailureError authFailureError) {
            this.f72645a = nVar;
            this.f72646b = iOException;
            this.f72647c = authFailureError;
        }
    }

    @Override // com.android.volley.toolbox.e
    public final n b(com.android.volley.n<?> nVar, Map<String, String> map) throws IOException, AuthFailureError {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        c(nVar, map, new a(atomicReference, countDownLatch));
        try {
            countDownLatch.await();
            C0728c c0728c = (C0728c) atomicReference.get();
            n nVar2 = c0728c.f72645a;
            if (nVar2 != null) {
                return nVar2;
            }
            IOException iOException = c0728c.f72646b;
            if (iOException != null) {
                throw iOException;
            }
            throw c0728c.f72647c;
        } catch (InterruptedException e10) {
            com.android.volley.t.d(e10, "while waiting for CountDownLatch", new Object[0]);
            Thread.currentThread().interrupt();
            throw new InterruptedIOException(e10.toString());
        }
    }

    public abstract void c(com.android.volley.n<?> nVar, Map<String, String> map, b bVar);

    protected ExecutorService d() {
        return this.f72640a;
    }

    protected ExecutorService e() {
        return this.f72641b;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void f(ExecutorService executorService) {
        this.f72640a = executorService;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void g(ExecutorService executorService) {
        this.f72641b = executorService;
    }
}