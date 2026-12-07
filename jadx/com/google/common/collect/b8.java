package com.google.common.collect;

import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: compiled from: MinMaxPriorityQueue.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public final class b8<E> extends AbstractQueue<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f82414g = 1431655765;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f82415h = -1431655766;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f82416i = 11;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b8<E>.c f82417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b8<E>.c f82418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @com.google.common.annotations.e
    final int f82419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f82420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82422f;

    /* JADX INFO: compiled from: MinMaxPriorityQueue.java */
    public static final class b<B> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f82423d = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparator<B> f82424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f82425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f82426c;

        static z8 a(b bVar) {
            return z8.v(bVar.f82424a);
        }

        private <T extends B> z8<T> g() {
            return z8.v(this.f82424a);
        }

        public <T extends B> b8<T> c() {
            return d(Collections.EMPTY_SET);
        }

        public <T extends B> b8<T> d(Iterable<? extends T> initialContents) {
            b8<T> b8Var = new b8<>(this, b8.x(this.f82425b, this.f82426c, initialContents));
            Iterator<? extends T> it = initialContents.iterator();
            while (it.hasNext()) {
                b8Var.offer(it.next());
            }
            return b8Var;
        }

        @y5.a
        public b<B> e(int expectedSize) {
            com.google.common.base.j0.d(expectedSize >= 0);
            this.f82425b = expectedSize;
            return this;
        }

        @y5.a
        public b<B> f(int maximumSize) {
            com.google.common.base.j0.d(maximumSize > 0);
            this.f82426c = maximumSize;
            return this;
        }

        private b(Comparator<B> comparator) {
            this.f82425b = -1;
            this.f82426c = Integer.MAX_VALUE;
            comparator.getClass();
            this.f82424a = comparator;
        }
    }

    /* JADX INFO: compiled from: MinMaxPriorityQueue.java */
    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z8<E> f82427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @f7.m
        b8<E>.c f82428b;

        c(z8<E> ordering) {
            this.f82427a = ordering;
        }

        private int k(int i10) {
            return m(m(i10));
        }

        private int l(int i10) {
            return (i10 * 2) + 1;
        }

        private int m(int i10) {
            return (i10 - 1) / 2;
        }

        private int n(int i10) {
            return (i10 * 2) + 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean q(int i10) {
            if (l(i10) < b8.this.f82421e && d(i10, l(i10)) > 0) {
                return false;
            }
            int i11 = (i10 * 2) + 2;
            if (i11 < b8.this.f82421e && d(i10, i11) > 0) {
                return false;
            }
            if (i10 <= 0 || d(i10, m(i10)) <= 0) {
                return i10 <= 2 || d(k(i10), i10) <= 0;
            }
            return false;
        }

        void b(int index, E x10) {
            c cVar;
            int iF = f(index, x10);
            if (iF == index) {
                iF = index;
                cVar = this;
            } else {
                cVar = this.f82428b;
            }
            cVar.c(iF, x10);
        }

        @y5.a
        int c(int i10, E e10) {
            while (i10 > 2) {
                int iK = k(i10);
                Object objN = b8.this.n(iK);
                if (this.f82427a.compare((E) objN, e10) <= 0) {
                    break;
                }
                b8.this.f82420d[i10] = objN;
                i10 = iK;
            }
            b8.this.f82420d[i10] = e10;
            return i10;
        }

        int d(int i10, int i11) {
            return this.f82427a.compare((E) b8.this.n(i10), (E) b8.this.n(i11));
        }

        int e(int i10, E e10) {
            int i11 = i(i10);
            if (i11 <= 0 || this.f82427a.compare((E) b8.this.n(i11), e10) >= 0) {
                return f(i10, e10);
            }
            b8.this.f82420d[i10] = b8.this.n(i11);
            b8.this.f82420d[i11] = e10;
            return i11;
        }

        int f(int i10, E e10) {
            int iM;
            if (i10 == 0) {
                b8.this.f82420d[0] = e10;
                return 0;
            }
            int iM2 = m(i10);
            Object objN = b8.this.n(iM2);
            if (iM2 != 0 && (iM = (m(iM2) * 2) + 2) != iM2 && l(iM) >= b8.this.f82421e) {
                Object objN2 = b8.this.n(iM);
                if (this.f82427a.compare((E) objN2, (E) objN) < 0) {
                    iM2 = iM;
                    objN = objN2;
                }
            }
            if (this.f82427a.compare((E) objN, e10) >= 0) {
                b8.this.f82420d[i10] = e10;
                return i10;
            }
            b8.this.f82420d[i10] = objN;
            b8.this.f82420d[iM2] = e10;
            return iM2;
        }

        int g(int index) {
            while (true) {
                int iJ = j(index);
                if (iJ <= 0) {
                    return index;
                }
                b8.this.f82420d[index] = b8.this.n(iJ);
                index = iJ;
            }
        }

        int h(int index, int len) {
            if (index >= b8.this.f82421e) {
                return -1;
            }
            com.google.common.base.j0.g0(index > 0);
            int iMin = Math.min(index, b8.this.f82421e - len) + len;
            for (int i10 = index + 1; i10 < iMin; i10++) {
                if (d(i10, index) < 0) {
                    index = i10;
                }
            }
            return index;
        }

        int i(int index) {
            return h(l(index), 2);
        }

        int j(int index) {
            int iL = l(index);
            if (iL < 0) {
                return -1;
            }
            return h(l(iL), 4);
        }

        int o(E e10) {
            int iM;
            int iM2 = m(b8.this.f82421e);
            if (iM2 != 0 && (iM = (m(iM2) * 2) + 2) != iM2 && l(iM) >= b8.this.f82421e) {
                Object objN = b8.this.n(iM);
                if (this.f82427a.compare((E) objN, e10) < 0) {
                    b8.this.f82420d[iM] = e10;
                    b8.this.f82420d[b8.this.f82421e] = objN;
                    return iM;
                }
            }
            return b8.this.f82421e;
        }

        @tb.a
        d<E> p(int removeIndex, int vacated, E toTrickle) {
            int iE = e(vacated, toTrickle);
            if (iE == vacated) {
                return null;
            }
            Object objN = iE < removeIndex ? b8.this.n(removeIndex) : b8.this.n(m(removeIndex));
            if (this.f82428b.c(iE, toTrickle) < removeIndex) {
                return new d<>(toTrickle, objN);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MinMaxPriorityQueue.java */
    static class d<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final E f82430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final E f82431b;

        d(E toTrickle, E replaced) {
            this.f82430a = toTrickle;
            this.f82431b = replaced;
        }
    }

    /* JADX INFO: compiled from: MinMaxPriorityQueue.java */
    private class e implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f82432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f82433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f82434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        private Queue<E> f82435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        private List<E> f82436e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        private E f82437f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f82438g;

        private e() {
            this.f82432a = -1;
            this.f82433b = -1;
            this.f82434c = b8.this.f82422f;
        }

        private void a() {
            if (b8.this.f82422f != this.f82434c) {
                throw new ConcurrentModificationException();
            }
        }

        private boolean b(Iterable<E> elements, E target) {
            Iterator<E> it = elements.iterator();
            while (it.hasNext()) {
                if (it.next() == target) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void c(int c10) {
            if (this.f82433b < c10) {
                if (this.f82436e != null) {
                    while (c10 < b8.this.size() && b(this.f82436e, b8.this.n(c10))) {
                        c10++;
                    }
                }
                this.f82433b = c10;
            }
        }

        private boolean d(Object target) {
            for (int i10 = 0; i10 < b8.this.f82421e; i10++) {
                if (b8.this.f82420d[i10] == target) {
                    b8.this.I(i10);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Queue<E> queue;
            a();
            c(this.f82432a + 1);
            return this.f82433b < b8.this.size() || !((queue = this.f82435d) == null || queue.isEmpty());
        }

        @Override // java.util.Iterator
        public E next() {
            a();
            c(this.f82432a + 1);
            if (this.f82433b < b8.this.size()) {
                int i10 = this.f82433b;
                this.f82432a = i10;
                this.f82438g = true;
                return (E) b8.this.n(i10);
            }
            if (this.f82435d != null) {
                this.f82432a = b8.this.size();
                E ePoll = this.f82435d.poll();
                this.f82437f = ePoll;
                if (ePoll != null) {
                    this.f82438g = true;
                    return ePoll;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        @Override // java.util.Iterator
        public void remove() {
            a3.e(this.f82438g);
            a();
            this.f82438g = false;
            this.f82434c++;
            if (this.f82432a >= b8.this.size()) {
                E e10 = this.f82437f;
                Objects.requireNonNull(e10);
                com.google.common.base.j0.g0(d(e10));
                this.f82437f = null;
                return;
            }
            d<E> dVarI = b8.this.I(this.f82432a);
            if (dVarI != null) {
                if (this.f82435d == null || this.f82436e == null) {
                    this.f82435d = new ArrayDeque();
                    this.f82436e = new ArrayList(3);
                }
                if (!b(this.f82436e, dVarI.f82430a)) {
                    this.f82435d.add(dVarI.f82430a);
                }
                if (!b(this.f82435d, dVarI.f82431b)) {
                    this.f82436e.add(dVarI.f82431b);
                }
            }
            this.f82432a--;
            this.f82433b--;
        }
    }

    public static b<Comparable> E(int maximumSize) {
        b<Comparable> bVar = new b<>(s8.f83305e);
        bVar.f(maximumSize);
        return bVar;
    }

    public static <B> b<B> F(Comparator<B> comparator) {
        return new b<>(comparator);
    }

    private E G(int index) {
        E eN = n(index);
        I(index);
        return eN;
    }

    private int f() {
        int length = this.f82420d.length;
        return i(length < 64 ? (length + 1) * 2 : com.google.common.math.f.d(length / 2, 3), this.f82419c);
    }

    private static int i(int queueSize, int maximumSize) {
        return Math.min(queueSize - 1, maximumSize) + 1;
    }

    public static <E extends Comparable<E>> b8<E> l() {
        return new b(s8.f83305e).d(Collections.EMPTY_SET);
    }

    public static <E extends Comparable<E>> b8<E> m(Iterable<? extends E> initialContents) {
        return new b(s8.f83305e).d(initialContents);
    }

    public static b<Comparable> o(int expectedSize) {
        b<Comparable> bVar = new b<>(s8.f83305e);
        bVar.e(expectedSize);
        return bVar;
    }

    @tb.a
    private d<E> q(int index, E toTrickle) {
        b8<E>.c cVarW = w(index);
        int iG = cVarW.g(index);
        int iC = cVarW.c(iG, toTrickle);
        if (iC == iG) {
            return cVarW.p(index, iG, toTrickle);
        }
        if (iC < index) {
            return new d<>(toTrickle, n(index));
        }
        return null;
    }

    private int s() {
        int i10 = this.f82421e;
        if (i10 != 1) {
            return (i10 == 2 || this.f82418b.d(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    private void t() {
        if (this.f82421e > this.f82420d.length) {
            Object[] objArr = new Object[f()];
            Object[] objArr2 = this.f82420d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f82420d = objArr;
        }
    }

    private b8<E>.c w(int i10) {
        return z(i10) ? this.f82417a : this.f82418b;
    }

    @com.google.common.annotations.e
    static int x(int configuredExpectedSize, int maximumSize, Iterable<?> initialContents) {
        if (configuredExpectedSize == -1) {
            configuredExpectedSize = 11;
        }
        if (initialContents instanceof Collection) {
            configuredExpectedSize = Math.max(configuredExpectedSize, ((Collection) initialContents).size());
        }
        return i(configuredExpectedSize, maximumSize);
    }

    @com.google.common.annotations.e
    static boolean z(int index) {
        int i10 = ~(~(index + 1));
        com.google.common.base.j0.h0(i10 > 0, "negative index");
        return (f82414g & i10) > (i10 & f82415h);
    }

    @com.google.common.annotations.e
    boolean B() {
        for (int i10 = 1; i10 < this.f82421e; i10++) {
            if (!w(i10).q(i10)) {
                return false;
            }
        }
        return true;
    }

    @com.google.common.annotations.e
    @y5.a
    @tb.a
    d<E> I(int index) {
        com.google.common.base.j0.d0(index, this.f82421e);
        this.f82422f++;
        int i10 = this.f82421e - 1;
        this.f82421e = i10;
        if (i10 == index) {
            this.f82420d[i10] = null;
            return null;
        }
        E eN = n(i10);
        int iO = w(this.f82421e).o(eN);
        if (iO == index) {
            this.f82420d[this.f82421e] = null;
            return null;
        }
        E eN2 = n(this.f82421e);
        this.f82420d[this.f82421e] = null;
        d<E> dVarQ = q(index, eN2);
        return iO < index ? dVarQ == null ? new d<>(eN, eN2) : new d<>(eN, dVarQ.f82431b) : dVarQ;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    @y5.a
    public boolean add(E element) {
        offer(element);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    @y5.a
    public boolean addAll(Collection<? extends E> newElements) {
        Iterator<? extends E> it = newElements.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            offer(it.next());
            z10 = true;
        }
        return z10;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i10 = 0; i10 < this.f82421e; i10++) {
            this.f82420d[i10] = null;
        }
        this.f82421e = 0;
    }

    public Comparator<? super E> comparator() {
        return this.f82417a.f82427a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new e();
    }

    @com.google.common.annotations.e
    int j() {
        return this.f82420d.length;
    }

    E n(int i10) {
        E e10 = (E) this.f82420d[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // java.util.Queue
    @y5.a
    public boolean offer(E element) {
        element.getClass();
        this.f82422f++;
        int i10 = this.f82421e;
        this.f82421e = i10 + 1;
        t();
        w(i10).b(i10, element);
        return this.f82421e <= this.f82419c || pollLast() != element;
    }

    @Override // java.util.Queue
    @tb.a
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return n(0);
    }

    @tb.a
    public E peekFirst() {
        return peek();
    }

    @tb.a
    public E peekLast() {
        if (isEmpty()) {
            return null;
        }
        return n(s());
    }

    @Override // java.util.Queue
    @tb.a
    @y5.a
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return G(0);
    }

    @tb.a
    @y5.a
    public E pollFirst() {
        return poll();
    }

    @tb.a
    @y5.a
    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        return G(s());
    }

    @y5.a
    public E removeFirst() {
        return remove();
    }

    @y5.a
    public E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return G(s());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f82421e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @com.google.common.annotations.d
    public Object[] toArray() {
        int i10 = this.f82421e;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f82420d, 0, objArr, 0, i10);
        return objArr;
    }

    private b8(b<? super E> builder, int queueSize) {
        z8 z8VarA = b.a(builder);
        b8<E>.c cVar = new c(z8VarA);
        this.f82417a = cVar;
        b8<E>.c cVar2 = new c(z8VarA.l0());
        this.f82418b = cVar2;
        cVar.f82428b = cVar2;
        cVar2.f82428b = cVar;
        this.f82419c = ((b) builder).f82426c;
        this.f82420d = new Object[queueSize];
    }
}