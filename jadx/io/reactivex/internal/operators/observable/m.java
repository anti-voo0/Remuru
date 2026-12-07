package io.reactivex.internal.operators.observable;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ObservableBuffer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T, U extends Collection<? super T>> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f101834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f101835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Callable<U> f101836d;

    /* JADX INFO: compiled from: ObservableBuffer.java */
    static final class a<T, U extends Collection<? super T>> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super U> f101837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f101838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Callable<U> f101839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        U f101840d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f101841e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f101842f;

        a(io.reactivex.i0<? super U> i0Var, int i10, Callable<U> callable) {
            this.f101837a = i0Var;
            this.f101838b = i10;
            this.f101839c = callable;
        }

        boolean a() {
            try {
                U uCall = this.f101839c.call();
                io.reactivex.internal.functions.b.g(uCall, "Empty buffer supplied");
                this.f101840d = uCall;
                return true;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101840d = null;
                io.reactivex.disposables.c cVar = this.f101842f;
                if (cVar == null) {
                    io.reactivex.internal.disposables.e.k(th, this.f101837a);
                    return false;
                }
                cVar.dispose();
                this.f101837a.onError(th);
                return false;
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101842f.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101842f.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            U u10 = this.f101840d;
            if (u10 != null) {
                this.f101840d = null;
                if (!u10.isEmpty()) {
                    this.f101837a.onNext(u10);
                }
                this.f101837a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101840d = null;
            this.f101837a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            U u10 = this.f101840d;
            if (u10 != null) {
                u10.add(t10);
                int i10 = this.f101841e + 1;
                this.f101841e = i10;
                if (i10 >= this.f101838b) {
                    this.f101837a.onNext(u10);
                    this.f101841e = 0;
                    a();
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101842f, cVar)) {
                this.f101842f = cVar;
                this.f101837a.onSubscribe(this);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableBuffer.java */
    static final class b<T, U extends Collection<? super T>> extends AtomicBoolean implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f101843h = -8223395059921494546L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super U> f101844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f101845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Callable<U> f101847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f101848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final ArrayDeque<U> f101849f = new ArrayDeque<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f101850g;

        b(io.reactivex.i0<? super U> i0Var, int i10, int i11, Callable<U> callable) {
            this.f101844a = i0Var;
            this.f101845b = i10;
            this.f101846c = i11;
            this.f101847d = callable;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101848e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101848e.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            while (!this.f101849f.isEmpty()) {
                this.f101844a.onNext(this.f101849f.poll());
            }
            this.f101844a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101849f.clear();
            this.f101844a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            long j10 = this.f101850g;
            this.f101850g = 1 + j10;
            if (j10 % ((long) this.f101846c) == 0) {
                try {
                    U uCall = this.f101847d.call();
                    io.reactivex.internal.functions.b.g(uCall, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                    this.f101849f.offer(uCall);
                } catch (Throwable th) {
                    this.f101849f.clear();
                    this.f101848e.dispose();
                    this.f101844a.onError(th);
                    return;
                }
            }
            Iterator<U> it = this.f101849f.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t10);
                if (this.f101845b <= next.size()) {
                    it.remove();
                    this.f101844a.onNext(next);
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101848e, cVar)) {
                this.f101848e = cVar;
                this.f101844a.onSubscribe(this);
            }
        }
    }

    public m(io.reactivex.g0<T> g0Var, int i10, int i11, Callable<U> callable) {
        super(g0Var);
        this.f101834b = i10;
        this.f101835c = i11;
        this.f101836d = callable;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super U> i0Var) {
        int i10 = this.f101835c;
        int i11 = this.f101834b;
        if (i10 != i11) {
            this.f101221a.b(new b(i0Var, this.f101834b, this.f101835c, this.f101836d));
            return;
        }
        a aVar = new a(i0Var, i11, this.f101836d);
        if (aVar.a()) {
            this.f101221a.b(aVar);
        }
    }
}