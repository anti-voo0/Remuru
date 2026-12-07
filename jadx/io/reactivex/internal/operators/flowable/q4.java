package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableTimer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q4 extends io.reactivex.l<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.j0 f100034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f100036c;

    /* JADX INFO: compiled from: FlowableTimer.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100037c = -2809475196591179431L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super Long> f100038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile boolean f100039b;

        a(org.reactivestreams.v<? super Long> vVar) {
            this.f100038a = vVar;
        }

        public void a(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.g(this, cVar);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                this.f100039b = true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != io.reactivex.internal.disposables.d.DISPOSED) {
                if (!this.f100039b) {
                    lazySet(io.reactivex.internal.disposables.e.INSTANCE);
                    this.f100038a.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
                } else {
                    this.f100038a.onNext(0L);
                    lazySet(io.reactivex.internal.disposables.e.INSTANCE);
                    this.f100038a.onComplete();
                }
            }
        }
    }

    public q4(long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f100035b = j10;
        this.f100036c = timeUnit;
        this.f100034a = j0Var;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super Long> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        io.reactivex.internal.disposables.d.g(aVar, this.f100034a.g(aVar, this.f100035b, this.f100036c));
    }
}