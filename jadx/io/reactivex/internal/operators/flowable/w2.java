package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableRange.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w2 extends io.reactivex.l<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f100405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f100406b;

    /* JADX INFO: compiled from: FlowableRange.java */
    static abstract class a extends io.reactivex.internal.subscriptions.d<Integer> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100407e = -2252972430506210021L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f100408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f100409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f100410d;

        a(int i10, int i11) {
            this.f100409c = i10;
            this.f100408b = i11;
        }

        abstract void a();

        @Override // rb.o
        @pb.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer poll() {
            int i10 = this.f100409c;
            if (i10 == this.f100408b) {
                return null;
            }
            this.f100409c = i10 + 1;
            return Integer.valueOf(i10);
        }

        @Override // org.reactivestreams.w
        public final void cancel() {
            this.f100410d = true;
        }

        @Override // rb.o
        public final void clear() {
            this.f100409c = this.f100408b;
        }

        abstract void d(long j10);

        @Override // rb.k
        public final int e(int i10) {
            return i10 & 1;
        }

        @Override // rb.o
        public final boolean isEmpty() {
            return this.f100409c == this.f100408b;
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10) && io.reactivex.internal.util.d.a(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    d(j10);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowableRange.java */
    static final class b extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100411g = 2587302975077663557L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final rb.a<? super Integer> f100412f;

        b(rb.a<? super Integer> aVar, int i10, int i11) {
            super(i10, i11);
            this.f100412f = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.w2.a
        void a() {
            int i10 = this.f100408b;
            rb.a<? super Integer> aVar = this.f100412f;
            for (int i11 = this.f100409c; i11 != i10; i11++) {
                if (this.f100410d) {
                    return;
                }
                aVar.tryOnNext(Integer.valueOf(i11));
            }
            if (this.f100410d) {
                return;
            }
            aVar.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
        
            r9.f100409c = r1;
            r10 = addAndGet(-r5);
         */
        @Override // io.reactivex.internal.operators.flowable.w2.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void d(long j10) {
            int i10 = this.f100408b;
            int i11 = this.f100409c;
            rb.a<? super Integer> aVar = this.f100412f;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 == i10) {
                            if (this.f100410d) {
                                return;
                            }
                            aVar.onComplete();
                            return;
                        } else {
                            j10 = get();
                            if (j11 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f100410d) {
                            return;
                        }
                        if (aVar.tryOnNext(Integer.valueOf(i11))) {
                            j11++;
                        }
                        i11++;
                    }
                }
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: FlowableRange.java */
    static final class c extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100413g = 2587302975077663557L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final org.reactivestreams.v<? super Integer> f100414f;

        c(org.reactivestreams.v<? super Integer> vVar, int i10, int i11) {
            super(i10, i11);
            this.f100414f = vVar;
        }

        @Override // io.reactivex.internal.operators.flowable.w2.a
        void a() {
            int i10 = this.f100408b;
            org.reactivestreams.v<? super Integer> vVar = this.f100414f;
            for (int i11 = this.f100409c; i11 != i10; i11++) {
                if (this.f100410d) {
                    return;
                }
                vVar.onNext(Integer.valueOf(i11));
            }
            if (this.f100410d) {
                return;
            }
            vVar.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
        
            r9.f100409c = r1;
            r10 = addAndGet(-r5);
         */
        @Override // io.reactivex.internal.operators.flowable.w2.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void d(long j10) {
            int i10 = this.f100408b;
            int i11 = this.f100409c;
            org.reactivestreams.v<? super Integer> vVar = this.f100414f;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 == i10) {
                            if (this.f100410d) {
                                return;
                            }
                            vVar.onComplete();
                            return;
                        } else {
                            j10 = get();
                            if (j11 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f100410d) {
                            return;
                        }
                        vVar.onNext(Integer.valueOf(i11));
                        j11++;
                        i11++;
                    }
                }
            } while (j10 != 0);
        }
    }

    public w2(int i10, int i11) {
        this.f100405a = i10;
        this.f100406b = i10 + i11;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super Integer> vVar) {
        if (vVar instanceof rb.a) {
            vVar.onSubscribe(new b((rb.a) vVar, this.f100405a, this.f100406b));
        } else {
            vVar.onSubscribe(new c(vVar, this.f100405a, this.f100406b));
        }
    }
}