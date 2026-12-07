package com.google.common.util.concurrent;

import com.google.common.collect.k6;
import com.google.common.collect.w7;
import com.google.common.collect.y7;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: Striped.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class w2<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f85156a = 1024;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f85157b = -1;

    /* JADX INFO: compiled from: Striped.java */
    private static class b<L> extends f<L> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object[] f85158d;

        @Override // com.google.common.util.concurrent.w2
        public L j(int i10) {
            return (L) this.f85158d[i10];
        }

        @Override // com.google.common.util.concurrent.w2
        public int s() {
            return this.f85158d.length;
        }

        private b(int stripes, com.google.common.base.s0<L> supplier) {
            super(stripes);
            int i10 = 0;
            com.google.common.base.j0.e(stripes <= 1073741824, "Stripes must be <= 2^30)");
            this.f85158d = new Object[this.f85168c + 1];
            while (true) {
                Object[] objArr = this.f85158d;
                if (i10 >= objArr.length) {
                    return;
                }
                objArr[i10] = supplier.get();
                i10++;
            }
        }
    }

    /* JADX INFO: compiled from: Striped.java */
    @com.google.common.annotations.e
    static class c<L> extends f<L> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final ConcurrentMap<Integer, L> f85159d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final com.google.common.base.s0<L> f85160e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f85161f;

        c(int stripes, com.google.common.base.s0<L> supplier) {
            super(stripes);
            int i10 = this.f85168c;
            this.f85161f = i10 == -1 ? Integer.MAX_VALUE : i10 + 1;
            this.f85160e = supplier;
            y7 y7Var = new y7();
            y7Var.m();
            this.f85159d = y7Var.i();
        }

        @Override // com.google.common.util.concurrent.w2
        public L j(int i10) {
            if (this.f85161f != Integer.MAX_VALUE) {
                com.google.common.base.j0.C(i10, s());
            }
            L l10 = this.f85159d.get(Integer.valueOf(i10));
            if (l10 != null) {
                return l10;
            }
            Object obj = this.f85160e.get();
            return (L) com.google.common.base.b0.a(this.f85159d.putIfAbsent(Integer.valueOf(i10), (L) obj), obj);
        }

        @Override // com.google.common.util.concurrent.w2
        public int s() {
            return this.f85161f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Striped.java */
    static class d extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f85162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f85163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f85164c;

        d() {
            super(false);
        }
    }

    /* JADX INFO: compiled from: Striped.java */
    private static class e extends Semaphore {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f85165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f85166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f85167c;

        e(int permits) {
            super(permits, false);
        }
    }

    /* JADX INFO: compiled from: Striped.java */
    private static abstract class f<L> extends w2<L> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f85168c;

        f(int stripes) {
            com.google.common.base.j0.e(stripes > 0, "Stripes must be positive");
            this.f85168c = stripes > 1073741824 ? -1 : w2.g(stripes) - 1;
        }

        @Override // com.google.common.util.concurrent.w2
        public final L i(Object key) {
            return j(k(key));
        }

        @Override // com.google.common.util.concurrent.w2
        final int k(Object key) {
            return w2.t(key.hashCode()) & this.f85168c;
        }
    }

    /* JADX INFO: compiled from: Striped.java */
    @com.google.common.annotations.e
    static class g<L> extends f<L> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceArray<a<? extends L>> f85169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final com.google.common.base.s0<L> f85170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f85171f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final ReferenceQueue<L> f85172g;

        /* JADX INFO: compiled from: Striped.java */
        private static final class a<L> extends WeakReference<L> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final int f85173a;

            a(L referent, int index, ReferenceQueue<L> queue) {
                super(referent, queue);
                this.f85173a = index;
            }
        }

        g(int stripes, com.google.common.base.s0<L> supplier) {
            super(stripes);
            this.f85172g = new ReferenceQueue<>();
            int i10 = this.f85168c;
            int i11 = i10 == -1 ? Integer.MAX_VALUE : i10 + 1;
            this.f85171f = i11;
            this.f85169d = new AtomicReferenceArray<>(i11);
            this.f85170e = supplier;
        }

        private void u() {
            while (true) {
                Reference<? extends L> referencePoll = this.f85172g.poll();
                if (referencePoll == null) {
                    return;
                }
                a aVar = (a) referencePoll;
                x2.a(this.f85169d, aVar.f85173a, aVar, null);
            }
        }

        @Override // com.google.common.util.concurrent.w2
        public L j(int i10) {
            if (this.f85171f != Integer.MAX_VALUE) {
                com.google.common.base.j0.C(i10, s());
            }
            a<? extends L> aVar = this.f85169d.get(i10);
            L l10 = aVar == null ? null : aVar.get();
            if (l10 != null) {
                return l10;
            }
            L l11 = (L) this.f85170e.get();
            a aVar2 = new a(l11, i10, this.f85172g);
            while (!x2.a(this.f85169d, i10, aVar, aVar2)) {
                aVar = this.f85169d.get(i10);
                L l12 = aVar == null ? null : aVar.get();
                if (l12 != null) {
                    return l12;
                }
            }
            u();
            return l11;
        }

        @Override // com.google.common.util.concurrent.w2
        public int s() {
            return this.f85171f;
        }
    }

    /* JADX INFO: compiled from: Striped.java */
    private static final class h extends x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Condition f85174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j f85175b;

        h(Condition delegate, j strongReference) {
            this.f85174a = delegate;
            this.f85175b = strongReference;
        }

        @Override // com.google.common.util.concurrent.x0
        Condition a() {
            return this.f85174a;
        }
    }

    /* JADX INFO: compiled from: Striped.java */
    private static final class i extends d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lock f85176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j f85177b;

        i(Lock delegate, j strongReference) {
            this.f85176a = delegate;
            this.f85177b = strongReference;
        }

        @Override // com.google.common.util.concurrent.d1
        Lock a() {
            return this.f85176a;
        }

        @Override // com.google.common.util.concurrent.d1, java.util.concurrent.locks.Lock
        public Condition newCondition() {
            return new h(this.f85176a.newCondition(), this.f85177b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Striped.java */
    static final class j implements ReadWriteLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReadWriteLock f85178a = new ReentrantReadWriteLock();

        j() {
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return new i(this.f85178a.readLock(), this);
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return new i(this.f85178a.writeLock(), this);
        }
    }

    private w2() {
    }

    public static Semaphore a(int i10) {
        return new e(i10, false);
    }

    public static /* synthetic */ Lock b() {
        return new ReentrantLock(false);
    }

    public static /* synthetic */ Semaphore c(int i10) {
        return new Semaphore(i10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(int x10) {
        return 1 << com.google.common.math.f.p(x10, RoundingMode.CEILING);
    }

    static <L> w2<L> h(int stripes, com.google.common.base.s0<L> supplier) {
        return new b(stripes, supplier);
    }

    static <L> w2<L> l(int stripes, com.google.common.base.s0<L> supplier) {
        return stripes < 1024 ? new g(stripes, supplier) : new c(stripes, supplier);
    }

    public static w2<Lock> m(int stripes) {
        return l(stripes, new u2());
    }

    public static w2<ReadWriteLock> n(int stripes) {
        return l(stripes, new q2());
    }

    public static w2<Semaphore> o(int stripes, final int permits) {
        return l(stripes, new com.google.common.base.s0() { // from class: com.google.common.util.concurrent.t2
            @Override // com.google.common.base.s0
            public final Object get() {
                return w2.c(permits);
            }
        });
    }

    public static w2<Lock> p(int stripes) {
        return h(stripes, new r2());
    }

    public static w2<ReadWriteLock> q(int stripes) {
        return h(stripes, new v2());
    }

    public static w2<Semaphore> r(int stripes, final int permits) {
        return h(stripes, new com.google.common.base.s0() { // from class: com.google.common.util.concurrent.s2
            @Override // com.google.common.base.s0
            public final Object get() {
                return w2.a(permits);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int t(int hashCode) {
        int i10 = hashCode ^ ((hashCode >>> 20) ^ (hashCode >>> 12));
        return (i10 >>> 4) ^ ((i10 >>> 7) ^ i10);
    }

    public Iterable<L> f(Iterable<? extends Object> keys) {
        ArrayList arrayListR = w7.r(keys);
        if (arrayListR.isEmpty()) {
            return k6.I();
        }
        int[] iArr = new int[arrayListR.size()];
        for (int i10 = 0; i10 < arrayListR.size(); i10++) {
            iArr[i10] = k(arrayListR.get(i10));
        }
        Arrays.sort(iArr);
        int i11 = iArr[0];
        arrayListR.set(0, j(i11));
        for (int i12 = 1; i12 < arrayListR.size(); i12++) {
            int i13 = iArr[i12];
            if (i13 == i11) {
                arrayListR.set(i12, arrayListR.get(i12 - 1));
            } else {
                arrayListR.set(i12, j(i13));
                i11 = i13;
            }
        }
        return Collections.unmodifiableList(arrayListR);
    }

    public abstract L i(Object key);

    public abstract L j(int index);

    abstract int k(Object key);

    public abstract int s();

    w2(a aVar) {
    }
}