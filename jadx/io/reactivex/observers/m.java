package io.reactivex.observers;

import io.reactivex.i0;
import io.reactivex.internal.util.q;

/* JADX INFO: compiled from: SerializedObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T> implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f103419g = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i0<? super T> f103420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f103421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.disposables.c f103422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f103423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f103424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f103425f;

    public m(@pb.f i0<? super T> i0Var) {
        this(i0Var, false);
    }

    void a() {
        io.reactivex.internal.util.a<Object> aVar;
        do {
            synchronized (this) {
                try {
                    aVar = this.f103424e;
                    if (aVar == null) {
                        this.f103423d = false;
                        return;
                    }
                    this.f103424e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!aVar.a(this.f103420a));
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        this.f103422c.dispose();
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f103422c.isDisposed();
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (this.f103425f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f103425f) {
                    return;
                }
                if (!this.f103423d) {
                    this.f103425f = true;
                    this.f103423d = true;
                    this.f103420a.onComplete();
                } else {
                    io.reactivex.internal.util.a<Object> aVar = this.f103424e;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f103424e = aVar;
                    }
                    aVar.c(q.COMPLETE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.i0
    public void onError(@pb.f Throwable th) {
        if (this.f103425f) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f103425f) {
                    if (this.f103423d) {
                        this.f103425f = true;
                        io.reactivex.internal.util.a<Object> aVar = this.f103424e;
                        if (aVar == null) {
                            aVar = new io.reactivex.internal.util.a<>(4);
                            this.f103424e = aVar;
                        }
                        Object objG = q.g(th);
                        if (this.f103421b) {
                            aVar.c(objG);
                        } else {
                            aVar.f(objG);
                        }
                        return;
                    }
                    this.f103425f = true;
                    this.f103423d = true;
                    z10 = false;
                }
                if (z10) {
                    io.reactivex.plugins.a.Y(th);
                } else {
                    this.f103420a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.i0
    public void onNext(@pb.f T t10) {
        if (this.f103425f) {
            return;
        }
        if (t10 == null) {
            this.f103422c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f103425f) {
                    return;
                }
                if (!this.f103423d) {
                    this.f103423d = true;
                    this.f103420a.onNext(t10);
                    a();
                } else {
                    io.reactivex.internal.util.a<Object> aVar = this.f103424e;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f103424e = aVar;
                    }
                    aVar.c(t10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.h(this.f103422c, cVar)) {
            this.f103422c = cVar;
            this.f103420a.onSubscribe(this);
        }
    }

    public m(@pb.f i0<? super T> i0Var, boolean z10) {
        this.f103420a = i0Var;
        this.f103421b = z10;
    }
}