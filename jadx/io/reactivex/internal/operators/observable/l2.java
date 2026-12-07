package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableRangeLong.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l2 extends io.reactivex.b0<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f101813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f101814b;

    /* JADX INFO: compiled from: ObservableRangeLong.java */
    static final class a extends io.reactivex.internal.observers.b<Long> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f101815f = 396518478098735504L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super Long> f101816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f101817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f101818d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101819e;

        a(io.reactivex.i0<? super Long> i0Var, long j10, long j11) {
            this.f101816b = i0Var;
            this.f101818d = j10;
            this.f101817c = j11;
        }

        @Override // rb.o
        @pb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long poll() throws Exception {
            long j10 = this.f101818d;
            if (j10 != this.f101817c) {
                this.f101818d = 1 + j10;
                return Long.valueOf(j10);
            }
            lazySet(1);
            return null;
        }

        @Override // rb.o
        public void clear() {
            this.f101818d = this.f101817c;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            set(1);
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            this.f101819e = true;
            return 1;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() != 0;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f101818d == this.f101817c;
        }

        void run() {
            if (this.f101819e) {
                return;
            }
            io.reactivex.i0<? super Long> i0Var = this.f101816b;
            long j10 = this.f101817c;
            for (long j11 = this.f101818d; j11 != j10 && get() == 0; j11++) {
                i0Var.onNext(Long.valueOf(j11));
            }
            if (get() == 0) {
                lazySet(1);
                i0Var.onComplete();
            }
        }
    }

    public l2(long j10, long j11) {
        this.f101813a = j10;
        this.f101814b = j11;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super Long> i0Var) {
        long j10 = this.f101813a;
        a aVar = new a(i0Var, j10, this.f101814b + j10);
        i0Var.onSubscribe(aVar);
        aVar.run();
    }
}