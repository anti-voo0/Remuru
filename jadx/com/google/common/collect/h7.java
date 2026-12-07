package com.google.common.collect;

import com.google.common.collect.k6;
import com.google.common.collect.p8;
import com.google.common.collect.s6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableSortedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
public abstract class h7<E> extends s6<E> implements fa<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f82640h = 912559;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @z5.b
    @tb.a
    transient h7<E> f82641g;

    /* JADX INFO: compiled from: ImmutableSortedMultiset.java */
    public static class a<E> extends s6.b<E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Comparator<? super E> f82642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @com.google.common.annotations.e
        E[] f82643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int[] f82644g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f82645h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f82646i;

        public a(Comparator<? super E> comparator) {
            super(true);
            comparator.getClass();
            this.f82642e = comparator;
            this.f82643f = (E[]) new Object[4];
            this.f82644g = new int[4];
        }

        private void u(boolean z10) {
            int i10 = this.f82645h;
            if (i10 == 0) {
                return;
            }
            Object[] objArr = (E[]) Arrays.copyOf(this.f82643f, i10);
            Arrays.sort(objArr, this.f82642e);
            int i11 = 1;
            for (int i12 = 1; i12 < objArr.length; i12++) {
                if (this.f82642e.compare((Object) objArr[i11 - 1], (Object) objArr[i12]) < 0) {
                    objArr[i11] = objArr[i12];
                    i11++;
                }
            }
            Arrays.fill(objArr, i11, this.f82645h, (Object) null);
            if (z10) {
                int i13 = i11 * 4;
                int i14 = this.f82645h;
                if (i13 > i14 * 3) {
                    objArr = (E[]) Arrays.copyOf(objArr, com.google.common.math.f.t(i14, (i14 / 2) + 1));
                }
            }
            int[] iArr = new int[objArr.length];
            for (int i15 = 0; i15 < this.f82645h; i15++) {
                int iBinarySearch = Arrays.binarySearch(objArr, 0, i11, this.f82643f[i15], this.f82642e);
                int i16 = this.f82644g[i15];
                if (i16 >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + i16;
                } else {
                    iArr[iBinarySearch] = ~i16;
                }
            }
            this.f82643f = (E[]) objArr;
            this.f82644g = iArr;
            this.f82645h = i11;
        }

        private void v() {
            u(false);
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = this.f82645h;
                if (i10 >= i12) {
                    Arrays.fill(this.f82643f, i11, i12, (Object) null);
                    Arrays.fill(this.f82644g, i11, this.f82645h, 0);
                    this.f82645h = i11;
                    return;
                }
                int[] iArr = this.f82644g;
                int i13 = iArr[i10];
                if (i13 > 0) {
                    E[] eArr = this.f82643f;
                    eArr[i11] = eArr[i10];
                    iArr[i11] = i13;
                    i11++;
                }
                i10++;
            }
        }

        private void w() {
            int i10 = this.f82645h;
            E[] eArr = this.f82643f;
            if (i10 == eArr.length) {
                u(true);
            } else if (this.f82646i) {
                this.f82643f = (E[]) Arrays.copyOf(eArr, eArr.length);
            }
            this.f82646i = false;
        }

        @Override // com.google.common.collect.s6.b
        @y5.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a<E> g(E element) {
            return k(element, 1);
        }

        @Override // com.google.common.collect.s6.b
        @y5.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a<E> h(E... elements) {
            for (E e10 : elements) {
                a(e10);
            }
            return this;
        }

        @Override // com.google.common.collect.s6.b
        @y5.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a<E> i(Iterable<? extends E> elements) {
            if (elements instanceof p8) {
                for (p8.a<E> aVar : ((p8) elements).entrySet()) {
                    k(aVar.a(), aVar.getCount());
                }
            } else {
                Iterator<? extends E> it = elements.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            }
            return this;
        }

        @Override // com.google.common.collect.s6.b
        @y5.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a<E> j(Iterator<? extends E> elements) {
            while (elements.hasNext()) {
                a(elements.next());
            }
            return this;
        }

        @Override // com.google.common.collect.s6.b
        @y5.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public a<E> k(E element, int occurrences) {
            element.getClass();
            a3.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return this;
            }
            w();
            E[] eArr = this.f82643f;
            int i10 = this.f82645h;
            eArr[i10] = element;
            this.f82644g[i10] = occurrences;
            this.f82645h = i10 + 1;
            return this;
        }

        @Override // com.google.common.collect.s6.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public h7<E> l() {
            v();
            int i10 = this.f82645h;
            if (i10 == 0) {
                return h7.v0(this.f82642e);
            }
            q9 q9Var = (q9) i7.e0(this.f82642e, i10, this.f82643f);
            long[] jArr = new long[this.f82645h + 1];
            int i11 = 0;
            while (i11 < this.f82645h) {
                int i12 = i11 + 1;
                jArr[i12] = jArr[i11] + ((long) this.f82644g[i11]);
                i11 = i12;
            }
            this.f82646i = true;
            return new p9(q9Var, jArr, 0, this.f82645h);
        }

        @Override // com.google.common.collect.s6.b
        @y5.a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public a<E> m(E element, int count) {
            element.getClass();
            a3.b(count, "count");
            w();
            E[] eArr = this.f82643f;
            int i10 = this.f82645h;
            eArr[i10] = element;
            this.f82644g[i10] = ~count;
            this.f82645h = i10 + 1;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ImmutableSortedMultiset.java */
    @com.google.common.annotations.d
    static final class b<E> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Comparator<? super E> f82647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final E[] f82648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int[] f82649c;

        b(fa<E> faVar) {
            this.f82647a = faVar.comparator();
            int size = faVar.entrySet().size();
            this.f82648b = (E[]) new Object[size];
            this.f82649c = new int[size];
            int i10 = 0;
            for (p8.a<E> aVar : faVar.entrySet()) {
                this.f82648b[i10] = aVar.a();
                this.f82649c[i10] = aVar.getCount();
                i10++;
            }
        }

        Object a() {
            int length = this.f82648b.length;
            a aVar = new a(this.f82647a);
            for (int i10 = 0; i10 < length; i10++) {
                aVar.k(this.f82648b[i10], this.f82649c[i10]);
            }
            return aVar.e();
        }
    }

    h7() {
    }

    public static <E extends Comparable<?>> a<E> A0() {
        return new a<>(s8.f83305e);
    }

    public static <E> h7<E> B0() {
        return (h7<E>) p9.f83158n;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/h7<TE;>; */
    public static h7 C0(Comparable e12) {
        return new p9((q9) i7.B0(e12), new long[]{0, 1}, 0, 1);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/h7<TE;>; */
    public static h7 D0(Comparable e12, Comparable e22) {
        return l0(s8.f83305e, Arrays.asList(e12, e22));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/h7<TE;>; */
    public static h7 E0(Comparable e12, Comparable e22, Comparable e32) {
        return l0(s8.f83305e, Arrays.asList(e12, e22, e32));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/h7<TE;>; */
    public static h7 F0(Comparable e12, Comparable e22, Comparable e32, Comparable e42) {
        return l0(s8.f83305e, Arrays.asList(e12, e22, e32, e42));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/h7<TE;>; */
    public static h7 G0(Comparable e12, Comparable e22, Comparable e32, Comparable e42, Comparable e52) {
        return l0(s8.f83305e, Arrays.asList(e12, e22, e32, e42, e52));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/h7<TE;>; */
    public static h7 H0(Comparable e12, Comparable e22, Comparable e32, Comparable e42, Comparable e52, Comparable e62, Comparable... remaining) {
        ArrayList arrayListU = w7.u(remaining.length + 6);
        Collections.addAll(arrayListU, e12, e22, e32, e42, e52, e62);
        Collections.addAll(arrayListU, remaining);
        return l0(s8.f83305e, arrayListU);
    }

    @Deprecated
    @y5.e("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    public static <E> h7<E> I0(E e12) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    public static <E> h7<E> J0(E e12, E e22) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    public static <E> h7<E> K0(E e12, E e22, E e32) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    public static <E> h7<E> L0(E e12, E e22, E e32, E e42) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    public static <E> h7<E> N0(E e12, E e22, E e32, E e42, E e52) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    public static <E> h7<E> O0(E e12, E e22, E e32, E e42, E e52, E e62, E... remaining) {
        throw new UnsupportedOperationException();
    }

    public static <E> a<E> P0(Comparator<E> comparator) {
        return new a<>(comparator);
    }

    public static <E extends Comparable<?>> a<E> Q0() {
        s8.f83305e.getClass();
        return new a<>(t9.f83322c);
    }

    @c6
    public static <E> Collector<E, ?, h7<E>> T0(Comparator<? super E> comparator) {
        return U0(comparator, Function.identity(), new g7());
    }

    @c6
    public static <T, E> Collector<T, ?, h7<E>> U0(final Comparator<? super E> comparator, final Function<? super T, ? extends E> elementFunction, final ToIntFunction<? super T> countFunction) {
        comparator.getClass();
        elementFunction.getClass();
        countFunction.getClass();
        return Collector.of(new Supplier() { // from class: com.google.common.collect.c7
            @Override // java.util.function.Supplier
            public final Object get() {
                return ib.I(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.d7
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                h7.z0(obj2, (p8) obj, elementFunction, countFunction);
            }
        }, new e7(), new Function() { // from class: com.google.common.collect.f7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return h7.r0(comparator, ((p8) obj).entrySet());
            }
        }, new Collector.Characteristics[0]);
    }

    @c6
    @Deprecated
    @y5.e("Use toImmutableSortedMultiset.")
    public static <E> Collector<E, ?, s6<E>> X() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @c6
    @y5.e("Use toImmutableSortedMultiset.")
    public static <T, E> Collector<T, ?, s6<E>> Y(Function<? super T, ? extends E> elementFunction, ToIntFunction<? super T> countFunction) {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ int e0(Object obj) {
        return 1;
    }

    public static /* synthetic */ p8 h0(p8 p8Var, p8 p8Var2) {
        p8Var.addAll(p8Var2);
        return p8Var;
    }

    @Deprecated
    @y5.e("Use naturalOrder.")
    public static <E> a<E> i0() {
        throw new UnsupportedOperationException();
    }

    public static <E> h7<E> j0(Iterable<? extends E> elements) {
        return l0(s8.f83305e, elements);
    }

    public static <E> h7<E> l0(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        if (elements instanceof h7) {
            h7<E> h7Var = (h7) elements;
            if (comparator.equals(h7Var.comparator())) {
                return h7Var.j() ? r0(comparator, h7Var.entrySet().b()) : h7Var;
            }
        }
        a aVar = new a(comparator);
        aVar.c(elements);
        return aVar.e();
    }

    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> h7<E> m0(Comparator<? super E> comparator, Iterator<? extends E> elements) {
        comparator.getClass();
        a aVar = new a(comparator);
        aVar.d(elements);
        return aVar.e();
    }

    public static <E> h7<E> n0(Iterator<? extends E> elements) {
        return m0(s8.f83305e, elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/h7<TE;>; */
    public static h7 o0(Comparable[] elements) {
        return l0(s8.f83305e, Arrays.asList(elements));
    }

    @Deprecated
    @y5.e("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    public static <Z> h7<Z> p0(Z[] elements) {
        throw new UnsupportedOperationException();
    }

    public static <E> h7<E> q0(fa<E> sortedMultiset) {
        return r0(sortedMultiset.comparator(), w7.r(sortedMultiset.entrySet()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> h7<E> r0(Comparator<? super E> comparator, Collection<p8.a<E>> entries) {
        if (entries.isEmpty()) {
            return v0(comparator);
        }
        k6.a aVar = new k6.a(entries.size());
        long[] jArr = new long[entries.size() + 1];
        int i10 = 0;
        for (p8.a<E> aVar2 : entries) {
            aVar.j(aVar2.a());
            int i11 = i10 + 1;
            jArr[i11] = jArr[i10] + ((long) aVar2.getCount());
            i10 = i11;
        }
        return new p9(new q9(aVar.e(), comparator), jArr, 0, entries.size());
    }

    static <E> h7<E> v0(Comparator<? super E> comparator) {
        return s8.f83305e.equals(comparator) ? (h7<E>) p9.f83158n : new p9(comparator);
    }

    private static /* synthetic */ int y0(Object obj) {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @c6
    public static <T, E> void z0(T t10, p8<E> multiset, Function<? super T, ? extends E> elementFunction, ToIntFunction<? super T> countFunction) {
        E eApply = elementFunction.apply(t10);
        eApply.getClass();
        multiset.F1(eApply, countFunction.applyAsInt(t10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.fa
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public h7<E> N3(E lowerBound, x lowerBoundType, E upperBound, x upperBoundType) {
        com.google.common.base.j0.y(comparator().compare(lowerBound, upperBound) <= 0, "Expected lowerBound <= upperBound but %s > %s", lowerBound, upperBound);
        return t4(lowerBound, lowerBoundType).a2(upperBound, upperBoundType);
    }

    @Override // com.google.common.collect.fa
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public abstract h7<E> t4(E lowerBound, x boundType);

    @Override // com.google.common.collect.fa, com.google.common.collect.ba
    public final Comparator<? super E> comparator() {
        return d().comparator();
    }

    @Override // com.google.common.collect.s6, com.google.common.collect.g6
    @com.google.common.annotations.d
    Object n() {
        return new b(this);
    }

    @Override // com.google.common.collect.fa
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final p8.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.fa
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final p8.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.fa
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public h7<E> K1() {
        h7<E> h7VarV0 = this.f82641g;
        if (h7VarV0 == null) {
            h7VarV0 = isEmpty() ? v0(z8.v(comparator()).l0()) : new v3<>(this);
            this.f82641g = h7VarV0;
        }
        return h7VarV0;
    }

    @Override // com.google.common.collect.s6, com.google.common.collect.p8
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public abstract i7<E> d();

    @Override // com.google.common.collect.fa
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public abstract h7<E> a2(E upperBound, x boundType);
}