package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import io.reactivex.s;
import io.reactivex.v;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeSubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> extends s<T> implements v<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final a[] f103615e = new a[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a[] f103616f = new a[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f103619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Throwable f103620d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicBoolean f103618b = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a<T>[]> f103617a = new AtomicReference<>(f103615e);

    /* JADX INFO: compiled from: MaybeSubject.java */
    static final class a<T> extends AtomicReference<d<T>> implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103621b = -7650903191002190468L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f103622a;

        a(v<? super T> vVar, d<T> dVar) {
            this.f103622a = vVar;
            lazySet(dVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            d<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.l(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == null;
        }
    }

    d() {
    }

    @pb.f
    @pb.d
    public static <T> d<T> d() {
        return new d<>();
    }

    boolean b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103617a.get();
            if (aVarArr == f103616f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103617a, aVarArr, aVarArr2));
        return true;
    }

    @pb.g
    public Throwable e() {
        if (this.f103617a.get() == f103616f) {
            return this.f103620d;
        }
        return null;
    }

    @pb.g
    public T f() {
        if (this.f103617a.get() == f103616f) {
            return this.f103619c;
        }
        return null;
    }

    public boolean g() {
        return this.f103617a.get() == f103616f && this.f103619c == null && this.f103620d == null;
    }

    public boolean h() {
        return this.f103617a.get().length != 0;
    }

    public boolean i() {
        return this.f103617a.get() == f103616f && this.f103620d != null;
    }

    public boolean j() {
        return this.f103617a.get() == f103616f && this.f103619c != null;
    }

    int k() {
        return this.f103617a.get().length;
    }

    void l(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103617a.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (aVarArr[i10] == aVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f103615e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f103617a, aVarArr, aVarArr2));
    }

    @Override // io.reactivex.v
    public void onComplete() {
        if (this.f103618b.compareAndSet(false, true)) {
            for (a<T> aVar : this.f103617a.getAndSet(f103616f)) {
                aVar.f103622a.onComplete();
            }
        }
    }

    @Override // io.reactivex.v
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f103618b.compareAndSet(false, true)) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103620d = th;
        for (a<T> aVar : this.f103617a.getAndSet(f103616f)) {
            aVar.f103622a.onError(th);
        }
    }

    @Override // io.reactivex.v
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (this.f103617a.get() == f103616f) {
            cVar.dispose();
        }
    }

    @Override // io.reactivex.v
    public void onSuccess(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103618b.compareAndSet(false, true)) {
            this.f103619c = t10;
            for (a<T> aVar : this.f103617a.getAndSet(f103616f)) {
                aVar.f103622a.onSuccess(t10);
            }
        }
    }

    @Override // io.reactivex.s
    protected void subscribeActual(v<? super T> vVar) {
        a<T> aVar = new a<>(vVar, this);
        vVar.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.isDisposed()) {
                l(aVar);
                return;
            }
            return;
        }
        Throwable th = this.f103620d;
        if (th != null) {
            vVar.onError(th);
            return;
        }
        T t10 = this.f103619c;
        if (t10 == null) {
            vVar.onComplete();
        } else {
            vVar.onSuccess(t10);
        }
    }
}