package io.reactivex.internal.operators.flowable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableReplay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g3<T> extends io.reactivex.flowables.a<T> implements rb.h<T>, io.reactivex.internal.disposables.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Callable f99362e = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f99363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<j<T>> f99364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<? extends g<T>> f99365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final org.reactivestreams.u<T> f99366d;

    /* JADX INFO: compiled from: FlowableReplay.java */
    static class a<T> extends AtomicReference<f> implements g<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f99367d = 2346567790059478686L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f f99368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f99369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f99370c;

        a() {
            f fVar = new f(null, 0L);
            this.f99368a = fVar;
            set(fVar);
        }

        final void a(f fVar) {
            this.f99368a.set(fVar);
            this.f99368a = fVar;
            this.f99369b++;
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public final void b() {
            Object objF = f(io.reactivex.internal.util.q.COMPLETE);
            long j10 = this.f99370c + 1;
            this.f99370c = j10;
            a(new f(objF, j10));
            p();
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public final void c(T t10) {
            Object objF = f(t10);
            long j10 = this.f99370c + 1;
            this.f99370c = j10;
            a(new f(objF, j10));
            o();
        }

        final void d(Collection<? super T> collection) {
            f fVarG = g();
            while (true) {
                fVarG = fVarG.get();
                if (fVarG == null) {
                    return;
                }
                a0.d dVar = (Object) j(fVarG.f99386a);
                if (io.reactivex.internal.util.q.l(dVar) || io.reactivex.internal.util.q.n(dVar)) {
                    return;
                } else {
                    collection.add(dVar);
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public final void e(d<T> dVar) {
            f fVar;
            synchronized (dVar) {
                try {
                    if (dVar.f99379e) {
                        dVar.f99380f = true;
                        return;
                    }
                    dVar.f99379e = true;
                    while (!dVar.isDisposed()) {
                        long j10 = dVar.get();
                        boolean z10 = j10 == Long.MAX_VALUE;
                        f fVarG = (f) dVar.f99377c;
                        if (fVarG == null) {
                            fVarG = g();
                            dVar.f99377c = fVarG;
                            io.reactivex.internal.util.d.a(dVar.f99378d, fVarG.f99387b);
                        }
                        long j11 = 0;
                        while (j10 != 0 && (fVar = fVarG.get()) != null) {
                            Object objJ = j(fVar.f99386a);
                            try {
                                if (io.reactivex.internal.util.q.b(objJ, dVar.f99376b)) {
                                    dVar.f99377c = null;
                                    return;
                                }
                                j11++;
                                j10--;
                                if (dVar.isDisposed()) {
                                    dVar.f99377c = null;
                                    return;
                                }
                                fVarG = fVar;
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                dVar.f99377c = null;
                                dVar.dispose();
                                if (io.reactivex.internal.util.q.n(objJ) || io.reactivex.internal.util.q.l(objJ)) {
                                    return;
                                }
                                dVar.f99376b.onError(th);
                                return;
                            }
                        }
                        if (j11 != 0) {
                            dVar.f99377c = fVarG;
                            if (!z10) {
                                io.reactivex.internal.util.d.f(dVar, j11);
                            }
                        }
                        synchronized (dVar) {
                            try {
                                if (!dVar.f99380f) {
                                    dVar.f99379e = false;
                                    return;
                                }
                                dVar.f99380f = false;
                            } finally {
                            }
                        }
                    }
                    dVar.f99377c = null;
                } finally {
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public final void error(Throwable th) {
            Object objF = f(io.reactivex.internal.util.q.g(th));
            long j10 = this.f99370c + 1;
            this.f99370c = j10;
            a(new f(objF, j10));
            p();
        }

        Object f(Object obj) {
            return obj;
        }

        f g() {
            return get();
        }

        boolean h() {
            Object obj = this.f99368a.f99386a;
            return obj != null && io.reactivex.internal.util.q.l(j(obj));
        }

        boolean i() {
            Object obj = this.f99368a.f99386a;
            return obj != null && io.reactivex.internal.util.q.n(j(obj));
        }

        Object j(Object obj) {
            return obj;
        }

        final void k() {
            f fVar = get().get();
            if (fVar == null) {
                throw new IllegalStateException("Empty list!");
            }
            this.f99369b--;
            set(fVar);
        }

        final void l(int i10) {
            f fVar = get();
            while (i10 > 0) {
                fVar = fVar.get();
                i10--;
                this.f99369b--;
            }
            set(fVar);
            f fVar2 = get();
            if (fVar2.get() == null) {
                this.f99368a = fVar2;
            }
        }

        final void m(f fVar) {
            set(fVar);
        }

        final void n() {
            f fVar = get();
            if (fVar.f99386a != null) {
                f fVar2 = new f(null, 0L);
                fVar2.lazySet(fVar.get());
                set(fVar2);
            }
        }

        void o() {
        }

        void p() {
            n();
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class b<T> extends io.reactivex.flowables.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.flowables.a<T> f99371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.l<T> f99372b;

        b(io.reactivex.flowables.a<T> aVar, io.reactivex.l<T> lVar) {
            this.f99371a = aVar;
            this.f99372b = lVar;
        }

        @Override // io.reactivex.flowables.a
        public void h(qb.g<? super io.reactivex.disposables.c> gVar) {
            this.f99371a.h(gVar);
        }

        @Override // io.reactivex.l
        protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
            this.f99372b.subscribe(vVar);
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class c implements Callable<Object> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new n(16);
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class d<T> extends AtomicLong implements org.reactivestreams.w, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99373g = -4453897557930727610L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final long f99374h = Long.MIN_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j<T> f99375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f99377c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f99378d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f99379e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f99380f;

        d(j<T> jVar, org.reactivestreams.v<? super T> vVar) {
            this.f99375a = jVar;
            this.f99376b = vVar;
        }

        <U> U a() {
            return (U) this.f99377c;
        }

        public long b(long j10) {
            return io.reactivex.internal.util.d.f(this, j10);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            dispose();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f99375a.c(this);
                this.f99375a.b();
                this.f99377c = null;
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (!io.reactivex.internal.subscriptions.j.j(j10) || io.reactivex.internal.util.d.b(this, j10) == Long.MIN_VALUE) {
                return;
            }
            io.reactivex.internal.util.d.a(this.f99378d, j10);
            this.f99375a.b();
            this.f99375a.f99394a.e(this);
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class e<R, U> extends io.reactivex.l<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Callable<? extends io.reactivex.flowables.a<U>> f99381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qb.o<? super io.reactivex.l<U>, ? extends org.reactivestreams.u<R>> f99382b;

        /* JADX INFO: compiled from: FlowableReplay.java */
        final class a implements qb.g<io.reactivex.disposables.c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final io.reactivex.internal.subscribers.v<R> f99383a;

            a(io.reactivex.internal.subscribers.v<R> vVar) {
                this.f99383a = vVar;
            }

            @Override // qb.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.subscribers.v<R> vVar = this.f99383a;
                vVar.getClass();
                io.reactivex.internal.disposables.d.e(vVar, cVar);
            }
        }

        e(Callable<? extends io.reactivex.flowables.a<U>> callable, qb.o<? super io.reactivex.l<U>, ? extends org.reactivestreams.u<R>> oVar) {
            this.f99381a = callable;
            this.f99382b = oVar;
        }

        @Override // io.reactivex.l
        protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
            try {
                io.reactivex.flowables.a<U> aVarCall = this.f99381a.call();
                io.reactivex.internal.functions.b.g(aVarCall, "The connectableFactory returned null");
                io.reactivex.flowables.a<U> aVar = aVarCall;
                try {
                    org.reactivestreams.u<R> uVarApply = this.f99382b.apply(aVar);
                    io.reactivex.internal.functions.b.g(uVarApply, "The selector returned a null Publisher");
                    org.reactivestreams.u<R> uVar = uVarApply;
                    io.reactivex.internal.subscribers.v vVar2 = new io.reactivex.internal.subscribers.v(vVar);
                    uVar.subscribe(vVar2);
                    aVar.h(new a(vVar2));
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.internal.subscriptions.g.b(th, vVar);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.internal.subscriptions.g.b(th2, vVar);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class f extends AtomicReference<f> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f99385c = 245354315435971818L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f99386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99387b;

        f(Object obj, long j10) {
            this.f99386a = obj;
            this.f99387b = j10;
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    interface g<T> {
        void b();

        void c(T t10);

        void e(d<T> dVar);

        void error(Throwable th);
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class h<T> implements Callable<g<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f99388a;

        h(int i10) {
            this.f99388a = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g<T> call() {
            return new m(this.f99388a);
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class i<T> implements org.reactivestreams.u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference<j<T>> f99389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callable<? extends g<T>> f99390b;

        i(AtomicReference<j<T>> atomicReference, Callable<? extends g<T>> callable) {
            this.f99389a = atomicReference;
            this.f99390b = callable;
        }

        @Override // org.reactivestreams.u
        public void subscribe(org.reactivestreams.v<? super T> vVar) {
            j<T> jVar;
            while (true) {
                jVar = this.f99389a.get();
                if (jVar != null) {
                    break;
                }
                try {
                    j<T> jVar2 = new j<>(this.f99390b.call());
                    if (androidx.compose.animation.core.a2.a(this.f99389a, null, jVar2)) {
                        jVar = jVar2;
                        break;
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.internal.subscriptions.g.b(th, vVar);
                    return;
                }
            }
            d<T> dVar = new d<>(jVar, vVar);
            vVar.onSubscribe(dVar);
            jVar.a(dVar);
            if (dVar.isDisposed()) {
                jVar.c(dVar);
            } else {
                jVar.b();
                jVar.f99394a.e(dVar);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class j<T> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99391h = 7224554242710036740L;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final d[] f99392i = new d[0];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final d[] f99393j = new d[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g<T> f99394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f99395b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f99399f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f99400g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicInteger f99398e = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<d<T>[]> f99396c = new AtomicReference<>(f99392i);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f99397d = new AtomicBoolean();

        j(g<T> gVar) {
            this.f99394a = gVar;
        }

        boolean a(d<T> dVar) {
            d<T>[] dVarArr;
            d[] dVarArr2;
            dVar.getClass();
            do {
                dVarArr = this.f99396c.get();
                if (dVarArr == f99393j) {
                    return false;
                }
                int length = dVarArr.length;
                dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = dVar;
            } while (!androidx.compose.animation.core.a2.a(this.f99396c, dVarArr, dVarArr2));
            return true;
        }

        void b() {
            if (this.f99398e.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (!isDisposed()) {
                d<T>[] dVarArr = this.f99396c.get();
                long j10 = this.f99399f;
                long jMax = j10;
                for (d<T> dVar : dVarArr) {
                    jMax = Math.max(jMax, dVar.f99378d.get());
                }
                long j11 = this.f99400g;
                org.reactivestreams.w wVar = get();
                long j12 = jMax - j10;
                if (j12 != 0) {
                    this.f99399f = jMax;
                    if (wVar == null) {
                        long j13 = j11 + j12;
                        if (j13 < 0) {
                            j13 = Long.MAX_VALUE;
                        }
                        this.f99400g = j13;
                    } else if (j11 != 0) {
                        this.f99400g = 0L;
                        wVar.request(j11 + j12);
                    } else {
                        wVar.request(j12);
                    }
                } else if (j11 != 0 && wVar != null) {
                    this.f99400g = 0L;
                    wVar.request(j11);
                }
                iAddAndGet = this.f99398e.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void c(d<T> dVar) {
            d<T>[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.f99396c.get();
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
                    dVarArr2 = f99392i;
                } else {
                    d[] dVarArr3 = new d[length - 1];
                    System.arraycopy(dVarArr, 0, dVarArr3, 0, i10);
                    System.arraycopy(dVarArr, i10 + 1, dVarArr3, i10, (length - i10) - 1);
                    dVarArr2 = dVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f99396c, dVarArr, dVarArr2));
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f99396c.set(f99393j);
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f99396c.get() == f99393j;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99395b) {
                return;
            }
            this.f99395b = true;
            this.f99394a.b();
            for (d<T> dVar : this.f99396c.getAndSet(f99393j)) {
                this.f99394a.e(dVar);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99395b) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99395b = true;
            this.f99394a.error(th);
            for (d<T> dVar : this.f99396c.getAndSet(f99393j)) {
                this.f99394a.e(dVar);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99395b) {
                return;
            }
            this.f99394a.c(t10);
            for (d<T> dVar : this.f99396c.get()) {
                this.f99394a.e(dVar);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
                b();
                for (d<T> dVar : this.f99396c.get()) {
                    this.f99394a.e(dVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class k<T> implements Callable<g<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f99401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f99402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TimeUnit f99403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final io.reactivex.j0 f99404d;

        k(int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f99401a = i10;
            this.f99402b = j10;
            this.f99403c = timeUnit;
            this.f99404d = j0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g<T> call() {
            return new l(this.f99401a, this.f99402b, this.f99403c, this.f99404d);
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class l<T> extends a<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99405i = 3457957419649567404L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.j0 f99406e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final long f99407f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final TimeUnit f99408g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f99409h;

        l(int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f99406e = j0Var;
            this.f99409h = i10;
            this.f99407f = j10;
            this.f99408g = timeUnit;
        }

        @Override // io.reactivex.internal.operators.flowable.g3.a
        Object f(Object obj) {
            return new io.reactivex.schedulers.d(obj, this.f99406e.e(this.f99408g), this.f99408g);
        }

        @Override // io.reactivex.internal.operators.flowable.g3.a
        f g() {
            f fVar;
            long jE = this.f99406e.e(this.f99408g) - this.f99407f;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null) {
                    break;
                }
                io.reactivex.schedulers.d dVar = (io.reactivex.schedulers.d) fVar2.f99386a;
                if (io.reactivex.internal.util.q.l(dVar.d()) || io.reactivex.internal.util.q.n(dVar.d()) || dVar.a() > jE) {
                    break;
                }
                fVar3 = fVar2.get();
            }
            return fVar;
        }

        @Override // io.reactivex.internal.operators.flowable.g3.a
        Object j(Object obj) {
            return ((io.reactivex.schedulers.d) obj).d();
        }

        @Override // io.reactivex.internal.operators.flowable.g3.a
        void o() {
            f fVar;
            long jE = this.f99406e.e(this.f99408g) - this.f99407f;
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
                int i11 = this.f99369b;
                if (i11 > this.f99409h && i11 > 1) {
                    i10++;
                    this.f99369b = i11 - 1;
                    fVar3 = fVar2.get();
                } else {
                    if (((io.reactivex.schedulers.d) fVar2.f99386a).a() > jE) {
                        break;
                    }
                    i10++;
                    this.f99369b--;
                    fVar3 = fVar2.get();
                }
            }
            if (i10 != 0) {
                set(fVar);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.g3.a
        void p() {
            f fVar;
            long jE = this.f99406e.e(this.f99408g) - this.f99407f;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i10 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null || this.f99369b <= 1 || ((io.reactivex.schedulers.d) fVar2.f99386a).a() > jE) {
                    break;
                }
                i10++;
                this.f99369b--;
                fVar3 = fVar2.get();
            }
            if (i10 != 0) {
                set(fVar);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class m<T> extends a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99410f = -5898283885385201806L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f99411e;

        m(int i10) {
            this.f99411e = i10;
        }

        @Override // io.reactivex.internal.operators.flowable.g3.a
        void o() {
            if (this.f99369b > this.f99411e) {
                k();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableReplay.java */
    static final class n<T> extends ArrayList<Object> implements g<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f99412b = 7063189396499112664L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile int f99413a;

        n(int i10) {
            super(i10);
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public void b() {
            add(io.reactivex.internal.util.q.COMPLETE);
            this.f99413a++;
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public void c(T t10) {
            add(t10);
            this.f99413a++;
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public void e(d<T> dVar) {
            synchronized (dVar) {
                try {
                    if (dVar.f99379e) {
                        dVar.f99380f = true;
                        return;
                    }
                    dVar.f99379e = true;
                    org.reactivestreams.v<? super T> vVar = dVar.f99376b;
                    while (!dVar.isDisposed()) {
                        int i10 = this.f99413a;
                        Integer num = (Integer) dVar.f99377c;
                        int iIntValue = num != null ? num.intValue() : 0;
                        long j10 = dVar.get();
                        long j11 = j10;
                        long j12 = 0;
                        while (j11 != 0 && iIntValue < i10) {
                            Object obj = get(iIntValue);
                            try {
                                if (io.reactivex.internal.util.q.b(obj, vVar) || dVar.isDisposed()) {
                                    return;
                                }
                                iIntValue++;
                                j11--;
                                j12++;
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                dVar.dispose();
                                if (io.reactivex.internal.util.q.n(obj) || io.reactivex.internal.util.q.l(obj)) {
                                    return;
                                }
                                vVar.onError(th);
                                return;
                            }
                        }
                        if (j12 != 0) {
                            dVar.f99377c = Integer.valueOf(iIntValue);
                            if (j10 != Long.MAX_VALUE) {
                                io.reactivex.internal.util.d.f(dVar, j12);
                            }
                        }
                        synchronized (dVar) {
                            try {
                                if (!dVar.f99380f) {
                                    dVar.f99379e = false;
                                    return;
                                }
                                dVar.f99380f = false;
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.g3.g
        public void error(Throwable th) {
            add(io.reactivex.internal.util.q.g(th));
            this.f99413a++;
        }
    }

    private g3(org.reactivestreams.u<T> uVar, io.reactivex.l<T> lVar, AtomicReference<j<T>> atomicReference, Callable<? extends g<T>> callable) {
        this.f99366d = uVar;
        this.f99363a = lVar;
        this.f99364b = atomicReference;
        this.f99365c = callable;
    }

    public static <T> io.reactivex.flowables.a<T> p(io.reactivex.l<T> lVar, int i10) {
        return i10 == Integer.MAX_VALUE ? s(lVar, f99362e) : s(lVar, new h(i10));
    }

    public static <T> io.reactivex.flowables.a<T> q(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        return r(lVar, j10, timeUnit, j0Var, Integer.MAX_VALUE);
    }

    public static <T> io.reactivex.flowables.a<T> r(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10) {
        return s(lVar, new k(i10, j10, timeUnit, j0Var));
    }

    static <T> io.reactivex.flowables.a<T> s(io.reactivex.l<T> lVar, Callable<? extends g<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.T(new g3(new i(atomicReference, callable), lVar, atomicReference, callable));
    }

    public static <T> io.reactivex.flowables.a<T> t(io.reactivex.l<? extends T> lVar) {
        return s(lVar, f99362e);
    }

    public static <U, R> io.reactivex.l<R> u(Callable<? extends io.reactivex.flowables.a<U>> callable, qb.o<? super io.reactivex.l<U>, ? extends org.reactivestreams.u<R>> oVar) {
        return new e(callable, oVar);
    }

    public static <T> io.reactivex.flowables.a<T> v(io.reactivex.flowables.a<T> aVar, io.reactivex.j0 j0Var) {
        return io.reactivex.plugins.a.T(new b(aVar, aVar.observeOn(j0Var)));
    }

    @Override // io.reactivex.internal.disposables.g
    public void c(io.reactivex.disposables.c cVar) {
        androidx.compose.animation.core.a2.a(this.f99364b, (j) cVar, null);
    }

    @Override // io.reactivex.flowables.a
    public void h(qb.g<? super io.reactivex.disposables.c> gVar) {
        j<T> jVar;
        while (true) {
            jVar = this.f99364b.get();
            if (jVar != null && !jVar.isDisposed()) {
                break;
            }
            try {
                j<T> jVar2 = new j<>(this.f99365c.call());
                if (androidx.compose.animation.core.a2.a(this.f99364b, jVar, jVar2)) {
                    jVar = jVar2;
                    break;
                }
            } finally {
                io.reactivex.exceptions.a.b(th);
                RuntimeException runtimeExceptionF = io.reactivex.internal.util.k.f(th);
            }
        }
        boolean z10 = !jVar.f99397d.get() && jVar.f99397d.compareAndSet(false, true);
        try {
            gVar.accept(jVar);
            if (z10) {
                this.f99363a.subscribe((io.reactivex.q) jVar);
            }
        } catch (Throwable th) {
            if (z10) {
                jVar.f99397d.compareAndSet(true, false);
            }
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Override // rb.h
    public org.reactivestreams.u<T> source() {
        return this.f99363a;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f99366d.subscribe(vVar);
    }
}