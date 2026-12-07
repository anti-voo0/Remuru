package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: LambdaSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T> extends AtomicReference<w> implements io.reactivex.q<T>, w, io.reactivex.disposables.c, io.reactivex.observers.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f103257e = -7251123623727029452L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.g<? super T> f103258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super Throwable> f103259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.a f103260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.g<? super w> f103261d;

    public m(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.g<? super w> gVar3) {
        this.f103258a = gVar;
        this.f103259b = gVar2;
        this.f103260c = aVar;
        this.f103261d = gVar3;
    }

    @Override // io.reactivex.observers.g
    public boolean a() {
        return this.f103259b != io.reactivex.internal.functions.a.f98618f;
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
                this.f103260c.run();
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
            this.f103259b.accept(th);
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
            this.f103258a.accept(t10);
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
                this.f103261d.accept(this);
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