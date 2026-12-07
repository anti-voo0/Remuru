package io.reactivex.internal.operators.observable;

import io.reactivex.internal.operators.observable.a4;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableTimeout.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z3<T, U, V> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<U> f102568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.g0<V>> f102569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f102570d;

    /* JADX INFO: compiled from: ObservableTimeout.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102571c = 8708641127342403073L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f102572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102573b;

        a(long j10, d dVar) {
            this.f102573b = j10;
            this.f102572a = dVar;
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
            Object obj = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (obj != dVar) {
                lazySet(dVar);
                this.f102572a.b(this.f102573b);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            Object obj = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (obj == dVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                lazySet(dVar);
                this.f102572a.a(this.f102573b, th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            io.reactivex.disposables.c cVar = (io.reactivex.disposables.c) get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar != dVar) {
                cVar.dispose();
                lazySet(dVar);
                this.f102572a.b(this.f102573b);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeout.java */
    static final class b<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.disposables.c, d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f102574g = -7508389464265974549L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<?>> f102576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f102577c = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f102578d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102579e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.g0<? extends T> f102580f;

        b(io.reactivex.i0<? super T> i0Var, qb.o<? super T, ? extends io.reactivex.g0<?>> oVar, io.reactivex.g0<? extends T> g0Var) {
            this.f102575a = i0Var;
            this.f102576b = oVar;
            this.f102580f = g0Var;
        }

        @Override // io.reactivex.internal.operators.observable.z3.d
        public void a(long j10, Throwable th) {
            if (!this.f102578d.compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this);
                this.f102575a.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.a4.d
        public void b(long j10) {
            if (this.f102578d.compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.disposables.d.a(this.f102579e);
                io.reactivex.g0<? extends T> g0Var = this.f102580f;
                this.f102580f = null;
                g0Var.b(new a4.a(this.f102575a, this));
            }
        }

        void c(io.reactivex.g0<?> g0Var) {
            if (g0Var != null) {
                a aVar = new a(0L, this);
                io.reactivex.internal.disposables.h hVar = this.f102577c;
                hVar.getClass();
                if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                    g0Var.b(aVar);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102579e);
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.disposables.h hVar = this.f102577c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102578d.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f102577c;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f102575a.onComplete();
                io.reactivex.internal.disposables.h hVar2 = this.f102577c;
                hVar2.getClass();
                io.reactivex.internal.disposables.d.a(hVar2);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102578d.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f102577c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f102575a.onError(th);
            io.reactivex.internal.disposables.h hVar2 = this.f102577c;
            hVar2.getClass();
            io.reactivex.internal.disposables.d.a(hVar2);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            long j10 = this.f102578d.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (this.f102578d.compareAndSet(j10, j11)) {
                    io.reactivex.disposables.c cVar = this.f102577c.get();
                    if (cVar != null) {
                        cVar.dispose();
                    }
                    this.f102575a.onNext(t10);
                    try {
                        io.reactivex.g0<?> g0VarApply = this.f102576b.apply(t10);
                        io.reactivex.internal.functions.b.g(g0VarApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        io.reactivex.g0<?> g0Var = g0VarApply;
                        a aVar = new a(j11, this);
                        io.reactivex.internal.disposables.h hVar = this.f102577c;
                        hVar.getClass();
                        if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                            g0Var.b(aVar);
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f102579e.get().dispose();
                        this.f102578d.getAndSet(Long.MAX_VALUE);
                        this.f102575a.onError(th);
                    }
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f102579e, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeout.java */
    static final class c<T> extends AtomicLong implements io.reactivex.i0<T>, io.reactivex.disposables.c, d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102581e = 3764492702657003550L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<?>> f102583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f102584c = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102585d = new AtomicReference<>();

        c(io.reactivex.i0<? super T> i0Var, qb.o<? super T, ? extends io.reactivex.g0<?>> oVar) {
            this.f102582a = i0Var;
            this.f102583b = oVar;
        }

        @Override // io.reactivex.internal.operators.observable.z3.d
        public void a(long j10, Throwable th) {
            if (!compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f102585d);
                this.f102582a.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.a4.d
        public void b(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.disposables.d.a(this.f102585d);
                this.f102582a.onError(new TimeoutException());
            }
        }

        void c(io.reactivex.g0<?> g0Var) {
            if (g0Var != null) {
                a aVar = new a(0L, this);
                io.reactivex.internal.disposables.h hVar = this.f102584c;
                hVar.getClass();
                if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                    g0Var.b(aVar);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102585d);
            io.reactivex.internal.disposables.h hVar = this.f102584c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f102585d.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f102584c;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f102582a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f102584c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f102582a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    io.reactivex.disposables.c cVar = this.f102584c.get();
                    if (cVar != null) {
                        cVar.dispose();
                    }
                    this.f102582a.onNext(t10);
                    try {
                        io.reactivex.g0<?> g0VarApply = this.f102583b.apply(t10);
                        io.reactivex.internal.functions.b.g(g0VarApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        io.reactivex.g0<?> g0Var = g0VarApply;
                        a aVar = new a(j11, this);
                        io.reactivex.internal.disposables.h hVar = this.f102584c;
                        hVar.getClass();
                        if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                            g0Var.b(aVar);
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f102585d.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.f102582a.onError(th);
                    }
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f102585d, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeout.java */
    interface d extends a4.d {
        void a(long j10, Throwable th);
    }

    public z3(io.reactivex.b0<T> b0Var, io.reactivex.g0<U> g0Var, qb.o<? super T, ? extends io.reactivex.g0<V>> oVar, io.reactivex.g0<? extends T> g0Var2) {
        super(b0Var);
        this.f102568b = g0Var;
        this.f102569c = oVar;
        this.f102570d = g0Var2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        if (this.f102570d == null) {
            c cVar = new c(i0Var, this.f102569c);
            i0Var.onSubscribe(cVar);
            cVar.c(this.f102568b);
            this.f101221a.b(cVar);
            return;
        }
        b bVar = new b(i0Var, this.f102569c, this.f102570d);
        i0Var.onSubscribe(bVar);
        bVar.c(this.f102568b);
        this.f101221a.b(bVar);
    }
}