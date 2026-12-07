package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: BoundedSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> extends AtomicReference<w> implements io.reactivex.q<T>, w, io.reactivex.disposables.c, io.reactivex.observers.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f103230h = -7251123623727029452L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.g<? super T> f103231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super Throwable> f103232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.a f103233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.g<? super w> f103234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f103235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f103236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f103237g;

    public g(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.g<? super w> gVar3, int i10) {
        this.f103231a = gVar;
        this.f103232b = gVar2;
        this.f103233c = aVar;
        this.f103234d = gVar3;
        this.f103235e = i10;
        this.f103237g = i10 - (i10 >> 2);
    }

    @Override // io.reactivex.observers.g
    public boolean a() {
        return this.f103232b != io.reactivex.internal.functions.a.f98618f;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        io.reactivex.internal.subscriptions.j.a(this);
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.subscriptions.j.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        w wVar = get();
        io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
        if (wVar != jVar) {
            lazySet(jVar);
            try {
                this.f103233c.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        w wVar = get();
        io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
        if (wVar == jVar) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        lazySet(jVar);
        try {
            this.f103232b.accept(th);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(new CompositeException(th, th2));
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (isDisposed()) {
            return;
        }
        try {
            this.f103231a.accept(t10);
            int i10 = this.f103236f + 1;
            if (i10 != this.f103237g) {
                this.f103236f = i10;
            } else {
                this.f103236f = 0;
                get().request(this.f103237g);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
            try {
                this.f103234d.accept(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                wVar.cancel();
                onError(th);
            }
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        get().request(j10);
    }
}