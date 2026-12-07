package com.google.common.collect;

import java.io.Serializable;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Lists.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class w7 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Lists.java */
    class a<E> extends g<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.common.annotations.d
        private static final long f83448b = 0;

        a(List backingList) {
            super(backingList);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int index) {
            return this.f83450a.listIterator(index);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Lists.java */
    class b<E> extends c<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.common.annotations.d
        private static final long f83449b = 0;

        b(List backingList) {
            super(backingList);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int index) {
            return this.f83450a.listIterator(index);
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class c<E> extends AbstractList<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<E> f83450a;

        c(List<E> backingList) {
            backingList.getClass();
            this.f83450a = backingList;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, @a9 E element) {
            this.f83450a.add(index, element);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int index, Collection<? extends E> c10) {
            return this.f83450a.addAll(index, c10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object o10) {
            return this.f83450a.contains(o10);
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public E get(int index) {
            return this.f83450a.get(index);
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public E remove(int index) {
            return this.f83450a.remove(index);
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public E set(int index, @a9 E element) {
            return this.f83450a.set(index, element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83450a.size();
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static final class d extends AbstractList<Character> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f83451a;

        d(CharSequence sequence) {
            this.f83451a = sequence;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Character get(int index) {
            com.google.common.base.j0.C(index, this.f83451a.length());
            return Character.valueOf(this.f83451a.charAt(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83451a.length();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Lists.java */
    static class e<E> extends AbstractList<E> implements Serializable, RandomAccess {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @com.google.common.annotations.d
        private static final long f83452c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final E f83453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final E[] f83454b;

        e(@a9 E first, E[] rest) {
            this.f83453a = first;
            rest.getClass();
            this.f83454b = rest;
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public E get(int index) {
            com.google.common.base.j0.C(index, size());
            return index == 0 ? this.f83453a : this.f83454b[index - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.f.t(this.f83454b.length, 1);
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class f<T> extends AbstractList<List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<T> f83455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83456b;

        f(List<T> list, int size) {
            this.f83455a = list;
            this.f83456b = size;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<T> get(int index) {
            com.google.common.base.j0.C(index, size());
            int i10 = this.f83456b;
            int i11 = index * i10;
            return this.f83455a.subList(i11, Math.min(i10 + i11, this.f83455a.size()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f83455a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.f.g(this.f83455a.size(), this.f83456b, RoundingMode.CEILING);
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class g<E> extends c<E> implements RandomAccess {
        g(List<E> backingList) {
            super(backingList);
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class h<T> extends f<T> implements RandomAccess {
        h(List<T> list, int size) {
            super(list, size);
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class i<T> extends j<T> implements RandomAccess {
        i(List<T> forwardList) {
            super(forwardList);
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class j<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<T> f83457a;

        /* JADX INFO: compiled from: Lists.java */
        class a implements ListIterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f83458a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ListIterator f83459b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j f83460c;

            a(final j this$0, final ListIterator val$forwardIterator) {
                this.f83459b = val$forwardIterator;
                this.f83460c = this$0;
            }

            @Override // java.util.ListIterator
            public void add(@a9 T e10) {
                this.f83459b.add(e10);
                this.f83459b.previous();
                this.f83458a = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f83459b.hasPrevious();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f83459b.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            @a9
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f83458a = true;
                return (T) this.f83459b.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f83460c.f(this.f83459b.nextIndex());
            }

            @Override // java.util.ListIterator
            @a9
            public T previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f83458a = true;
                return (T) this.f83459b.next();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a3.e(this.f83458a);
                this.f83459b.remove();
                this.f83458a = false;
            }

            @Override // java.util.ListIterator
            public void set(@a9 T e10) {
                com.google.common.base.j0.g0(this.f83458a);
                this.f83459b.set(e10);
            }
        }

        j(List<T> forwardList) {
            forwardList.getClass();
            this.f83457a = forwardList;
        }

        private int e(int index) {
            int size = size();
            com.google.common.base.j0.C(index, size);
            return (size - 1) - index;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int f(int index) {
            int size = size();
            com.google.common.base.j0.d0(index, size);
            return size - index;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, @a9 T element) {
            this.f83457a.add(f(index), element);
        }

        List<T> c() {
            return this.f83457a;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f83457a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public T get(int index) {
            return this.f83457a.get(e(index));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int index) {
            return new a(this, this.f83457a.listIterator(f(index)));
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public T remove(int index) {
            return this.f83457a.remove(e(index));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int fromIndex, int toIndex) {
            subList(fromIndex, toIndex).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public T set(int index, @a9 T element) {
            return this.f83457a.set(e(index), element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83457a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> subList(int fromIndex, int toIndex) {
            com.google.common.base.j0.f0(fromIndex, toIndex, size());
            return w7.B(this.f83457a.subList(f(toIndex), f(fromIndex)));
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static final class k extends k6<Character> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f83461f;

        k(String string) {
            this.f83461f = string;
        }

        @Override // com.google.common.collect.k6, java.util.List
        public int indexOf(@tb.a Object object) {
            if (object instanceof Character) {
                return this.f83461f.indexOf(((Character) object).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return false;
        }

        @Override // com.google.common.collect.k6, java.util.List
        /* JADX INFO: renamed from: j0 */
        public k6<Character> subList(int fromIndex, int toIndex) {
            com.google.common.base.j0.f0(fromIndex, toIndex, this.f83461f.length());
            return w7.g(this.f83461f.substring(fromIndex, toIndex));
        }

        @Override // com.google.common.collect.k6, java.util.List
        public int lastIndexOf(@tb.a Object object) {
            if (object instanceof Character) {
                return this.f83461f.lastIndexOf(((Character) object).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public Character get(int index) {
            com.google.common.base.j0.C(index, this.f83461f.length());
            return Character.valueOf(this.f83461f.charAt(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83461f.length();
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class l<F, T> extends AbstractList<T> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83462c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<F> f83463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.base.t<? super F, ? extends T> f83464b;

        /* JADX INFO: compiled from: Lists.java */
        class a extends eb<F, T> {
            a(ListIterator backingIterator) {
                super((Iterator) backingIterator);
            }

            @Override // com.google.common.collect.db
            T a(F from) {
                return l.this.f83464b.apply(from);
            }
        }

        l(List<F> fromList, com.google.common.base.t<? super F, ? extends T> function) {
            fromList.getClass();
            this.f83463a = fromList;
            function.getClass();
            this.f83464b = function;
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public T get(int i10) {
            return this.f83464b.apply(this.f83463a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f83463a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int index) {
            return new a(this.f83463a.listIterator(index));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i10) {
            return this.f83464b.apply(this.f83463a.remove(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int fromIndex, int toIndex) {
            this.f83463a.subList(fromIndex, toIndex).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83463a.size();
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class m<F, T> extends AbstractSequentialList<T> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83466c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<F> f83467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.base.t<? super F, ? extends T> f83468b;

        /* JADX INFO: compiled from: Lists.java */
        class a extends eb<F, T> {
            a(ListIterator backingIterator) {
                super((Iterator) backingIterator);
            }

            @Override // com.google.common.collect.db
            @a9
            T a(@a9 F from) {
                return m.this.f83468b.apply(from);
            }
        }

        m(List<F> fromList, com.google.common.base.t<? super F, ? extends T> function) {
            fromList.getClass();
            this.f83467a = fromList;
            function.getClass();
            this.f83468b = function;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f83467a.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(final int index) {
            return new a(this.f83467a.listIterator(index));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int fromIndex, int toIndex) {
            this.f83467a.subList(fromIndex, toIndex).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83467a.size();
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class n<E> extends AbstractList<E> implements Serializable, RandomAccess {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @com.google.common.annotations.d
        private static final long f83470d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final E f83471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @a9
        final E f83472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final E[] f83473c;

        n(@a9 E first, @a9 E second, E[] rest) {
            this.f83471a = first;
            this.f83472b = second;
            rest.getClass();
            this.f83473c = rest;
        }

        @Override // java.util.AbstractList, java.util.List
        @a9
        public E get(int index) {
            if (index == 0) {
                return this.f83471a;
            }
            if (index == 1) {
                return this.f83472b;
            }
            com.google.common.base.j0.C(index, size());
            return this.f83473c[index - 2];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.f.t(this.f83473c.length, 2);
        }
    }

    private w7() {
    }

    public static <T> List<List<T>> A(List<T> list, int size) {
        list.getClass();
        com.google.common.base.j0.d(size > 0);
        return list instanceof RandomAccess ? new h(list, size) : new f(list, size);
    }

    public static <T> List<T> B(List<T> list) {
        return list instanceof k6 ? ((k6) list).f0() : list instanceof j ? ((j) list).c() : list instanceof RandomAccess ? new i(list) : new j(list);
    }

    static <E> List<E> C(final List<E> list, int fromIndex, int toIndex) {
        return (list instanceof RandomAccess ? new a(list) : new b(list)).subList(fromIndex, toIndex);
    }

    public static <F, T> List<T> D(List<F> fromList, com.google.common.base.t<? super F, ? extends T> function) {
        return fromList instanceof RandomAccess ? new l(fromList, function) : new m(fromList, function);
    }

    static <E> boolean a(List<E> list, int index, Iterable<? extends E> elements) {
        ListIterator<E> listIterator = list.listIterator(index);
        Iterator<? extends E> it = elements.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            listIterator.add(it.next());
            z10 = true;
        }
        return z10;
    }

    public static <E> List<E> b(@a9 E first, @a9 E second, E[] rest) {
        return new n(first, second, rest);
    }

    public static <E> List<E> c(@a9 E first, E[] rest) {
        return new e(first, rest);
    }

    public static <B> List<List<B>> d(List<? extends List<? extends B>> lists) {
        return z.e(lists);
    }

    @SafeVarargs
    public static <B> List<List<B>> e(List<? extends B>... lists) {
        return z.e(Arrays.asList(lists));
    }

    static <T> List<T> f(Iterable<T> iterable) {
        return (List) iterable;
    }

    public static k6<Character> g(String string) {
        string.getClass();
        return new k(string);
    }

    public static List<Character> h(CharSequence sequence) {
        sequence.getClass();
        return new d(sequence);
    }

    @com.google.common.annotations.e
    static int i(int arraySize) {
        a3.b(arraySize, "arraySize");
        return com.google.common.primitives.l.A(((long) arraySize) + 5 + ((long) (arraySize / 10)));
    }

    static boolean j(List<?> thisList, @tb.a Object other) {
        thisList.getClass();
        if (other == thisList) {
            return true;
        }
        if (!(other instanceof List)) {
            return false;
        }
        List list = (List) other;
        int size = thisList.size();
        if (size != list.size()) {
            return false;
        }
        if (!(thisList instanceof RandomAccess) || !(list instanceof RandomAccess)) {
            return o7.s(thisList.iterator(), list.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!com.google.common.base.d0.a(thisList.get(i10), list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    static int k(List<?> list) {
        Iterator<?> it = list.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~((i10 * 31) + (next == null ? 0 : next.hashCode())));
        }
        return i10;
    }

    static int l(List<?> list, @tb.a Object element) {
        if (list instanceof RandomAccess) {
            return m(list, element);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (com.google.common.base.d0.a(element, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int m(List<?> list, @tb.a Object element) {
        int size = list.size();
        int i10 = 0;
        if (element == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (element.equals(list.get(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static int n(List<?> list, @tb.a Object element) {
        if (list instanceof RandomAccess) {
            return o(list, element);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (com.google.common.base.d0.a(element, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int o(List<?> list, @tb.a Object element) {
        if (element == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (element.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    static <E> ListIterator<E> p(List<E> list, int index) {
        return new c(list).listIterator(index);
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E> ArrayList<E> q() {
        return new ArrayList<>();
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E> ArrayList<E> r(Iterable<? extends E> elements) {
        elements.getClass();
        return elements instanceof Collection ? new ArrayList<>((Collection) elements) : s(elements.iterator());
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E> ArrayList<E> s(Iterator<? extends E> elements) {
        ArrayList<E> arrayList = new ArrayList<>();
        o7.a(arrayList, elements);
        return arrayList;
    }

    @SafeVarargs
    @com.google.common.annotations.b(serializable = true)
    public static <E> ArrayList<E> t(E... elements) {
        elements.getClass();
        ArrayList<E> arrayList = new ArrayList<>(i(elements.length));
        Collections.addAll(arrayList, elements);
        return arrayList;
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E> ArrayList<E> u(int initialArraySize) {
        a3.b(initialArraySize, "initialArraySize");
        return new ArrayList<>(initialArraySize);
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E> ArrayList<E> v(int estimatedSize) {
        return new ArrayList<>(i(estimatedSize));
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <E> CopyOnWriteArrayList<E> w() {
        return new CopyOnWriteArrayList<>();
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <E> CopyOnWriteArrayList<E> x(Iterable<? extends E> elements) {
        return new CopyOnWriteArrayList<>(elements instanceof Collection ? (Collection) elements : r(elements));
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E> LinkedList<E> y() {
        return new LinkedList<>();
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E> LinkedList<E> z(Iterable<? extends E> elements) {
        LinkedList<E> linkedList = new LinkedList<>();
        n7.a(linkedList, elements);
        return linkedList;
    }
}