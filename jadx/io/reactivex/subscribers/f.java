package io.reactivex.subscribers;

import androidx.camera.camera2.internal.y4;
import androidx.compose.animation.core.a2;
import io.reactivex.internal.subscriptions.j;
import io.reactivex.internal.util.k;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;
import qb.g;
import rb.l;

/* JADX INFO: compiled from: TestSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public class f<T> extends io.reactivex.observers.a<T, f<T>> implements q<T>, w, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v<? super T> f103704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile boolean f103705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicReference<w> f103706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicLong f103707n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private l<T> f103708o;

    /* JADX INFO: compiled from: TestSubscriber.java */
    enum a implements q<Object> {
        INSTANCE;

        @Override // org.reactivestreams.v
        public void onComplete() {
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
        }
    }

    public f() {
        this(a.INSTANCE, Long.MAX_VALUE);
    }

    public static <T> f<T> h0() {
        return new f<>();
    }

    public static <T> f<T> i0(long j10) {
        return new f<>(j10);
    }

    public static <T> f<T> j0(v<? super T> vVar) {
        return new f<>(vVar);
    }

    static String k0(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? y4.a("Unknown(", i10, ")") : "ASYNC" : "SYNC" : "NONE";
    }

    final f<T> b0() {
        if (this.f103708o != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    final f<T> c0(int i10) {
        int i11 = this.f103400h;
        if (i11 == i10) {
            return this;
        }
        if (this.f103708o == null) {
            throw S("Upstream is not fuseable");
        }
        throw new AssertionError("Fusion mode different. Expected: " + k0(i10) + ", actual: " + k0(i11));
    }

    @Override // org.reactivestreams.w
    public final void cancel() {
        if (this.f103705l) {
            return;
        }
        this.f103705l = true;
        j.a(this.f103706m);
    }

    final f<T> d0() {
        if (this.f103708o == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        cancel();
    }

    public final f<T> e0() {
        if (this.f103706m.get() != null) {
            throw S("Subscribed!");
        }
        if (this.f103395c.isEmpty()) {
            return this;
        }
        throw S("Not subscribed but errors found");
    }

    public final f<T> f0(g<? super f<T>> gVar) {
        try {
            gVar.accept(this);
            return this;
        } catch (Throwable th) {
            throw k.f(th);
        }
    }

    public final f<T> g0() {
        if (this.f103706m.get() != null) {
            return this;
        }
        throw S("Not subscribed!");
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f103705l;
    }

    public final boolean l0() {
        return this.f103706m.get() != null;
    }

    public final boolean m0() {
        return this.f103705l;
    }

    protected void n0() {
    }

    public final f<T> o0(long j10) {
        request(j10);
        return this;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (!this.f103398f) {
            this.f103398f = true;
            if (this.f103706m.get() == null) {
                this.f103395c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f103397e = Thread.currentThread();
            this.f103396d++;
            this.f103704k.onComplete();
        } finally {
            this.f103393a.countDown();
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (!this.f103398f) {
            this.f103398f = true;
            if (this.f103706m.get() == null) {
                this.f103395c.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f103397e = Thread.currentThread();
            this.f103395c.add(th);
            if (th == null) {
                this.f103395c.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.f103704k.onError(th);
            this.f103393a.countDown();
        } catch (Throwable th2) {
            this.f103393a.countDown();
            throw th2;
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (!this.f103398f) {
            this.f103398f = true;
            if (this.f103706m.get() == null) {
                this.f103395c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f103397e = Thread.currentThread();
        if (this.f103400h != 2) {
            this.f103394b.add(t10);
            if (t10 == null) {
                this.f103395c.add(new NullPointerException("onNext received a null value"));
            }
            this.f103704k.onNext(t10);
            return;
        }
        while (true) {
            try {
                T tPoll = this.f103708o.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.f103394b.add(tPoll);
                }
            } catch (Throwable th) {
                this.f103395c.add(th);
                this.f103708o.cancel();
                return;
            }
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        this.f103397e = Thread.currentThread();
        if (wVar == null) {
            this.f103395c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!a2.a(this.f103706m, null, wVar)) {
            wVar.cancel();
            if (this.f103706m.get() != j.CANCELLED) {
                this.f103395c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + wVar));
                return;
            }
            return;
        }
        int i10 = this.f103399g;
        if (i10 != 0 && (wVar instanceof l)) {
            l<T> lVar = (l) wVar;
            this.f103708o = lVar;
            int iE = lVar.e(i10);
            this.f103400h = iE;
            if (iE == 1) {
                this.f103398f = true;
                this.f103397e = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.f103708o.poll();
                        if (tPoll == null) {
                            this.f103396d++;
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
        this.f103704k.onSubscribe(wVar);
        long andSet = this.f103707n.getAndSet(0L);
        if (andSet != 0) {
            wVar.request(andSet);
        }
    }

    @Override // io.reactivex.observers.a
    public /* bridge */ /* synthetic */ io.reactivex.observers.a p() {
        e0();
        return this;
    }

    final f<T> p0(int i10) {
        this.f103399g = i10;
        return this;
    }

    @Override // org.reactivestreams.w
    public final void request(long j10) {
        j.b(this.f103706m, this.f103707n, j10);
    }

    @Override // io.reactivex.observers.a
    public /* bridge */ /* synthetic */ io.reactivex.observers.a s() {
        g0();
        return this;
    }

    public f(long j10) {
        this(a.INSTANCE, j10);
    }

    public f(v<? super T> vVar) {
        this(vVar, Long.MAX_VALUE);
    }

    public f(v<? super T> vVar, long j10) {
        if (j10 >= 0) {
            this.f103704k = vVar;
            this.f103706m = new AtomicReference<>();
            this.f103707n = new AtomicLong(j10);
            return;
        }
        throw new IllegalArgumentException("Negative initial request not allowed");
    }
}