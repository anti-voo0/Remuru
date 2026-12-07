package io.reactivex.observers;

import androidx.camera.camera2.internal.y4;
import androidx.compose.animation.core.a2;
import io.reactivex.i0;
import io.reactivex.n0;
import io.reactivex.v;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: TestObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public class n<T> extends io.reactivex.observers.a<T, n<T>> implements i0<T>, io.reactivex.disposables.c, v<T>, n0<T>, io.reactivex.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i0<? super T> f103426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicReference<io.reactivex.disposables.c> f103427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private rb.j<T> f103428m;

    /* JADX INFO: compiled from: TestObserver.java */
    enum a implements i0<Object> {
        INSTANCE;

        @Override // io.reactivex.i0
        public void onComplete() {
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
        }
    }

    public n() {
        this(a.INSTANCE);
    }

    public static <T> n<T> h0() {
        return new n<>();
    }

    public static <T> n<T> i0(i0<? super T> i0Var) {
        return new n<>(i0Var);
    }

    static String j0(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? y4.a("Unknown(", i10, ")") : "ASYNC" : "SYNC" : "NONE";
    }

    final n<T> b0() {
        if (this.f103428m != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    final n<T> c0(int i10) {
        int i11 = this.f103400h;
        if (i11 == i10) {
            return this;
        }
        if (this.f103428m == null) {
            throw S("Upstream is not fuseable");
        }
        throw new AssertionError("Fusion mode different. Expected: " + j0(i10) + ", actual: " + j0(i11));
    }

    public final void cancel() {
        dispose();
    }

    final n<T> d0() {
        if (this.f103428m == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        io.reactivex.internal.disposables.d.a(this.f103427l);
    }

    public final n<T> e0() {
        if (this.f103427l.get() != null) {
            throw S("Subscribed!");
        }
        if (this.f103395c.isEmpty()) {
            return this;
        }
        throw S("Not subscribed but errors found");
    }

    public final n<T> f0(qb.g<? super n<T>> gVar) {
        try {
            gVar.accept(this);
            return this;
        } catch (Throwable th) {
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    public final n<T> g0() {
        if (this.f103427l.get() != null) {
            return this;
        }
        throw S("Not subscribed!");
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return io.reactivex.internal.disposables.d.b(this.f103427l.get());
    }

    public final boolean k0() {
        return this.f103427l.get() != null;
    }

    public final boolean l0() {
        return isDisposed();
    }

    final n<T> m0(int i10) {
        this.f103399g = i10;
        return this;
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (!this.f103398f) {
            this.f103398f = true;
            if (this.f103427l.get() == null) {
                this.f103395c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f103397e = Thread.currentThread();
            this.f103396d++;
            this.f103426k.onComplete();
        } finally {
            this.f103393a.countDown();
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        if (!this.f103398f) {
            this.f103398f = true;
            if (this.f103427l.get() == null) {
                this.f103395c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f103397e = Thread.currentThread();
            if (th == null) {
                this.f103395c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f103395c.add(th);
            }
            this.f103426k.onError(th);
            this.f103393a.countDown();
        } catch (Throwable th2) {
            this.f103393a.countDown();
            throw th2;
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        if (!this.f103398f) {
            this.f103398f = true;
            if (this.f103427l.get() == null) {
                this.f103395c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f103397e = Thread.currentThread();
        if (this.f103400h != 2) {
            this.f103394b.add(t10);
            if (t10 == null) {
                this.f103395c.add(new NullPointerException("onNext received a null value"));
            }
            this.f103426k.onNext(t10);
            return;
        }
        while (true) {
            try {
                T tPoll = this.f103428m.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.f103394b.add(tPoll);
                }
            } catch (Throwable th) {
                this.f103395c.add(th);
                this.f103428m.dispose();
                return;
            }
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        this.f103397e = Thread.currentThread();
        if (cVar == null) {
            this.f103395c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!a2.a(this.f103427l, null, cVar)) {
            cVar.dispose();
            if (this.f103427l.get() != io.reactivex.internal.disposables.d.DISPOSED) {
                this.f103395c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + cVar));
                return;
            }
            return;
        }
        int i10 = this.f103399g;
        if (i10 != 0 && (cVar instanceof rb.j)) {
            rb.j<T> jVar = (rb.j) cVar;
            this.f103428m = jVar;
            int iE = jVar.e(i10);
            this.f103400h = iE;
            if (iE == 1) {
                this.f103398f = true;
                this.f103397e = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.f103428m.poll();
                        if (tPoll == null) {
                            this.f103396d++;
                            this.f103427l.lazySet(io.reactivex.internal.disposables.d.DISPOSED);
                            return;
                        }
                        this.f103394b.add(tPoll);
                    } catch (Throwable th) {
                        this.f103395c.add(th);
                        return;
                    }
                }
            }
        }
        this.f103426k.onSubscribe(cVar);
    }

    @Override // io.reactivex.v
    public void onSuccess(T t10) {
        onNext(t10);
        onComplete();
    }

    @Override // io.reactivex.observers.a
    public /* bridge */ /* synthetic */ io.reactivex.observers.a p() {
        e0();
        return this;
    }

    @Override // io.reactivex.observers.a
    public /* bridge */ /* synthetic */ io.reactivex.observers.a s() {
        g0();
        return this;
    }

    public n(i0<? super T> i0Var) {
        this.f103427l = new AtomicReference<>();
        this.f103426k = i0Var;
    }
}