package io.reactivex.internal.operators.parallel;

import androidx.compose.animation.core.a2;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelReduceFull.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<? extends T> f102717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<T, T, T> f102718b;

    /* JADX INFO: compiled from: ParallelReduceFull.java */
    static final class a<T> extends AtomicReference<w> implements q<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102719e = -7954444275102466525L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T> f102720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<T, T, T> f102721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f102722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102723d;

        a(b<T> bVar, qb.c<T, T, T> cVar) {
            this.f102720a = bVar;
            this.f102721b = cVar;
        }

        void a() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102723d) {
                return;
            }
            this.f102723d = true;
            this.f102720a.l(this.f102722c);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102723d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102723d = true;
                this.f102720a.a(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102723d) {
                return;
            }
            T t11 = this.f102722c;
            if (t11 == null) {
                this.f102722c = t10;
                return;
            }
            try {
                T tApply = this.f102721b.apply(t11, t10);
                io.reactivex.internal.functions.b.g(tApply, "The reducer returned a null value");
                this.f102722c = tApply;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                get().cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    /* JADX INFO: compiled from: ParallelReduceFull.java */
    static final class b<T> extends io.reactivex.internal.subscriptions.f<T> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final long f102724r = -5370107872170712765L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final a<T>[] f102725m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final qb.c<T, T, T> f102726n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final AtomicReference<c<T>> f102727o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final AtomicInteger f102728p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final AtomicReference<Throwable> f102729q;

        b(v<? super T> vVar, int i10, qb.c<T, T, T> cVar) {
            super(vVar);
            this.f102727o = new AtomicReference<>();
            this.f102728p = new AtomicInteger();
            this.f102729q = new AtomicReference<>();
            a<T>[] aVarArr = new a[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                aVarArr[i11] = new a<>(this, cVar);
            }
            this.f102725m = aVarArr;
            this.f102726n = cVar;
            this.f102728p.lazySet(i10);
        }

        void a(Throwable th) {
            if (a2.a(this.f102729q, null, th)) {
                cancel();
                this.f103328b.onError(th);
            } else if (th != this.f102729q.get()) {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            for (a<T> aVar : this.f102725m) {
                aVar.getClass();
                io.reactivex.internal.subscriptions.j.a(aVar);
            }
        }

        c<T> k(T t10) {
            c<T> cVar;
            int iB;
            while (true) {
                cVar = this.f102727o.get();
                if (cVar == null) {
                    cVar = new c<>();
                    if (!a2.a(this.f102727o, null, cVar)) {
                        continue;
                    }
                }
                iB = cVar.b();
                if (iB >= 0) {
                    break;
                }
                a2.a(this.f102727o, cVar, null);
            }
            if (iB == 0) {
                cVar.f102731a = t10;
            } else {
                cVar.f102732b = t10;
            }
            if (!cVar.a()) {
                return null;
            }
            a2.a(this.f102727o, cVar, null);
            return cVar;
        }

        void l(T t10) {
            if (t10 != null) {
                while (true) {
                    c<T> cVarK = k(t10);
                    if (cVarK == null) {
                        break;
                    }
                    try {
                        t10 = this.f102726n.apply(cVarK.f102731a, cVarK.f102732b);
                        io.reactivex.internal.functions.b.g(t10, "The reducer returned a null value");
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        a(th);
                        return;
                    }
                }
            }
            if (this.f102728p.decrementAndGet() == 0) {
                c<T> cVar = this.f102727o.get();
                this.f102727o.lazySet(null);
                if (cVar != null) {
                    d(cVar.f102731a);
                } else {
                    this.f103328b.onComplete();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ParallelReduceFull.java */
    static final class c<T> extends AtomicInteger {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f102730d = 473971317683868662L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        T f102731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        T f102732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f102733c = new AtomicInteger();

        c() {
        }

        boolean a() {
            return this.f102733c.incrementAndGet() == 2;
        }

        int b() {
            int i10;
            do {
                i10 = get();
                if (i10 >= 2) {
                    return -1;
                }
            } while (!compareAndSet(i10, i10 + 1));
            return i10;
        }
    }

    public n(io.reactivex.parallel.b<? extends T> bVar, qb.c<T, T, T> cVar) {
        this.f102717a = bVar;
        this.f102718b = cVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        b bVar = new b(vVar, this.f102717a.F(), this.f102718b);
        vVar.onSubscribe(bVar);
        this.f102717a.Q(bVar.f102725m);
    }
}