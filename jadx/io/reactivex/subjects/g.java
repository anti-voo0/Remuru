package io.reactivex.subjects;

import io.reactivex.i0;
import io.reactivex.internal.util.a;
import io.reactivex.internal.util.q;

/* JADX INFO: compiled from: SerializedSubject.java */
/* JADX INFO: loaded from: classes7.dex */
final class g<T> extends i<T> implements a.InterfaceC1138a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i<T> f103665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f103666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f103667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f103668d;

    g(i<T> iVar) {
        this.f103665a = iVar;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super T> i0Var) {
        this.f103665a.b(i0Var);
    }

    @Override // io.reactivex.subjects.i
    @pb.g
    public Throwable h8() {
        return this.f103665a.h8();
    }

    @Override // io.reactivex.subjects.i
    public boolean i8() {
        return this.f103665a.i8();
    }

    @Override // io.reactivex.subjects.i
    public boolean j8() {
        return this.f103665a.j8();
    }

    @Override // io.reactivex.subjects.i
    public boolean k8() {
        return this.f103665a.k8();
    }

    void m8() {
        io.reactivex.internal.util.a<Object> aVar;
        while (true) {
            synchronized (this) {
                try {
                    aVar = this.f103667c;
                    if (aVar == null) {
                        this.f103666b = false;
                        return;
                    }
                    this.f103667c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aVar.d(this);
        }
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (this.f103668d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f103668d) {
                    return;
                }
                this.f103668d = true;
                if (!this.f103666b) {
                    this.f103666b = true;
                    this.f103665a.onComplete();
                    return;
                }
                io.reactivex.internal.util.a<Object> aVar = this.f103667c;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f103667c = aVar;
                }
                aVar.c(q.COMPLETE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        if (this.f103668d) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f103668d) {
                    this.f103668d = true;
                    if (this.f103666b) {
                        io.reactivex.internal.util.a<Object> aVar = this.f103667c;
                        if (aVar == null) {
                            aVar = new io.reactivex.internal.util.a<>(4);
                            this.f103667c = aVar;
                        }
                        aVar.f(q.g(th));
                        return;
                    }
                    this.f103666b = true;
                    z10 = false;
                }
                if (z10) {
                    io.reactivex.plugins.a.Y(th);
                } else {
                    this.f103665a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        if (this.f103668d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f103668d) {
                    return;
                }
                if (!this.f103666b) {
                    this.f103666b = true;
                    this.f103665a.onNext(t10);
                    m8();
                } else {
                    io.reactivex.internal.util.a<Object> aVar = this.f103667c;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f103667c = aVar;
                    }
                    aVar.c(t10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        boolean z10 = true;
        if (!this.f103668d) {
            synchronized (this) {
                try {
                    if (!this.f103668d) {
                        if (this.f103666b) {
                            io.reactivex.internal.util.a<Object> aVar = this.f103667c;
                            if (aVar == null) {
                                aVar = new io.reactivex.internal.util.a<>(4);
                                this.f103667c = aVar;
                            }
                            aVar.c(q.f(cVar));
                            return;
                        }
                        this.f103666b = true;
                        z10 = false;
                    }
                } finally {
                }
            }
        }
        if (z10) {
            cVar.dispose();
        } else {
            this.f103665a.onSubscribe(cVar);
            m8();
        }
    }

    @Override // io.reactivex.internal.util.a.InterfaceC1138a, qb.r
    public boolean test(Object obj) {
        return q.c(obj, this.f103665a);
    }
}