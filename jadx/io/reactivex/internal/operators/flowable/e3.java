package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableRepeatUntil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.e f99247b;

    /* JADX INFO: compiled from: FlowableRepeatUntil.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99248f = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.subscriptions.i f99250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final org.reactivestreams.u<? extends T> f99251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.e f99252d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f99253e;

        a(org.reactivestreams.v<? super T> vVar, qb.e eVar, io.reactivex.internal.subscriptions.i iVar, org.reactivestreams.u<? extends T> uVar) {
            this.f99249a = vVar;
            this.f99250b = iVar;
            this.f99251c = uVar;
            this.f99252d = eVar;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f99250b.e()) {
                    long j10 = this.f99253e;
                    if (j10 != 0) {
                        this.f99253e = 0L;
                        this.f99250b.g(j10);
                    }
                    this.f99251c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            try {
                if (this.f99252d.getAsBoolean()) {
                    this.f99249a.onComplete();
                } else {
                    a();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99249a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99249a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99253e++;
            this.f99249a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            this.f99250b.h(wVar);
        }
    }

    public e3(io.reactivex.l<T> lVar, qb.e eVar) {
        super(lVar);
        this.f99247b = eVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.subscriptions.i iVar = new io.reactivex.internal.subscriptions.i(false);
        vVar.onSubscribe(iVar);
        new a(vVar, this.f99247b, iVar, this.f98956a).a();
    }
}