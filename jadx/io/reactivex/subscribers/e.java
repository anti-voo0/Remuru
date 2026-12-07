package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.j;
import io.reactivex.q;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: SerializedSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> implements q<T>, w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f103697g = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v<? super T> f103698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f103699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    w f103700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f103701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f103702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f103703f;

    public e(v<? super T> vVar) {
        this(vVar, false);
    }

    void a() {
        io.reactivex.internal.util.a<Object> aVar;
        do {
            synchronized (this) {
                try {
                    aVar = this.f103702e;
                    if (aVar == null) {
                        this.f103701d = false;
                        return;
                    }
                    this.f103702e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!aVar.b(this.f103698a));
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        this.f103700c.cancel();
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.f103703f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f103703f) {
                    return;
                }
                if (!this.f103701d) {
                    this.f103703f = true;
                    this.f103701d = true;
                    this.f103698a.onComplete();
                } else {
                    io.reactivex.internal.util.a<Object> aVar = this.f103702e;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f103702e = aVar;
                    }
                    aVar.c(io.reactivex.internal.util.q.COMPLETE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (this.f103703f) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f103703f) {
                    if (this.f103701d) {
                        this.f103703f = true;
                        io.reactivex.internal.util.a<Object> aVar = this.f103702e;
                        if (aVar == null) {
                            aVar = new io.reactivex.internal.util.a<>(4);
                            this.f103702e = aVar;
                        }
                        Object objG = io.reactivex.internal.util.q.g(th);
                        if (this.f103699b) {
                            aVar.c(objG);
                        } else {
                            aVar.f(objG);
                        }
                        return;
                    }
                    this.f103703f = true;
                    this.f103701d = true;
                    z10 = false;
                }
                if (z10) {
                    io.reactivex.plugins.a.Y(th);
                } else {
                    this.f103698a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (this.f103703f) {
            return;
        }
        if (t10 == null) {
            this.f103700c.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f103703f) {
                    return;
                }
                if (!this.f103701d) {
                    this.f103701d = true;
                    this.f103698a.onNext(t10);
                    a();
                } else {
                    io.reactivex.internal.util.a<Object> aVar = this.f103702e;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f103702e = aVar;
                    }
                    aVar.c(t10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (j.k(this.f103700c, wVar)) {
            this.f103700c = wVar;
            this.f103698a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        this.f103700c.request(j10);
    }

    public e(v<? super T> vVar, boolean z10) {
        this.f103698a = vVar;
        this.f103699b = z10;
    }
}