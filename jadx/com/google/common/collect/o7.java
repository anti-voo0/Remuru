package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class o7 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class a<T> implements Enumeration<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f83095a;

        a(final Iterator val$iterator) {
            this.f83095a = val$iterator;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f83095a.hasNext();
        }

        @Override // java.util.Enumeration
        @a9
        public T nextElement() {
            return (T) this.f83095a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class b<T> extends mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f83096a;

        b(final Iterator val$iterator) {
            this.f83096a = val$iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83096a.hasNext();
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            return (T) this.f83096a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<T> f83097a = m.INSTANCE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83098b;

        c(final Iterable val$iterable) {
            this.f83098b = val$iterable;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83097a.hasNext() || this.f83098b.iterator().hasNext();
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            if (!this.f83097a.hasNext()) {
                Iterator<T> it = this.f83098b.iterator();
                this.f83097a = it;
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
            }
            return this.f83097a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f83097a.remove();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: compiled from: Iterators.java */
    class d<I> extends mb<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83099a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator[] f83100b;

        d(final Iterator[] val$elements) {
            this.f83100b = val$elements;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TI; */
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Iterator next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it = this.f83100b[this.f83099a];
            Objects.requireNonNull(it);
            Iterator it2 = it;
            Iterator[] itArr = this.f83100b;
            int i10 = this.f83099a;
            itArr[i10] = null;
            this.f83099a = i10 + 1;
            return it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83099a < this.f83100b.length;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class e<T> extends mb<List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f83101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f83102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f83103c;

        e(final Iterator val$iterator, final int val$size, final boolean val$pad) {
            this.f83101a = val$iterator;
            this.f83102b = val$size;
            this.f83103c = val$pad;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = new Object[this.f83102b];
            int i10 = 0;
            while (i10 < this.f83102b && this.f83101a.hasNext()) {
                objArr[i10] = this.f83101a.next();
                i10++;
            }
            for (int i11 = i10; i11 < this.f83102b; i11++) {
                objArr[i11] = null;
            }
            List<T> listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(objArr));
            return (this.f83103c || i10 == this.f83102b) ? listUnmodifiableList : listUnmodifiableList.subList(0, i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83101a.hasNext();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class f<T> extends com.google.common.collect.c<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f83104c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.k0 f83105d;

        f(final Iterator val$unfiltered, final com.google.common.base.k0 val$retainIfTrue) {
            this.f83104c = val$unfiltered;
            this.f83105d = val$retainIfTrue;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.c
        @tb.a
        protected T a() {
            while (this.f83104c.hasNext()) {
                T t10 = (T) this.f83104c.next();
                if (this.f83105d.apply(t10)) {
                    return t10;
                }
            }
            b();
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    /* JADX INFO: compiled from: Iterators.java */
    class g<F, T> extends db<F, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.t f83106b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Iterator backingIterator, final com.google.common.base.t val$function) {
            super(backingIterator);
            this.f83106b = val$function;
        }

        @Override // com.google.common.collect.db
        @a9
        T a(@a9 F f10) {
            return (T) this.f83106b.apply(f10);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class h<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f83107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f83108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f83109c;

        h(final int val$limitSize, final Iterator val$iterator) {
            this.f83108b = val$limitSize;
            this.f83109c = val$iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83107a < this.f83108b && this.f83109c.hasNext();
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f83107a++;
            return (T) this.f83109c.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f83109c.remove();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class i<T> extends mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f83110a;

        i(final Iterator val$iterator) {
            this.f83110a = val$iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83110a.hasNext();
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            T t10 = (T) this.f83110a.next();
            this.f83110a.remove();
            return t10;
        }

        public String toString() {
            return "Iterators.consumingIterator(...)";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class j<T> extends mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Enumeration f83111a;

        j(final Enumeration val$enumeration) {
            this.f83111a = val$enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83111a.hasMoreElements();
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            return (T) this.f83111a.nextElement();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Iterators.java */
    static final class k<T> extends com.google.common.collect.b<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final nb<Object> f83112d = new k(new Object[0], 0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final T[] f83113c;

        k(T[] array, int position) {
            super(array.length, position);
            this.f83113c = array;
        }

        @Override // com.google.common.collect.b
        @a9
        protected T a(int index) {
            return this.f83113c[index];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Iterators.java */
    static class l<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private Iterator<? extends T> f83114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<? extends T> f83115b = k.f83112d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        private Iterator<? extends Iterator<? extends T>> f83116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        private Deque<Iterator<? extends Iterator<? extends T>>> f83117d;

        l(Iterator<? extends Iterator<? extends T>> metaIterator) {
            metaIterator.getClass();
            this.f83116c = metaIterator;
        }

        @tb.a
        private Iterator<? extends Iterator<? extends T>> a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.f83116c;
                if (it != null && it.hasNext()) {
                    return this.f83116c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.f83117d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f83116c = this.f83117d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (true) {
                Iterator<? extends T> it = this.f83115b;
                it.getClass();
                if (it.hasNext()) {
                    return true;
                }
                Iterator<? extends Iterator<? extends T>> itA = a();
                this.f83116c = itA;
                if (itA == null) {
                    return false;
                }
                Iterator<? extends T> next = itA.next();
                this.f83115b = next;
                if (next instanceof l) {
                    l lVar = (l) next;
                    this.f83115b = lVar.f83115b;
                    if (this.f83117d == null) {
                        this.f83117d = new ArrayDeque();
                    }
                    this.f83117d.addFirst(this.f83116c);
                    if (lVar.f83117d != null) {
                        while (!lVar.f83117d.isEmpty()) {
                            this.f83117d.addFirst(lVar.f83117d.removeLast());
                        }
                    }
                    this.f83116c = lVar.f83116c;
                }
            }
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends T> it = this.f83115b;
            this.f83114a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.f83114a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.f83114a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Iterators.java */
    enum m implements Iterator<Object> {
        INSTANCE;

        private static /* synthetic */ m[] a() {
            return new m[]{INSTANCE};
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            a3.e(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Iterators.java */
    static class n<T> extends mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue<b9<T>> f83118a;

        public n(Iterable<? extends Iterator<? extends T>> iterators, final Comparator<? super T> itemComparator) {
            this.f83118a = new PriorityQueue(2, new Comparator() { // from class: com.google.common.collect.p7
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return itemComparator.compare(((b9) obj).peek(), ((b9) obj2).peek());
                }
            });
            for (Iterator<? extends T> it : iterators) {
                if (it.hasNext()) {
                    this.f83118a.add(o7.S(it));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f83118a.isEmpty();
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            b9<T> b9VarRemove = this.f83118a.remove();
            T next = b9VarRemove.next();
            if (b9VarRemove.hasNext()) {
                this.f83118a.add(b9VarRemove);
            }
            return next;
        }
    }

    /* JADX INFO: compiled from: Iterators.java */
    private static class o<E> implements b9<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<? extends E> f83119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f83120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        private E f83121c;

        public o(Iterator<? extends E> iterator) {
            iterator.getClass();
            this.f83119a = iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83120b || this.f83119a.hasNext();
        }

        @Override // com.google.common.collect.b9, java.util.Iterator
        @a9
        public E next() {
            if (!this.f83120b) {
                return this.f83119a.next();
            }
            E e10 = this.f83121c;
            this.f83120b = false;
            this.f83121c = null;
            return e10;
        }

        @Override // com.google.common.collect.b9
        @a9
        public E peek() {
            if (!this.f83120b) {
                this.f83121c = this.f83119a.next();
                this.f83120b = true;
            }
            return this.f83121c;
        }

        @Override // com.google.common.collect.b9, java.util.Iterator
        public void remove() {
            com.google.common.base.j0.h0(!this.f83120b, "Can't remove after you've peeked at next");
            this.f83119a.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Iterators.java */
    static final class p<T> extends mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f83122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f83123b;

        p(T value) {
            this.f83122a = value;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f83123b;
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            if (this.f83123b) {
                throw new NoSuchElementException();
            }
            this.f83123b = true;
            return this.f83122a;
        }
    }

    private o7() {
    }

    @SafeVarargs
    public static <T> mb<T> A(T... array) {
        return B(array, 0);
    }

    static <T> nb<T> B(T[] tArr, int i10) {
        if (tArr.length != 0) {
            return new k(tArr, i10);
        }
        com.google.common.base.j0.d0(i10, tArr.length);
        return (nb<T>) k.f83112d;
    }

    public static <T> mb<T> C(Enumeration<T> enumeration) {
        enumeration.getClass();
        return new j(enumeration);
    }

    public static int D(Iterator<?> iterator, @tb.a Object element) {
        int i10 = 0;
        while (p(iterator, element)) {
            i10++;
        }
        return i10;
    }

    @a9
    public static <T> T E(Iterator<T> iterator, int position) {
        f(position);
        int iB = b(iterator, position);
        if (iterator.hasNext()) {
            return iterator.next();
        }
        throw new IndexOutOfBoundsException(androidx.compose.runtime.collection.e.a("position (", position, ") must be less than the number of elements that remained (", iB, ")"));
    }

    @a9
    public static <T> T F(Iterator<? extends T> iterator, int position, @a9 T defaultValue) {
        f(position);
        b(iterator, position);
        return iterator.hasNext() ? iterator.next() : defaultValue;
    }

    @a9
    public static <T> T G(Iterator<T> iterator) {
        T next;
        do {
            next = iterator.next();
        } while (iterator.hasNext());
        return next;
    }

    @a9
    public static <T> T H(Iterator<? extends T> iterator, @a9 T defaultValue) {
        if (iterator.hasNext()) {
            do {
                defaultValue = iterator.next();
            } while (iterator.hasNext());
        }
        return defaultValue;
    }

    @a9
    public static <T> T I(Iterator<? extends T> iterator, @a9 T defaultValue) {
        return iterator.hasNext() ? iterator.next() : defaultValue;
    }

    @a9
    public static <T> T J(Iterator<T> iterator) {
        T next = iterator.next();
        if (!iterator.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && iterator.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(iterator.next());
        }
        if (iterator.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append(Typography.f108791f);
        throw new IllegalArgumentException(sb2.toString());
    }

    @a9
    public static <T> T K(Iterator<? extends T> it, @a9 T t10) {
        return it.hasNext() ? (T) J(it) : t10;
    }

    public static <T> int L(Iterator<T> iterator, com.google.common.base.k0<? super T> predicate) {
        com.google.common.base.j0.F(predicate, "predicate");
        int i10 = 0;
        while (iterator.hasNext()) {
            if (predicate.apply(iterator.next())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static <T> Iterator<T> M(Iterator<T> iterator, int limitSize) {
        iterator.getClass();
        com.google.common.base.j0.e(limitSize >= 0, "limit is negative");
        return new h(limitSize, iterator);
    }

    public static <T> mb<T> N(Iterable<? extends Iterator<? extends T>> iterators, Comparator<? super T> comparator) {
        com.google.common.base.j0.F(iterators, "iterators");
        com.google.common.base.j0.F(comparator, "comparator");
        return new n(iterators, comparator);
    }

    public static <T> mb<List<T>> O(Iterator<T> iterator, int size) {
        return Q(iterator, size, true);
    }

    public static <T> mb<List<T>> P(Iterator<T> iterator, int size) {
        return Q(iterator, size, false);
    }

    private static <T> mb<List<T>> Q(Iterator<T> iterator, int size, boolean pad) {
        iterator.getClass();
        com.google.common.base.j0.d(size > 0);
        return new e(iterator, size, pad);
    }

    @Deprecated
    public static <T> b9<T> R(b9<T> iterator) {
        iterator.getClass();
        return iterator;
    }

    public static <T> b9<T> S(Iterator<? extends T> iterator) {
        return iterator instanceof o ? (o) iterator : new o(iterator);
    }

    @tb.a
    static <T> T T(Iterator<T> iterator) {
        if (!iterator.hasNext()) {
            return null;
        }
        T next = iterator.next();
        iterator.remove();
        return next;
    }

    @y5.a
    public static boolean U(Iterator<?> removeFrom, Collection<?> elementsToRemove) {
        elementsToRemove.getClass();
        boolean z10 = false;
        while (removeFrom.hasNext()) {
            if (elementsToRemove.contains(removeFrom.next())) {
                removeFrom.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @y5.a
    public static <T> boolean V(Iterator<T> removeFrom, com.google.common.base.k0<? super T> predicate) {
        predicate.getClass();
        boolean z10 = false;
        while (removeFrom.hasNext()) {
            if (predicate.apply(removeFrom.next())) {
                removeFrom.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @y5.a
    public static boolean W(Iterator<?> removeFrom, Collection<?> elementsToRetain) {
        elementsToRetain.getClass();
        boolean z10 = false;
        while (removeFrom.hasNext()) {
            if (!elementsToRetain.contains(removeFrom.next())) {
                removeFrom.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> mb<T> X(@a9 T value) {
        return new p(value);
    }

    public static int Y(Iterator<?> iterator) {
        long j10 = 0;
        while (iterator.hasNext()) {
            iterator.next();
            j10++;
        }
        return com.google.common.primitives.l.A(j10);
    }

    @com.google.common.annotations.c
    public static <T> T[] Z(Iterator<? extends T> it, Class<T> cls) {
        return (T[]) n7.Q(w7.s(it), cls);
    }

    @y5.a
    public static <T> boolean a(Collection<T> addTo, Iterator<? extends T> iterator) {
        addTo.getClass();
        iterator.getClass();
        boolean zAdd = false;
        while (iterator.hasNext()) {
            zAdd |= addTo.add(iterator.next());
        }
        return zAdd;
    }

    public static String a0(Iterator<?> iterator) {
        StringBuilder sb2 = new StringBuilder("[");
        boolean z10 = true;
        while (iterator.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(iterator.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    @y5.a
    public static int b(Iterator<?> iterator, int numberToAdvance) {
        iterator.getClass();
        int i10 = 0;
        com.google.common.base.j0.e(numberToAdvance >= 0, "numberToAdvance must be nonnegative");
        while (i10 < numberToAdvance && iterator.hasNext()) {
            iterator.next();
            i10++;
        }
        return i10;
    }

    public static <F, T> Iterator<T> b0(Iterator<F> fromIterator, com.google.common.base.t<? super F, ? extends T> function) {
        function.getClass();
        return new g(fromIterator, function);
    }

    public static <T> boolean c(Iterator<T> iterator, com.google.common.base.k0<? super T> predicate) {
        predicate.getClass();
        while (iterator.hasNext()) {
            if (!predicate.apply(iterator.next())) {
                return false;
            }
        }
        return true;
    }

    public static <T> com.google.common.base.e0<T> c0(Iterator<T> iterator, com.google.common.base.k0<? super T> predicate) {
        iterator.getClass();
        predicate.getClass();
        while (iterator.hasNext()) {
            T next = iterator.next();
            if (predicate.apply(next)) {
                return com.google.common.base.e0.f(next);
            }
        }
        return com.google.common.base.e0.a();
    }

    public static <T> boolean d(Iterator<T> iterator, com.google.common.base.k0<? super T> predicate) {
        return L(iterator, predicate) != -1;
    }

    @Deprecated
    public static <T> mb<T> d0(mb<T> iterator) {
        iterator.getClass();
        return iterator;
    }

    public static <T> Enumeration<T> e(Iterator<T> iterator) {
        iterator.getClass();
        return new a(iterator);
    }

    public static <T> mb<T> e0(Iterator<? extends T> iterator) {
        iterator.getClass();
        return iterator instanceof mb ? (mb) iterator : new b(iterator);
    }

    static void f(int position) {
        if (position < 0) {
            throw new IndexOutOfBoundsException(androidx.camera.camera2.internal.y4.a("position (", position, ") must not be negative"));
        }
    }

    static void g(Iterator<?> iterator) {
        iterator.getClass();
        while (iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }
    }

    public static <T> Iterator<T> h(Iterator<? extends Iterator<? extends T>> inputs) {
        return new l(inputs);
    }

    public static <T> Iterator<T> i(Iterator<? extends T> a10, Iterator<? extends T> b10) {
        a10.getClass();
        b10.getClass();
        return new l(new d(new Iterator[]{a10, b10}));
    }

    public static <T> Iterator<T> j(Iterator<? extends T> a10, Iterator<? extends T> b10, Iterator<? extends T> c10) {
        a10.getClass();
        b10.getClass();
        c10.getClass();
        return new l(new d(new Iterator[]{a10, b10, c10}));
    }

    public static <T> Iterator<T> k(Iterator<? extends T> a10, Iterator<? extends T> b10, Iterator<? extends T> c10, Iterator<? extends T> d10) {
        a10.getClass();
        b10.getClass();
        c10.getClass();
        d10.getClass();
        return new l(new d(new Iterator[]{a10, b10, c10, d10}));
    }

    @SafeVarargs
    public static <T> Iterator<T> l(Iterator<? extends T>... inputs) {
        return m((Iterator[]) Arrays.copyOf(inputs, inputs.length));
    }

    static <T> Iterator<T> m(Iterator<? extends T>... inputs) {
        inputs.getClass();
        for (Iterator<? extends T> it : inputs) {
            it.getClass();
        }
        return new l(new d(inputs));
    }

    private static <I extends Iterator<?>> Iterator<I> n(I... elements) {
        return new d(elements);
    }

    public static <T> Iterator<T> o(Iterator<T> iterator) {
        iterator.getClass();
        return new i(iterator);
    }

    public static boolean p(Iterator<?> iterator, @tb.a Object element) {
        if (element == null) {
            while (iterator.hasNext()) {
                if (iterator.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (iterator.hasNext()) {
            if (element.equals(iterator.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> Iterator<T> q(Iterable<T> iterable) {
        iterable.getClass();
        return new c(iterable);
    }

    @SafeVarargs
    public static <T> Iterator<T> r(T... elements) {
        return new c(w7.t(elements));
    }

    public static boolean s(Iterator<?> iterator1, Iterator<?> iterator2) {
        while (iterator1.hasNext()) {
            if (!iterator2.hasNext() || !com.google.common.base.d0.a(iterator1.next(), iterator2.next())) {
                return false;
            }
        }
        return !iterator2.hasNext();
    }

    static <T> mb<T> t() {
        return k.f83112d;
    }

    static <T> nb<T> u() {
        return (nb<T>) k.f83112d;
    }

    static <T> Iterator<T> v() {
        return m.INSTANCE;
    }

    public static <T> mb<T> w(Iterator<T> unfiltered, com.google.common.base.k0<? super T> retainIfTrue) {
        unfiltered.getClass();
        retainIfTrue.getClass();
        return new f(unfiltered, retainIfTrue);
    }

    @com.google.common.annotations.c
    public static <T> mb<T> x(Iterator<?> unfiltered, Class<T> desiredType) {
        return w(unfiltered, com.google.common.base.l0.o(desiredType));
    }

    @a9
    public static <T> T y(Iterator<T> iterator, com.google.common.base.k0<? super T> predicate) {
        iterator.getClass();
        predicate.getClass();
        while (iterator.hasNext()) {
            T next = iterator.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    @tb.a
    public static <T> T z(Iterator<? extends T> it, com.google.common.base.k0<? super T> k0Var, @tb.a T t10) {
        it.getClass();
        k0Var.getClass();
        while (it.hasNext()) {
            T next = it.next();
            if (k0Var.apply(next)) {
                return next;
            }
        }
        return t10;
    }
}