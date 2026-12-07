package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.os.OperationCanceledException;
import androidx.core.util.j0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncTaskLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<D> extends c<D> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f47062p = "AsyncTaskLoader";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final boolean f47063q = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f47064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    volatile a<D>.RunnableC0420a f47065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    volatile a<D>.RunnableC0420a f47066l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f47067m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    long f47068n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Handler f47069o;

    /* JADX INFO: renamed from: androidx.loader.content.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTaskLoader.java */
    final class RunnableC0420a extends d<Void, Void, D> implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final CountDownLatch f47070q = new CountDownLatch(1);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f47071r;

        RunnableC0420a() {
        }

        @Override // androidx.loader.content.d
        protected void m(D d10) {
            try {
                a.this.E(this, d10);
            } finally {
                this.f47070q.countDown();
            }
        }

        @Override // androidx.loader.content.d
        protected void n(D d10) {
            try {
                a.this.F(this, d10);
            } finally {
                this.f47070q.countDown();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f47071r = false;
            a.this.G();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.loader.content.d
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public D b(Void... voidArr) {
            try {
                return (D) a.this.K();
            } catch (OperationCanceledException e10) {
                if (this.f47105d.get()) {
                    return null;
                }
                throw e10;
            }
        }

        public void w() {
            try {
                this.f47070q.await();
            } catch (InterruptedException unused) {
            }
        }
    }

    public a(@o0 Context context) {
        this(context, d.f47097l);
    }

    public void D() {
    }

    void E(a<D>.RunnableC0420a runnableC0420a, D d10) {
        J(d10);
        if (this.f47066l == runnableC0420a) {
            x();
            this.f47068n = SystemClock.uptimeMillis();
            this.f47066l = null;
            e();
            G();
        }
    }

    void F(a<D>.RunnableC0420a runnableC0420a, D d10) {
        if (this.f47065k != runnableC0420a) {
            E(runnableC0420a, d10);
            return;
        }
        if (k()) {
            J(d10);
            return;
        }
        c();
        this.f47068n = SystemClock.uptimeMillis();
        this.f47065k = null;
        f(d10);
    }

    void G() {
        if (this.f47066l != null || this.f47065k == null) {
            return;
        }
        if (this.f47065k.f47071r) {
            this.f47065k.f47071r = false;
            this.f47069o.removeCallbacks(this.f47065k);
        }
        if (this.f47067m <= 0 || SystemClock.uptimeMillis() >= this.f47068n + this.f47067m) {
            this.f47065k.e(this.f47064j, null);
        } else {
            this.f47065k.f47071r = true;
            this.f47069o.postAtTime(this.f47065k, this.f47068n + this.f47067m);
        }
    }

    public boolean H() {
        return this.f47066l != null;
    }

    @q0
    public abstract D I();

    public void J(@q0 D d10) {
    }

    @q0
    protected D K() {
        return I();
    }

    public void L(long j10) {
        this.f47067m = j10;
        if (j10 != 0) {
            this.f47069o = new Handler();
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void M() {
        a<D>.RunnableC0420a runnableC0420a = this.f47065k;
        if (runnableC0420a != null) {
            runnableC0420a.w();
        }
    }

    @Override // androidx.loader.content.c
    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.g(str, fileDescriptor, printWriter, strArr);
        if (this.f47065k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f47065k);
            printWriter.print(" waiting=");
            printWriter.println(this.f47065k.f47071r);
        }
        if (this.f47066l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f47066l);
            printWriter.print(" waiting=");
            printWriter.println(this.f47066l.f47071r);
        }
        if (this.f47067m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            j0.d(this.f47067m, printWriter, 0);
            printWriter.print(" mLastLoadCompleteTime=");
            j0.b(this.f47068n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // androidx.loader.content.c
    protected boolean o() {
        if (this.f47065k == null) {
            return false;
        }
        if (!this.f47085e) {
            this.f47088h = true;
        }
        if (this.f47066l != null) {
            if (this.f47065k.f47071r) {
                this.f47065k.f47071r = false;
                this.f47069o.removeCallbacks(this.f47065k);
            }
            this.f47065k = null;
            return false;
        }
        if (this.f47065k.f47071r) {
            this.f47065k.f47071r = false;
            this.f47069o.removeCallbacks(this.f47065k);
            this.f47065k = null;
            return false;
        }
        boolean zA = this.f47065k.a(false);
        if (zA) {
            this.f47066l = this.f47065k;
            D();
        }
        this.f47065k = null;
        return zA;
    }

    @Override // androidx.loader.content.c
    protected void q() {
        b();
        this.f47065k = new RunnableC0420a();
        G();
    }

    private a(@o0 Context context, @o0 Executor executor) {
        super(context);
        this.f47068n = -10000L;
        this.f47064j = executor;
    }
}