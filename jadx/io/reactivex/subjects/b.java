package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import io.reactivex.i0;
import io.reactivex.internal.util.a;
import io.reactivex.internal.util.k;
import io.reactivex.internal.util.q;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: BehaviorSubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> extends i<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object[] f103590h = new Object[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final a[] f103591i = new a[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final a[] f103592j = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<Object> f103593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<a<T>[]> f103594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ReadWriteLock f103595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Lock f103596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Lock f103597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AtomicReference<Throwable> f103598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f103599g;

    /* JADX INFO: compiled from: BehaviorSubject.java */
    static final class a<T> implements io.reactivex.disposables.c, a.InterfaceC1138a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super T> f103600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T> f103601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f103602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f103603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.internal.util.a<Object> f103604e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f103605f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f103606g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f103607h;

        a(i0<? super T> i0Var, b<T> bVar) {
            this.f103600a = i0Var;
            this.f103601b = bVar;
        }

        void a() {
            if (this.f103606g) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f103606g) {
                        return;
                    }
                    if (this.f103602c) {
                        return;
                    }
                    b<T> bVar = this.f103601b;
                    Lock lock = bVar.f103596d;
                    lock.lock();
                    this.f103607h = bVar.f103599g;
                    Object obj = bVar.f103593a.get();
                    lock.unlock();
                    this.f103603d = obj != null;
                    this.f103602c = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b() {
            io.reactivex.internal.util.a<Object> aVar;
            while (!this.f103606g) {
                synchronized (this) {
                    try {
                        aVar = this.f103604e;
                        if (aVar == null) {
                            this.f103603d = false;
                            return;
                        }
                        this.f103604e = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar.d(this);
            }
        }

        void c(Object obj, long j10) {
            if (this.f103606g) {
                return;
            }
            if (!this.f103605f) {
                synchronized (this) {
                    try {
                        if (this.f103606g) {
                            return;
                        }
                        if (this.f103607h == j10) {
                            return;
                        }
                        if (this.f103603d) {
                            io.reactivex.internal.util.a<Object> aVar = this.f103604e;
                            if (aVar == null) {
                                aVar = new io.reactivex.internal.util.a<>(4);
                                this.f103604e = aVar;
                            }
                            aVar.c(obj);
                            return;
                        }
                        this.f103602c = true;
                        this.f103605f = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103606g) {
                return;
            }
            this.f103606g = true;
            this.f103601b.t8(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103606g;
        }

        @Override // io.reactivex.internal.util.a.InterfaceC1138a, qb.r
        public boolean test(Object obj) {
            return this.f103606g || q.a(obj, this.f103600a);
        }
    }

    b() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f103595c = reentrantReadWriteLock;
        this.f103596d = reentrantReadWriteLock.readLock();
        this.f103597e = reentrantReadWriteLock.writeLock();
        this.f103594b = new AtomicReference<>(f103591i);
        this.f103593a = new AtomicReference<>();
        this.f103598f = new AtomicReference<>();
    }

    @pb.f
    @pb.d
    public static <T> b<T> n8() {
        return new b<>();
    }

    @pb.f
    @pb.d
    public static <T> b<T> o8(T t10) {
        return new b<>(t10);
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super T> i0Var) {
        a<T> aVar = new a<>(i0Var, this);
        i0Var.onSubscribe(aVar);
        if (m8(aVar)) {
            if (aVar.f103606g) {
                t8(aVar);
                return;
            } else {
                aVar.a();
                return;
            }
        }
        Throwable th = this.f103598f.get();
        if (th == k.f103352a) {
            i0Var.onComplete();
        } else {
            i0Var.onError(th);
        }
    }

    @Override // io.reactivex.subjects.i
    @pb.g
    public Throwable h8() {
        Object obj = this.f103593a.get();
        if (q.n(obj)) {
            return q.i(obj);
        }
        return null;
    }

    @Override // io.reactivex.subjects.i
    public boolean i8() {
        return q.l(this.f103593a.get());
    }

    @Override // io.reactivex.subjects.i
    public boolean j8() {
        return this.f103594b.get().length != 0;
    }

    @Override // io.reactivex.subjects.i
    public boolean k8() {
        return q.n(this.f103593a.get());
    }

    boolean m8(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103594b.get();
            if (aVarArr == f103592j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103594b, aVarArr, aVarArr2));
        return true;
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (a2.a(this.f103598f, null, k.f103352a)) {
            q qVar = q.COMPLETE;
            for (a<T> aVar : w8(qVar)) {
                aVar.c(qVar, this.f103599g);
            }
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!a2.a(this.f103598f, null, th)) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        Object objG = q.g(th);
        for (a<T> aVar : w8(objG)) {
            aVar.c(objG, this.f103599g);
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103598f.get() != null) {
            return;
        }
        u8(t10);
        for (a<T> aVar : this.f103594b.get()) {
            aVar.c(t10, this.f103599g);
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (this.f103598f.get() != null) {
            cVar.dispose();
        }
    }

    @pb.g
    public T p8() {
        T t10 = (T) this.f103593a.get();
        if (q.l(t10) || q.n(t10)) {
            return null;
        }
        return t10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public Object[] q8() {
        Object[] objArr = f103590h;
        Object[] objArrR8 = r8(objArr);
        return objArrR8 == objArr ? new Object[0] : objArrR8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public T[] r8(T[] tArr) {
        Object obj = this.f103593a.get();
        if (obj == null || q.l(obj) || q.n(obj)) {
            if (tArr.length != 0) {
                tArr[0] = 0;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
            tArr2[0] = obj;
            return tArr2;
        }
        tArr[0] = obj;
        if (tArr.length != 1) {
            tArr[1] = 0;
        }
        return tArr;
    }

    public boolean s8() {
        Object obj = this.f103593a.get();
        return (obj == null || q.l(obj) || q.n(obj)) ? false : true;
    }

    void t8(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103594b.get();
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
                aVarArr2 = f103591i;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f103594b, aVarArr, aVarArr2));
    }

    void u8(Object obj) {
        this.f103597e.lock();
        this.f103599g++;
        this.f103593a.lazySet(obj);
        this.f103597e.unlock();
    }

    int v8() {
        return this.f103594b.get().length;
    }

    a<T>[] w8(Object obj) {
        AtomicReference<a<T>[]> atomicReference = this.f103594b;
        a<T>[] aVarArr = f103592j;
        a<T>[] andSet = atomicReference.getAndSet(aVarArr);
        if (andSet != aVarArr) {
            u8(obj);
        }
        return andSet;
    }

    b(T t10) {
        this();
        AtomicReference<Object> atomicReference = this.f103593a;
        io.reactivex.internal.functions.b.g(t10, "defaultValue is null");
        atomicReference.lazySet(t10);
    }
}