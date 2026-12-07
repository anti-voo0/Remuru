package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import io.reactivex.i0;
import io.reactivex.internal.observers.l;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AsyncSubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T> extends i<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C1146a[] f103583d = new C1146a[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final C1146a[] f103584e = new C1146a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<C1146a<T>[]> f103585a = new AtomicReference<>(f103583d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f103586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f103587c;

    /* JADX INFO: renamed from: io.reactivex.subjects.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncSubject.java */
    static final class C1146a<T> extends l<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f103588k = 5629876084736248016L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final a<T> f103589j;

        C1146a(i0<? super T> i0Var, a<T> aVar) {
            super(i0Var);
            this.f103589j = aVar;
        }

        @Override // io.reactivex.internal.observers.l, io.reactivex.disposables.c
        public void dispose() {
            if (g()) {
                this.f103589j.s8(this);
            }
        }

        void onComplete() {
            if (isDisposed()) {
                return;
            }
            this.f98688b.onComplete();
        }

        void onError(Throwable th) {
            if (isDisposed()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f98688b.onError(th);
            }
        }
    }

    a() {
    }

    @pb.f
    @pb.d
    public static <T> a<T> n8() {
        return new a<>();
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super T> i0Var) {
        C1146a<T> c1146a = new C1146a<>(i0Var, this);
        i0Var.onSubscribe(c1146a);
        if (m8(c1146a)) {
            if (c1146a.isDisposed()) {
                s8(c1146a);
                return;
            }
            return;
        }
        Throwable th = this.f103586b;
        if (th != null) {
            i0Var.onError(th);
            return;
        }
        T t10 = this.f103587c;
        if (t10 != null) {
            c1146a.b(t10);
        } else {
            c1146a.onComplete();
        }
    }

    @Override // io.reactivex.subjects.i
    public Throwable h8() {
        if (this.f103585a.get() == f103584e) {
            return this.f103586b;
        }
        return null;
    }

    @Override // io.reactivex.subjects.i
    public boolean i8() {
        return this.f103585a.get() == f103584e && this.f103586b == null;
    }

    @Override // io.reactivex.subjects.i
    public boolean j8() {
        return this.f103585a.get().length != 0;
    }

    @Override // io.reactivex.subjects.i
    public boolean k8() {
        return this.f103585a.get() == f103584e && this.f103586b != null;
    }

    boolean m8(C1146a<T> c1146a) {
        C1146a<T>[] c1146aArr;
        C1146a[] c1146aArr2;
        do {
            c1146aArr = this.f103585a.get();
            if (c1146aArr == f103584e) {
                return false;
            }
            int length = c1146aArr.length;
            c1146aArr2 = new C1146a[length + 1];
            System.arraycopy(c1146aArr, 0, c1146aArr2, 0, length);
            c1146aArr2[length] = c1146a;
        } while (!a2.a(this.f103585a, c1146aArr, c1146aArr2));
        return true;
    }

    @pb.g
    public T o8() {
        if (this.f103585a.get() == f103584e) {
            return this.f103587c;
        }
        return null;
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        C1146a<T>[] c1146aArr = this.f103585a.get();
        C1146a<T>[] c1146aArr2 = f103584e;
        if (c1146aArr == c1146aArr2) {
            return;
        }
        T t10 = this.f103587c;
        C1146a<T>[] andSet = this.f103585a.getAndSet(c1146aArr2);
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
            andSet[i10].b(t10);
            i10++;
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        C1146a<T>[] c1146aArr = this.f103585a.get();
        C1146a<T>[] c1146aArr2 = f103584e;
        if (c1146aArr == c1146aArr2) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103587c = null;
        this.f103586b = th;
        for (C1146a<T> c1146a : this.f103585a.getAndSet(c1146aArr2)) {
            c1146a.onError(th);
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103585a.get() == f103584e) {
            return;
        }
        this.f103587c = t10;
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (this.f103585a.get() == f103584e) {
            cVar.dispose();
        }
    }

    @Deprecated
    public Object[] p8() {
        T tO8 = o8();
        return tO8 != null ? new Object[]{tO8} : new Object[0];
    }

    @Deprecated
    public T[] q8(T[] tArr) {
        T tO8 = o8();
        if (tO8 == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 1);
        }
        tArr[0] = tO8;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    public boolean r8() {
        return this.f103585a.get() == f103584e && this.f103587c != null;
    }

    void s8(C1146a<T> c1146a) {
        C1146a<T>[] c1146aArr;
        C1146a[] c1146aArr2;
        do {
            c1146aArr = this.f103585a.get();
            int length = c1146aArr.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (c1146aArr[i10] == c1146a) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                c1146aArr2 = f103583d;
            } else {
                C1146a[] c1146aArr3 = new C1146a[length - 1];
                System.arraycopy(c1146aArr, 0, c1146aArr3, 0, i10);
                System.arraycopy(c1146aArr, i10 + 1, c1146aArr3, i10, (length - i10) - 1);
                c1146aArr2 = c1146aArr3;
            }
        } while (!a2.a(this.f103585a, c1146aArr, c1146aArr2));
    }
}