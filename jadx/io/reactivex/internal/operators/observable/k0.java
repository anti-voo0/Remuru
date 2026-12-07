package io.reactivex.internal.operators.observable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableDistinct.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k0<T, K> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, K> f101729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<? extends Collection<? super K>> f101730c;

    /* JADX INFO: compiled from: ObservableDistinct.java */
    static final class a<T, K> extends io.reactivex.internal.observers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Collection<? super K> f101731f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.o<? super T, K> f101732g;

        a(io.reactivex.i0<? super T> i0Var, qb.o<? super T, K> oVar, Collection<? super K> collection) {
            super(i0Var);
            this.f101732g = oVar;
            this.f101731f = collection;
        }

        @Override // io.reactivex.internal.observers.a, rb.o
        public void clear() {
            this.f101731f.clear();
            super.clear();
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        @Override // io.reactivex.internal.observers.a, io.reactivex.i0
        public void onComplete() {
            if (this.f98658d) {
                return;
            }
            this.f98658d = true;
            this.f101731f.clear();
            this.f98655a.onComplete();
        }

        @Override // io.reactivex.internal.observers.a, io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f98658d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f98658d = true;
            this.f101731f.clear();
            this.f98655a.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f98658d) {
                return;
            }
            if (this.f98659e != 0) {
                this.f98655a.onNext(null);
                return;
            }
            try {
                K kApply = this.f101732g.apply(t10);
                io.reactivex.internal.functions.b.g(kApply, "The keySelector returned a null key");
                if (this.f101731f.add(kApply)) {
                    this.f98655a.onNext((Object) t10);
                }
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll;
            Collection<? super K> collection;
            K kApply;
            do {
                tPoll = this.f98657c.poll();
                if (tPoll == null) {
                    break;
                }
                collection = this.f101731f;
                kApply = this.f101732g.apply(tPoll);
                io.reactivex.internal.functions.b.g(kApply, "The keySelector returned a null key");
            } while (!collection.add(kApply));
            return tPoll;
        }
    }

    public k0(io.reactivex.g0<T> g0Var, qb.o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        super(g0Var);
        this.f101729b = oVar;
        this.f101730c = callable;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        try {
            Collection<? super K> collectionCall = this.f101730c.call();
            io.reactivex.internal.functions.b.g(collectionCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f101221a.b(new a(i0Var, this.f101729b, collectionCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}