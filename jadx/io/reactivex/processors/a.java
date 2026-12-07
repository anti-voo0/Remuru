package io.reactivex.processors;

import androidx.compose.animation.core.a2;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: AsyncProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T> extends c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C1142a[] f103455d = new C1142a[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final C1142a[] f103456e = new C1142a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<C1142a<T>[]> f103457a = new AtomicReference<>(f103455d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f103458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f103459c;

    /* JADX INFO: renamed from: io.reactivex.processors.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncProcessor.java */
    static final class C1142a<T> extends io.reactivex.internal.subscriptions.f<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f103460n = 5629876084736248016L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final a<T> f103461m;

        C1142a(v<? super T> vVar, a<T> aVar) {
            super(vVar);
            this.f103461m = aVar;
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            if (h()) {
                this.f103461m.o(this);
            }
        }

        void onComplete() {
            if (g()) {
                return;
            }
            this.f103328b.onComplete();
        }

        void onError(Throwable th) {
            if (g()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f103328b.onError(th);
            }
        }
    }

    a() {
    }

    @pb.f
    @pb.d
    public static <T> a<T> j() {
        return new a<>();
    }

    @Override // io.reactivex.processors.c
    @pb.g
    public Throwable d() {
        if (this.f103457a.get() == f103456e) {
            return this.f103458b;
        }
        return null;
    }

    @Override // io.reactivex.processors.c
    public boolean e() {
        return this.f103457a.get() == f103456e && this.f103458b == null;
    }

    @Override // io.reactivex.processors.c
    public boolean f() {
        return this.f103457a.get().length != 0;
    }

    @Override // io.reactivex.processors.c
    public boolean g() {
        return this.f103457a.get() == f103456e && this.f103458b != null;
    }

    boolean i(C1142a<T> c1142a) {
        C1142a<T>[] c1142aArr;
        C1142a[] c1142aArr2;
        do {
            c1142aArr = this.f103457a.get();
            if (c1142aArr == f103456e) {
                return false;
            }
            int length = c1142aArr.length;
            c1142aArr2 = new C1142a[length + 1];
            System.arraycopy(c1142aArr, 0, c1142aArr2, 0, length);
            c1142aArr2[length] = c1142a;
        } while (!a2.a(this.f103457a, c1142aArr, c1142aArr2));
        return true;
    }

    @pb.g
    public T k() {
        if (this.f103457a.get() == f103456e) {
            return this.f103459c;
        }
        return null;
    }

    @Deprecated
    public Object[] l() {
        T tK = k();
        return tK != null ? new Object[]{tK} : new Object[0];
    }

    @Deprecated
    public T[] m(T[] tArr) {
        T tK = k();
        if (tK == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 1);
        }
        tArr[0] = tK;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    public boolean n() {
        return this.f103457a.get() == f103456e && this.f103459c != null;
    }

    void o(C1142a<T> c1142a) {
        C1142a<T>[] c1142aArr;
        C1142a[] c1142aArr2;
        do {
            c1142aArr = this.f103457a.get();
            int length = c1142aArr.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (c1142aArr[i10] == c1142a) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                c1142aArr2 = f103455d;
            } else {
                C1142a[] c1142aArr3 = new C1142a[length - 1];
                System.arraycopy(c1142aArr, 0, c1142aArr3, 0, i10);
                System.arraycopy(c1142aArr, i10 + 1, c1142aArr3, i10, (length - i10) - 1);
                c1142aArr2 = c1142aArr3;
            }
        } while (!a2.a(this.f103457a, c1142aArr, c1142aArr2));
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        C1142a<T>[] c1142aArr = this.f103457a.get();
        C1142a<T>[] c1142aArr2 = f103456e;
        if (c1142aArr == c1142aArr2) {
            return;
        }
        T t10 = this.f103459c;
        C1142a<T>[] andSet = this.f103457a.getAndSet(c1142aArr2);
        int i10 = 0;
        if (t10 == null) {
            int length = andSet.length;
            while (i10 < length) {
                andSet[i10].onComplete();
                i10++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i10 < length2) {
            andSet[i10].d(t10);
            i10++;
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        C1142a<T>[] c1142aArr = this.f103457a.get();
        C1142a<T>[] c1142aArr2 = f103456e;
        if (c1142aArr == c1142aArr2) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103459c = null;
        this.f103458b = th;
        for (C1142a<T> c1142a : this.f103457a.getAndSet(c1142aArr2)) {
            c1142a.onError(th);
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103457a.get() == f103456e) {
            return;
        }
        this.f103459c = t10;
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (this.f103457a.get() == f103456e) {
            wVar.cancel();
        } else {
            wVar.request(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        C1142a<T> c1142a = new C1142a<>(vVar, this);
        vVar.onSubscribe(c1142a);
        if (i(c1142a)) {
            if (c1142a.g()) {
                o(c1142a);
                return;
            }
            return;
        }
        Throwable th = this.f103458b;
        if (th != null) {
            vVar.onError(th);
            return;
        }
        T t10 = this.f103459c;
        if (t10 != null) {
            c1142a.d(t10);
        } else {
            c1142a.onComplete();
        }
    }
}