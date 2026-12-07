package io.reactivex.internal.operators.parallel;

import androidx.compose.animation.core.a2;
import io.reactivex.q;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelSortedJoin.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<List<T>> f102755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Comparator<? super T> f102756b;

    /* JADX INFO: compiled from: ParallelSortedJoin.java */
    static final class a<T> extends AtomicReference<w> implements q<List<T>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102757c = 6751017204873808094L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T> f102758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f102759b;

        a(b<T> bVar, int i10) {
            this.f102758a = bVar;
            this.f102759b = i10;
        }

        void a() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(List<T> list) {
            this.f102758a.d(list, this.f102759b);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f102758a.c(th);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    /* JADX INFO: compiled from: ParallelSortedJoin.java */
    static final class b<T> extends AtomicInteger implements w {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f102760j = 3481980673745556697L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f102761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a<T>[] f102762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<T>[] f102763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int[] f102764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Comparator<? super T> f102765e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f102767g;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f102766f = new AtomicLong();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicInteger f102768h = new AtomicInteger();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicReference<Throwable> f102769i = new AtomicReference<>();

        b(v<? super T> vVar, int i10, Comparator<? super T> comparator) {
            this.f102761a = vVar;
            this.f102765e = comparator;
            a<T>[] aVarArr = new a[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                aVarArr[i11] = new a<>(this, i11);
            }
            this.f102762b = aVarArr;
            this.f102763c = new List[i10];
            this.f102764d = new int[i10];
            this.f102768h.lazySet(i10);
        }

        void a() {
            for (a<T> aVar : this.f102762b) {
                aVar.getClass();
                io.reactivex.internal.subscriptions.j.a(aVar);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
        
            if (r11 != r7) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ac, code lost:
        
            if (r19.f102767g == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00ae, code lost:
        
            java.util.Arrays.fill(r3, (java.lang.Object) null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00b3, code lost:
        
            r5 = r19.f102769i.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00bc, code lost:
        
            if (r5 == null) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00be, code lost:
        
            a();
            java.util.Arrays.fill(r3, (java.lang.Object) null);
            r2.onError(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00c7, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00c8, code lost:
        
            if (r14 >= r4) goto L76;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00d2, code lost:
        
            if (r0[r14] == r3[r14].size()) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00d5, code lost:
        
            r14 = r14 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00d8, code lost:
        
            java.util.Arrays.fill(r3, (java.lang.Object) null);
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00e2, code lost:
        
            if (r11 == 0) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00eb, code lost:
        
            if (r7 == Long.MAX_VALUE) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00ed, code lost:
        
            r19.f102766f.addAndGet(-r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00f3, code lost:
        
            r5 = get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
        
            if (r5 != r6) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
        
            r5 = addAndGet(-r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00fe, code lost:
        
            if (r5 != 0) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b() {
            int iAddAndGet;
            if (getAndIncrement() != 0) {
                return;
            }
            v<? super T> vVar = this.f102761a;
            List<T>[] listArr = this.f102763c;
            int[] iArr = this.f102764d;
            int length = iArr.length;
            int i10 = 1;
            while (true) {
                long j10 = this.f102766f.get();
                long j11 = 0;
                while (true) {
                    int i11 = 0;
                    if (j11 == j10) {
                        break;
                    }
                    if (this.f102767g) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th = this.f102769i.get();
                    if (th != null) {
                        a();
                        Arrays.fill(listArr, (Object) null);
                        vVar.onError(th);
                        return;
                    }
                    int i12 = -1;
                    T t10 = null;
                    while (i11 < length) {
                        List<T> list = listArr[i11];
                        int i13 = iArr[i11];
                        if (list.size() != i13) {
                            if (t10 == null) {
                                t10 = list.get(i13);
                            } else {
                                T t11 = list.get(i13);
                                try {
                                    if (this.f102765e.compare(t10, t11) > 0) {
                                        t10 = t11;
                                    }
                                } catch (Throwable th2) {
                                    io.reactivex.exceptions.a.b(th2);
                                    a();
                                    Arrays.fill(listArr, (Object) null);
                                    if (!a2.a(this.f102769i, null, th2)) {
                                        io.reactivex.plugins.a.Y(th2);
                                    }
                                    vVar.onError(this.f102769i.get());
                                    return;
                                }
                            }
                            i12 = i11;
                        }
                        i11++;
                    }
                    if (t10 == null) {
                        Arrays.fill(listArr, (Object) null);
                        vVar.onComplete();
                        return;
                    } else {
                        vVar.onNext(t10);
                        iArr[i12] = iArr[i12] + 1;
                        j11++;
                    }
                }
                i10 = iAddAndGet;
            }
        }

        void c(Throwable th) {
            if (a2.a(this.f102769i, null, th)) {
                b();
            } else if (th != this.f102769i.get()) {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f102767g) {
                return;
            }
            this.f102767g = true;
            a();
            if (getAndIncrement() == 0) {
                Arrays.fill(this.f102763c, (Object) null);
            }
        }

        void d(List<T> list, int i10) {
            this.f102763c[i10] = list;
            if (this.f102768h.decrementAndGet() == 0) {
                b();
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f102766f, j10);
                if (this.f102768h.get() == 0) {
                    b();
                }
            }
        }
    }

    public p(io.reactivex.parallel.b<List<T>> bVar, Comparator<? super T> comparator) {
        this.f102755a = bVar;
        this.f102756b = comparator;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        b bVar = new b(vVar, this.f102755a.F(), this.f102756b);
        vVar.onSubscribe(bVar);
        this.f102755a.Q(bVar.f102762b);
    }
}