package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ForEachWhileSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends AtomicReference<w> implements io.reactivex.q<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f103241e = -4403180040475402120L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.r<? super T> f103242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super Throwable> f103243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.a f103244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f103245d;

    public i(qb.r<? super T> rVar, qb.g<? super Throwable> gVar, qb.a aVar) {
        this.f103242a = rVar;
        this.f103243b = gVar;
        this.f103244c = aVar;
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
        if (this.f103245d) {
            return;
        }
        this.f103245d = true;
        try {
            this.f103244c.run();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (this.f103245d) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103245d = true;
        try {
            this.f103243b.accept(th);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(new CompositeException(th, th2));
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (this.f103245d) {
            return;
        }
        try {
            if (this.f103242a.test(t10)) {
                return;
            }
            io.reactivex.internal.subscriptions.j.a(this);
            onComplete();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.j.a(this);
            onError(th);
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
    }
}