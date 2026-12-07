package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableWindowBoundarySelector.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x4<T, B, V> extends io.reactivex.internal.operators.flowable.a<T, io.reactivex.l<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<B> f100495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super B, ? extends org.reactivestreams.u<V>> f100496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f100497d;

    /* JADX INFO: compiled from: FlowableWindowBoundarySelector.java */
    static final class a<T, V> extends io.reactivex.subscribers.b<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<T, ?, V> f100498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.processors.h<T> f100499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f100500d;

        a(c<T, ?, V> cVar, io.reactivex.processors.h<T> hVar) {
            this.f100498b = cVar;
            this.f100499c = hVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100500d) {
                return;
            }
            this.f100500d = true;
            this.f100498b.j(this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100500d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100500d = true;
                this.f100498b.l(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(V v10) {
            dispose();
            onComplete();
        }
    }

    /* JADX INFO: compiled from: FlowableWindowBoundarySelector.java */
    static final class b<T, B> extends io.reactivex.subscribers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<T, B, ?> f100501b;

        b(c<T, B, ?> cVar) {
            this.f100501b = cVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100501b.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100501b.l(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(B b10) {
            this.f100501b.m(b10);
        }
    }

    /* JADX INFO: compiled from: FlowableWindowBoundarySelector.java */
    static final class c<T, B, V> extends io.reactivex.internal.subscribers.n<T, Object, io.reactivex.l<T>> implements org.reactivestreams.w {
        final org.reactivestreams.u<B> D2;
        final qb.o<? super B, ? extends org.reactivestreams.u<V>> E2;
        final int F2;
        final io.reactivex.disposables.b G2;
        org.reactivestreams.w H2;
        final AtomicReference<io.reactivex.disposables.c> I2;
        final List<io.reactivex.processors.h<T>> J2;
        final AtomicLong K2;
        final AtomicBoolean L2;

        c(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, org.reactivestreams.u<B> uVar, qb.o<? super B, ? extends org.reactivestreams.u<V>> oVar, int i10) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.I2 = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.K2 = atomicLong;
            this.L2 = new AtomicBoolean();
            this.D2 = uVar;
            this.E2 = oVar;
            this.F2 = i10;
            this.G2 = new io.reactivex.disposables.b();
            this.J2 = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.L2.compareAndSet(false, true)) {
                io.reactivex.internal.disposables.d.a(this.I2);
                if (this.K2.decrementAndGet() == 0) {
                    this.H2.cancel();
                }
            }
        }

        void dispose() {
            this.G2.dispose();
            io.reactivex.internal.disposables.d.a(this.I2);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void j(a<T, V> aVar) {
            this.G2.b(aVar);
            this.f103263z2.offer((U) new d(aVar.f100499c, null));
            if (b()) {
                k();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void k() {
            rb.o oVar = this.f103263z2;
            org.reactivestreams.v<? super V> vVar = this.f103262y2;
            List<io.reactivex.processors.h<T>> list = this.J2;
            int iA = 1;
            while (true) {
                boolean z10 = this.B2;
                Object objPoll = oVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    dispose();
                    Throwable th = this.C2;
                    if (th != null) {
                        Iterator<io.reactivex.processors.h<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<io.reactivex.processors.h<T>> it2 = list.iterator();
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
                    io.reactivex.processors.h<T> hVar = dVar.f100502a;
                    if (hVar != null) {
                        if (list.remove(hVar)) {
                            dVar.f100502a.onComplete();
                            if (this.K2.decrementAndGet() == 0) {
                                dispose();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.L2.get()) {
                        io.reactivex.processors.h<T> hVarK = io.reactivex.processors.h.k(this.F2);
                        long jRequested = requested();
                        if (jRequested != 0) {
                            list.add(hVarK);
                            vVar.onNext(hVarK);
                            if (jRequested != Long.MAX_VALUE) {
                                d(1L);
                            }
                            try {
                                org.reactivestreams.u<V> uVarApply = this.E2.apply(dVar.f100503b);
                                io.reactivex.internal.functions.b.g(uVarApply, "The publisher supplied is null");
                                org.reactivestreams.u<V> uVar = uVarApply;
                                a aVar = new a(this, hVarK);
                                if (this.G2.c(aVar)) {
                                    this.K2.getAndIncrement();
                                    uVar.subscribe(aVar);
                                }
                            } catch (Throwable th2) {
                                cancel();
                                vVar.onError(th2);
                            }
                        } else {
                            cancel();
                            vVar.onError(new MissingBackpressureException("Could not deliver new window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator<io.reactivex.processors.h<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
        }

        void l(Throwable th) {
            this.H2.cancel();
            this.G2.dispose();
            io.reactivex.internal.disposables.d.a(this.I2);
            this.f103262y2.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void m(B b10) {
            this.f103263z2.offer((U) new d(null, b10));
            if (b()) {
                k();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.B2) {
                return;
            }
            this.B2 = true;
            if (b()) {
                k();
            }
            if (this.K2.decrementAndGet() == 0) {
                this.G2.dispose();
            }
            this.f103262y2.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.B2) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.C2 = th;
            this.B2 = true;
            if (b()) {
                k();
            }
            if (this.K2.decrementAndGet() == 0) {
                this.G2.dispose();
            }
            this.f103262y2.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.B2) {
                return;
            }
            if (f()) {
                Iterator<io.reactivex.processors.h<T>> it = this.J2.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t10);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f103263z2.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            k();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.H2, wVar)) {
                this.H2 = wVar;
                this.f103262y2.onSubscribe(this);
                if (this.L2.get()) {
                    return;
                }
                b bVar = new b(this);
                if (androidx.compose.animation.core.a2.a(this.I2, null, bVar)) {
                    wVar.request(Long.MAX_VALUE);
                    this.D2.subscribe(bVar);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }
    }

    /* JADX INFO: compiled from: FlowableWindowBoundarySelector.java */
    static final class d<T, B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.processors.h<T> f100502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final B f100503b;

        d(io.reactivex.processors.h<T> hVar, B b10) {
            this.f100502a = hVar;
            this.f100503b = b10;
        }
    }

    public x4(io.reactivex.l<T> lVar, org.reactivestreams.u<B> uVar, qb.o<? super B, ? extends org.reactivestreams.u<V>> oVar, int i10) {
        super(lVar);
        this.f100495b = uVar;
        this.f100496c = oVar;
        this.f100497d = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super io.reactivex.l<T>> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new c(new io.reactivex.subscribers.e(vVar, false), this.f100495b, this.f100496c, this.f100497d));
    }
}