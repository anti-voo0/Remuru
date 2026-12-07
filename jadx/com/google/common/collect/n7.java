package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: Iterables.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class n7 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class a<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83056b;

        a(final Iterable val$iterable) {
            this.f83056b = val$iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return o7.q(this.f83056b);
        }

        @Override // com.google.common.collect.r4
        public String toString() {
            return this.f83056b.toString() + " (cycled)";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class b<T> extends r4<List<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f83058c;

        b(final Iterable val$iterable, final int val$size) {
            this.f83057b = val$iterable;
            this.f83058c = val$size;
        }

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return o7.P(this.f83057b.iterator(), this.f83058c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class c<T> extends r4<List<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f83060c;

        c(final Iterable val$iterable, final int val$size) {
            this.f83059b = val$iterable;
            this.f83060c = val$size;
        }

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return o7.O(this.f83059b.iterator(), this.f83060c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class d<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.k0 f83062c;

        d(final Iterable val$unfiltered, final com.google.common.base.k0 val$retainIfTrue) {
            this.f83061b = val$unfiltered;
            this.f83062c = val$retainIfTrue;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return o7.w(this.f83061b.iterator(), this.f83062c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class e<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.t f83064c;

        e(final Iterable val$fromIterable, final com.google.common.base.t val$function) {
            this.f83063b = val$fromIterable;
            this.f83064c = val$function;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return o7.b0(this.f83063b.iterator(), this.f83064c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class f<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f83066c;

        /* JADX INFO: compiled from: Iterables.java */
        class a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f83067a = true;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f83068b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f f83069c;

            a(final f this$0, final Iterator val$iterator) {
                this.f83068b = val$iterator;
                this.f83069c = this$0;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f83068b.hasNext();
            }

            @Override // java.util.Iterator
            @a9
            public T next() {
                T t10 = (T) this.f83068b.next();
                this.f83067a = false;
                return t10;
            }

            @Override // java.util.Iterator
            public void remove() {
                a3.e(!this.f83067a);
                this.f83068b.remove();
            }
        }

        f(final Iterable val$iterable, final int val$numberToSkip) {
            this.f83065b = val$iterable;
            this.f83066c = val$numberToSkip;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.f83065b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.f83066c), list.size()).iterator();
            }
            Iterator<T> it = iterable.iterator();
            o7.b(it, this.f83066c);
            return new a(this, it);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class g<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f83071c;

        g(final Iterable val$iterable, final int val$limitSize) {
            this.f83070b = val$iterable;
            this.f83071c = val$limitSize;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return o7.M(this.f83070b.iterator(), this.f83071c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class h<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83072b;

        h(final Iterable val$iterable) {
            this.f83072b = val$iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.f83072b;
            return iterable instanceof Queue ? new q3((Queue) iterable) : o7.o(iterable.iterator());
        }

        @Override // com.google.common.collect.r4
        public String toString() {
            return "Iterables.consumingIterable(...)";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class i<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Comparator f83074c;

        i(final Iterable val$iterables, final Comparator val$comparator) {
            this.f83073b = val$iterables;
            this.f83074c = val$comparator;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return o7.N(n7.T(this.f83073b, new s4()), this.f83074c);
        }
    }

    /* JADX INFO: compiled from: Iterables.java */
    private static final class j<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterable<? extends T> f83075b;

        /* synthetic */ j(Iterable iterable, a aVar) {
            this(iterable);
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return o7.e0(this.f83075b.iterator());
        }

        @Override // com.google.common.collect.r4
        public String toString() {
            return this.f83075b.toString();
        }

        private j(Iterable<? extends T> iterable) {
            this.f83075b = iterable;
        }
    }

    private n7() {
    }

    @a9
    public static <T> T A(Iterable<? extends T> iterable, @a9 T t10) {
        return (T) o7.K(iterable.iterator(), t10);
    }

    public static <T> int B(Iterable<T> iterable, com.google.common.base.k0<? super T> predicate) {
        return o7.L(iterable.iterator(), predicate);
    }

    public static boolean C(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    public static <T> Iterable<T> D(final Iterable<T> iterable, final int limitSize) {
        iterable.getClass();
        com.google.common.base.j0.e(limitSize >= 0, "limit is negative");
        return new g(iterable, limitSize);
    }

    public static <T> Iterable<T> E(final Iterable<? extends Iterable<? extends T>> iterables, final Comparator<? super T> comparator) {
        com.google.common.base.j0.F(iterables, "iterables");
        com.google.common.base.j0.F(comparator, "comparator");
        return new j(new i(iterables, comparator), null);
    }

    public static <T> Iterable<List<T>> F(final Iterable<T> iterable, final int size) {
        iterable.getClass();
        com.google.common.base.j0.d(size > 0);
        return new c(iterable, size);
    }

    public static <T> Iterable<List<T>> G(final Iterable<T> iterable, final int size) {
        iterable.getClass();
        com.google.common.base.j0.d(size > 0);
        return new b(iterable, size);
    }

    @y5.a
    public static boolean H(Iterable<?> removeFrom, Collection<?> elementsToRemove) {
        if (!(removeFrom instanceof Collection)) {
            return o7.U(removeFrom.iterator(), elementsToRemove);
        }
        elementsToRemove.getClass();
        return ((Collection) removeFrom).removeAll(elementsToRemove);
    }

    @tb.a
    static <T> T I(Iterable<T> removeFrom, com.google.common.base.k0<? super T> predicate) {
        predicate.getClass();
        Iterator<T> it = removeFrom.iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    @y5.a
    public static <T> boolean J(Iterable<T> removeFrom, com.google.common.base.k0<? super T> predicate) {
        if (!(removeFrom instanceof RandomAccess) || !(removeFrom instanceof List)) {
            return o7.V(removeFrom.iterator(), predicate);
        }
        predicate.getClass();
        return K((List) removeFrom, predicate);
    }

    private static <T> boolean K(List<T> list, com.google.common.base.k0<? super T> predicate) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size()) {
            T t10 = list.get(i10);
            if (!predicate.apply(t10)) {
                if (i10 > i11) {
                    try {
                        list.set(i11, t10);
                    } catch (IllegalArgumentException unused) {
                        O(list, predicate, i11, i10);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        O(list, predicate, i11, i10);
                        return true;
                    }
                }
                i11++;
            }
            i10++;
        }
        list.subList(i11, list.size()).clear();
        return i10 != i11;
    }

    @y5.a
    public static boolean L(Iterable<?> removeFrom, Collection<?> elementsToRetain) {
        if (!(removeFrom instanceof Collection)) {
            return o7.W(removeFrom.iterator(), elementsToRetain);
        }
        elementsToRetain.getClass();
        return ((Collection) removeFrom).retainAll(elementsToRetain);
    }

    public static int M(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : o7.Y(iterable.iterator());
    }

    public static <T> Iterable<T> N(final Iterable<T> iterable, final int numberToSkip) {
        iterable.getClass();
        com.google.common.base.j0.e(numberToSkip >= 0, "number to skip cannot be negative");
        return new f(iterable, numberToSkip);
    }

    private static <T> void O(List<T> list, com.google.common.base.k0<? super T> predicate, int to, int from) {
        for (int size = list.size() - 1; size > from; size--) {
            if (predicate.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i10 = from - 1; i10 >= to; i10--) {
            list.remove(i10);
        }
    }

    static Object[] P(Iterable<?> iterable) {
        return d(iterable).toArray();
    }

    @com.google.common.annotations.c
    public static <T> T[] Q(Iterable<? extends T> iterable, Class<T> cls) {
        return (T[]) R(iterable, (Object[]) Array.newInstance((Class<?>) cls, 0));
    }

    static <T> T[] R(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) d(iterable).toArray(tArr);
    }

    public static String S(Iterable<?> iterable) {
        return o7.a0(iterable.iterator());
    }

    public static <F, T> Iterable<T> T(final Iterable<F> fromIterable, final com.google.common.base.t<? super F, ? extends T> function) {
        fromIterable.getClass();
        function.getClass();
        return new e(fromIterable, function);
    }

    public static <T> com.google.common.base.e0<T> U(Iterable<T> iterable, com.google.common.base.k0<? super T> predicate) {
        return o7.c0(iterable.iterator(), predicate);
    }

    @Deprecated
    public static <E> Iterable<E> V(g6<E> iterable) {
        iterable.getClass();
        return iterable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Iterable<T> W(final Iterable<? extends T> iterable) {
        iterable.getClass();
        return ((iterable instanceof j) || (iterable instanceof g6)) ? iterable : new j(iterable, null);
    }

    @y5.a
    public static <T> boolean a(Collection<T> addTo, Iterable<? extends T> elementsToAdd) {
        if (elementsToAdd instanceof Collection) {
            return addTo.addAll((Collection) elementsToAdd);
        }
        elementsToAdd.getClass();
        return o7.a(addTo, elementsToAdd.iterator());
    }

    public static <T> boolean b(Iterable<T> iterable, com.google.common.base.k0<? super T> predicate) {
        return o7.c(iterable.iterator(), predicate);
    }

    public static <T> boolean c(Iterable<T> iterable, com.google.common.base.k0<? super T> predicate) {
        return o7.d(iterable.iterator(), predicate);
    }

    private static <E> Collection<E> d(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : w7.s(iterable.iterator());
    }

    public static <T> Iterable<T> e(Iterable<? extends Iterable<? extends T>> inputs) {
        return r4.i(inputs);
    }

    public static <T> Iterable<T> f(Iterable<? extends T> a10, Iterable<? extends T> b10) {
        return r4.j(a10, b10);
    }

    public static <T> Iterable<T> g(Iterable<? extends T> a10, Iterable<? extends T> b10, Iterable<? extends T> c10) {
        return r4.l(a10, b10, c10);
    }

    public static <T> Iterable<T> h(Iterable<? extends T> a10, Iterable<? extends T> b10, Iterable<? extends T> c10, Iterable<? extends T> d10) {
        return r4.m(a10, b10, c10, d10);
    }

    @SafeVarargs
    public static <T> Iterable<T> i(Iterable<? extends T>... inputs) {
        return r4.n(inputs);
    }

    public static <T> Iterable<T> j(final Iterable<T> iterable) {
        iterable.getClass();
        return new h(iterable);
    }

    public static boolean k(Iterable<? extends Object> iterable, @tb.a Object element) {
        return iterable instanceof Collection ? b3.j((Collection) iterable, element) : o7.p(iterable.iterator(), element);
    }

    public static <T> Iterable<T> l(final Iterable<T> iterable) {
        iterable.getClass();
        return new a(iterable);
    }

    @SafeVarargs
    public static <T> Iterable<T> m(T... elements) {
        return new a(w7.t(elements));
    }

    public static boolean n(Iterable<?> iterable1, Iterable<?> iterable2) {
        if ((iterable1 instanceof Collection) && (iterable2 instanceof Collection) && ((Collection) iterable1).size() != ((Collection) iterable2).size()) {
            return false;
        }
        return o7.s(iterable1.iterator(), iterable2.iterator());
    }

    public static <T> Iterable<T> o(final Iterable<T> unfiltered, final com.google.common.base.k0<? super T> retainIfTrue) {
        unfiltered.getClass();
        retainIfTrue.getClass();
        return new d(unfiltered, retainIfTrue);
    }

    @com.google.common.annotations.c
    public static <T> Iterable<T> p(final Iterable<?> unfiltered, final Class<T> desiredType) {
        unfiltered.getClass();
        desiredType.getClass();
        return o(unfiltered, com.google.common.base.l0.o(desiredType));
    }

    @a9
    public static <T> T q(Iterable<T> iterable, com.google.common.base.k0<? super T> k0Var) {
        return (T) o7.y(iterable.iterator(), k0Var);
    }

    @tb.a
    public static <T> T r(Iterable<? extends T> iterable, com.google.common.base.k0<? super T> k0Var, @tb.a T t10) {
        return (T) o7.z(iterable.iterator(), k0Var, t10);
    }

    public static int s(Iterable<?> iterable, @tb.a Object obj) {
        return iterable instanceof p8 ? ((p8) iterable).o4(obj) : iterable instanceof Set ? ((Set) iterable).contains(obj) ? 1 : 0 : o7.D(iterable.iterator(), obj);
    }

    @a9
    public static <T> T t(Iterable<T> iterable, int i10) {
        iterable.getClass();
        return iterable instanceof List ? (T) ((List) iterable).get(i10) : (T) o7.E(iterable.iterator(), i10);
    }

    @a9
    public static <T> T u(Iterable<? extends T> iterable, int i10, @a9 T t10) {
        iterable.getClass();
        o7.f(i10);
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (i10 < list.size()) {
                return (T) list.get(i10);
            }
        } else {
            Iterator<? extends T> it = iterable.iterator();
            o7.b(it, i10);
            if (it.hasNext()) {
                return it.next();
            }
        }
        return t10;
    }

    @a9
    public static <T> T v(Iterable<? extends T> iterable, @a9 T t10) {
        return (T) o7.I(iterable.iterator(), t10);
    }

    @a9
    public static <T> T w(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) o7.G(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) androidx.appcompat.view.menu.d.a(list, 1);
    }

    @a9
    public static <T> T x(Iterable<? extends T> iterable, @a9 T t10) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t10;
            }
            if (iterable instanceof List) {
                return (T) y((List) iterable);
            }
        }
        return (T) o7.H(iterable.iterator(), t10);
    }

    @a9
    private static <T> T y(List<T> list) {
        return (T) androidx.appcompat.view.menu.d.a(list, 1);
    }

    @a9
    public static <T> T z(Iterable<T> iterable) {
        return (T) o7.J(iterable.iterator());
    }
}