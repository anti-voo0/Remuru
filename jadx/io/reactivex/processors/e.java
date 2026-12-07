package io.reactivex.processors;

import androidx.compose.animation.core.a2;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.j;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: PublishProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final a[] f103499c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final a[] f103500d = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a<T>[]> f103501a = new AtomicReference<>(f103500d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f103502b;

    /* JADX INFO: compiled from: PublishProcessor.java */
    static final class a<T> extends AtomicLong implements w {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103503c = 3562861878281475070L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f103504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e<T> f103505b;

        a(v<? super T> vVar, e<T> eVar) {
            this.f103504a = vVar;
            this.f103505b = eVar;
        }

        public boolean a() {
            return get() == Long.MIN_VALUE;
        }

        boolean b() {
            return get() == 0;
        }

        public void c() {
            if (get() != Long.MIN_VALUE) {
                this.f103504a.onComplete();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f103505b.l(this);
            }
        }

        public void d(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.f103504a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        public void e(T t10) {
            long j10 = get();
            if (j10 == Long.MIN_VALUE) {
                return;
            }
            if (j10 != 0) {
                this.f103504a.onNext(t10);
                io.reactivex.internal.util.d.f(this, 1L);
            } else {
                cancel();
                this.f103504a.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (j.j(j10)) {
                io.reactivex.internal.util.d.b(this, j10);
            }
        }
    }

    e() {
    }

    @pb.f
    @pb.d
    public static <T> e<T> j() {
        return new e<>();
    }

    @Override // io.reactivex.processors.c
    @pb.g
    public Throwable d() {
        if (this.f103501a.get() == f103499c) {
            return this.f103502b;
        }
        return null;
    }

    @Override // io.reactivex.processors.c
    public boolean e() {
        return this.f103501a.get() == f103499c && this.f103502b == null;
    }

    @Override // io.reactivex.processors.c
    public boolean f() {
        return this.f103501a.get().length != 0;
    }

    @Override // io.reactivex.processors.c
    public boolean g() {
        return this.f103501a.get() == f103499c && this.f103502b != null;
    }

    boolean i(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103501a.get();
            if (aVarArr == f103499c) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103501a, aVarArr, aVarArr2));
        return true;
    }

    public boolean k(T t10) {
        if (t10 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        a<T>[] aVarArr = this.f103501a.get();
        for (a<T> aVar : aVarArr) {
            if (aVar.b()) {
                return false;
            }
        }
        for (a<T> aVar2 : aVarArr) {
            aVar2.e(t10);
        }
        return true;
    }

    void l(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103501a.get();
            if (aVarArr == f103499c || aVarArr == f103500d) {
                return;
            }
            int length = aVarArr.length;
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
                aVarArr2 = f103500d;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f103501a, aVarArr, aVarArr2));
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        a<T>[] aVarArr = this.f103501a.get();
        a<T>[] aVarArr2 = f103499c;
        if (aVarArr == aVarArr2) {
            return;
        }
        for (a<T> aVar : this.f103501a.getAndSet(aVarArr2)) {
            aVar.c();
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        a<T>[] aVarArr = this.f103501a.get();
        a<T>[] aVarArr2 = f103499c;
        if (aVarArr == aVarArr2) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103502b = th;
        for (a<T> aVar : this.f103501a.getAndSet(aVarArr2)) {
            aVar.d(th);
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (a<T> aVar : this.f103501a.get()) {
            aVar.e(t10);
        }
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (this.f103501a.get() == f103499c) {
            wVar.cancel();
        } else {
            wVar.request(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        a<T> aVar = new a<>(vVar, this);
        vVar.onSubscribe(aVar);
        if (i(aVar)) {
            if (aVar.a()) {
                l(aVar);
            }
        } else {
            Throwable th = this.f103502b;
            if (th != null) {
                vVar.onError(th);
            } else {
                vVar.onComplete();
            }
        }
    }
}