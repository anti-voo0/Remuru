package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeDelayOtherPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T, U> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f100819b;

    /* JADX INFO: compiled from: MaybeDelayOtherPublisher.java */
    static final class a<T, U> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T> f100820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.u<U> f100821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100822c;

        a(io.reactivex.v<? super T> vVar, org.reactivestreams.u<U> uVar) {
            this.f100820a = new b<>(vVar);
            this.f100821b = uVar;
        }

        void a() {
            this.f100821b.subscribe(this.f100820a);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100822c.dispose();
            this.f100822c = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.internal.subscriptions.j.a(this.f100820a);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100820a.get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100822c = io.reactivex.internal.disposables.d.DISPOSED;
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100822c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100820a.f100826c = th;
            a();
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100822c, cVar)) {
                this.f100822c = cVar;
                this.f100820a.f100824a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100822c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100820a.f100825b = t10;
            a();
        }
    }

    /* JADX INFO: compiled from: MaybeDelayOtherPublisher.java */
    static final class b<T> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100823d = -1215060610805418006L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        T f100825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Throwable f100826c;

        b(io.reactivex.v<? super T> vVar) {
            this.f100824a = vVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            Throwable th = this.f100826c;
            if (th != null) {
                this.f100824a.onError(th);
                return;
            }
            T t10 = this.f100825b;
            if (t10 != null) {
                this.f100824a.onSuccess(t10);
            } else {
                this.f100824a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            Throwable th2 = this.f100826c;
            if (th2 == null) {
                this.f100824a.onError(th);
            } else {
                this.f100824a.onError(new CompositeException(th2, th));
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            org.reactivestreams.w wVar = get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                lazySet(jVar);
                wVar.cancel();
                onComplete();
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    public m(io.reactivex.y<T> yVar, org.reactivestreams.u<U> uVar) {
        super(yVar);
        this.f100819b = uVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100819b));
    }
}