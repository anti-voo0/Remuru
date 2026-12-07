package io.reactivex.processors;

import io.reactivex.internal.util.q;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: SerializedProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class g<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c<T> f103543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f103544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f103545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f103546d;

    g(c<T> cVar) {
        this.f103543a = cVar;
    }

    @Override // io.reactivex.processors.c
    @pb.g
    public Throwable d() {
        return this.f103543a.d();
    }

    @Override // io.reactivex.processors.c
    public boolean e() {
        return this.f103543a.e();
    }

    @Override // io.reactivex.processors.c
    public boolean f() {
        return this.f103543a.f();
    }

    @Override // io.reactivex.processors.c
    public boolean g() {
        return this.f103543a.g();
    }

    void i() {
        io.reactivex.internal.util.a<Object> aVar;
        while (true) {
            synchronized (this) {
                try {
                    aVar = this.f103545c;
                    if (aVar == null) {
                        this.f103544b = false;
                        return;
                    }
                    this.f103545c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aVar.b(this.f103543a);
        }
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.f103546d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f103546d) {
                    return;
                }
                this.f103546d = true;
                if (!this.f103544b) {
                    this.f103544b = true;
                    this.f103543a.onComplete();
                    return;
                }
                io.reactivex.internal.util.a<Object> aVar = this.f103545c;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f103545c = aVar;
                }
                aVar.c(q.COMPLETE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (this.f103546d) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f103546d) {
                    this.f103546d = true;
                    if (this.f103544b) {
                        io.reactivex.internal.util.a<Object> aVar = this.f103545c;
                        if (aVar == null) {
                            aVar = new io.reactivex.internal.util.a<>(4);
                            this.f103545c = aVar;
                        }
                        aVar.f(q.g(th));
                        return;
                    }
                    this.f103544b = true;
                    z10 = false;
                }
                if (z10) {
                    io.reactivex.plugins.a.Y(th);
                } else {
                    this.f103543a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (this.f103546d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f103546d) {
                    return;
                }
                if (!this.f103544b) {
                    this.f103544b = true;
                    this.f103543a.onNext(t10);
                    i();
                } else {
                    io.reactivex.internal.util.a<Object> aVar = this.f103545c;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f103545c = aVar;
                    }
                    aVar.c(t10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(w wVar) {
        boolean z10 = true;
        if (!this.f103546d) {
            synchronized (this) {
                try {
                    if (!this.f103546d) {
                        if (this.f103544b) {
                            io.reactivex.internal.util.a<Object> aVar = this.f103545c;
                            if (aVar == null) {
                                aVar = new io.reactivex.internal.util.a<>(4);
                                this.f103545c = aVar;
                            }
                            aVar.c(q.q(wVar));
                            return;
                        }
                        this.f103544b = true;
                        z10 = false;
                    }
                } finally {
                }
            }
        }
        if (z10) {
            wVar.cancel();
        } else {
            this.f103543a.onSubscribe(wVar);
            i();
        }
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        this.f103543a.subscribe(vVar);
    }
}