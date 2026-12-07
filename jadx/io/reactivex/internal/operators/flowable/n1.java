package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableGenerate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n1<T, S> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<S> f99773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<S, io.reactivex.k<T>, S> f99774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super S> f99775c;

    /* JADX INFO: compiled from: FlowableGenerate.java */
    static final class a<T, S> extends AtomicLong implements io.reactivex.k<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99776h = 7565982551505011832L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<S, ? super io.reactivex.k<T>, S> f99778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.g<? super S> f99779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        S f99780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f99781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f99782f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f99783g;

        a(org.reactivestreams.v<? super T> vVar, qb.c<S, ? super io.reactivex.k<T>, S> cVar, qb.g<? super S> gVar, S s10) {
            this.f99777a = vVar;
            this.f99778b = cVar;
            this.f99779c = gVar;
            this.f99780d = s10;
        }

        private void d(S s10) {
            try {
                this.f99779c.accept(s10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99781e) {
                return;
            }
            this.f99781e = true;
            if (io.reactivex.internal.util.d.a(this, 1L) == 0) {
                S s10 = this.f99780d;
                this.f99780d = null;
                d(s10);
            }
        }

        @Override // io.reactivex.k
        public void onComplete() {
            if (this.f99782f) {
                return;
            }
            this.f99782f = true;
            this.f99777a.onComplete();
        }

        @Override // io.reactivex.k
        public void onError(Throwable th) {
            if (this.f99782f) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f99782f = true;
            this.f99777a.onError(th);
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            if (this.f99782f) {
                return;
            }
            if (this.f99783g) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.f99783g = true;
                this.f99777a.onNext(t10);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        
            r9.f99780d = r0;
            r10 = addAndGet(-r4);
         */
        @Override // org.reactivestreams.w
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10) && io.reactivex.internal.util.d.a(this, j10) == 0) {
                S sApply = this.f99780d;
                qb.c<S, ? super io.reactivex.k<T>, S> cVar = this.f99778b;
                do {
                    long j11 = 0;
                    while (true) {
                        if (j11 == j10) {
                            j10 = get();
                            if (j11 == j10) {
                                break;
                            }
                        } else {
                            if (this.f99781e) {
                                this.f99780d = null;
                                d(sApply);
                                return;
                            }
                            this.f99783g = false;
                            try {
                                sApply = cVar.apply(sApply, this);
                                if (this.f99782f) {
                                    this.f99781e = true;
                                    this.f99780d = null;
                                    d(sApply);
                                    return;
                                }
                                j11++;
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                this.f99781e = true;
                                this.f99780d = null;
                                onError(th);
                                d(sApply);
                                return;
                            }
                        }
                    }
                } while (j10 != 0);
            }
        }
    }

    public n1(Callable<S> callable, qb.c<S, io.reactivex.k<T>, S> cVar, qb.g<? super S> gVar) {
        this.f99773a = callable;
        this.f99774b = cVar;
        this.f99775c = gVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        try {
            vVar.onSubscribe(new a(vVar, this.f99774b, this.f99775c, this.f99773a.call()));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}