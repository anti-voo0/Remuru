package com.google.common.collect;

import com.google.common.collect.b3;
import com.google.common.collect.k6;
import com.google.common.collect.y6;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Sets.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class y9 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Sets.java */
    class a<E> extends m<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f83606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f83607b;

        /* JADX INFO: renamed from: com.google.common.collect.y9$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Sets.java */
        class C0883a extends com.google.common.collect.c<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<? extends E> f83608c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final Iterator<? extends E> f83609d;

            C0883a() {
                this.f83608c = a.this.f83606a.iterator();
                this.f83609d = a.this.f83607b.iterator();
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected E a() {
                if (this.f83608c.hasNext()) {
                    return this.f83608c.next();
                }
                while (this.f83609d.hasNext()) {
                    E next = this.f83609d.next();
                    if (!a.this.f83606a.contains(next)) {
                        return next;
                    }
                }
                b();
                return null;
            }
        }

        a(final Set val$set1, final Set val$set2) {
            this.f83606a = val$set1;
            this.f83607b = val$set2;
        }

        @Override // com.google.common.collect.y9.m
        public <S extends Set<E>> S b(S set) {
            set.addAll(this.f83606a);
            set.addAll(this.f83607b);
            return set;
        }

        @Override // com.google.common.collect.y9.m
        public y6<E> c() {
            y6.a aVar = new y6.a();
            aVar.i(this.f83606a);
            aVar.i(this.f83607b);
            return aVar.l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return this.f83606a.contains(object) || this.f83607b.contains(object);
        }

        @Override // com.google.common.collect.y9.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public mb<E> iterator() {
            return new C0883a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f83606a.isEmpty() && this.f83607b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f83606a.size();
            Iterator<E> it = this.f83607b.iterator();
            while (it.hasNext()) {
                if (!this.f83606a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Sets.java */
    class b<E> extends m<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f83611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f83612b;

        /* JADX INFO: compiled from: Sets.java */
        class a extends com.google.common.collect.c<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<E> f83613c;

            a() {
                this.f83613c = b.this.f83611a.iterator();
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected E a() {
                while (this.f83613c.hasNext()) {
                    E next = this.f83613c.next();
                    if (b.this.f83612b.contains(next)) {
                        return next;
                    }
                }
                b();
                return null;
            }
        }

        b(final Set val$set1, final Set val$set2) {
            this.f83611a = val$set1;
            this.f83612b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return this.f83611a.contains(object) && this.f83612b.contains(object);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f83611a.containsAll(collection) && this.f83612b.containsAll(collection);
        }

        @Override // com.google.common.collect.y9.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: e */
        public mb<E> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f83612b, this.f83611a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f83611a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f83612b.contains(it.next())) {
                    i10++;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Sets.java */
    class c<E> extends m<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f83615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f83616b;

        /* JADX INFO: compiled from: Sets.java */
        class a extends com.google.common.collect.c<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<E> f83617c;

            a() {
                this.f83617c = c.this.f83615a.iterator();
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected E a() {
                while (this.f83617c.hasNext()) {
                    E next = this.f83617c.next();
                    if (!c.this.f83616b.contains(next)) {
                        return next;
                    }
                }
                b();
                return null;
            }
        }

        c(final Set val$set1, final Set val$set2) {
            this.f83615a = val$set1;
            this.f83616b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object element) {
            return this.f83615a.contains(element) && !this.f83616b.contains(element);
        }

        @Override // com.google.common.collect.y9.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: e */
        public mb<E> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f83616b.containsAll(this.f83615a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f83615a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!this.f83616b.contains(it.next())) {
                    i10++;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Sets.java */
    class d<E> extends m<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f83619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f83620b;

        /* JADX INFO: compiled from: Sets.java */
        class a extends com.google.common.collect.c<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83621c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Iterator f83622d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f83623e;

            a(final d this$0, final Iterator val$itr1, final Iterator val$itr2) {
                this.f83621c = val$itr1;
                this.f83622d = val$itr2;
                this.f83623e = this$0;
            }

            @Override // com.google.common.collect.c
            @tb.a
            public E a() {
                while (this.f83621c.hasNext()) {
                    E e10 = (E) this.f83621c.next();
                    if (!this.f83623e.f83620b.contains(e10)) {
                        return e10;
                    }
                }
                while (this.f83622d.hasNext()) {
                    E e11 = (E) this.f83622d.next();
                    if (!this.f83623e.f83619a.contains(e11)) {
                        return e11;
                    }
                }
                b();
                return null;
            }
        }

        d(final Set val$set1, final Set val$set2) {
            this.f83619a = val$set1;
            this.f83620b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object element) {
            return this.f83620b.contains(element) ^ this.f83619a.contains(element);
        }

        @Override // com.google.common.collect.y9.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: e */
        public mb<E> iterator() {
            return new a(this, this.f83619a.iterator(), this.f83620b.iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f83619a.equals(this.f83620b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f83619a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!this.f83620b.contains(it.next())) {
                    i10++;
                }
            }
            Iterator<E> it2 = this.f83620b.iterator();
            while (it2.hasNext()) {
                if (!this.f83619a.contains(it2.next())) {
                    i10++;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Sets.java */
    class e<E> extends AbstractSet<Set<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f83624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m6 f83625b;

        /* JADX INFO: compiled from: Sets.java */
        class a extends com.google.common.collect.c<Set<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final BitSet f83626c;

            /* JADX INFO: renamed from: com.google.common.collect.y9$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Sets.java */
            class C0884a extends AbstractSet<E> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ BitSet f83628a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f83629b;

                /* JADX INFO: renamed from: com.google.common.collect.y9$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Sets.java */
                class C0885a extends com.google.common.collect.c<E> {

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f83630c = -1;

                    C0885a() {
                    }

                    @Override // com.google.common.collect.c
                    @tb.a
                    protected E a() {
                        int iNextSetBit = C0884a.this.f83628a.nextSetBit(this.f83630c + 1);
                        this.f83630c = iNextSetBit;
                        if (iNextSetBit != -1) {
                            return e.this.f83625b.keySet().b().get(this.f83630c);
                        }
                        b();
                        return null;
                    }
                }

                C0884a(final a this$1, final BitSet val$copy) {
                    this.f83628a = val$copy;
                    this.f83629b = this$1;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean contains(@tb.a Object o10) {
                    Integer num = (Integer) e.this.f83625b.get(o10);
                    return num != null && this.f83628a.get(num.intValue());
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<E> iterator() {
                    return new C0885a();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return e.this.f83624a;
                }
            }

            a() {
                this.f83626c = new BitSet(e.this.f83625b.size());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Set<E> a() {
                if (this.f83626c.isEmpty()) {
                    this.f83626c.set(0, e.this.f83624a);
                } else {
                    int iNextSetBit = this.f83626c.nextSetBit(0);
                    int iNextClearBit = this.f83626c.nextClearBit(iNextSetBit);
                    if (iNextClearBit == e.this.f83625b.size()) {
                        b();
                        return null;
                    }
                    int i10 = (iNextClearBit - iNextSetBit) - 1;
                    this.f83626c.set(0, i10);
                    this.f83626c.clear(i10, iNextClearBit);
                    this.f83626c.set(iNextClearBit);
                }
                return new C0884a(this, (BitSet) this.f83626c.clone());
            }
        }

        e(final int val$size, final m6 val$index) {
            this.f83624a = val$size;
            this.f83625b = val$index;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (o10 instanceof Set) {
                Set set = (Set) o10;
                if (set.size() == this.f83624a && this.f83625b.keySet().containsAll(set)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<E>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.math.f.a(this.f83625b.size(), this.f83624a);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Sets.combinations(");
            sb2.append(this.f83625b.keySet());
            sb2.append(", ");
            return android.support.v4.media.b.a(sb2, this.f83624a, ")");
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    private static final class f<E> extends u4<List<E>> implements Set<List<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient k6<y6<E>> f83632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient z<E> f83633b;

        /* JADX INFO: compiled from: Sets.java */
        class a extends k6<List<E>> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ k6 f83634f;

            a(final k6 val$axes) {
                this.f83634f = val$axes;
            }

            @Override // com.google.common.collect.g6
            boolean j() {
                return true;
            }

            @Override // com.google.common.collect.k6, com.google.common.collect.g6
            @com.google.common.annotations.c
            @com.google.common.annotations.d
            Object n() {
                return super.n();
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public List<E> get(int i10) {
                return ((y6) this.f83634f.get(i10)).b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return this.f83634f.size();
            }
        }

        private f(k6<y6<E>> axes, z<E> delegate) {
            this.f83632a = axes;
            this.f83633b = delegate;
        }

        static <E> Set<List<E>> b5(List<? extends Set<? extends E>> sets) {
            k6.a aVar = new k6.a(sets.size());
            Iterator<? extends Set<? extends E>> it = sets.iterator();
            while (it.hasNext()) {
                y6 y6VarB = y6.B(it.next());
                if (y6VarB.isEmpty()) {
                    return o9.f83125o;
                }
                aVar.j(y6VarB);
            }
            k6<E> k6VarE = aVar.l();
            return new f(k6VarE, new z(new a(k6VarE)));
        }

        @Override // com.google.common.collect.u4, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f83633b;
        }

        @Override // com.google.common.collect.u4
        protected Collection<List<E>> P4() {
            return this.f83633b;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            if (!(object instanceof List)) {
                return false;
            }
            List list = (List) object;
            if (list.size() != this.f83632a.size()) {
                return false;
            }
            Iterator<E> it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!this.f83632a.get(i10).contains(it.next())) {
                    return false;
                }
                i10++;
            }
            return true;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object object) {
            if (object instanceof f) {
                return this.f83632a.equals(((f) object).f83632a);
            }
            if (!(object instanceof Set)) {
                return false;
            }
            Set set = (Set) object;
            return size() == set.size() && containsAll(set);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int i10 = 1;
            int size = size() - 1;
            for (int i11 = 0; i11 < this.f83632a.size(); i11++) {
                size = ~(~(size * 31));
            }
            mb<y6<E>> it = this.f83632a.iterator();
            while (it.hasNext()) {
                y6<E> next = it.next();
                i10 = ~(~((next.hashCode() * (size() / next.size())) + (i10 * 31)));
            }
            return ~(~(i10 + size));
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    @com.google.common.annotations.c
    static class g<E> extends k5<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableSet<E> f83635a;

        g(NavigableSet<E> forward) {
            this.f83635a = forward;
        }

        private static <T> z8<T> s5(Comparator<T> forward) {
            return z8.v(forward).l0();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        @tb.a
        public E ceiling(@a9 E e10) {
            return this.f83635a.floor(e10);
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator = this.f83635a.comparator();
            if (comparator != null) {
                return s5(comparator);
            }
            s8.f83305e.getClass();
            return t9.f83322c;
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return this.f83635a.iterator();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return this.f83635a;
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        @a9
        public E first() {
            return this.f83635a.last();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        @tb.a
        public E floor(@a9 E e10) {
            return this.f83635a.ceiling(e10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.k5, com.google.common.collect.r5
        /* JADX INFO: renamed from: g5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<E> P4() {
            return this.f83635a;
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> headSet(@a9 E toElement, boolean inclusive) {
            return this.f83635a.tailSet(toElement, inclusive).descendingSet();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        @tb.a
        public E higher(@a9 E e10) {
            return this.f83635a.lower(e10);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return this.f83635a.descendingIterator();
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        @a9
        public E last() {
            return this.f83635a.first();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        @tb.a
        public E lower(@a9 E e10) {
            return this.f83635a.higher(e10);
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        @tb.a
        public E pollFirst() {
            return this.f83635a.pollLast();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        @tb.a
        public E pollLast() {
            return this.f83635a.pollFirst();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> subSet(@a9 E fromElement, boolean fromInclusive, @a9 E toElement, boolean toInclusive) {
            return this.f83635a.subSet(toElement, toInclusive, fromElement, fromInclusive).descendingSet();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> tailSet(@a9 E fromElement, boolean inclusive) {
            return this.f83635a.headSet(fromElement, inclusive).descendingSet();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return Y4();
        }

        @Override // com.google.common.collect.l5
        public String toString() {
            return a5();
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> headSet(@a9 E toElement) {
            return k5(toElement);
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> subSet(@a9 E fromElement, @a9 E toElement) {
            return f5(fromElement, toElement);
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> tailSet(@a9 E fromElement) {
            return r5(fromElement);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Z4(tArr);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    @com.google.common.annotations.c
    private static class h<E> extends j<E> implements NavigableSet<E> {
        h(NavigableSet<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
            super((Collection) unfiltered, (com.google.common.base.k0) predicate);
        }

        NavigableSet<E> c() {
            return (NavigableSet) this.f82382a;
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E ceiling(@a9 E e10) {
            return (E) n7.r(c().tailSet(e10, true), this.f82383b, null);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return o7.w(c().descendingIterator(), this.f82383b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return y9.h(c().descendingSet(), this.f82383b);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E floor(@a9 E e10) {
            return (E) o7.z(c().headSet(e10, true).descendingIterator(), this.f82383b, null);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@a9 E toElement, boolean inclusive) {
            return y9.h(c().headSet(toElement, inclusive), this.f82383b);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E higher(@a9 E e10) {
            return (E) n7.r(c().tailSet(e10, false), this.f82383b, null);
        }

        @Override // com.google.common.collect.y9.j, java.util.SortedSet
        @a9
        public E last() {
            return (E) o7.y(c().descendingIterator(), this.f82383b);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E lower(@a9 E e10) {
            return (E) o7.z(c().headSet(e10, false).descendingIterator(), this.f82383b, null);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollFirst() {
            return (E) n7.I(c(), this.f82383b);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollLast() {
            return (E) n7.I(c().descendingSet(), this.f82383b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@a9 E fromElement, boolean fromInclusive, @a9 E toElement, boolean toInclusive) {
            return y9.h(c().subSet(fromElement, fromInclusive, toElement, toInclusive), this.f82383b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@a9 E fromElement, boolean inclusive) {
            return y9.h(c().tailSet(fromElement, inclusive), this.f82383b);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    private static class i<E> extends b3.a<E> implements Set<E> {
        i(Set<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
            super(unfiltered, predicate);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object object) {
            return y9.g(this, object);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return y9.k(this);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    private static class j<E> extends i<E> implements SortedSet<E> {
        j(SortedSet<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
            super((Collection) unfiltered, (com.google.common.base.k0) predicate);
        }

        @Override // java.util.SortedSet
        @tb.a
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.f82382a).comparator();
        }

        @Override // java.util.SortedSet
        @a9
        public E first() {
            return (E) o7.y(this.f82382a.iterator(), this.f82383b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(@a9 E toElement) {
            return new j((Collection) ((SortedSet) this.f82382a).headSet(toElement), (com.google.common.base.k0) this.f82383b);
        }

        @a9
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f82382a;
            while (true) {
                E e10 = (Object) sortedSetHeadSet.last();
                if (this.f82383b.apply(e10)) {
                    return e10;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e10);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(@a9 E fromElement, @a9 E toElement) {
            return new j((Collection) ((SortedSet) this.f82382a).subSet(fromElement, toElement), (com.google.common.base.k0) this.f82383b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(@a9 E fromElement) {
            return new j((Collection) ((SortedSet) this.f82382a).tailSet(fromElement), (com.google.common.base.k0) this.f82383b);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    static abstract class k<E> extends AbstractSet<E> {
        k() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c10) {
            return y9.I(this, c10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c10) {
            c10.getClass();
            return super.retainAll(c10);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    private static final class l<E> extends AbstractSet<Set<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m6<E, Integer> f83636a;

        /* JADX INFO: compiled from: Sets.java */
        class a extends com.google.common.collect.b<Set<E>> {
            a(int size) {
                super(size, 0);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Set<E> a(final int setBits) {
                return new n(l.this.f83636a, setBits);
            }
        }

        l(Set<E> input) {
            com.google.common.base.j0.k(input.size() <= 30, "Too many elements to create power set: %s > 30", input.size());
            this.f83636a = a8.Q(input);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            return this.f83636a.keySet().containsAll((Set) obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object obj) {
            return obj instanceof l ? this.f83636a.keySet().equals(((l) obj).f83636a.keySet()) : super.equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.f83636a.keySet().hashCode() << (this.f83636a.size() - 1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<E>> iterator() {
            return new a(size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1 << this.f83636a.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "powerSet(" + this.f83636a + ")";
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    public static abstract class m<E> extends AbstractSet<E> {
        private m() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        @y5.a
        @y5.e("Always throws UnsupportedOperationException")
        public final boolean add(@a9 E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        @y5.a
        @y5.e("Always throws UnsupportedOperationException")
        public final boolean addAll(Collection<? extends E> newElements) {
            throw new UnsupportedOperationException();
        }

        @y5.a
        public <S extends Set<E>> S b(S set) {
            set.addAll(this);
            return set;
        }

        public y6<E> c() {
            return y6.B(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        @y5.e("Always throws UnsupportedOperationException")
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: e */
        public abstract mb<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        @y5.a
        @y5.e("Always throws UnsupportedOperationException")
        public final boolean remove(@tb.a Object object) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        @y5.a
        @y5.e("Always throws UnsupportedOperationException")
        public final boolean removeAll(Collection<?> oldElements) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        @y5.a
        @y5.e("Always throws UnsupportedOperationException")
        public final boolean retainAll(Collection<?> elementsToKeep) {
            throw new UnsupportedOperationException();
        }

        m(a aVar) {
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    private static final class n<E> extends AbstractSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m6<E, Integer> f83638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f83639b;

        /* JADX INFO: compiled from: Sets.java */
        class a extends mb<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final k6<E> f83640a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f83641b;

            a() {
                this.f83640a = n.this.f83638a.keySet().b();
                this.f83641b = n.this.f83639b;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f83641b != 0;
            }

            @Override // java.util.Iterator
            public E next() {
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(this.f83641b);
                if (iNumberOfTrailingZeros == 32) {
                    throw new NoSuchElementException();
                }
                this.f83641b &= ~(1 << iNumberOfTrailingZeros);
                return this.f83640a.get(iNumberOfTrailingZeros);
            }
        }

        n(m6<E, Integer> inputSet, int mask) {
            this.f83638a = inputSet;
            this.f83639b = mask;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            Integer num = this.f83638a.get(o10);
            if (num != null) {
                return ((1 << num.intValue()) & this.f83639b) != 0;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Integer.bitCount(this.f83639b);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    static final class o<E> extends r5<E> implements NavigableSet<E>, Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f83643d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableSet<E> f83644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SortedSet<E> f83645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient o<E> f83646c;

        o(NavigableSet<E> delegate) {
            delegate.getClass();
            this.f83644a = delegate;
            this.f83645b = Collections.unmodifiableSortedSet(delegate);
        }

        @Override // com.google.common.collect.r5, com.google.common.collect.n5, com.google.common.collect.u4, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f83645b;
        }

        @Override // com.google.common.collect.r5, com.google.common.collect.n5, com.google.common.collect.u4
        protected Collection P4() {
            return this.f83645b;
        }

        @Override // com.google.common.collect.r5, com.google.common.collect.n5
        /* JADX INFO: renamed from: b5 */
        protected Set P4() {
            return this.f83645b;
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E ceiling(@a9 E e10) {
            return this.f83644a.ceiling(e10);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return o7.e0(this.f83644a.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            o<E> oVar = this.f83646c;
            if (oVar != null) {
                return oVar;
            }
            o<E> oVar2 = new o<>(this.f83644a.descendingSet());
            this.f83646c = oVar2;
            oVar2.f83646c = this;
            return oVar2;
        }

        @Override // com.google.common.collect.r5
        /* JADX INFO: renamed from: e5 */
        protected SortedSet<E> P4() {
            return this.f83645b;
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E floor(@a9 E e10) {
            return this.f83644a.floor(e10);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@a9 E toElement, boolean inclusive) {
            return y9.P(this.f83644a.headSet(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E higher(@a9 E e10) {
            return this.f83644a.higher(e10);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E lower(@a9 E e10) {
            return this.f83644a.lower(e10);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@a9 E fromElement, boolean fromInclusive, @a9 E toElement, boolean toInclusive) {
            return y9.P(this.f83644a.subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@a9 E fromElement, boolean inclusive) {
            return y9.P(this.f83644a.tailSet(fromElement, inclusive));
        }
    }

    private y9() {
    }

    public static <E> LinkedHashSet<E> A() {
        return new LinkedHashSet<>();
    }

    public static <E> LinkedHashSet<E> B(Iterable<? extends E> elements) {
        if (elements instanceof Collection) {
            return new LinkedHashSet<>((Collection) elements);
        }
        LinkedHashSet<E> linkedHashSet = new LinkedHashSet<>();
        n7.a(linkedHashSet, elements);
        return linkedHashSet;
    }

    public static <E> LinkedHashSet<E> C(int expectedSize) {
        return new LinkedHashSet<>(a8.o(expectedSize));
    }

    @Deprecated
    public static <E> Set<E> D(Map<E, Boolean> map) {
        return Collections.newSetFromMap(map);
    }

    public static <E extends Comparable> TreeSet<E> E() {
        return new TreeSet<>();
    }

    public static <E extends Comparable> TreeSet<E> F(Iterable<? extends E> elements) {
        TreeSet<E> treeSet = new TreeSet<>();
        n7.a(treeSet, elements);
        return treeSet;
    }

    public static <E> TreeSet<E> G(Comparator<? super E> comparator) {
        comparator.getClass();
        return new TreeSet<>(comparator);
    }

    @com.google.common.annotations.b(serializable = false)
    public static <E> Set<Set<E>> H(Set<E> set) {
        return new l(set);
    }

    static boolean I(Set<?> set, Collection<?> collection) {
        collection.getClass();
        if (collection instanceof p8) {
            collection = ((p8) collection).d();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? J(set, collection.iterator()) : o7.U(set.iterator(), collection);
    }

    static boolean J(Set<?> set, Iterator<?> iterator) {
        boolean zRemove = false;
        while (iterator.hasNext()) {
            zRemove |= set.remove(iterator.next());
        }
        return zRemove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    public static <K extends Comparable<? super K>> NavigableSet<K> K(NavigableSet<K> set, e9<K> range) {
        if (set.comparator() != null && set.comparator() != s8.f83305e && range.q() && range.r()) {
            com.google.common.base.j0.e(set.comparator().compare(range.f82558a.i(), range.f82559b.i()) <= 0, "set is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if (range.q() && range.r()) {
            Comparable comparableI = range.f82558a.i();
            x xVarM = range.f82558a.m();
            x xVar = x.CLOSED;
            return set.subSet(comparableI, xVarM == xVar, range.f82559b.i(), range.f82559b.n() == xVar);
        }
        if (range.q()) {
            return set.tailSet(range.f82558a.i(), range.f82558a.m() == x.CLOSED);
        }
        if (range.r()) {
            return set.headSet(range.f82559b.i(), range.f82559b.n() == x.CLOSED);
        }
        return set;
    }

    public static <E> m<E> L(final Set<? extends E> set1, final Set<? extends E> set2) {
        com.google.common.base.j0.F(set1, "set1");
        com.google.common.base.j0.F(set2, "set2");
        return new d(set1, set2);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <E> NavigableSet<E> M(NavigableSet<E> navigableSet) {
        return ma.q(navigableSet);
    }

    @c6
    public static <E extends Enum<E>> Collector<E, ?, y6<E>> N() {
        return y2.J();
    }

    public static <E> m<E> O(final Set<? extends E> set1, final Set<? extends E> set2) {
        com.google.common.base.j0.F(set1, "set1");
        com.google.common.base.j0.F(set2, "set2");
        return new a(set1, set2);
    }

    public static <E> NavigableSet<E> P(NavigableSet<E> set) {
        return ((set instanceof g6) || (set instanceof o)) ? set : new o(set);
    }

    public static <B> Set<List<B>> a(List<? extends Set<? extends B>> sets) {
        return f.b5(sets);
    }

    @SafeVarargs
    public static <B> Set<List<B>> b(Set<? extends B>... sets) {
        return f.b5(Arrays.asList(sets));
    }

    public static <E> Set<Set<E>> c(Set<E> set, final int size) {
        m6 m6VarQ = a8.Q(set);
        a3.b(size, "size");
        m9 m9Var = (m9) m6VarQ;
        com.google.common.base.j0.m(size <= m9Var.size(), "size (%s) must be <= set.size() (%s)", size, m9Var.size());
        return size == 0 ? new z9(y6.J()) : size == m9Var.size() ? y6.M(m9Var.keySet()) : new e(size, m9Var);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <E extends Enum<E>> EnumSet<E> d(Collection<E> collection) {
        if (collection instanceof EnumSet) {
            return EnumSet.complementOf((EnumSet) collection);
        }
        com.google.common.base.j0.e(!collection.isEmpty(), "collection is empty; use the other version of this method");
        return o(collection, collection.iterator().next().getDeclaringClass());
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <E extends Enum<E>> EnumSet<E> e(Collection<E> collection, Class<E> type) {
        collection.getClass();
        return collection instanceof EnumSet ? EnumSet.complementOf((EnumSet) collection) : o(collection, type);
    }

    public static <E> m<E> f(final Set<E> set1, final Set<?> set2) {
        com.google.common.base.j0.F(set1, "set1");
        com.google.common.base.j0.F(set2, "set2");
        return new c(set1, set2);
    }

    static boolean g(Set<?> s10, @tb.a Object object) {
        if (s10 == object) {
            return true;
        }
        if (object instanceof Set) {
            Set set = (Set) object;
            try {
                if (s10.size() == set.size()) {
                    if (s10.containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    public static <E> NavigableSet<E> h(NavigableSet<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
        if (unfiltered instanceof i) {
            return new h(r1.f82382a, com.google.common.base.l0.d(((i) unfiltered).f82383b, predicate));
        }
        unfiltered.getClass();
        predicate.getClass();
        return new h((Collection) unfiltered, (com.google.common.base.k0) predicate);
    }

    public static <E> Set<E> i(Set<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
        if (unfiltered instanceof SortedSet) {
            return j((SortedSet) unfiltered, predicate);
        }
        if (unfiltered instanceof i) {
            return new i(r1.f82382a, com.google.common.base.l0.d(((i) unfiltered).f82383b, predicate));
        }
        unfiltered.getClass();
        predicate.getClass();
        return new i((Collection) unfiltered, (com.google.common.base.k0) predicate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> j(SortedSet<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
        if (unfiltered instanceof i) {
            return new j(r1.f82382a, com.google.common.base.l0.d(((i) unfiltered).f82383b, predicate));
        }
        unfiltered.getClass();
        predicate.getClass();
        return new j((Collection) unfiltered, (com.google.common.base.k0) predicate);
    }

    static int k(Set<?> s10) {
        Iterator<?> it = s10.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E extends Enum<E>> y6<E> l(E anElement, E... otherElements) {
        return j6.a0(EnumSet.of((Enum) anElement, (Enum[]) otherElements));
    }

    @com.google.common.annotations.b(serializable = true)
    public static <E extends Enum<E>> y6<E> m(Iterable<E> elements) {
        if (elements instanceof j6) {
            return (j6) elements;
        }
        if (elements instanceof Collection) {
            Collection collection = (Collection) elements;
            return collection.isEmpty() ? y6.J() : j6.a0(EnumSet.copyOf(collection));
        }
        Iterator<E> it = elements.iterator();
        if (!it.hasNext()) {
            return y6.J();
        }
        EnumSet enumSetOf = EnumSet.of((Enum) it.next());
        o7.a(enumSetOf, it);
        return j6.a0(enumSetOf);
    }

    public static <E> m<E> n(final Set<E> set1, final Set<?> set2) {
        com.google.common.base.j0.F(set1, "set1");
        com.google.common.base.j0.F(set2, "set2");
        return new b(set1, set2);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static <E extends Enum<E>> EnumSet<E> o(Collection<E> collection, Class<E> type) {
        EnumSet<E> enumSetAllOf = EnumSet.allOf(type);
        enumSetAllOf.removeAll(collection);
        return enumSetAllOf;
    }

    public static <E> Set<E> p() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static <E> Set<E> q(Iterable<? extends E> elements) {
        Set<E> setP = p();
        n7.a(setP, elements);
        return setP;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <E> CopyOnWriteArraySet<E> r() {
        return new CopyOnWriteArraySet<>();
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <E> CopyOnWriteArraySet<E> s(Iterable<? extends E> elements) {
        return new CopyOnWriteArraySet<>(elements instanceof Collection ? (Collection) elements : w7.r(elements));
    }

    public static <E extends Enum<E>> EnumSet<E> t(Iterable<E> iterable, Class<E> elementType) {
        EnumSet<E> enumSetNoneOf = EnumSet.noneOf(elementType);
        n7.a(enumSetNoneOf, iterable);
        return enumSetNoneOf;
    }

    public static <E> HashSet<E> u() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> v(Iterable<? extends E> elements) {
        return elements instanceof Collection ? new HashSet<>((Collection) elements) : w(elements.iterator());
    }

    public static <E> HashSet<E> w(Iterator<? extends E> elements) {
        HashSet<E> hashSet = new HashSet<>();
        o7.a(hashSet, elements);
        return hashSet;
    }

    public static <E> HashSet<E> x(E... elements) {
        HashSet<E> hashSetY = y(elements.length);
        Collections.addAll(hashSetY, elements);
        return hashSetY;
    }

    public static <E> HashSet<E> y(int expectedSize) {
        return new HashSet<>(a8.o(expectedSize));
    }

    public static <E> Set<E> z() {
        return Collections.newSetFromMap(new IdentityHashMap());
    }
}