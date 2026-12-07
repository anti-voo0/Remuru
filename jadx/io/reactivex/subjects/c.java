package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableSubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends io.reactivex.c implements io.reactivex.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final a[] f103608d = new a[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final a[] f103609e = new a[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Throwable f103612c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicBoolean f103611b = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a[]> f103610a = new AtomicReference<>(f103608d);

    /* JADX INFO: compiled from: CompletableSubject.java */
    static final class a extends AtomicReference<c> implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103613b = -7650903191002190468L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f103614a;

        a(io.reactivex.f fVar, c cVar) {
            this.f103614a = fVar;
            lazySet(cVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            c andSet = getAndSet(null);
            if (andSet != null) {
                andSet.k(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == null;
        }
    }

    c() {
    }

    @pb.f
    @pb.d
    public static c e() {
        return new c();
    }

    boolean d(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103610a.get();
            if (aVarArr == f103609e) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103610a, aVarArr, aVarArr2));
        return true;
    }

    @pb.g
    public Throwable f() {
        if (this.f103610a.get() == f103609e) {
            return this.f103612c;
        }
        return null;
    }

    public boolean g() {
        return this.f103610a.get() == f103609e && this.f103612c == null;
    }

    public boolean h() {
        return this.f103610a.get().length != 0;
    }

    public boolean i() {
        return this.f103610a.get() == f103609e && this.f103612c != null;
    }

    int j() {
        return this.f103610a.get().length;
    }

    void k(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103610a.get();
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
                aVarArr2 = f103608d;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f103610a, aVarArr, aVarArr2));
    }

    @Override // io.reactivex.f
    public void onComplete() {
        if (this.f103611b.compareAndSet(false, true)) {
            for (a aVar : this.f103610a.getAndSet(f103609e)) {
                aVar.f103614a.onComplete();
            }
        }
    }

    @Override // io.reactivex.f
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f103611b.compareAndSet(false, true)) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103612c = th;
        for (a aVar : this.f103610a.getAndSet(f103609e)) {
            aVar.f103614a.onError(th);
        }
    }

    @Override // io.reactivex.f
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (this.f103610a.get() == f103609e) {
            cVar.dispose();
        }
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar, this);
        fVar.onSubscribe(aVar);
        if (d(aVar)) {
            if (aVar.isDisposed()) {
                k(aVar);
            }
        } else {
            Throwable th = this.f103612c;
            if (th != null) {
                fVar.onError(th);
            } else {
                fVar.onComplete();
            }
        }
    }
}