package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Collections2.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public final class b3 {

    /* JADX INFO: compiled from: Collections2.java */
    static class a<E> extends AbstractCollection<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Collection<E> f82382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.base.k0<? super E> f82383b;

        a(Collection<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
            this.f82382a = unfiltered;
            this.f82383b = predicate;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(@a9 E element) {
            com.google.common.base.j0.d(this.f82383b.apply(element));
            return this.f82382a.add(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                com.google.common.base.j0.d(this.f82383b.apply(it.next()));
            }
            return this.f82382a.addAll(collection);
        }

        a<E> b(com.google.common.base.k0<? super E> newPredicate) {
            return new a<>(this.f82382a, com.google.common.base.l0.d(this.f82383b, newPredicate));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            n7.J(this.f82382a, this.f82383b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object element) {
            if (b3.j(this.f82382a, element)) {
                return this.f82383b.apply(element);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return b3.b(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !n7.c(this.f82382a, this.f82383b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return o7.w(this.f82382a.iterator(), this.f82383b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tb.a Object element) {
            return contains(element) && this.f82382a.remove(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(final Collection<?> collection) {
            Iterator<E> it = this.f82382a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f82383b.apply(next) && collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(final Collection<?> collection) {
            Iterator<E> it = this.f82382a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f82383b.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator<E> it = this.f82382a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f82383b.apply(it.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return w7.s(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) w7.s(iterator()).toArray(tArr);
        }
    }

    /* JADX INFO: compiled from: Collections2.java */
    private static final class b<E> extends AbstractCollection<List<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k6<E> f82384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Comparator<? super E> f82385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f82386c;

        b(Iterable<E> input, Comparator<? super E> comparator) {
            k6<E> k6VarI0 = k6.i0(comparator, input);
            this.f82384a = k6VarI0;
            this.f82385b = comparator;
            this.f82386c = b(k6VarI0, comparator);
        }

        private static <E> int b(List<E> sortedInputList, Comparator<? super E> comparator) {
            int i10 = 1;
            int iU = 1;
            int i11 = 1;
            while (i10 < sortedInputList.size()) {
                if (comparator.compare(sortedInputList.get(i10 - 1), sortedInputList.get(i10)) < 0) {
                    iU = com.google.common.math.f.u(iU, com.google.common.math.f.a(i10, i11));
                    if (iU == Integer.MAX_VALUE) {
                        return Integer.MAX_VALUE;
                    }
                    i11 = 0;
                }
                i10++;
                i11++;
            }
            return com.google.common.math.f.u(iU, com.google.common.math.f.a(i10, i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return b3.e(this.f82384a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new c(this.f82384a, this.f82385b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f82386c;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "orderedPermutationCollection(" + this.f82384a + ")";
        }
    }

    /* JADX INFO: compiled from: Collections2.java */
    private static final class c<E> extends com.google.common.collect.c<List<E>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        List<E> f82387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Comparator<? super E> f82388d;

        c(List<E> list, Comparator<? super E> comparator) {
            this.f82387c = w7.r(list);
            this.f82388d = comparator;
        }

        void d() {
            int iF = f();
            if (iF == -1) {
                this.f82387c = null;
                return;
            }
            Objects.requireNonNull(this.f82387c);
            Collections.swap(this.f82387c, iF, g(iF));
            Collections.reverse(this.f82387c.subList(iF + 1, this.f82387c.size()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.c
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<E> a() {
            List<E> list = this.f82387c;
            if (list == null) {
                b();
                return null;
            }
            k6 k6VarZ = k6.z(list);
            d();
            return k6VarZ;
        }

        int f() {
            Objects.requireNonNull(this.f82387c);
            for (int size = this.f82387c.size() - 2; size >= 0; size--) {
                if (this.f82388d.compare(this.f82387c.get(size), this.f82387c.get(size + 1)) < 0) {
                    return size;
                }
            }
            return -1;
        }

        int g(int i10) {
            Objects.requireNonNull(this.f82387c);
            E e10 = this.f82387c.get(i10);
            for (int size = this.f82387c.size() - 1; size > i10; size--) {
                if (this.f82388d.compare(e10, this.f82387c.get(size)) < 0) {
                    return size;
                }
            }
            throw new AssertionError("this statement should be unreachable");
        }
    }

    /* JADX INFO: compiled from: Collections2.java */
    private static final class d<E> extends AbstractCollection<List<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k6<E> f82389a;

        d(k6<E> input) {
            this.f82389a = input;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return b3.e(this.f82389a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new e(this.f82389a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return com.google.common.math.f.h(this.f82389a.size());
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "permutations(" + this.f82389a + ")";
        }
    }

    /* JADX INFO: compiled from: Collections2.java */
    private static class e<E> extends com.google.common.collect.c<List<E>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<E> f82390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int[] f82391d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int[] f82392e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f82393f;

        e(List<E> list) {
            this.f82390c = new ArrayList(list);
            int size = list.size();
            int[] iArr = new int[size];
            this.f82391d = iArr;
            int[] iArr2 = new int[size];
            this.f82392e = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 1);
            this.f82393f = Integer.MAX_VALUE;
        }

        void d() {
            int size = this.f82390c.size() - 1;
            this.f82393f = size;
            if (size == -1) {
                return;
            }
            int i10 = 0;
            while (true) {
                int[] iArr = this.f82391d;
                int i11 = this.f82393f;
                int i12 = iArr[i11];
                int i13 = this.f82392e[i11] + i12;
                if (i13 < 0) {
                    f();
                } else if (i13 != i11 + 1) {
                    Collections.swap(this.f82390c, (i11 - i12) + i10, (i11 - i13) + i10);
                    this.f82391d[this.f82393f] = i13;
                    return;
                } else {
                    if (i11 == 0) {
                        return;
                    }
                    i10++;
                    f();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.c
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<E> a() {
            if (this.f82393f <= 0) {
                b();
                return null;
            }
            k6 k6VarZ = k6.z(this.f82390c);
            d();
            return k6VarZ;
        }

        void f() {
            int[] iArr = this.f82392e;
            int i10 = this.f82393f;
            iArr[i10] = -iArr[i10];
            this.f82393f = i10 - 1;
        }
    }

    /* JADX INFO: compiled from: Collections2.java */
    static class f<F, T> extends AbstractCollection<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Collection<F> f82394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.base.t<? super F, ? extends T> f82395b;

        f(Collection<F> fromCollection, com.google.common.base.t<? super F, ? extends T> function) {
            fromCollection.getClass();
            this.f82394a = fromCollection;
            function.getClass();
            this.f82395b = function;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f82394a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f82394a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return o7.b0(this.f82394a.iterator(), this.f82395b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f82394a.size();
        }
    }

    private b3() {
    }

    static boolean b(Collection<?> self, Collection<?> c10) {
        Iterator<?> it = c10.iterator();
        while (it.hasNext()) {
            if (!self.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <E> x8<E> c(Collection<E> collection) {
        x8<E> x8Var = new x8<>();
        for (E e10 : collection) {
            x8Var.v(e10, x8Var.g(e10) + 1);
        }
        return x8Var;
    }

    public static <E> Collection<E> d(Collection<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
        if (unfiltered instanceof a) {
            return ((a) unfiltered).b(predicate);
        }
        unfiltered.getClass();
        predicate.getClass();
        return new a(unfiltered, predicate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(List<?> first, List<?> second) {
        if (first.size() != second.size()) {
            return false;
        }
        x8 x8VarC = c(first);
        x8 x8VarC2 = c(second);
        if (first.size() != second.size()) {
            return false;
        }
        for (int i10 = 0; i10 < first.size(); i10++) {
            if (x8VarC.l(i10) != x8VarC2.g(x8VarC.j(i10))) {
                return false;
            }
        }
        return true;
    }

    static StringBuilder f(int size) {
        a3.b(size, "size");
        return new StringBuilder((int) Math.min(((long) size) * 8, org.apache.commons.io.i.f116127f));
    }

    public static <E extends Comparable<? super E>> Collection<List<E>> g(Iterable<E> elements) {
        return new b(elements, s8.f83305e);
    }

    public static <E> Collection<List<E>> h(Iterable<E> elements, Comparator<? super E> comparator) {
        return new b(elements, comparator);
    }

    public static <E> Collection<List<E>> i(Collection<E> elements) {
        return new d(k6.z(elements));
    }

    static boolean j(Collection<?> collection, @tb.a Object object) {
        collection.getClass();
        try {
            return collection.contains(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static boolean k(Collection<?> collection, @tb.a Object object) {
        collection.getClass();
        try {
            return collection.remove(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static String l(final Collection<?> collection) {
        StringBuilder sbF = f(collection.size());
        sbF.append('[');
        boolean z10 = true;
        for (Object obj : collection) {
            if (!z10) {
                sbF.append(", ");
            }
            if (obj == collection) {
                sbF.append("(this Collection)");
            } else {
                sbF.append(obj);
            }
            z10 = false;
        }
        sbF.append(']');
        return sbF.toString();
    }

    public static <F, T> Collection<T> m(Collection<F> fromCollection, com.google.common.base.t<? super F, T> function) {
        return new f(fromCollection, function);
    }
}