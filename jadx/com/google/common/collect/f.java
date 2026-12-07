package com.google.common.collect;

import com.google.common.collect.p8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
abstract class f<E> extends i<E> implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f82563e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient x8<E> f82564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient long f82565d;

    /* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
    class a extends f<E>.c<E> {
        a() {
            super();
        }

        @Override // com.google.common.collect.f.c
        @a9
        E b(int entryIndex) {
            return f.this.f82564c.j(entryIndex);
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
    class b extends f<E>.c<p8.a<E>> {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.f.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p8.a<E> b(int entryIndex) {
            return f.this.f82564c.h(entryIndex);
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
    abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82569b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f82570c;

        c() {
            this.f82568a = f.this.f82564c.f();
            this.f82570c = f.this.f82564c.f83550d;
        }

        private void a() {
            if (f.this.f82564c.f83550d != this.f82570c) {
                throw new ConcurrentModificationException();
            }
        }

        @a9
        abstract T b(int entryIndex);

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f82568a >= 0;
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tB = b(this.f82568a);
            int i10 = this.f82568a;
            this.f82569b = i10;
            this.f82568a = f.this.f82564c.t(i10);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            a3.e(this.f82569b != -1);
            f fVar = f.this;
            fVar.f82565d -= (long) fVar.f82564c.y(this.f82569b);
            this.f82568a = f.this.f82564c.u(this.f82568a, this.f82569b);
            this.f82569b = -1;
            this.f82570c = f.this.f82564c.f83550d;
        }
    }

    f(int distinctElements) {
        this.f82564c = l(distinctElements);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i10 = stream.readInt();
        this.f82564c = l(3);
        w9.g(this, stream, i10);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void n(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        w9.k(this, stream);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public final int F1(@a9 E element, int occurrences) {
        if (occurrences == 0) {
            return this.f82564c.g(element);
        }
        com.google.common.base.j0.k(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int iN = this.f82564c.n(element);
        if (iN == -1) {
            this.f82564c.v(element, occurrences);
            this.f82565d += (long) occurrences;
            return 0;
        }
        int iL = this.f82564c.l(iN);
        long j10 = occurrences;
        long j11 = ((long) iL) + j10;
        com.google.common.base.j0.p(j11 <= 2147483647L, "too many occurrences: %s", j11);
        this.f82564c.C(iN, (int) j11);
        this.f82565d += j10;
        return iL;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public final int P2(@a9 E element, int count) {
        a3.b(count, "count");
        x8<E> x8Var = this.f82564c;
        int iW = count == 0 ? x8Var.w(element) : x8Var.v(element, count);
        this.f82565d += (long) (count - iW);
        return iW;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public final int P3(@tb.a Object element, int occurrences) {
        if (occurrences == 0) {
            return this.f82564c.g(element);
        }
        com.google.common.base.j0.k(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int iN = this.f82564c.n(element);
        if (iN == -1) {
            return 0;
        }
        int iL = this.f82564c.l(iN);
        if (iL > occurrences) {
            this.f82564c.C(iN, iL - occurrences);
        } else {
            this.f82564c.y(iN);
            occurrences = iL;
        }
        this.f82565d -= (long) occurrences;
        return iL;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public final boolean U1(@a9 E element, int oldCount, int newCount) {
        a3.b(oldCount, "oldCount");
        a3.b(newCount, "newCount");
        int iN = this.f82564c.n(element);
        if (iN == -1) {
            if (oldCount != 0) {
                return false;
            }
            if (newCount > 0) {
                this.f82564c.v(element, newCount);
                this.f82565d += (long) newCount;
            }
            return true;
        }
        if (this.f82564c.l(iN) != oldCount) {
            return false;
        }
        if (newCount == 0) {
            this.f82564c.y(iN);
            this.f82565d -= (long) oldCount;
        } else {
            this.f82564c.C(iN, newCount);
            this.f82565d += (long) (newCount - oldCount);
        }
        return true;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f82564c.a();
        this.f82565d = 0L;
    }

    @Override // com.google.common.collect.i
    final int e() {
        return this.f82564c.D();
    }

    @Override // com.google.common.collect.i
    final Iterator<E> f() {
        return new a();
    }

    @Override // com.google.common.collect.i
    final Iterator<p8.a<E>> i() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.p8
    public final Iterator<E> iterator() {
        return q8.n(this);
    }

    void j(p8<? super E> p8Var) {
        p8Var.getClass();
        int iF = this.f82564c.f();
        while (iF >= 0) {
            p8Var.F1(this.f82564c.j(iF), this.f82564c.l(iF));
            iF = this.f82564c.t(iF);
        }
    }

    abstract x8<E> l(int distinctElements);

    @Override // com.google.common.collect.p8
    public final int o4(@tb.a Object element) {
        return this.f82564c.g(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public final int size() {
        return com.google.common.primitives.l.A(this.f82565d);
    }
}