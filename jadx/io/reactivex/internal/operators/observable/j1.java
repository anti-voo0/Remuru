package io.reactivex.internal.operators.observable;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableGroupBy.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j1<T, K, V> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.observables.b<K, V>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends K> f101660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super T, ? extends V> f101661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f101663e;

    /* JADX INFO: compiled from: ObservableGroupBy.java */
    public static final class a<T, K, V> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f101664i = -3688291656102519502L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final Object f101665j = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.observables.b<K, V>> f101666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends K> f101667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends V> f101668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f101669d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f101670e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f101672g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicBoolean f101673h = new AtomicBoolean();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Map<Object, b<K, V>> f101671f = new ConcurrentHashMap();

        public a(io.reactivex.i0<? super io.reactivex.observables.b<K, V>> i0Var, qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, int i10, boolean z10) {
            this.f101666a = i0Var;
            this.f101667b = oVar;
            this.f101668c = oVar2;
            this.f101669d = i10;
            this.f101670e = z10;
            lazySet(1);
        }

        public void a(K k10) {
            if (k10 == null) {
                k10 = (K) f101665j;
            }
            this.f101671f.remove(k10);
            if (decrementAndGet() == 0) {
                this.f101672g.dispose();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101673h.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f101672g.dispose();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101673h.get();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.f101671f.values());
            this.f101671f.clear();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((b) obj).onComplete();
            }
            this.f101666a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.f101671f.values());
            this.f101671f.clear();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((b) obj).onError(th);
            }
            this.f101666a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            try {
                K kApply = this.f101667b.apply(t10);
                Object obj = kApply != null ? kApply : f101665j;
                b<K, V> bVarI8 = this.f101671f.get(obj);
                if (bVarI8 == null) {
                    if (this.f101673h.get()) {
                        return;
                    }
                    bVarI8 = b.i8(kApply, this.f101669d, this, this.f101670e);
                    this.f101671f.put(obj, bVarI8);
                    getAndIncrement();
                    this.f101666a.onNext(bVarI8);
                }
                try {
                    V vApply = this.f101668c.apply(t10);
                    io.reactivex.internal.functions.b.g(vApply, "The value supplied is null");
                    bVarI8.f101674b.f(vApply);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f101672g.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f101672g.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101672g, cVar)) {
                this.f101672g = cVar;
                this.f101666a.onSubscribe(this);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableGroupBy.java */
    static final class b<K, T> extends io.reactivex.observables.b<K, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<T, K> f101674b;

        protected b(K k10, c<T, K> cVar) {
            super(k10);
            this.f101674b = cVar;
        }

        public static <T, K> b<K, T> i8(K k10, int i10, a<?, K, T> aVar, boolean z10) {
            return new b<>(k10, new c(i10, aVar, k10, z10));
        }

        @Override // io.reactivex.b0
        protected void H5(io.reactivex.i0<? super T> i0Var) {
            this.f101674b.b(i0Var);
        }

        public void onComplete() {
            this.f101674b.d();
        }

        public void onError(Throwable th) {
            this.f101674b.e(th);
        }

        public void onNext(T t10) {
            this.f101674b.f(t10);
        }
    }

    /* JADX INFO: compiled from: ObservableGroupBy.java */
    static final class c<T, K> extends AtomicInteger implements io.reactivex.disposables.c, io.reactivex.g0<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f101675j = -3852313036005250360L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f101676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f101677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<?, K, T> f101678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f101679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f101680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Throwable f101681f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicBoolean f101682g = new AtomicBoolean();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicBoolean f101683h = new AtomicBoolean();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicReference<io.reactivex.i0<? super T>> f101684i = new AtomicReference<>();

        c(int i10, a<?, K, T> aVar, K k10, boolean z10) {
            this.f101677b = new io.reactivex.internal.queue.c<>(i10);
            this.f101678c = aVar;
            this.f101676a = k10;
            this.f101679d = z10;
        }

        boolean a(boolean z10, boolean z11, io.reactivex.i0<? super T> i0Var, boolean z12) {
            if (this.f101682g.get()) {
                this.f101677b.clear();
                this.f101678c.a(this.f101676a);
                this.f101684i.lazySet(null);
                return true;
            }
            if (!z10) {
                return false;
            }
            if (z12) {
                if (!z11) {
                    return false;
                }
                Throwable th = this.f101681f;
                this.f101684i.lazySet(null);
                if (th != null) {
                    i0Var.onError(th);
                } else {
                    i0Var.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f101681f;
            if (th2 != null) {
                this.f101677b.clear();
                this.f101684i.lazySet(null);
                i0Var.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f101684i.lazySet(null);
            i0Var.onComplete();
            return true;
        }

        @Override // io.reactivex.g0
        public void b(io.reactivex.i0<? super T> i0Var) {
            if (!this.f101683h.compareAndSet(false, true)) {
                io.reactivex.internal.disposables.e.k(new IllegalStateException("Only one Observer allowed!"), i0Var);
                return;
            }
            i0Var.onSubscribe(this);
            this.f101684i.lazySet(i0Var);
            if (this.f101682g.get()) {
                this.f101684i.lazySet(null);
            } else {
                c();
            }
        }

        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.c<T> cVar = this.f101677b;
            boolean z10 = this.f101679d;
            io.reactivex.i0<? super T> i0Var = this.f101684i.get();
            int iAddAndGet = 1;
            while (true) {
                if (i0Var != null) {
                    while (true) {
                        boolean z11 = this.f101680e;
                        T tPoll = cVar.poll();
                        boolean z12 = tPoll == null;
                        if (a(z11, z12, i0Var, z10)) {
                            return;
                        }
                        if (z12) {
                            break;
                        } else {
                            i0Var.onNext(tPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (i0Var == null) {
                    i0Var = this.f101684i.get();
                }
            }
        }

        public void d() {
            this.f101680e = true;
            c();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101682g.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.f101684i.lazySet(null);
                this.f101678c.a(this.f101676a);
            }
        }

        public void e(Throwable th) {
            this.f101681f = th;
            this.f101680e = true;
            c();
        }

        public void f(T t10) {
            this.f101677b.offer(t10);
            c();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101682g.get();
        }
    }

    public j1(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, int i10, boolean z10) {
        super(g0Var);
        this.f101660b = oVar;
        this.f101661c = oVar2;
        this.f101662d = i10;
        this.f101663e = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.observables.b<K, V>> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101660b, this.f101661c, this.f101662d, this.f101663e));
    }
}