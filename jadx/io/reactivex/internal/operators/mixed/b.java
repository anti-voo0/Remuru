package io.reactivex.internal.operators.mixed;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.u;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: CompletableAndThenPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f100972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final u<? extends R> f100973b;

    public b(io.reactivex.i iVar, u<? extends R> uVar) {
        this.f100972a = iVar;
        this.f100973b = uVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super R> vVar) {
        this.f100972a.subscribe(new a(vVar, this.f100973b));
    }

    /* JADX INFO: compiled from: CompletableAndThenPublisher.java */
    static final class a<R> extends AtomicReference<w> implements io.reactivex.q<R>, io.reactivex.f, w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100974e = -8948264376121066672L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f100975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        u<? extends R> f100976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f100978d = new AtomicLong();

        a(v<? super R> vVar, u<? extends R> uVar) {
            this.f100975a = vVar;
            this.f100976b = uVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100977c.dispose();
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            u<? extends R> uVar = this.f100976b;
            if (uVar == null) {
                this.f100975a.onComplete();
            } else {
                this.f100976b = null;
                uVar.subscribe(this);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100975a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(R r10) {
            this.f100975a.onNext(r10);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100977c, cVar)) {
                this.f100977c = cVar;
                this.f100975a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this, this.f100978d, j10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            io.reactivex.internal.subscriptions.j.c(this, this.f100978d, wVar);
        }
    }
}