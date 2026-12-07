package io.reactivex.processors;

import androidx.compose.animation.core.a2;
import io.reactivex.internal.subscriptions.j;
import io.reactivex.j0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ReplayProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends io.reactivex.processors.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f103506d = new Object[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final c[] f103507e = new c[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final c[] f103508f = new c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b<T> f103509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f103510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<c<T>[]> f103511c = new AtomicReference<>(f103507e);

    /* JADX INFO: compiled from: ReplayProcessor.java */
    static final class a<T> extends AtomicReference<a<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103512b = 6404226426336033100L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f103513a;

        a(T t10) {
            this.f103513a = t10;
        }
    }

    /* JADX INFO: compiled from: ReplayProcessor.java */
    interface b<T> {
        void a();

        void b();

        void c(T t10);

        T[] d(T[] tArr);

        void e(c<T> cVar);

        void error(Throwable th);

        Throwable getError();

        @pb.g
        T getValue();

        boolean isDone();

        int size();
    }

    /* JADX INFO: compiled from: ReplayProcessor.java */
    static final class c<T> extends AtomicInteger implements w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f103514g = 466549804534799122L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f103515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final f<T> f103516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f103517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f103518d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f103519e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f103520f;

        c(v<? super T> vVar, f<T> fVar) {
            this.f103515a = vVar;
            this.f103516b = fVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f103519e) {
                return;
            }
            this.f103519e = true;
            this.f103516b.u(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f103518d, j10);
                this.f103516b.f103509a.e(this);
            }
        }
    }

    /* JADX INFO: compiled from: ReplayProcessor.java */
    static final class d<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f103521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f103522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f103523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0 f103524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f103525e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile C1143f<T> f103526f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        C1143f<T> f103527g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Throwable f103528h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f103529i;

        d(int i10, long j10, TimeUnit timeUnit, j0 j0Var) {
            io.reactivex.internal.functions.b.h(i10, "maxSize");
            this.f103521a = i10;
            io.reactivex.internal.functions.b.i(j10, "maxAge");
            this.f103522b = j10;
            io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
            this.f103523c = timeUnit;
            io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
            this.f103524d = j0Var;
            C1143f<T> c1143f = new C1143f<>(null, 0L);
            this.f103527g = c1143f;
            this.f103526f = c1143f;
        }

        @Override // io.reactivex.processors.f.b
        public void a() {
            if (this.f103526f.f103537a != null) {
                C1143f<T> c1143f = new C1143f<>(null, 0L);
                c1143f.lazySet(this.f103526f.get());
                this.f103526f = c1143f;
            }
        }

        @Override // io.reactivex.processors.f.b
        public void b() {
            i();
            this.f103529i = true;
        }

        @Override // io.reactivex.processors.f.b
        public void c(T t10) {
            C1143f<T> c1143f = new C1143f<>(t10, this.f103524d.e(this.f103523c));
            C1143f<T> c1143f2 = this.f103527g;
            this.f103527g = c1143f;
            this.f103525e++;
            c1143f2.set(c1143f);
            h();
        }

        @Override // io.reactivex.processors.f.b
        public T[] d(T[] tArr) {
            C1143f<T> c1143fF = f();
            int iG = g(c1143fF);
            if (iG == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < iG) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iG));
            }
            for (int i10 = 0; i10 != iG; i10++) {
                c1143fF = c1143fF.get();
                tArr[i10] = c1143fF.f103537a;
            }
            if (tArr.length > iG) {
                tArr[iG] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.f.b
        public void e(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            v<? super T> vVar = cVar.f103515a;
            C1143f<T> c1143fF = (C1143f) cVar.f103517c;
            if (c1143fF == null) {
                c1143fF = f();
            }
            long j10 = cVar.f103520f;
            int iAddAndGet = 1;
            do {
                long j11 = cVar.f103518d.get();
                while (j10 != j11) {
                    if (cVar.f103519e) {
                        cVar.f103517c = null;
                        return;
                    }
                    boolean z10 = this.f103529i;
                    C1143f<T> c1143f = c1143fF.get();
                    boolean z11 = c1143f == null;
                    if (z10 && z11) {
                        cVar.f103517c = null;
                        cVar.f103519e = true;
                        Throwable th = this.f103528h;
                        if (th == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            vVar.onError(th);
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    vVar.onNext(c1143f.f103537a);
                    j10++;
                    c1143fF = c1143f;
                }
                if (j10 == j11) {
                    if (cVar.f103519e) {
                        cVar.f103517c = null;
                        return;
                    }
                    if (this.f103529i && c1143fF.get() == null) {
                        cVar.f103517c = null;
                        cVar.f103519e = true;
                        Throwable th2 = this.f103528h;
                        if (th2 == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            vVar.onError(th2);
                            return;
                        }
                    }
                }
                cVar.f103517c = c1143fF;
                cVar.f103520f = j10;
                iAddAndGet = cVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.processors.f.b
        public void error(Throwable th) {
            i();
            this.f103528h = th;
            this.f103529i = true;
        }

        C1143f<T> f() {
            C1143f<T> c1143f;
            C1143f<T> c1143f2 = this.f103526f;
            long jE = this.f103524d.e(this.f103523c) - this.f103522b;
            C1143f<T> c1143f3 = c1143f2.get();
            while (true) {
                C1143f<T> c1143f4 = c1143f3;
                c1143f = c1143f2;
                c1143f2 = c1143f4;
                if (c1143f2 == null || c1143f2.f103538b > jE) {
                    break;
                }
                c1143f3 = c1143f2.get();
            }
            return c1143f;
        }

        int g(C1143f<T> c1143f) {
            int i10 = 0;
            while (i10 != Integer.MAX_VALUE && (c1143f = c1143f.get()) != null) {
                i10++;
            }
            return i10;
        }

        @Override // io.reactivex.processors.f.b
        public Throwable getError() {
            return this.f103528h;
        }

        @Override // io.reactivex.processors.f.b
        @pb.g
        public T getValue() {
            C1143f<T> c1143f = this.f103526f;
            while (true) {
                C1143f<T> c1143f2 = c1143f.get();
                if (c1143f2 == null) {
                    break;
                }
                c1143f = c1143f2;
            }
            if (c1143f.f103538b < this.f103524d.e(this.f103523c) - this.f103522b) {
                return null;
            }
            return c1143f.f103537a;
        }

        void h() {
            int i10 = this.f103525e;
            if (i10 > this.f103521a) {
                this.f103525e = i10 - 1;
                this.f103526f = this.f103526f.get();
            }
            long jE = this.f103524d.e(this.f103523c) - this.f103522b;
            C1143f<T> c1143f = this.f103526f;
            while (this.f103525e > 1) {
                C1143f<T> c1143f2 = c1143f.get();
                if (c1143f2 == null) {
                    this.f103526f = c1143f;
                    return;
                } else if (c1143f2.f103538b > jE) {
                    this.f103526f = c1143f;
                    return;
                } else {
                    this.f103525e--;
                    c1143f = c1143f2;
                }
            }
            this.f103526f = c1143f;
        }

        void i() {
            long jE = this.f103524d.e(this.f103523c) - this.f103522b;
            C1143f<T> c1143f = this.f103526f;
            while (true) {
                C1143f<T> c1143f2 = c1143f.get();
                if (c1143f2 == null) {
                    if (c1143f.f103537a != null) {
                        this.f103526f = new C1143f<>(null, 0L);
                        return;
                    } else {
                        this.f103526f = c1143f;
                        return;
                    }
                }
                if (c1143f2.f103538b > jE) {
                    if (c1143f.f103537a == null) {
                        this.f103526f = c1143f;
                        return;
                    }
                    C1143f<T> c1143f3 = new C1143f<>(null, 0L);
                    c1143f3.lazySet(c1143f.get());
                    this.f103526f = c1143f3;
                    return;
                }
                c1143f = c1143f2;
            }
        }

        @Override // io.reactivex.processors.f.b
        public boolean isDone() {
            return this.f103529i;
        }

        @Override // io.reactivex.processors.f.b
        public int size() {
            return g(f());
        }
    }

    /* JADX INFO: compiled from: ReplayProcessor.java */
    static final class e<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f103530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f103531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile a<T> f103532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<T> f103533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f103534e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f103535f;

        e(int i10) {
            io.reactivex.internal.functions.b.h(i10, "maxSize");
            this.f103530a = i10;
            a<T> aVar = new a<>(null);
            this.f103533d = aVar;
            this.f103532c = aVar;
        }

        @Override // io.reactivex.processors.f.b
        public void a() {
            if (this.f103532c.f103513a != null) {
                a<T> aVar = new a<>(null);
                aVar.lazySet(this.f103532c.get());
                this.f103532c = aVar;
            }
        }

        @Override // io.reactivex.processors.f.b
        public void b() {
            a();
            this.f103535f = true;
        }

        @Override // io.reactivex.processors.f.b
        public void c(T t10) {
            a<T> aVar = new a<>(t10);
            a<T> aVar2 = this.f103533d;
            this.f103533d = aVar;
            this.f103531b++;
            aVar2.set(aVar);
            f();
        }

        @Override // io.reactivex.processors.f.b
        public T[] d(T[] tArr) {
            a<T> aVar = this.f103532c;
            a<T> aVar2 = aVar;
            int i10 = 0;
            while (true) {
                aVar2 = aVar2.get();
                if (aVar2 == null) {
                    break;
                }
                i10++;
            }
            if (tArr.length < i10) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
            }
            for (int i11 = 0; i11 < i10; i11++) {
                aVar = aVar.get();
                tArr[i11] = aVar.f103513a;
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.f.b
        public void e(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            v<? super T> vVar = cVar.f103515a;
            a<T> aVar = (a) cVar.f103517c;
            if (aVar == null) {
                aVar = this.f103532c;
            }
            long j10 = cVar.f103520f;
            int iAddAndGet = 1;
            do {
                long j11 = cVar.f103518d.get();
                while (j10 != j11) {
                    if (cVar.f103519e) {
                        cVar.f103517c = null;
                        return;
                    }
                    boolean z10 = this.f103535f;
                    a<T> aVar2 = aVar.get();
                    boolean z11 = aVar2 == null;
                    if (z10 && z11) {
                        cVar.f103517c = null;
                        cVar.f103519e = true;
                        Throwable th = this.f103534e;
                        if (th == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            vVar.onError(th);
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    vVar.onNext(aVar2.f103513a);
                    j10++;
                    aVar = aVar2;
                }
                if (j10 == j11) {
                    if (cVar.f103519e) {
                        cVar.f103517c = null;
                        return;
                    }
                    if (this.f103535f && aVar.get() == null) {
                        cVar.f103517c = null;
                        cVar.f103519e = true;
                        Throwable th2 = this.f103534e;
                        if (th2 == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            vVar.onError(th2);
                            return;
                        }
                    }
                }
                cVar.f103517c = aVar;
                cVar.f103520f = j10;
                iAddAndGet = cVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.processors.f.b
        public void error(Throwable th) {
            this.f103534e = th;
            a();
            this.f103535f = true;
        }

        void f() {
            int i10 = this.f103531b;
            if (i10 > this.f103530a) {
                this.f103531b = i10 - 1;
                this.f103532c = this.f103532c.get();
            }
        }

        @Override // io.reactivex.processors.f.b
        public Throwable getError() {
            return this.f103534e;
        }

        @Override // io.reactivex.processors.f.b
        public T getValue() {
            a<T> aVar = this.f103532c;
            while (true) {
                a<T> aVar2 = aVar.get();
                if (aVar2 == null) {
                    return aVar.f103513a;
                }
                aVar = aVar2;
            }
        }

        @Override // io.reactivex.processors.f.b
        public boolean isDone() {
            return this.f103535f;
        }

        @Override // io.reactivex.processors.f.b
        public int size() {
            a<T> aVar = this.f103532c;
            int i10 = 0;
            while (i10 != Integer.MAX_VALUE && (aVar = aVar.get()) != null) {
                i10++;
            }
            return i10;
        }
    }

    /* JADX INFO: renamed from: io.reactivex.processors.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReplayProcessor.java */
    static final class C1143f<T> extends AtomicReference<C1143f<T>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103536c = 6404226426336033100L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f103537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f103538b;

        C1143f(T t10, long j10) {
            this.f103537a = t10;
            this.f103538b = j10;
        }
    }

    /* JADX INFO: compiled from: ReplayProcessor.java */
    static final class g<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<T> f103539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Throwable f103540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f103541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile int f103542d;

        g(int i10) {
            io.reactivex.internal.functions.b.h(i10, "capacityHint");
            this.f103539a = new ArrayList(i10);
        }

        @Override // io.reactivex.processors.f.b
        public void a() {
        }

        @Override // io.reactivex.processors.f.b
        public void b() {
            this.f103541c = true;
        }

        @Override // io.reactivex.processors.f.b
        public void c(T t10) {
            this.f103539a.add(t10);
            this.f103542d++;
        }

        @Override // io.reactivex.processors.f.b
        public T[] d(T[] tArr) {
            int i10 = this.f103542d;
            if (i10 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<T> list = this.f103539a;
            if (tArr.length < i10) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
            }
            for (int i11 = 0; i11 < i10; i11++) {
                tArr[i11] = list.get(i11);
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.f.b
        public void e(c<T> cVar) {
            int iIntValue;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            List<T> list = this.f103539a;
            v<? super T> vVar = cVar.f103515a;
            Integer num = (Integer) cVar.f103517c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.f103517c = 0;
            }
            long j10 = cVar.f103520f;
            int iAddAndGet = 1;
            do {
                long j11 = cVar.f103518d.get();
                while (j10 != j11) {
                    if (cVar.f103519e) {
                        cVar.f103517c = null;
                        return;
                    }
                    boolean z10 = this.f103541c;
                    int i10 = this.f103542d;
                    if (z10 && iIntValue == i10) {
                        cVar.f103517c = null;
                        cVar.f103519e = true;
                        Throwable th = this.f103540b;
                        if (th == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            vVar.onError(th);
                            return;
                        }
                    }
                    if (iIntValue == i10) {
                        break;
                    }
                    vVar.onNext(list.get(iIntValue));
                    iIntValue++;
                    j10++;
                }
                if (j10 == j11) {
                    if (cVar.f103519e) {
                        cVar.f103517c = null;
                        return;
                    }
                    boolean z11 = this.f103541c;
                    int i11 = this.f103542d;
                    if (z11 && iIntValue == i11) {
                        cVar.f103517c = null;
                        cVar.f103519e = true;
                        Throwable th2 = this.f103540b;
                        if (th2 == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            vVar.onError(th2);
                            return;
                        }
                    }
                }
                cVar.f103517c = Integer.valueOf(iIntValue);
                cVar.f103520f = j10;
                iAddAndGet = cVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.processors.f.b
        public void error(Throwable th) {
            this.f103540b = th;
            this.f103541c = true;
        }

        @Override // io.reactivex.processors.f.b
        public Throwable getError() {
            return this.f103540b;
        }

        @Override // io.reactivex.processors.f.b
        @pb.g
        public T getValue() {
            int i10 = this.f103542d;
            if (i10 == 0) {
                return null;
            }
            return this.f103539a.get(i10 - 1);
        }

        @Override // io.reactivex.processors.f.b
        public boolean isDone() {
            return this.f103541c;
        }

        @Override // io.reactivex.processors.f.b
        public int size() {
            return this.f103542d;
        }
    }

    f(b<T> bVar) {
        this.f103509a = bVar;
    }

    @pb.f
    @pb.d
    public static <T> f<T> k() {
        return new f<>(new g(16));
    }

    @pb.f
    @pb.d
    public static <T> f<T> l(int i10) {
        return new f<>(new g(i10));
    }

    static <T> f<T> m() {
        return new f<>(new e(Integer.MAX_VALUE));
    }

    @pb.f
    @pb.d
    public static <T> f<T> n(int i10) {
        return new f<>(new e(i10));
    }

    @pb.f
    @pb.d
    public static <T> f<T> o(long j10, TimeUnit timeUnit, j0 j0Var) {
        return new f<>(new d(Integer.MAX_VALUE, j10, timeUnit, j0Var));
    }

    @pb.f
    @pb.d
    public static <T> f<T> p(long j10, TimeUnit timeUnit, j0 j0Var, int i10) {
        return new f<>(new d(i10, j10, timeUnit, j0Var));
    }

    @Override // io.reactivex.processors.c
    @pb.g
    public Throwable d() {
        b<T> bVar = this.f103509a;
        if (bVar.isDone()) {
            return bVar.getError();
        }
        return null;
    }

    @Override // io.reactivex.processors.c
    public boolean e() {
        b<T> bVar = this.f103509a;
        return bVar.isDone() && bVar.getError() == null;
    }

    @Override // io.reactivex.processors.c
    public boolean f() {
        return this.f103511c.get().length != 0;
    }

    @Override // io.reactivex.processors.c
    public boolean g() {
        b<T> bVar = this.f103509a;
        return bVar.isDone() && bVar.getError() != null;
    }

    boolean i(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f103511c.get();
            if (cVarArr == f103508f) {
                return false;
            }
            int length = cVarArr.length;
            cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
        } while (!a2.a(this.f103511c, cVarArr, cVarArr2));
        return true;
    }

    public void j() {
        this.f103509a.a();
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.f103510b) {
            return;
        }
        this.f103510b = true;
        b<T> bVar = this.f103509a;
        bVar.b();
        for (c<T> cVar : this.f103511c.getAndSet(f103508f)) {
            bVar.e(cVar);
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103510b) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103510b = true;
        b<T> bVar = this.f103509a;
        bVar.error(th);
        for (c<T> cVar : this.f103511c.getAndSet(f103508f)) {
            bVar.e(cVar);
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103510b) {
            return;
        }
        b<T> bVar = this.f103509a;
        bVar.c(t10);
        for (c<T> cVar : this.f103511c.get()) {
            bVar.e(cVar);
        }
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (this.f103510b) {
            wVar.cancel();
        } else {
            wVar.request(Long.MAX_VALUE);
        }
    }

    public T q() {
        return this.f103509a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Object[] r() {
        Object[] objArr = f103506d;
        Object[] objArrD = this.f103509a.d(objArr);
        return objArrD == objArr ? new Object[0] : objArrD;
    }

    public T[] s(T[] tArr) {
        return this.f103509a.d(tArr);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        c<T> cVar = new c<>(vVar, this);
        vVar.onSubscribe(cVar);
        if (i(cVar) && cVar.f103519e) {
            u(cVar);
        } else {
            this.f103509a.e(cVar);
        }
    }

    public boolean t() {
        return this.f103509a.size() != 0;
    }

    void u(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f103511c.get();
            if (cVarArr == f103508f || cVarArr == f103507e) {
                return;
            }
            int length = cVarArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (cVarArr[i10] == cVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                cVarArr2 = f103507e;
            } else {
                c[] cVarArr3 = new c[length - 1];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i10);
                System.arraycopy(cVarArr, i10 + 1, cVarArr3, i10, (length - i10) - 1);
                cVarArr2 = cVarArr3;
            }
        } while (!a2.a(this.f103511c, cVarArr, cVarArr2));
    }

    int v() {
        return this.f103509a.size();
    }

    int w() {
        return this.f103511c.get().length;
    }
}