package androidx.concurrent.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.concurrent.futures.b;
import com.google.common.util.concurrent.t1;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C0296d<T> f37595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g<Void> f37596c = g.u();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f37597d;

        a() {
        }

        private void e() {
            this.f37594a = null;
            this.f37595b = null;
            this.f37596c = null;
        }

        public void a(@o0 Runnable runnable, @o0 Executor executor) {
            g<Void> gVar = this.f37596c;
            if (gVar != null) {
                gVar.addListener(runnable, executor);
            }
        }

        void b() {
            this.f37594a = null;
            this.f37595b = null;
            this.f37596c.p(null);
        }

        public boolean c(T t10) {
            this.f37597d = true;
            C0296d<T> c0296d = this.f37595b;
            boolean z10 = c0296d != null && c0296d.b(t10);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean d() {
            this.f37597d = true;
            C0296d<T> c0296d = this.f37595b;
            boolean z10 = c0296d != null && c0296d.a(true);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean f(@o0 Throwable th) {
            this.f37597d = true;
            C0296d<T> c0296d = this.f37595b;
            boolean z10 = c0296d != null && c0296d.c(th);
            if (z10) {
                e();
            }
            return z10;
        }

        protected void finalize() {
            g<Void> gVar;
            C0296d<T> c0296d = this.f37595b;
            if (c0296d != null && !c0296d.isDone()) {
                c0296d.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f37594a));
            }
            if (this.f37597d || (gVar = this.f37596c) == null) {
                return;
            }
            gVar.p(null);
        }
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public interface c<T> {
        @q0
        Object a(@o0 a<T> aVar) throws Exception;
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    private static final class C0296d<T> implements t1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a<T>> f37598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.b<T> f37599b = new a();

        /* JADX INFO: renamed from: androidx.concurrent.futures.d$d$a */
        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        class a extends androidx.concurrent.futures.b<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.b
            protected String m() {
                a<T> aVar = C0296d.this.f37598a.get();
                return aVar == null ? "Completer object has been garbage collected, future will fail soon" : androidx.camera.core.impl.d.a(new StringBuilder("tag=["), aVar.f37594a, "]");
            }
        }

        C0296d(a<T> aVar) {
            this.f37598a = new WeakReference<>(aVar);
        }

        boolean a(boolean z10) {
            return this.f37599b.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.t1
        public void addListener(@o0 Runnable runnable, @o0 Executor executor) {
            this.f37599b.addListener(runnable, executor);
        }

        boolean b(T t10) {
            return this.f37599b.p(t10);
        }

        boolean c(Throwable th) {
            return this.f37599b.q(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a<T> aVar = this.f37598a.get();
            boolean zCancel = this.f37599b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.f37599b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f37599b.f37571a instanceof b.c;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f37599b.isDone();
        }

        public String toString() {
            return this.f37599b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, @o0 TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f37599b.get(j10, timeUnit);
        }
    }

    private d() {
    }

    @o0
    public static <T> t1<T> a(@o0 c<T> cVar) {
        a<T> aVar = new a<>();
        C0296d<T> c0296d = new C0296d<>(aVar);
        aVar.f37595b = c0296d;
        aVar.f37594a = cVar.getClass();
        try {
            Object objA = cVar.a(aVar);
            if (objA != null) {
                aVar.f37594a = objA;
                return c0296d;
            }
        } catch (Exception e10) {
            c0296d.c(e10);
        }
        return c0296d;
    }
}