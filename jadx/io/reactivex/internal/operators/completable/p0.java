package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableToObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p0<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98922a;

    /* JADX INFO: compiled from: CompletableToObservable.java */
    static final class a extends io.reactivex.internal.observers.c<Void> implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<?> f98923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f98924b;

        a(io.reactivex.i0<?> i0Var) {
            this.f98923a = i0Var;
        }

        public Void a() throws Exception {
            return null;
        }

        @Override // rb.o
        public void clear() {
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98924b.dispose();
        }

        @Override // rb.k
        public int e(int i10) {
            return i10 & 2;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98924b.isDisposed();
        }

        @Override // rb.o
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98923a.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98923a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f98924b, cVar)) {
                this.f98924b = cVar;
                this.f98923a.onSubscribe(this);
            }
        }

        @Override // rb.o
        public /* bridge */ /* synthetic */ Object poll() throws Exception {
            return null;
        }
    }

    public p0(io.reactivex.i iVar) {
        this.f98922a = iVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f98922a.subscribe(new a(i0Var));
    }
}