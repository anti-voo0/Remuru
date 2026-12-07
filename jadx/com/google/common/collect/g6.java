package com.google.common.collect;

import com.google.common.collect.k6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: compiled from: ImmutableCollection.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.f("Use ImmutableList.of or another implementation")
@com.google.common.annotations.b(emulated = true)
public abstract class g6<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f82605a = 1296;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object[] f82606b = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f82607c = 912559;

    /* JADX INFO: compiled from: ImmutableCollection.java */
    static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f82608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f82609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f82610d;

        a(int initialCapacity) {
            a3.b(initialCapacity, "initialCapacity");
            this.f82608b = new Object[initialCapacity];
            this.f82609c = 0;
        }

        private void i(int newElements) {
            Object[] objArr = this.f82608b;
            int iF = b.f(objArr.length, this.f82609c + newElements);
            if (iF > objArr.length || this.f82610d) {
                this.f82608b = Arrays.copyOf(this.f82608b, iF);
                this.f82610d = false;
            }
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: b */
        public b<E> h(E... elements) {
            h(elements, elements.length);
            return this;
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: c */
        public b<E> i(Iterable<? extends E> elements) {
            if (elements instanceof Collection) {
                Collection collection = (Collection) elements;
                i(collection.size());
                if (collection instanceof g6) {
                    this.f82609c = ((g6) collection).c(this.f82608b, this.f82609c);
                    return this;
                }
            }
            super.i(elements);
            return this;
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a<E> g(E element) {
            element.getClass();
            i(1);
            Object[] objArr = this.f82608b;
            int i10 = this.f82609c;
            this.f82609c = i10 + 1;
            objArr[i10] = element;
            return this;
        }

        final void h(Object[] elements, int n10) {
            w8.c(elements, n10);
            i(n10);
            System.arraycopy(elements, 0, this.f82608b, this.f82609c, n10);
            this.f82609c += n10;
        }
    }

    /* JADX INFO: compiled from: ImmutableCollection.java */
    @y5.f
    public static abstract class b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f82611a = 4;

        b() {
        }

        static int f(int oldCapacity, int minCapacity) {
            if (minCapacity < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (minCapacity <= oldCapacity) {
                return oldCapacity;
            }
            int iHighestOneBit = oldCapacity + (oldCapacity >> 1) + 1;
            if (iHighestOneBit < minCapacity) {
                iHighestOneBit = Integer.highestOneBit(minCapacity - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        @y5.a
        /* JADX INFO: renamed from: a */
        public abstract b<E> g(E element);

        @y5.a
        /* JADX INFO: renamed from: b */
        public b<E> h(E... elements) {
            for (E e10 : elements) {
                g(e10);
            }
            return this;
        }

        @y5.a
        /* JADX INFO: renamed from: c */
        public b<E> i(Iterable<? extends E> elements) {
            Iterator<? extends E> it = elements.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
            return this;
        }

        @y5.a
        /* JADX INFO: renamed from: d */
        public b<E> j(Iterator<? extends E> elements) {
            while (elements.hasNext()) {
                g(elements.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public abstract g6<E> l();
    }

    g6() {
    }

    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean addAll(Collection<? extends E> newElements) {
        throw new UnsupportedOperationException();
    }

    public k6<E> b() {
        return isEmpty() ? k6.I() : k6.o(toArray(f82606b));
    }

    @y5.a
    int c(Object[] dst, int offset) {
        mb<E> it = iterator();
        while (it.hasNext()) {
            dst[offset] = it.next();
            offset++;
        }
        return offset;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@tb.a Object object);

    @tb.a
    Object[] e() {
        return null;
    }

    int f() {
        throw new UnsupportedOperationException();
    }

    int i() {
        throw new UnsupportedOperationException();
    }

    abstract boolean j();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public abstract mb<E> iterator();

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new k6.d(toArray(f82606b));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean remove(@tb.a Object object) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean removeAll(Collection<?> oldElements) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean retainAll(Collection<?> elementsToKeep) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    @c6
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, f82605a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @com.google.common.annotations.d
    public final Object[] toArray() {
        return toArray(f82606b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @y5.a
    public final <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int size = size();
        if (tArr.length < size) {
            Object[] objArrE = e();
            if (objArrE != null) {
                return (T[]) Arrays.copyOfRange(objArrE, i(), f(), tArr.getClass());
            }
            tArr = (T[]) c9.c(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        c(tArr, 0);
        return tArr;
    }
}