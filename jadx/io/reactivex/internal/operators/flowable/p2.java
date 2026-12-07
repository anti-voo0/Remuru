package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableOnBackpressureLatest.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: compiled from: FlowableOnBackpressureLatest.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99951h = 163080509307634843L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f99953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f99954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f99955d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f99956e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f99957f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference<T> f99958g = new AtomicReference<>();

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99952a = vVar;
        }

        boolean a(boolean z10, boolean z11, org.reactivestreams.v<?> vVar, AtomicReference<T> atomicReference) {
            if (this.f99956e) {
                atomicReference.lazySet(null);
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th = this.f99955d;
            if (th != null) {
                atomicReference.lazySet(null);
                vVar.onError(th);
                return true;
            }
            if (!z11) {
                return false;
            }
            vVar.onComplete();
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
        
            if (r7 != r1.get()) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
        
            r9 = r13.f99954c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
        
            if (r2.get() != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
        
            r10 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
        
            if (a(r9, r10, r0, r2) == false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
        
            if (r7 == 0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        
            io.reactivex.internal.util.d.e(r1, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
        
            r4 = addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super T> vVar = this.f99952a;
            AtomicLong atomicLong = this.f99957f;
            AtomicReference<T> atomicReference = this.f99958g;
            int iAddAndGet = 1;
            do {
                long j10 = 0;
                while (true) {
                    boolean z10 = false;
                    if (j10 == atomicLong.get()) {
                        break;
                    }
                    boolean z11 = this.f99954c;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z12 = andSet == null;
                    if (a(z11, z12, vVar, atomicReference)) {
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    vVar.onNext(andSet);
                    j10++;
                }
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99956e) {
                return;
            }
            this.f99956e = true;
            this.f99953b.cancel();
            if (getAndIncrement() == 0) {
                this.f99958g.lazySet(null);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99954c = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99955d = th;
            this.f99954c = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99958g.lazySet(t10);
            b();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99953b, wVar)) {
                this.f99953b = wVar;
                this.f99952a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99957f, j10);
                b();
            }
        }
    }

    public p2(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar));
    }
}