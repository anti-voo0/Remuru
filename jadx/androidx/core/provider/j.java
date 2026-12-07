package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.m1;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: SelfDestructiveThread.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Deprecated
public class j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f43357i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f43358j = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("mLock")
    private HandlerThread f43360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0("mLock")
    private Handler f43361c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f43364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f43365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f43366h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43359a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler.Callback f43363e = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0("mLock")
    private int f43362d = 0;

    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                j.this.c();
                return true;
            }
            if (i10 != 1) {
                return true;
            }
            j.this.d((Runnable) message.obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f43368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Handler f43369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f43370c;

        /* JADX INFO: compiled from: SelfDestructiveThread.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f43372a;

            a(Object obj) {
                this.f43372a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f43370c.a(this.f43372a);
            }
        }

        b(Callable callable, Handler handler, d dVar) {
            this.f43368a = callable;
            this.f43369b = handler;
            this.f43370c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f43368a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f43369b.post(new a(objCall));
        }
    }

    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f43374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callable f43375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ReentrantLock f43376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f43377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Condition f43378e;

        c(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f43374a = atomicReference;
            this.f43375b = callable;
            this.f43376c = reentrantLock;
            this.f43377d = atomicBoolean;
            this.f43378e = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f43374a.set(this.f43375b.call());
            } catch (Exception unused) {
            }
            this.f43376c.lock();
            try {
                this.f43377d.set(false);
                this.f43378e.signal();
            } finally {
                this.f43376c.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    public interface d<T> {
        void a(T t10);
    }

    public j(String str, int i10, int i11) {
        this.f43366h = str;
        this.f43365g = i10;
        this.f43364f = i11;
    }

    private void e(Runnable runnable) {
        synchronized (this.f43359a) {
            try {
                if (this.f43360b == null) {
                    HandlerThread handlerThread = new HandlerThread(this.f43366h, this.f43365g);
                    this.f43360b = handlerThread;
                    handlerThread.start();
                    this.f43361c = new Handler(this.f43360b.getLooper(), this.f43363e);
                    this.f43362d++;
                }
                this.f43361c.removeMessages(0);
                Handler handler = this.f43361c;
                handler.sendMessage(handler.obtainMessage(1, runnable));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m1
    public int a() {
        int i10;
        synchronized (this.f43359a) {
            i10 = this.f43362d;
        }
        return i10;
    }

    @m1
    public boolean b() {
        boolean z10;
        synchronized (this.f43359a) {
            z10 = this.f43360b != null;
        }
        return z10;
    }

    void c() {
        synchronized (this.f43359a) {
            try {
                if (this.f43361c.hasMessages(1)) {
                    return;
                }
                this.f43360b.quit();
                this.f43360b = null;
                this.f43361c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(Runnable runnable) {
        runnable.run();
        synchronized (this.f43359a) {
            this.f43361c.removeMessages(0);
            Handler handler = this.f43361c;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.f43364f);
        }
    }

    public <T> void f(Callable<T> callable, d<T> dVar) {
        e(new b(callable, androidx.core.provider.b.a(), dVar));
    }

    public <T> T g(Callable<T> callable, int i10) throws InterruptedException {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        e(new c(atomicReference, callable, reentrantLock, atomicBoolean, conditionNewCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                T t10 = (T) atomicReference.get();
                reentrantLock.unlock();
                return t10;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i10);
            do {
                try {
                    nanos = conditionNewCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    T t11 = (T) atomicReference.get();
                    reentrantLock.unlock();
                    return t11;
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}