package io.reactivex.internal.observers;

import io.reactivex.i0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: InnerQueuedObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T> extends AtomicReference<io.reactivex.disposables.c> implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f98708f = -5417183359794346637L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t<T> f98709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f98710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    rb.o<T> f98711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f98712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f98713e;

    public s(t<T> tVar, int i10) {
        this.f98709a = tVar;
        this.f98710b = i10;
    }

    public int a() {
        return this.f98713e;
    }

    public boolean b() {
        return this.f98712d;
    }

    public rb.o<T> c() {
        return this.f98711c;
    }

    public void d() {
        this.f98712d = true;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.disposables.d.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return io.reactivex.internal.disposables.d.b(get());
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        this.f98709a.d(this);
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        this.f98709a.c(this, th);
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        if (this.f98713e == 0) {
            this.f98709a.e(this, t10);
        } else {
            this.f98709a.b();
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.f(this, cVar)) {
            if (cVar instanceof rb.j) {
                rb.j jVar = (rb.j) cVar;
                int iE = jVar.e(3);
                if (iE == 1) {
                    this.f98713e = iE;
                    this.f98711c = jVar;
                    this.f98712d = true;
                    this.f98709a.d(this);
                    return;
                }
                if (iE == 2) {
                    this.f98713e = iE;
                    this.f98711c = jVar;
                    return;
                }
            }
            this.f98711c = io.reactivex.internal.util.v.c(-this.f98710b);
        }
    }
}