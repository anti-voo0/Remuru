package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableRangeLong.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x2 extends io.reactivex.l<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f100468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100469b;

    /* JADX INFO: compiled from: FlowableRangeLong.java */
    static abstract class a extends io.reactivex.internal.subscriptions.d<Long> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100470e = -2252972430506210021L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f100472c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f100473d;

        a(long j10, long j11) {
            this.f100472c = j10;
            this.f100471b = j11;
        }

        abstract void a();

        @Override // rb.o
        @pb.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long poll() {
            long j10 = this.f100472c;
            if (j10 == this.f100471b) {
                return null;
            }
            this.f100472c = 1 + j10;
            return Long.valueOf(j10);
        }

        @Override // org.reactivestreams.w
        public final void cancel() {
            this.f100473d = true;
        }

        @Override // rb.o
        public final void clear() {
            this.f100472c = this.f100471b;
        }

        abstract void d(long j10);

        @Override // rb.k
        public final int e(int i10) {
            return i10 & 1;
        }

        @Override // rb.o
        public final boolean isEmpty() {
            return this.f100472c == this.f100471b;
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

    /* JADX INFO: compiled from: FlowableRangeLong.java */
    static final class b extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100474g = 2587302975077663557L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final rb.a<? super Long> f100475f;

        b(rb.a<? super Long> aVar, long j10, long j11) {
            super(j10, j11);
            this.f100475f = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.x2.a
        void a() {
            long j10 = this.f100471b;
            rb.a<? super Long> aVar = this.f100475f;
            for (long j11 = this.f100472c; j11 != j10; j11++) {
                if (this.f100473d) {
                    return;
                }
                aVar.tryOnNext(Long.valueOf(j11));
            }
            if (this.f100473d) {
                return;
            }
            aVar.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
        
            r12.f100472c = r2;
            r13 = addAndGet(-r7);
         */
        @Override // io.reactivex.internal.operators.flowable.x2.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void d(long j10) {
            long j11 = this.f100471b;
            long j12 = this.f100472c;
            rb.a<? super Long> aVar = this.f100475f;
            do {
                long j13 = 0;
                while (true) {
                    if (j13 == j10 || j12 == j11) {
                        if (j12 == j11) {
                            if (this.f100473d) {
                                return;
                            }
                            aVar.onComplete();
                            return;
                        } else {
                            j10 = get();
                            if (j13 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f100473d) {
                            return;
                        }
                        if (aVar.tryOnNext(Long.valueOf(j12))) {
                            j13++;
                        }
                        j12++;
                    }
                }
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: FlowableRangeLong.java */
    static final class c extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100476g = 2587302975077663557L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final org.reactivestreams.v<? super Long> f100477f;

        c(org.reactivestreams.v<? super Long> vVar, long j10, long j11) {
            super(j10, j11);
            this.f100477f = vVar;
        }

        @Override // io.reactivex.internal.operators.flowable.x2.a
        void a() {
            long j10 = this.f100471b;
            org.reactivestreams.v<? super Long> vVar = this.f100477f;
            for (long j11 = this.f100472c; j11 != j10; j11++) {
                if (this.f100473d) {
                    return;
                }
                vVar.onNext(Long.valueOf(j11));
            }
            if (this.f100473d) {
                return;
            }
            vVar.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        
            r11.f100472c = r2;
            r12 = addAndGet(-r7);
         */
        @Override // io.reactivex.internal.operators.flowable.x2.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void d(long j10) {
            long j11 = this.f100471b;
            long j12 = this.f100472c;
            org.reactivestreams.v<? super Long> vVar = this.f100477f;
            do {
                long j13 = 0;
                while (true) {
                    if (j13 == j10 || j12 == j11) {
                        if (j12 == j11) {
                            if (this.f100473d) {
                                return;
                            }
                            vVar.onComplete();
                            return;
                        } else {
                            j10 = get();
                            if (j13 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f100473d) {
                            return;
                        }
                        vVar.onNext(Long.valueOf(j12));
                        j13++;
                        j12++;
                    }
                }
            } while (j10 != 0);
        }
    }

    public x2(long j10, long j11) {
        this.f100468a = j10;
        this.f100469b = j10 + j11;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super Long> vVar) {
        if (vVar instanceof rb.a) {
            vVar.onSubscribe(new b((rb.a) vVar, this.f100468a, this.f100469b));
        } else {
            vVar.onSubscribe(new c(vVar, this.f100468a, this.f100469b));
        }
    }
}