package io.reactivex.internal.operators.flowable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableDistinct.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o0<T, K> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, K> f99826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<? extends Collection<? super K>> f99827c;

    /* JADX INFO: compiled from: FlowableDistinct.java */
    static final class a<T, K> extends io.reactivex.internal.subscribers.b<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Collection<? super K> f99828f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.o<? super T, K> f99829g;

        a(org.reactivestreams.v<? super T> vVar, qb.o<? super T, K> oVar, Collection<? super K> collection) {
            super(vVar);
            this.f99829g = oVar;
            this.f99828f = collection;
        }

        @Override // io.reactivex.internal.subscribers.b, rb.o
        public void clear() {
            this.f99828f.clear();
            super.clear();
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        @Override // io.reactivex.internal.subscribers.b, org.reactivestreams.v
        public void onComplete() {
            if (this.f103221d) {
                return;
            }
            this.f103221d = true;
            this.f99828f.clear();
            this.f103218a.onComplete();
        }

        @Override // io.reactivex.internal.subscribers.b, org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f103221d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f103221d = true;
            this.f99828f.clear();
            this.f103218a.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f103221d) {
                return;
            }
            if (this.f103222e != 0) {
                this.f103218a.onNext(null);
                return;
            }
            try {
                K kApply = this.f99829g.apply(t10);
                io.reactivex.internal.functions.b.g(kApply, "The keySelector returned a null key");
                if (this.f99828f.add(kApply)) {
                    this.f103218a.onNext((Object) t10);
                } else {
                    this.f103219b.request(1L);
                }
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll;
            while (true) {
                tPoll = this.f103220c.poll();
                if (tPoll == null) {
                    break;
                }
                Collection<? super K> collection = this.f99828f;
                K kApply = this.f99829g.apply(tPoll);
                io.reactivex.internal.functions.b.g(kApply, "The keySelector returned a null key");
                if (collection.add(kApply)) {
                    break;
                }
                if (this.f103222e == 2) {
                    this.f103219b.request(1L);
                }
            }
            return tPoll;
        }
    }

    public o0(io.reactivex.l<T> lVar, qb.o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        super(lVar);
        this.f99826b = oVar;
        this.f99827c = callable;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        try {
            Collection<? super K> collectionCall = this.f99827c.call();
            io.reactivex.internal.functions.b.g(collectionCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99826b, collectionCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}