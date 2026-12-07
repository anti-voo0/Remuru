package io.reactivex.internal.operators.observable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i4<T, B, V> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.b0<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<B> f101640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super B, ? extends io.reactivex.g0<V>> f101641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101642d;

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    static final class a<T, V> extends io.reactivex.observers.e<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<T, ?, V> f101643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.subjects.j<T> f101644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101645d;

        a(c<T, ?, V> cVar, io.reactivex.subjects.j<T> jVar) {
            this.f101643b = cVar;
            this.f101644c = jVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101645d) {
                return;
            }
            this.f101645d = true;
            this.f101643b.h(this);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101645d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101645d = true;
                this.f101643b.k(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(V v10) {
            dispose();
            onComplete();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    static final class b<T, B> extends io.reactivex.observers.e<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<T, B, ?> f101646b;

        b(c<T, B, ?> cVar) {
            this.f101646b = cVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101646b.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101646b.k(th);
        }

        @Override // io.reactivex.i0
        public void onNext(B b10) {
            this.f101646b.l(b10);
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    static final class c<T, B, V> extends io.reactivex.internal.observers.v<T, Object, io.reactivex.b0<T>> implements io.reactivex.disposables.c {
        final io.reactivex.g0<B> M;
        final qb.o<? super B, ? extends io.reactivex.g0<V>> Q;
        final AtomicLong Q1;
        final int X;
        final io.reactivex.disposables.b Y;
        io.reactivex.disposables.c Z;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101647p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        final List<io.reactivex.subjects.j<T>> f101648p1;

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        final AtomicBoolean f101649p2;

        c(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, io.reactivex.g0<B> g0Var, qb.o<? super B, ? extends io.reactivex.g0<V>> oVar, int i10) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.f101647p0 = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.Q1 = atomicLong;
            this.f101649p2 = new AtomicBoolean();
            this.M = g0Var;
            this.Q = oVar;
            this.X = i10;
            this.Y = new io.reactivex.disposables.b();
            this.f101648p1 = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // io.reactivex.internal.observers.v, io.reactivex.internal.util.r
        public void d(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, Object obj) {
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101649p2.compareAndSet(false, true)) {
                io.reactivex.internal.disposables.d.a(this.f101647p0);
                if (this.Q1.decrementAndGet() == 0) {
                    this.Z.dispose();
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void h(a<T, V> aVar) {
            this.Y.b(aVar);
            this.G.offer((U) new d(aVar.f101644c, null));
            if (b()) {
                j();
            }
        }

        void i() {
            this.Y.dispose();
            io.reactivex.internal.disposables.d.a(this.f101647p0);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101649p2.get();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void j() {
            io.reactivex.internal.queue.a aVar = (io.reactivex.internal.queue.a) this.G;
            io.reactivex.i0<? super V> i0Var = this.F;
            List<io.reactivex.subjects.j<T>> list = this.f101648p1;
            int iA = 1;
            while (true) {
                boolean z10 = this.I;
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    i();
                    Throwable th = this.L;
                    if (th != null) {
                        Iterator<io.reactivex.subjects.j<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<io.reactivex.subjects.j<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (z11) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    io.reactivex.subjects.j<T> jVar = dVar.f101650a;
                    if (jVar != null) {
                        if (list.remove(jVar)) {
                            dVar.f101650a.onComplete();
                            if (this.Q1.decrementAndGet() == 0) {
                                i();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f101649p2.get()) {
                        io.reactivex.subjects.j<T> jVarN8 = io.reactivex.subjects.j.n8(this.X);
                        list.add(jVarN8);
                        i0Var.onNext(jVarN8);
                        try {
                            io.reactivex.g0<V> g0VarApply = this.Q.apply(dVar.f101651b);
                            io.reactivex.internal.functions.b.g(g0VarApply, "The ObservableSource supplied is null");
                            io.reactivex.g0<V> g0Var = g0VarApply;
                            a aVar2 = new a(this, jVarN8);
                            if (this.Y.c(aVar2)) {
                                this.Q1.getAndIncrement();
                                g0Var.b(aVar2);
                            }
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            this.f101649p2.set(true);
                            i0Var.onError(th2);
                        }
                    }
                } else {
                    Iterator<io.reactivex.subjects.j<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
        }

        void k(Throwable th) {
            this.Z.dispose();
            this.Y.dispose();
            onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void l(B b10) {
            this.G.offer((U) new d(null, b10));
            if (b()) {
                j();
            }
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.I) {
                return;
            }
            this.I = true;
            if (b()) {
                j();
            }
            if (this.Q1.decrementAndGet() == 0) {
                this.Y.dispose();
            }
            this.F.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.I) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.L = th;
            this.I = true;
            if (b()) {
                j();
            }
            if (this.Q1.decrementAndGet() == 0) {
                this.Y.dispose();
            }
            this.F.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (e()) {
                Iterator<io.reactivex.subjects.j<T>> it = this.f101648p1.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t10);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.G.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            j();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.Z, cVar)) {
                this.Z = cVar;
                this.F.onSubscribe(this);
                if (this.f101649p2.get()) {
                    return;
                }
                b bVar = new b(this);
                if (androidx.compose.animation.core.a2.a(this.f101647p0, null, bVar)) {
                    this.M.b(bVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    static final class d<T, B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.subjects.j<T> f101650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final B f101651b;

        d(io.reactivex.subjects.j<T> jVar, B b10) {
            this.f101650a = jVar;
            this.f101651b = b10;
        }
    }

    public i4(io.reactivex.g0<T> g0Var, io.reactivex.g0<B> g0Var2, qb.o<? super B, ? extends io.reactivex.g0<V>> oVar, int i10) {
        super(g0Var);
        this.f101640b = g0Var2;
        this.f101641c = oVar;
        this.f101642d = i10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var) {
        this.f101221a.b(new c(new io.reactivex.observers.m(i0Var, false), this.f101640b, this.f101641c, this.f101642d));
    }
}