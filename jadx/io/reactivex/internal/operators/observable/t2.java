package io.reactivex.internal.operators.observable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableReplay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t2<T> extends io.reactivex.observables.a<T> implements rb.g<T>, io.reactivex.internal.disposables.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final b f102223e = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f102224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<j<T>> f102225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b<T> f102226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.g0<T> f102227d;

    /* JADX INFO: compiled from: ObservableReplay.java */
    static abstract class a<T> extends AtomicReference<f> implements h<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102228c = 2346567790059478686L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f f102229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f102230b;

        a() {
            f fVar = new f(null);
            this.f102229a = fVar;
            set(fVar);
        }

        final void a(f fVar) {
            this.f102229a.set(fVar);
            this.f102229a = fVar;
            this.f102230b++;
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public final void b() {
            a(new f(f(io.reactivex.internal.util.q.COMPLETE)));
            p();
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public final void c(T t10) {
            a(new f(f(t10)));
            o();
        }

        final void d(Collection<? super T> collection) {
            f fVarG = g();
            while (true) {
                fVarG = fVarG.get();
                if (fVarG == null) {
                    return;
                }
                a0.d dVar = (Object) j(fVarG.f102240a);
                if (io.reactivex.internal.util.q.l(dVar) || io.reactivex.internal.util.q.n(dVar)) {
                    return;
                } else {
                    collection.add(dVar);
                }
            }
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public final void e(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                f fVarG = (f) dVar.f102235c;
                if (fVarG == null) {
                    fVarG = g();
                    dVar.f102235c = fVarG;
                }
                while (!dVar.f102236d) {
                    f fVar = fVarG.get();
                    if (fVar == null) {
                        dVar.f102235c = fVarG;
                        iAddAndGet = dVar.addAndGet(-iAddAndGet);
                    } else {
                        if (io.reactivex.internal.util.q.a(j(fVar.f102240a), dVar.f102234b)) {
                            dVar.f102235c = null;
                            return;
                        }
                        fVarG = fVar;
                    }
                }
                dVar.f102235c = null;
                return;
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public final void error(Throwable th) {
            a(new f(f(io.reactivex.internal.util.q.g(th))));
            p();
        }

        Object f(Object obj) {
            return obj;
        }

        f g() {
            return get();
        }

        boolean h() {
            Object obj = this.f102229a.f102240a;
            return obj != null && io.reactivex.internal.util.q.l(j(obj));
        }

        boolean i() {
            Object obj = this.f102229a.f102240a;
            return obj != null && io.reactivex.internal.util.q.n(j(obj));
        }

        Object j(Object obj) {
            return obj;
        }

        final void k() {
            this.f102230b--;
            set(get().get());
        }

        final void l(int i10) {
            f fVar = get();
            while (i10 > 0) {
                fVar = fVar.get();
                i10--;
                this.f102230b--;
            }
            set(fVar);
            f fVar2 = get();
            if (fVar2.get() == null) {
                this.f102229a = fVar2;
            }
        }

        final void m(f fVar) {
            set(fVar);
        }

        final void n() {
            f fVar = get();
            if (fVar.f102240a != null) {
                f fVar2 = new f(null);
                fVar2.lazySet(fVar.get());
                set(fVar2);
            }
        }

        abstract void o();

        void p() {
            n();
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    interface b<T> {
        h<T> call();
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class c<R> implements qb.g<io.reactivex.disposables.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p4<R> f102231a;

        c(p4<R> p4Var) {
            this.f102231a = p4Var;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.c cVar) {
            p4<R> p4Var = this.f102231a;
            p4Var.getClass();
            io.reactivex.internal.disposables.d.e(p4Var, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class d<T> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102232e = 2728361546769921047L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j<T> f102233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f102235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f102236d;

        d(j<T> jVar, io.reactivex.i0<? super T> i0Var) {
            this.f102233a = jVar;
            this.f102234b = i0Var;
        }

        <U> U a() {
            return (U) this.f102235c;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102236d) {
                return;
            }
            this.f102236d = true;
            this.f102233a.b(this);
            this.f102235c = null;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102236d;
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class e<R, U> extends io.reactivex.b0<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Callable<? extends io.reactivex.observables.a<U>> f102237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qb.o<? super io.reactivex.b0<U>, ? extends io.reactivex.g0<R>> f102238b;

        e(Callable<? extends io.reactivex.observables.a<U>> callable, qb.o<? super io.reactivex.b0<U>, ? extends io.reactivex.g0<R>> oVar) {
            this.f102237a = callable;
            this.f102238b = oVar;
        }

        @Override // io.reactivex.b0
        protected void H5(io.reactivex.i0<? super R> i0Var) {
            try {
                io.reactivex.observables.a<U> aVarCall = this.f102237a.call();
                io.reactivex.internal.functions.b.g(aVarCall, "The connectableFactory returned a null ConnectableObservable");
                io.reactivex.observables.a<U> aVar = aVarCall;
                io.reactivex.g0<R> g0VarApply = this.f102238b.apply(aVar);
                io.reactivex.internal.functions.b.g(g0VarApply, "The selector returned a null ObservableSource");
                io.reactivex.g0<R> g0Var = g0VarApply;
                p4 p4Var = new p4(i0Var);
                g0Var.b(p4Var);
                aVar.l8(new c(p4Var));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.disposables.e.k(th, i0Var);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class f extends AtomicReference<f> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f102239b = 245354315435971818L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f102240a;

        f(Object obj) {
            this.f102240a = obj;
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class g<T> extends io.reactivex.observables.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.observables.a<T> f102241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.b0<T> f102242b;

        g(io.reactivex.observables.a<T> aVar, io.reactivex.b0<T> b0Var) {
            this.f102241a = aVar;
            this.f102242b = b0Var;
        }

        @Override // io.reactivex.b0
        protected void H5(io.reactivex.i0<? super T> i0Var) {
            this.f102242b.b(i0Var);
        }

        @Override // io.reactivex.observables.a
        public void l8(qb.g<? super io.reactivex.disposables.c> gVar) {
            this.f102241a.l8(gVar);
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    interface h<T> {
        void b();

        void c(T t10);

        void e(d<T> dVar);

        void error(Throwable th);
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class i<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f102243a;

        i(int i10) {
            this.f102243a = i10;
        }

        @Override // io.reactivex.internal.operators.observable.t2.b
        public h<T> call() {
            return new n(this.f102243a);
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class j<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102244e = -533785617179540163L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final d[] f102245f = new d[0];

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final d[] f102246g = new d[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h<T> f102247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f102248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<d[]> f102249c = new AtomicReference<>(f102245f);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f102250d = new AtomicBoolean();

        j(h<T> hVar) {
            this.f102247a = hVar;
        }

        boolean a(d<T> dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.f102249c.get();
                if (dVarArr == f102246g) {
                    return false;
                }
                int length = dVarArr.length;
                dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = dVar;
            } while (!androidx.compose.animation.core.a2.a(this.f102249c, dVarArr, dVarArr2));
            return true;
        }

        void b(d<T> dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.f102249c.get();
                int length = dVarArr.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (dVarArr[i10].equals(dVar)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    dVarArr2 = f102245f;
                } else {
                    d[] dVarArr3 = new d[length - 1];
                    System.arraycopy(dVarArr, 0, dVarArr3, 0, i10);
                    System.arraycopy(dVarArr, i10 + 1, dVarArr3, i10, (length - i10) - 1);
                    dVarArr2 = dVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f102249c, dVarArr, dVarArr2));
        }

        void c() {
            for (d<T> dVar : this.f102249c.get()) {
                this.f102247a.e(dVar);
            }
        }

        void d() {
            for (d<T> dVar : this.f102249c.getAndSet(f102246g)) {
                this.f102247a.e(dVar);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102249c.set(f102246g);
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102249c.get() == f102246g;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102248b) {
                return;
            }
            this.f102248b = true;
            this.f102247a.b();
            d();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102248b) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102248b = true;
            this.f102247a.error(th);
            d();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102248b) {
                return;
            }
            this.f102247a.c(t10);
            c();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                c();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class k<T> implements io.reactivex.g0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference<j<T>> f102251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b<T> f102252b;

        k(AtomicReference<j<T>> atomicReference, b<T> bVar) {
            this.f102251a = atomicReference;
            this.f102252b = bVar;
        }

        @Override // io.reactivex.g0
        public void b(io.reactivex.i0<? super T> i0Var) {
            j<T> jVar;
            while (true) {
                jVar = this.f102251a.get();
                if (jVar != null) {
                    break;
                }
                j<T> jVar2 = new j<>(this.f102252b.call());
                if (androidx.compose.animation.core.a2.a(this.f102251a, null, jVar2)) {
                    jVar = jVar2;
                    break;
                }
            }
            d<T> dVar = new d<>(jVar, i0Var);
            i0Var.onSubscribe(dVar);
            jVar.a(dVar);
            if (dVar.f102236d) {
                jVar.b(dVar);
            } else {
                jVar.f102247a.e(dVar);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class l<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f102253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f102254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TimeUnit f102255c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final io.reactivex.j0 f102256d;

        l(int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f102253a = i10;
            this.f102254b = j10;
            this.f102255c = timeUnit;
            this.f102256d = j0Var;
        }

        @Override // io.reactivex.internal.operators.observable.t2.b
        public h<T> call() {
            return new m(this.f102253a, this.f102254b, this.f102255c, this.f102256d);
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class m<T> extends a<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102257h = 3457957419649567404L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.j0 f102258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f102259e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final TimeUnit f102260f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f102261g;

        m(int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f102258d = j0Var;
            this.f102261g = i10;
            this.f102259e = j10;
            this.f102260f = timeUnit;
        }

        @Override // io.reactivex.internal.operators.observable.t2.a
        Object f(Object obj) {
            return new io.reactivex.schedulers.d(obj, this.f102258d.e(this.f102260f), this.f102260f);
        }

        @Override // io.reactivex.internal.operators.observable.t2.a
        f g() {
            f fVar;
            long jE = this.f102258d.e(this.f102260f) - this.f102259e;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null) {
                    break;
                }
                io.reactivex.schedulers.d dVar = (io.reactivex.schedulers.d) fVar2.f102240a;
                if (io.reactivex.internal.util.q.l(dVar.d()) || io.reactivex.internal.util.q.n(dVar.d()) || dVar.a() > jE) {
                    break;
                }
                fVar3 = fVar2.get();
            }
            return fVar;
        }

        @Override // io.reactivex.internal.operators.observable.t2.a
        Object j(Object obj) {
            return ((io.reactivex.schedulers.d) obj).d();
        }

        @Override // io.reactivex.internal.operators.observable.t2.a
        void o() {
            f fVar;
            long jE = this.f102258d.e(this.f102260f) - this.f102259e;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i10 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null) {
                    break;
                }
                int i11 = this.f102230b;
                if (i11 > this.f102261g && i11 > 1) {
                    i10++;
                    this.f102230b = i11 - 1;
                    fVar3 = fVar2.get();
                } else {
                    if (((io.reactivex.schedulers.d) fVar2.f102240a).a() > jE) {
                        break;
                    }
                    i10++;
                    this.f102230b--;
                    fVar3 = fVar2.get();
                }
            }
            if (i10 != 0) {
                set(fVar);
            }
        }

        @Override // io.reactivex.internal.operators.observable.t2.a
        void p() {
            f fVar;
            long jE = this.f102258d.e(this.f102260f) - this.f102259e;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i10 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null || this.f102230b <= 1 || ((io.reactivex.schedulers.d) fVar2.f102240a).a() > jE) {
                    break;
                }
                i10++;
                this.f102230b--;
                fVar3 = fVar2.get();
            }
            if (i10 != 0) {
                set(fVar);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class n<T> extends a<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102262e = -5898283885385201806L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f102263d;

        n(int i10) {
            this.f102263d = i10;
        }

        @Override // io.reactivex.internal.operators.observable.t2.a
        void o() {
            if (this.f102230b > this.f102263d) {
                k();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class o implements b<Object> {
        o() {
        }

        @Override // io.reactivex.internal.operators.observable.t2.b
        public h<Object> call() {
            return new p(16);
        }
    }

    /* JADX INFO: compiled from: ObservableReplay.java */
    static final class p<T> extends ArrayList<Object> implements h<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f102264b = 7063189396499112664L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile int f102265a;

        p(int i10) {
            super(i10);
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public void b() {
            add(io.reactivex.internal.util.q.COMPLETE);
            this.f102265a++;
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public void c(T t10) {
            add(t10);
            this.f102265a++;
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public void e(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            io.reactivex.i0<? super T> i0Var = dVar.f102234b;
            int iAddAndGet = 1;
            while (!dVar.f102236d) {
                int i10 = this.f102265a;
                Integer num = (Integer) dVar.f102235c;
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i10) {
                    if (io.reactivex.internal.util.q.a(get(iIntValue), i0Var) || dVar.f102236d) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                dVar.f102235c = Integer.valueOf(iIntValue);
                iAddAndGet = dVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.observable.t2.h
        public void error(Throwable th) {
            add(io.reactivex.internal.util.q.g(th));
            this.f102265a++;
        }
    }

    private t2(io.reactivex.g0<T> g0Var, io.reactivex.g0<T> g0Var2, AtomicReference<j<T>> atomicReference, b<T> bVar) {
        this.f102227d = g0Var;
        this.f102224a = g0Var2;
        this.f102225b = atomicReference;
        this.f102226c = bVar;
    }

    public static <T> io.reactivex.observables.a<T> t8(io.reactivex.g0<T> g0Var, int i10) {
        return i10 == Integer.MAX_VALUE ? w8(g0Var, f102223e) : w8(g0Var, new i(i10));
    }

    public static <T> io.reactivex.observables.a<T> u8(io.reactivex.g0<T> g0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        return v8(g0Var, j10, timeUnit, j0Var, Integer.MAX_VALUE);
    }

    public static <T> io.reactivex.observables.a<T> v8(io.reactivex.g0<T> g0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10) {
        return w8(g0Var, new l(i10, j10, timeUnit, j0Var));
    }

    static <T> io.reactivex.observables.a<T> w8(io.reactivex.g0<T> g0Var, b<T> bVar) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.U(new t2(new k(atomicReference, bVar), g0Var, atomicReference, bVar));
    }

    public static <T> io.reactivex.observables.a<T> x8(io.reactivex.g0<? extends T> g0Var) {
        return w8(g0Var, f102223e);
    }

    public static <U, R> io.reactivex.b0<R> y8(Callable<? extends io.reactivex.observables.a<U>> callable, qb.o<? super io.reactivex.b0<U>, ? extends io.reactivex.g0<R>> oVar) {
        return io.reactivex.plugins.a.R(new e(callable, oVar));
    }

    public static <T> io.reactivex.observables.a<T> z8(io.reactivex.observables.a<T> aVar, io.reactivex.j0 j0Var) {
        return io.reactivex.plugins.a.U(new g(aVar, aVar.a4(j0Var)));
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f102227d.b(i0Var);
    }

    @Override // io.reactivex.internal.disposables.g
    public void c(io.reactivex.disposables.c cVar) {
        androidx.compose.animation.core.a2.a(this.f102225b, (j) cVar, null);
    }

    @Override // io.reactivex.observables.a
    public void l8(qb.g<? super io.reactivex.disposables.c> gVar) {
        j<T> jVar;
        while (true) {
            jVar = this.f102225b.get();
            if (jVar != null && !jVar.isDisposed()) {
                break;
            }
            j<T> jVar2 = new j<>(this.f102226c.call());
            if (androidx.compose.animation.core.a2.a(this.f102225b, jVar, jVar2)) {
                jVar = jVar2;
                break;
            }
        }
        boolean z10 = !jVar.f102250d.get() && jVar.f102250d.compareAndSet(false, true);
        try {
            gVar.accept(jVar);
            if (z10) {
                this.f102224a.b(jVar);
            }
        } catch (Throwable th) {
            if (z10) {
                jVar.f102250d.compareAndSet(true, false);
            }
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Override // rb.g
    public io.reactivex.g0<T> source() {
        return this.f102224a;
    }
}