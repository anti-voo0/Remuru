package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import io.reactivex.i0;
import io.reactivex.internal.util.q;
import io.reactivex.j0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ReplaySubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends i<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final c[] f103630d = new c[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final c[] f103631e = new c[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object[] f103632f = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b<T> f103633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<c<T>[]> f103634b = new AtomicReference<>(f103630d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f103635c;

    /* JADX INFO: compiled from: ReplaySubject.java */
    static final class a<T> extends AtomicReference<a<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103636b = 6404226426336033100L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f103637a;

        a(T t10) {
            this.f103637a = t10;
        }
    }

    /* JADX INFO: compiled from: ReplaySubject.java */
    interface b<T> {
        void a();

        void add(T t10);

        void b(Object obj);

        void c(c<T> cVar);

        boolean compareAndSet(Object obj, Object obj2);

        T[] d(T[] tArr);

        Object get();

        @pb.g
        T getValue();

        int size();
    }

    /* JADX INFO: compiled from: ReplaySubject.java */
    static final class c<T> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f103638e = 466549804534799122L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super T> f103639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final f<T> f103640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f103641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f103642d;

        c(i0<? super T> i0Var, f<T> fVar) {
            this.f103639a = i0Var;
            this.f103640b = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103642d) {
                return;
            }
            this.f103642d = true;
            this.f103640b.z8(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103642d;
        }
    }

    /* JADX INFO: compiled from: ReplaySubject.java */
    static final class d<T> extends AtomicReference<Object> implements b<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f103643i = -8056260896137901749L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f103644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f103645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f103646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0 f103647d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f103648e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile C1147f<Object> f103649f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        C1147f<Object> f103650g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f103651h;

        d(int i10, long j10, TimeUnit timeUnit, j0 j0Var) {
            io.reactivex.internal.functions.b.h(i10, "maxSize");
            this.f103644a = i10;
            io.reactivex.internal.functions.b.i(j10, "maxAge");
            this.f103645b = j10;
            io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
            this.f103646c = timeUnit;
            io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
            this.f103647d = j0Var;
            C1147f<Object> c1147f = new C1147f<>(null, 0L);
            this.f103650g = c1147f;
            this.f103649f = c1147f;
        }

        @Override // io.reactivex.subjects.f.b
        public void a() {
            C1147f<Object> c1147f = this.f103649f;
            if (c1147f.f103659a != null) {
                C1147f<Object> c1147f2 = new C1147f<>(null, 0L);
                c1147f2.lazySet(c1147f.get());
                this.f103649f = c1147f2;
            }
        }

        @Override // io.reactivex.subjects.f.b
        public void add(T t10) {
            C1147f<Object> c1147f = new C1147f<>(t10, this.f103647d.e(this.f103646c));
            C1147f<Object> c1147f2 = this.f103650g;
            this.f103650g = c1147f;
            this.f103648e++;
            c1147f2.set(c1147f);
            g();
        }

        @Override // io.reactivex.subjects.f.b
        public void b(Object obj) {
            C1147f<Object> c1147f = new C1147f<>(obj, Long.MAX_VALUE);
            C1147f<Object> c1147f2 = this.f103650g;
            this.f103650g = c1147f;
            this.f103648e++;
            c1147f2.lazySet(c1147f);
            h();
            this.f103651h = true;
        }

        @Override // io.reactivex.subjects.f.b
        public void c(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            i0<? super T> i0Var = cVar.f103639a;
            C1147f<Object> c1147fE = (C1147f) cVar.f103641c;
            if (c1147fE == null) {
                c1147fE = e();
            }
            int iAddAndGet = 1;
            while (!cVar.f103642d) {
                while (!cVar.f103642d) {
                    C1147f<T> c1147f = c1147fE.get();
                    if (c1147f != null) {
                        T t10 = c1147f.f103659a;
                        if (this.f103651h && c1147f.get() == null) {
                            if (q.l(t10)) {
                                i0Var.onComplete();
                            } else {
                                i0Var.onError(q.i(t10));
                            }
                            cVar.f103641c = null;
                            cVar.f103642d = true;
                            return;
                        }
                        i0Var.onNext(t10);
                        c1147fE = c1147f;
                    } else if (c1147fE.get() == null) {
                        cVar.f103641c = c1147fE;
                        iAddAndGet = cVar.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
                cVar.f103641c = null;
                return;
            }
            cVar.f103641c = null;
        }

        @Override // io.reactivex.subjects.f.b
        public T[] d(T[] tArr) {
            C1147f<T> c1147fE = e();
            int iF = f(c1147fE);
            if (iF == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < iF) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iF));
            }
            for (int i10 = 0; i10 != iF; i10++) {
                c1147fE = c1147fE.get();
                tArr[i10] = c1147fE.f103659a;
            }
            if (tArr.length > iF) {
                tArr[iF] = null;
            }
            return tArr;
        }

        C1147f<Object> e() {
            C1147f<Object> c1147f;
            C1147f<Object> c1147f2 = this.f103649f;
            long jE = this.f103647d.e(this.f103646c) - this.f103645b;
            C1147f<T> c1147f3 = c1147f2.get();
            while (true) {
                C1147f<T> c1147f4 = c1147f3;
                c1147f = c1147f2;
                c1147f2 = c1147f4;
                if (c1147f2 == null || c1147f2.f103660b > jE) {
                    break;
                }
                c1147f3 = c1147f2.get();
            }
            return c1147f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int f(C1147f<Object> c1147f) {
            int i10 = 0;
            while (true) {
                if (i10 == Integer.MAX_VALUE) {
                    break;
                }
                C1147f<T> c1147f2 = c1147f.get();
                if (c1147f2 == null) {
                    Object obj = c1147f.f103659a;
                    if (q.l(obj) || q.n(obj)) {
                        return i10 - 1;
                    }
                } else {
                    i10++;
                    c1147f = c1147f2;
                }
            }
        }

        void g() {
            int i10 = this.f103648e;
            if (i10 > this.f103644a) {
                this.f103648e = i10 - 1;
                this.f103649f = this.f103649f.get();
            }
            long jE = this.f103647d.e(this.f103646c) - this.f103645b;
            C1147f<Object> c1147f = this.f103649f;
            while (this.f103648e > 1) {
                C1147f<T> c1147f2 = c1147f.get();
                if (c1147f2 == null) {
                    this.f103649f = c1147f;
                    return;
                } else if (c1147f2.f103660b > jE) {
                    this.f103649f = c1147f;
                    return;
                } else {
                    this.f103648e--;
                    c1147f = c1147f2;
                }
            }
            this.f103649f = c1147f;
        }

        @Override // io.reactivex.subjects.f.b
        @pb.g
        public T getValue() {
            T t10;
            C1147f<Object> c1147f = this.f103649f;
            C1147f<Object> c1147f2 = null;
            while (true) {
                C1147f<T> c1147f3 = c1147f.get();
                if (c1147f3 == null) {
                    break;
                }
                c1147f2 = c1147f;
                c1147f = c1147f3;
            }
            if (c1147f.f103660b >= this.f103647d.e(this.f103646c) - this.f103645b && (t10 = (T) c1147f.f103659a) != null) {
                return (q.l(t10) || q.n(t10)) ? (T) c1147f2.f103659a : t10;
            }
            return null;
        }

        void h() {
            long jE = this.f103647d.e(this.f103646c) - this.f103645b;
            C1147f<Object> c1147f = this.f103649f;
            while (true) {
                C1147f<T> c1147f2 = c1147f.get();
                if (c1147f2.get() == null) {
                    if (c1147f.f103659a == null) {
                        this.f103649f = c1147f;
                        return;
                    }
                    C1147f<Object> c1147f3 = new C1147f<>(null, 0L);
                    c1147f3.lazySet(c1147f.get());
                    this.f103649f = c1147f3;
                    return;
                }
                if (c1147f2.f103660b > jE) {
                    if (c1147f.f103659a == null) {
                        this.f103649f = c1147f;
                        return;
                    }
                    C1147f<Object> c1147f4 = new C1147f<>(null, 0L);
                    c1147f4.lazySet(c1147f.get());
                    this.f103649f = c1147f4;
                    return;
                }
                c1147f = c1147f2;
            }
        }

        @Override // io.reactivex.subjects.f.b
        public int size() {
            return f(e());
        }
    }

    /* JADX INFO: compiled from: ReplaySubject.java */
    static final class e<T> extends AtomicReference<Object> implements b<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f103652f = 1107649250281456395L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f103653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f103654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile a<Object> f103655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<Object> f103656d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f103657e;

        e(int i10) {
            io.reactivex.internal.functions.b.h(i10, "maxSize");
            this.f103653a = i10;
            a<Object> aVar = new a<>(null);
            this.f103656d = aVar;
            this.f103655c = aVar;
        }

        @Override // io.reactivex.subjects.f.b
        public void a() {
            a<Object> aVar = this.f103655c;
            if (aVar.f103637a != null) {
                a<Object> aVar2 = new a<>(null);
                aVar2.lazySet(aVar.get());
                this.f103655c = aVar2;
            }
        }

        @Override // io.reactivex.subjects.f.b
        public void add(T t10) {
            a<Object> aVar = new a<>(t10);
            a<Object> aVar2 = this.f103656d;
            this.f103656d = aVar;
            this.f103654b++;
            aVar2.set(aVar);
            e();
        }

        @Override // io.reactivex.subjects.f.b
        public void b(Object obj) {
            a<Object> aVar = new a<>(obj);
            a<Object> aVar2 = this.f103656d;
            this.f103656d = aVar;
            this.f103654b++;
            aVar2.lazySet(aVar);
            a();
            this.f103657e = true;
        }

        @Override // io.reactivex.subjects.f.b
        public void c(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            i0<? super T> i0Var = cVar.f103639a;
            a<Object> aVar = (a) cVar.f103641c;
            if (aVar == null) {
                aVar = this.f103655c;
            }
            int iAddAndGet = 1;
            while (!cVar.f103642d) {
                a<T> aVar2 = aVar.get();
                if (aVar2 != null) {
                    T t10 = aVar2.f103637a;
                    if (this.f103657e && aVar2.get() == null) {
                        if (q.l(t10)) {
                            i0Var.onComplete();
                        } else {
                            i0Var.onError(q.i(t10));
                        }
                        cVar.f103641c = null;
                        cVar.f103642d = true;
                        return;
                    }
                    i0Var.onNext(t10);
                    aVar = aVar2;
                } else if (aVar.get() != null) {
                    continue;
                } else {
                    cVar.f103641c = aVar;
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f103641c = null;
        }

        @Override // io.reactivex.subjects.f.b
        public T[] d(T[] tArr) {
            a<T> aVar = this.f103655c;
            int size = size();
            if (size == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i10 = 0; i10 != size; i10++) {
                aVar = aVar.get();
                tArr[i10] = aVar.f103637a;
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }

        void e() {
            int i10 = this.f103654b;
            if (i10 > this.f103653a) {
                this.f103654b = i10 - 1;
                this.f103655c = this.f103655c.get();
            }
        }

        @Override // io.reactivex.subjects.f.b
        @pb.g
        public T getValue() {
            a<Object> aVar = this.f103655c;
            a<Object> aVar2 = null;
            while (true) {
                a<T> aVar3 = aVar.get();
                if (aVar3 == null) {
                    break;
                }
                aVar2 = aVar;
                aVar = aVar3;
            }
            T t10 = (T) aVar.f103637a;
            if (t10 == null) {
                return null;
            }
            return (q.l(t10) || q.n(t10)) ? (T) aVar2.f103637a : t10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        
            return r1;
         */
        @Override // io.reactivex.subjects.f.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int size() {
            a<Object> aVar = this.f103655c;
            int i10 = 0;
            while (true) {
                if (i10 == Integer.MAX_VALUE) {
                    break;
                }
                a<T> aVar2 = aVar.get();
                if (aVar2 == null) {
                    Object obj = aVar.f103637a;
                    if (q.l(obj) || q.n(obj)) {
                        return i10 - 1;
                    }
                } else {
                    i10++;
                    aVar = aVar2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.subjects.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReplaySubject.java */
    static final class C1147f<T> extends AtomicReference<C1147f<T>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103658c = 6404226426336033100L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f103659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f103660b;

        C1147f(T t10, long j10) {
            this.f103659a = t10;
            this.f103660b = j10;
        }
    }

    /* JADX INFO: compiled from: ReplaySubject.java */
    static final class g<T> extends AtomicReference<Object> implements b<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f103661d = -733876083048047795L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Object> f103662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile boolean f103663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile int f103664c;

        g(int i10) {
            io.reactivex.internal.functions.b.h(i10, "capacityHint");
            this.f103662a = new ArrayList(i10);
        }

        @Override // io.reactivex.subjects.f.b
        public void a() {
        }

        @Override // io.reactivex.subjects.f.b
        public void add(T t10) {
            this.f103662a.add(t10);
            this.f103664c++;
        }

        @Override // io.reactivex.subjects.f.b
        public void b(Object obj) {
            this.f103662a.add(obj);
            this.f103664c++;
            this.f103663b = true;
        }

        @Override // io.reactivex.subjects.f.b
        public void c(c<T> cVar) {
            int iIntValue;
            int i10;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.f103662a;
            i0<? super T> i0Var = cVar.f103639a;
            Integer num = (Integer) cVar.f103641c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.f103641c = 0;
            }
            int iAddAndGet = 1;
            while (!cVar.f103642d) {
                int i11 = this.f103664c;
                while (i11 != iIntValue) {
                    if (cVar.f103642d) {
                        cVar.f103641c = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.f103663b && (i10 = iIntValue + 1) == i11 && i10 == (i11 = this.f103664c)) {
                        if (q.l(obj)) {
                            i0Var.onComplete();
                        } else {
                            i0Var.onError(q.i(obj));
                        }
                        cVar.f103641c = null;
                        cVar.f103642d = true;
                        return;
                    }
                    i0Var.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.f103664c) {
                    cVar.f103641c = Integer.valueOf(iIntValue);
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f103641c = null;
        }

        @Override // io.reactivex.subjects.f.b
        public T[] d(T[] tArr) {
            int i10 = this.f103664c;
            if (i10 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<Object> list = this.f103662a;
            Object obj = list.get(i10 - 1);
            if ((q.l(obj) || q.n(obj)) && i10 - 1 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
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

        @Override // io.reactivex.subjects.f.b
        @pb.g
        public T getValue() {
            int i10 = this.f103664c;
            if (i10 == 0) {
                return null;
            }
            List<Object> list = this.f103662a;
            T t10 = (T) list.get(i10 - 1);
            if (!q.l(t10) && !q.n(t10)) {
                return t10;
            }
            if (i10 == 1) {
                return null;
            }
            return (T) list.get(i10 - 2);
        }

        @Override // io.reactivex.subjects.f.b
        public int size() {
            int i10 = this.f103664c;
            if (i10 == 0) {
                return 0;
            }
            int i11 = i10 - 1;
            Object obj = this.f103662a.get(i11);
            return (q.l(obj) || q.n(obj)) ? i11 : i10;
        }
    }

    f(b<T> bVar) {
        this.f103633a = bVar;
    }

    @pb.f
    @pb.d
    public static <T> f<T> o8() {
        return new f<>(new g(16));
    }

    @pb.f
    @pb.d
    public static <T> f<T> p8(int i10) {
        return new f<>(new g(i10));
    }

    static <T> f<T> q8() {
        return new f<>(new e(Integer.MAX_VALUE));
    }

    @pb.f
    @pb.d
    public static <T> f<T> r8(int i10) {
        return new f<>(new e(i10));
    }

    @pb.f
    @pb.d
    public static <T> f<T> s8(long j10, TimeUnit timeUnit, j0 j0Var) {
        return new f<>(new d(Integer.MAX_VALUE, j10, timeUnit, j0Var));
    }

    @pb.f
    @pb.d
    public static <T> f<T> t8(long j10, TimeUnit timeUnit, j0 j0Var, int i10) {
        return new f<>(new d(i10, j10, timeUnit, j0Var));
    }

    int A8() {
        return this.f103633a.size();
    }

    c<T>[] B8(Object obj) {
        return this.f103633a.compareAndSet(null, obj) ? this.f103634b.getAndSet(f103631e) : f103631e;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super T> i0Var) {
        c<T> cVar = new c<>(i0Var, this);
        i0Var.onSubscribe(cVar);
        if (cVar.f103642d) {
            return;
        }
        if (m8(cVar) && cVar.f103642d) {
            z8(cVar);
        } else {
            this.f103633a.c(cVar);
        }
    }

    @Override // io.reactivex.subjects.i
    @pb.g
    public Throwable h8() {
        Object obj = this.f103633a.get();
        if (q.n(obj)) {
            return q.i(obj);
        }
        return null;
    }

    @Override // io.reactivex.subjects.i
    public boolean i8() {
        return q.l(this.f103633a.get());
    }

    @Override // io.reactivex.subjects.i
    public boolean j8() {
        return this.f103634b.get().length != 0;
    }

    @Override // io.reactivex.subjects.i
    public boolean k8() {
        return q.n(this.f103633a.get());
    }

    boolean m8(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f103634b.get();
            if (cVarArr == f103631e) {
                return false;
            }
            int length = cVarArr.length;
            cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
        } while (!a2.a(this.f103634b, cVarArr, cVarArr2));
        return true;
    }

    public void n8() {
        this.f103633a.a();
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (this.f103635c) {
            return;
        }
        this.f103635c = true;
        q qVar = q.COMPLETE;
        b<T> bVar = this.f103633a;
        bVar.b(qVar);
        for (c<T> cVar : B8(qVar)) {
            bVar.c(cVar);
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103635c) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103635c = true;
        Object objG = q.g(th);
        b<T> bVar = this.f103633a;
        bVar.b(objG);
        for (c<T> cVar : B8(objG)) {
            bVar.c(cVar);
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103635c) {
            return;
        }
        b<T> bVar = this.f103633a;
        bVar.add(t10);
        for (c<T> cVar : this.f103634b.get()) {
            bVar.c(cVar);
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (this.f103635c) {
            cVar.dispose();
        }
    }

    @pb.g
    public T u8() {
        return this.f103633a.getValue();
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
    public Object[] v8() {
        Object[] objArr = f103632f;
        Object[] objArrD = this.f103633a.d(objArr);
        return objArrD == objArr ? new Object[0] : objArrD;
    }

    public T[] w8(T[] tArr) {
        return this.f103633a.d(tArr);
    }

    public boolean x8() {
        return this.f103633a.size() != 0;
    }

    int y8() {
        return this.f103634b.get().length;
    }

    void z8(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f103634b.get();
            if (cVarArr == f103631e || cVarArr == f103630d) {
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
                cVarArr2 = f103630d;
            } else {
                c[] cVarArr3 = new c[length - 1];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i10);
                System.arraycopy(cVarArr, i10 + 1, cVarArr3, i10, (length - i10) - 1);
                cVarArr2 = cVarArr3;
            }
        } while (!a2.a(this.f103634b, cVarArr, cVarArr2));
    }
}