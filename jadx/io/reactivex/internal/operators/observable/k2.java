package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableRange.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k2 extends io.reactivex.b0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f101762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f101763b;

    /* JADX INFO: compiled from: ObservableRange.java */
    static final class a extends io.reactivex.internal.observers.b<Integer> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f101764f = 396518478098735504L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super Integer> f101765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f101766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f101767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101768e;

        a(io.reactivex.i0<? super Integer> i0Var, long j10, long j11) {
            this.f101765b = i0Var;
            this.f101767d = j10;
            this.f101766c = j11;
        }

        @Override // rb.o
        @pb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer poll() throws Exception {
            long j10 = this.f101767d;
            if (j10 != this.f101766c) {
                this.f101767d = 1 + j10;
                return Integer.valueOf((int) j10);
            }
            lazySet(1);
            return null;
        }

        @Override // rb.o
        public void clear() {
            this.f101767d = this.f101766c;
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
            this.f101768e = true;
            return 1;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() != 0;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f101767d == this.f101766c;
        }

        void run() {
            if (this.f101768e) {
                return;
            }
            io.reactivex.i0<? super Integer> i0Var = this.f101765b;
            long j10 = this.f101766c;
            for (long j11 = this.f101767d; j11 != j10 && get() == 0; j11++) {
                i0Var.onNext(Integer.valueOf((int) j11));
            }
            if (get() == 0) {
                lazySet(1);
                i0Var.onComplete();
            }
        }
    }

    public k2(int i10, int i11) {
        this.f101762a = i10;
        this.f101763b = ((long) i10) + ((long) i11);
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super Integer> i0Var) {
        a aVar = new a(i0Var, this.f101762a, this.f101763b);
        i0Var.onSubscribe(aVar);
        aVar.run();
    }
}