package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableFromArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h1<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T[] f99457a;

    /* JADX INFO: compiled from: FlowableFromArray.java */
    static final class a<T> extends c<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99458g = 2587302975077663557L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final rb.a<? super T> f99459f;

        a(rb.a<? super T> aVar, T[] tArr) {
            super(tArr);
            this.f99459f = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.h1.c
        void a() {
            T[] tArr = this.f99463b;
            int length = tArr.length;
            rb.a<? super T> aVar = this.f99459f;
            for (int i10 = this.f99464c; i10 != length; i10++) {
                if (this.f99465d) {
                    return;
                }
                T t10 = tArr[i10];
                if (t10 == null) {
                    aVar.onError(new NullPointerException(androidx.camera.camera2.internal.y4.a("The element at index ", i10, " is null")));
                    return;
                }
                aVar.tryOnNext(t10);
            }
            if (this.f99465d) {
                return;
            }
            aVar.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
        
            r10.f99464c = r2;
            r11 = addAndGet(-r6);
         */
        @Override // io.reactivex.internal.operators.flowable.h1.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b(long j10) {
            T[] tArr = this.f99463b;
            int length = tArr.length;
            int i10 = this.f99464c;
            rb.a<? super T> aVar = this.f99459f;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 == length) {
                            if (this.f99465d) {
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
                        if (this.f99465d) {
                            return;
                        }
                        T t10 = tArr[i10];
                        if (t10 == null) {
                            aVar.onError(new NullPointerException(androidx.camera.camera2.internal.y4.a("The element at index ", i10, " is null")));
                            return;
                        } else {
                            if (aVar.tryOnNext(t10)) {
                                j11++;
                            }
                            i10++;
                        }
                    }
                }
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: FlowableFromArray.java */
    static final class b<T> extends c<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99460g = 2587302975077663557L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99461f;

        b(org.reactivestreams.v<? super T> vVar, T[] tArr) {
            super(tArr);
            this.f99461f = vVar;
        }

        @Override // io.reactivex.internal.operators.flowable.h1.c
        void a() {
            T[] tArr = this.f99463b;
            int length = tArr.length;
            org.reactivestreams.v<? super T> vVar = this.f99461f;
            for (int i10 = this.f99464c; i10 != length; i10++) {
                if (this.f99465d) {
                    return;
                }
                T t10 = tArr[i10];
                if (t10 == null) {
                    vVar.onError(new NullPointerException(androidx.camera.camera2.internal.y4.a("The element at index ", i10, " is null")));
                    return;
                }
                vVar.onNext(t10);
            }
            if (this.f99465d) {
                return;
            }
            vVar.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
        
            r10.f99464c = r2;
            r11 = addAndGet(-r6);
         */
        @Override // io.reactivex.internal.operators.flowable.h1.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b(long j10) {
            T[] tArr = this.f99463b;
            int length = tArr.length;
            int i10 = this.f99464c;
            org.reactivestreams.v<? super T> vVar = this.f99461f;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 == length) {
                            if (this.f99465d) {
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
                        if (this.f99465d) {
                            return;
                        }
                        T t10 = tArr[i10];
                        if (t10 == null) {
                            vVar.onError(new NullPointerException(androidx.camera.camera2.internal.y4.a("The element at index ", i10, " is null")));
                            return;
                        } else {
                            vVar.onNext(t10);
                            j11++;
                            i10++;
                        }
                    }
                }
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: FlowableFromArray.java */
    static abstract class c<T> extends io.reactivex.internal.subscriptions.d<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99462e = -2252972430506210021L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T[] f99463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f99464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f99465d;

        c(T[] tArr) {
            this.f99463b = tArr;
        }

        abstract void a();

        abstract void b(long j10);

        @Override // org.reactivestreams.w
        public final void cancel() {
            this.f99465d = true;
        }

        @Override // rb.o
        public final void clear() {
            this.f99464c = this.f99463b.length;
        }

        @Override // rb.k
        public final int e(int i10) {
            return i10 & 1;
        }

        @Override // rb.o
        public final boolean isEmpty() {
            return this.f99464c == this.f99463b.length;
        }

        @Override // rb.o
        @pb.g
        public final T poll() {
            int i10 = this.f99464c;
            T[] tArr = this.f99463b;
            if (i10 == tArr.length) {
                return null;
            }
            this.f99464c = i10 + 1;
            T t10 = tArr[i10];
            io.reactivex.internal.functions.b.g(t10, "array element is null");
            return t10;
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10) && io.reactivex.internal.util.d.a(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j10);
                }
            }
        }
    }

    public h1(T[] tArr) {
        this.f99457a = tArr;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (vVar instanceof rb.a) {
            vVar.onSubscribe(new a((rb.a) vVar, this.f99457a));
        } else {
            vVar.onSubscribe(new b(vVar, this.f99457a));
        }
    }
}