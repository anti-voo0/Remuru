package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.na;
import com.google.common.collect.p8;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: Synchronized.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.d
@com.google.common.annotations.b(emulated = true)
final class ma {

    /* JADX INFO: compiled from: Synchronized.java */
    static final class b<K, V> extends k<K, Collection<V>> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f82997j = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @tb.a
        transient Set<Map.Entry<K, Collection<V>>> f82998h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @tb.a
        transient Collection<Collection<V>> f82999i;

        b(Map<K, Collection<V>> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // com.google.common.collect.ma.k, java.util.Map
        public boolean containsValue(@tb.a Object o10) {
            return values().contains(o10);
        }

        @Override // com.google.common.collect.ma.k, java.util.Map
        public Set<Map.Entry<K, Collection<V>>> entrySet() {
            Set<Map.Entry<K, Collection<V>>> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f82998h == null) {
                        this.f82998h = new c((Object) ((Map) this.f83034a).entrySet(), this.f83035b);
                    }
                    set = this.f82998h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.ma.k, java.util.Map
        public Collection<Collection<V>> values() {
            Collection<Collection<V>> collection;
            synchronized (this.f83035b) {
                try {
                    if (this.f82999i == null) {
                        this.f82999i = new d((Object) ((Map) this.f83034a).values(), this.f83035b);
                    }
                    collection = this.f82999i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.ma.k, java.util.Map
        @tb.a
        public Collection<V> get(@tb.a Object key) {
            Collection<V> collectionA;
            synchronized (this.f83035b) {
                Collection collection = (Collection) super.get(key);
                collectionA = collection == null ? null : ma.A(collection, this.f83035b);
            }
            return collectionA;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class d<V> extends f<Collection<V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f83004e = 0;

        /* JADX INFO: compiled from: Synchronized.java */
        class a extends db<Collection<V>, Collection<V>> {
            a(Iterator backingIterator) {
                super(backingIterator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.db
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Collection<V> a(Collection<V> from) {
                return ma.A(from, d.this.f83035b);
            }
        }

        d(Collection<Collection<V>> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Collection<V>> iterator() {
            return new a(super.iterator());
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class e<K, V> extends k<K, V> implements com.google.common.collect.w<K, V>, Serializable {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f83006j = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @tb.a
        private transient Set<V> f83007h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @f7.j
        @tb.a
        private transient com.google.common.collect.w<V, K> f83008i;

        private e(com.google.common.collect.w<K, V> delegate, @tb.a Object mutex, @tb.a com.google.common.collect.w<V, K> inverse) {
            super((Object) delegate, mutex);
            this.f83008i = inverse;
        }

        @Override // com.google.common.collect.w
        @tb.a
        public V N1(@a9 K key, @a9 V value) {
            V vN1;
            synchronized (this.f83035b) {
                vN1 = j().N1(key, value);
            }
            return vN1;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.k
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public com.google.common.collect.w<K, V> m() {
            return (com.google.common.collect.w) ((Map) this.f83034a);
        }

        @Override // com.google.common.collect.w
        public com.google.common.collect.w<V, K> w2() {
            com.google.common.collect.w<V, K> wVar;
            synchronized (this.f83035b) {
                try {
                    if (this.f83008i == null) {
                        this.f83008i = new e(j().w2(), this.f83035b, this);
                    }
                    wVar = this.f83008i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return wVar;
        }

        @Override // com.google.common.collect.ma.k, java.util.Map
        public Set<V> values() {
            Set<V> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f83007h == null) {
                        this.f83007h = new s((Object) j().values(), this.f83035b);
                    }
                    set = this.f83007h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    @com.google.common.annotations.e
    static class f<E> extends p implements Collection<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f83009d = 0;

        private f(Collection<E> delegate, @tb.a Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.Collection
        public boolean add(E e10) {
            boolean zAdd;
            synchronized (this.f83035b) {
                zAdd = m().add(e10);
            }
            return zAdd;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends E> c10) {
            boolean zAddAll;
            synchronized (this.f83035b) {
                zAddAll = m().addAll(c10);
            }
            return zAddAll;
        }

        @Override // java.util.Collection
        public void clear() {
            synchronized (this.f83035b) {
                m().clear();
            }
        }

        public boolean contains(@tb.a Object o10) {
            boolean zContains;
            synchronized (this.f83035b) {
                zContains = m().contains(o10);
            }
            return zContains;
        }

        public boolean containsAll(Collection<?> c10) {
            boolean zContainsAll;
            synchronized (this.f83035b) {
                zContainsAll = m().containsAll(c10);
            }
            return zContainsAll;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.f83035b) {
                zIsEmpty = m().isEmpty();
            }
            return zIsEmpty;
        }

        public Iterator<E> iterator() {
            return m().iterator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.p
        public Collection<E> m() {
            return (Collection) this.f83034a;
        }

        public boolean remove(@tb.a Object o10) {
            boolean zRemove;
            synchronized (this.f83035b) {
                zRemove = m().remove(o10);
            }
            return zRemove;
        }

        public boolean removeAll(Collection<?> c10) {
            boolean zRemoveAll;
            synchronized (this.f83035b) {
                zRemoveAll = m().removeAll(c10);
            }
            return zRemoveAll;
        }

        public boolean retainAll(Collection<?> c10) {
            boolean zRetainAll;
            synchronized (this.f83035b) {
                zRetainAll = m().retainAll(c10);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            synchronized (this.f83035b) {
                size = m().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.f83035b) {
                array = m().toArray();
            }
            return array;
        }

        f(Collection collection, Object obj, a aVar) {
            super(collection, obj);
        }

        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.f83035b) {
                tArr2 = (T[]) m().toArray(tArr);
            }
            return tArr2;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class g<E> extends q<E> implements Deque<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f83010f = 0;

        g(Deque<E> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // java.util.Deque
        public void addFirst(E e10) {
            synchronized (this.f83035b) {
                ((Deque) super.m()).addFirst(e10);
            }
        }

        @Override // java.util.Deque
        public void addLast(E e10) {
            synchronized (this.f83035b) {
                ((Deque) super.m()).addLast(e10);
            }
        }

        @Override // java.util.Deque
        public Iterator<E> descendingIterator() {
            Iterator<E> itDescendingIterator;
            synchronized (this.f83035b) {
                itDescendingIterator = ((Deque) super.m()).descendingIterator();
            }
            return itDescendingIterator;
        }

        @Override // java.util.Deque
        public E getFirst() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).getFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        public E getLast() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).getLast();
            }
            return e10;
        }

        @Override // com.google.common.collect.ma.q, com.google.common.collect.ma.f, com.google.common.collect.ma.p
        /* JADX INFO: renamed from: j */
        Object m() {
            return (Deque) super.m();
        }

        @Override // com.google.common.collect.ma.q, com.google.common.collect.ma.f
        Collection m() {
            return (Deque) super.m();
        }

        @Override // com.google.common.collect.ma.q
        /* JADX INFO: renamed from: n */
        Queue m() {
            return (Deque) super.m();
        }

        @Override // java.util.Deque
        public boolean offerFirst(E e10) {
            boolean zOfferFirst;
            synchronized (this.f83035b) {
                zOfferFirst = ((Deque) super.m()).offerFirst(e10);
            }
            return zOfferFirst;
        }

        @Override // java.util.Deque
        public boolean offerLast(E e10) {
            boolean zOfferLast;
            synchronized (this.f83035b) {
                zOfferLast = ((Deque) super.m()).offerLast(e10);
            }
            return zOfferLast;
        }

        @Override // java.util.Deque
        @tb.a
        public E peekFirst() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).peekFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        @tb.a
        public E peekLast() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).peekLast();
            }
            return e10;
        }

        @Override // java.util.Deque
        @tb.a
        public E pollFirst() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).pollFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        @tb.a
        public E pollLast() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).pollLast();
            }
            return e10;
        }

        @Override // java.util.Deque
        public E pop() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).pop();
            }
            return e10;
        }

        @Override // java.util.Deque
        public void push(E e10) {
            synchronized (this.f83035b) {
                ((Deque) super.m()).push(e10);
            }
        }

        Deque<E> q() {
            return (Deque) super.m();
        }

        @Override // java.util.Deque
        public E removeFirst() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).removeFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(@tb.a Object o10) {
            boolean zRemoveFirstOccurrence;
            synchronized (this.f83035b) {
                zRemoveFirstOccurrence = ((Deque) super.m()).removeFirstOccurrence(o10);
            }
            return zRemoveFirstOccurrence;
        }

        @Override // java.util.Deque
        public E removeLast() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((Deque) super.m()).removeLast();
            }
            return e10;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(@tb.a Object o10) {
            boolean zRemoveLastOccurrence;
            synchronized (this.f83035b) {
                zRemoveLastOccurrence = ((Deque) super.m()).removeLastOccurrence(o10);
            }
            return zRemoveLastOccurrence;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    @com.google.common.annotations.c
    static final class h<K, V> extends p implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f83011d = 0;

        h(Map.Entry<K, V> delegate, @tb.a Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.Map.Entry
        public boolean equals(@tb.a Object obj) {
            boolean zEquals;
            synchronized (this.f83035b) {
                zEquals = ((Map.Entry) this.f83034a).equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            K k10;
            synchronized (this.f83035b) {
                k10 = (K) ((Map.Entry) this.f83034a).getKey();
            }
            return k10;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            V v10;
            synchronized (this.f83035b) {
                v10 = (V) ((Map.Entry) this.f83034a).getValue();
            }
            return v10;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            synchronized (this.f83035b) {
                iHashCode = ((Map.Entry) this.f83034a).hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.ma.p
        /* JADX INFO: renamed from: j */
        Object m() {
            return (Map.Entry) this.f83034a;
        }

        Map.Entry<K, V> m() {
            return (Map.Entry) this.f83034a;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11;
            synchronized (this.f83035b) {
                v11 = (V) ((Map.Entry) this.f83034a).setValue(v10);
            }
            return v11;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class i<E> extends f<E> implements List<E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f83012e = 0;

        i(List<E> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // java.util.List
        public void add(int index, E element) {
            synchronized (this.f83035b) {
                m().add(index, element);
            }
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends E> c10) {
            boolean zAddAll;
            synchronized (this.f83035b) {
                zAddAll = m().addAll(index, c10);
            }
            return zAddAll;
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(@tb.a Object o10) {
            boolean zEquals;
            if (o10 == this) {
                return true;
            }
            synchronized (this.f83035b) {
                zEquals = m().equals(o10);
            }
            return zEquals;
        }

        @Override // java.util.List
        public E get(int index) {
            E e10;
            synchronized (this.f83035b) {
                e10 = m().get(index);
            }
            return e10;
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode;
            synchronized (this.f83035b) {
                iHashCode = m().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.List
        public int indexOf(@tb.a Object o10) {
            int iIndexOf;
            synchronized (this.f83035b) {
                iIndexOf = m().indexOf(o10);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(@tb.a Object o10) {
            int iLastIndexOf;
            synchronized (this.f83035b) {
                iLastIndexOf = m().lastIndexOf(o10);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return m().listIterator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.f
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List<E> m() {
            return (List) ((Collection) this.f83034a);
        }

        @Override // java.util.List
        public E remove(int index) {
            E eRemove;
            synchronized (this.f83035b) {
                eRemove = m().remove(index);
            }
            return eRemove;
        }

        @Override // java.util.List
        public E set(int index, E element) {
            E e10;
            synchronized (this.f83035b) {
                e10 = m().set(index, element);
            }
            return e10;
        }

        @Override // java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            List<E> listJ;
            synchronized (this.f83035b) {
                listJ = ma.j(m().subList(fromIndex, toIndex), this.f83035b);
            }
            return listJ;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int index) {
            return m().listIterator(index);
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class j<K, V> extends l<K, V> implements v7<K, V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f83013j = 0;

        j(v7<K, V> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.l
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public v7<K, V> m() {
            return (v7) ((j8) this.f83034a);
        }

        @Override // com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        public List<V> b(@tb.a Object key) {
            List<V> listB;
            synchronized (this.f83035b) {
                listB = m().b(key);
            }
            return listB;
        }

        @Override // com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        public List<V> c(K key, Iterable<? extends V> values) {
            List<V> listC;
            synchronized (this.f83035b) {
                listC = m().c((Object) key, (Iterable) values);
            }
            return listC;
        }

        @Override // com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public List<V> v(K key) {
            List<V> listJ;
            synchronized (this.f83035b) {
                listJ = ma.j(m().v((Object) key), this.f83035b);
            }
            return listJ;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class k<K, V> extends p implements Map<K, V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f83014g = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        transient Set<K> f83015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        transient Collection<V> f83016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        transient Set<Map.Entry<K, V>> f83017f;

        k(Map<K, V> delegate, @tb.a Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.Map
        public void clear() {
            synchronized (this.f83035b) {
                m().clear();
            }
        }

        @Override // java.util.Map
        public boolean containsKey(@tb.a Object key) {
            boolean zContainsKey;
            synchronized (this.f83035b) {
                zContainsKey = m().containsKey(key);
            }
            return zContainsKey;
        }

        public boolean containsValue(@tb.a Object value) {
            boolean zContainsValue;
            synchronized (this.f83035b) {
                zContainsValue = m().containsValue(value);
            }
            return zContainsValue;
        }

        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f83017f == null) {
                        this.f83017f = new s((Object) m().entrySet(), this.f83035b);
                    }
                    set = this.f83017f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public boolean equals(@tb.a Object o10) {
            boolean zEquals;
            if (o10 == this) {
                return true;
            }
            synchronized (this.f83035b) {
                zEquals = m().equals(o10);
            }
            return zEquals;
        }

        @tb.a
        public V get(@tb.a Object key) {
            V v10;
            synchronized (this.f83035b) {
                v10 = m().get(key);
            }
            return v10;
        }

        @Override // java.util.Map
        public int hashCode() {
            int iHashCode;
            synchronized (this.f83035b) {
                iHashCode = m().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.f83035b) {
                zIsEmpty = m().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f83015d == null) {
                        this.f83015d = new s((Object) m().keySet(), this.f83035b);
                    }
                    set = this.f83015d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.p
        public Map<K, V> m() {
            return (Map) this.f83034a;
        }

        @Override // java.util.Map
        @tb.a
        public V put(K key, V value) {
            V vPut;
            synchronized (this.f83035b) {
                vPut = m().put(key, value);
            }
            return vPut;
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            synchronized (this.f83035b) {
                m().putAll(map);
            }
        }

        @Override // java.util.Map
        @tb.a
        public V remove(@tb.a Object key) {
            V vRemove;
            synchronized (this.f83035b) {
                vRemove = m().remove(key);
            }
            return vRemove;
        }

        @Override // java.util.Map
        public int size() {
            int size;
            synchronized (this.f83035b) {
                size = m().size();
            }
            return size;
        }

        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.f83035b) {
                try {
                    if (this.f83016e == null) {
                        this.f83016e = new f((Object) m().values(), this.f83035b);
                    }
                    collection = this.f83016e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class l<K, V> extends p implements j8<K, V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f83018i = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        transient Set<K> f83019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        transient Collection<V> f83020e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        transient Collection<Map.Entry<K, V>> f83021f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        transient Map<K, Collection<V>> f83022g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @tb.a
        transient p8<K> f83023h;

        l(j8<K, V> delegate, @tb.a Object mutex) {
            super(delegate, mutex);
        }

        @Override // com.google.common.collect.j8
        public boolean F4(@tb.a Object key, @tb.a Object value) {
            boolean zF4;
            synchronized (this.f83035b) {
                zF4 = m().F4(key, value);
            }
            return zF4;
        }

        @Override // com.google.common.collect.j8
        public boolean G3(@a9 K key, Iterable<? extends V> values) {
            boolean zG3;
            synchronized (this.f83035b) {
                zG3 = m().G3(key, values);
            }
            return zG3;
        }

        @Override // com.google.common.collect.j8
        public boolean S0(j8<? extends K, ? extends V> multimap) {
            boolean zS0;
            synchronized (this.f83035b) {
                zS0 = m().S0(multimap);
            }
            return zS0;
        }

        public Collection<V> b(@tb.a Object key) {
            Collection<V> collectionB;
            synchronized (this.f83035b) {
                collectionB = m().b(key);
            }
            return collectionB;
        }

        public Collection<V> c(@a9 K key, Iterable<? extends V> values) {
            Collection<V> collectionC;
            synchronized (this.f83035b) {
                collectionC = m().c(key, values);
            }
            return collectionC;
        }

        @Override // com.google.common.collect.j8
        public void clear() {
            synchronized (this.f83035b) {
                m().clear();
            }
        }

        @Override // com.google.common.collect.j8
        public boolean containsKey(@tb.a Object key) {
            boolean zContainsKey;
            synchronized (this.f83035b) {
                zContainsKey = m().containsKey(key);
            }
            return zContainsKey;
        }

        @Override // com.google.common.collect.j8
        public boolean containsValue(@tb.a Object value) {
            boolean zContainsValue;
            synchronized (this.f83035b) {
                zContainsValue = m().containsValue(value);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.j8, com.google.common.collect.v7
        public Map<K, Collection<V>> e() {
            Map<K, Collection<V>> map;
            synchronized (this.f83035b) {
                try {
                    if (this.f83022g == null) {
                        this.f83022g = new b((Object) m().e(), this.f83035b);
                    }
                    map = this.f83022g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        }

        @Override // com.google.common.collect.j8
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection;
            synchronized (this.f83035b) {
                try {
                    if (this.f83021f == null) {
                        this.f83021f = ma.A(m().entries(), this.f83035b);
                    }
                    collection = this.f83021f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.j8, com.google.common.collect.v7
        public boolean equals(@tb.a Object o10) {
            boolean zEquals;
            if (o10 == this) {
                return true;
            }
            synchronized (this.f83035b) {
                zEquals = m().equals(o10);
            }
            return zEquals;
        }

        /* JADX INFO: renamed from: get */
        public Collection<V> v(@a9 K key) {
            Collection<V> collectionA;
            synchronized (this.f83035b) {
                collectionA = ma.A(m().v(key), this.f83035b);
            }
            return collectionA;
        }

        @Override // com.google.common.collect.j8
        public int hashCode() {
            int iHashCode;
            synchronized (this.f83035b) {
                iHashCode = m().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.j8
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.f83035b) {
                zIsEmpty = m().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.j8
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f83019d == null) {
                        this.f83019d = ma.B(m().keySet(), this.f83035b);
                    }
                    set = this.f83019d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.p
        public j8<K, V> m() {
            return (j8) this.f83034a;
        }

        @Override // com.google.common.collect.j8
        public boolean put(@a9 K key, @a9 V value) {
            boolean zPut;
            synchronized (this.f83035b) {
                zPut = m().put(key, value);
            }
            return zPut;
        }

        @Override // com.google.common.collect.j8
        public boolean remove(@tb.a Object key, @tb.a Object value) {
            boolean zRemove;
            synchronized (this.f83035b) {
                zRemove = m().remove(key, value);
            }
            return zRemove;
        }

        @Override // com.google.common.collect.j8
        public int size() {
            int size;
            synchronized (this.f83035b) {
                size = m().size();
            }
            return size;
        }

        @Override // com.google.common.collect.j8
        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.f83035b) {
                try {
                    if (this.f83020e == null) {
                        this.f83020e = new f((Object) m().values(), this.f83035b);
                    }
                    collection = this.f83020e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.j8
        public p8<K> z() {
            p8<K> p8Var;
            synchronized (this.f83035b) {
                try {
                    if (this.f83023h == null) {
                        this.f83023h = ma.n(m().z(), this.f83035b);
                    }
                    p8Var = this.f83023h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return p8Var;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class m<E> extends f<E> implements p8<E> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f83024g = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        transient Set<E> f83025e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        transient Set<p8.a<E>> f83026f;

        m(p8<E> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // com.google.common.collect.p8
        public int F1(@a9 E e10, int n10) {
            int iF1;
            synchronized (this.f83035b) {
                iF1 = m().F1(e10, n10);
            }
            return iF1;
        }

        @Override // com.google.common.collect.p8
        public int P2(@a9 E element, int count) {
            int iP2;
            synchronized (this.f83035b) {
                iP2 = m().P2(element, count);
            }
            return iP2;
        }

        @Override // com.google.common.collect.p8
        public int P3(@tb.a Object o10, int n10) {
            int iP3;
            synchronized (this.f83035b) {
                iP3 = m().P3(o10, n10);
            }
            return iP3;
        }

        @Override // com.google.common.collect.p8
        public boolean U1(@a9 E element, int oldCount, int newCount) {
            boolean zU1;
            synchronized (this.f83035b) {
                zU1 = m().U1(element, oldCount, newCount);
            }
            return zU1;
        }

        @Override // com.google.common.collect.p8
        public Set<E> d() {
            Set<E> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f83025e == null) {
                        this.f83025e = ma.B(m().d(), this.f83035b);
                    }
                    set = this.f83025e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.p8
        public Set<p8.a<E>> entrySet() {
            Set<p8.a<E>> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f83026f == null) {
                        this.f83026f = ma.B(m().entrySet(), this.f83035b);
                    }
                    set = this.f83026f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Collection, com.google.common.collect.p8
        public boolean equals(@tb.a Object o10) {
            boolean zEquals;
            if (o10 == this) {
                return true;
            }
            synchronized (this.f83035b) {
                zEquals = m().equals(o10);
            }
            return zEquals;
        }

        @Override // java.util.Collection, com.google.common.collect.p8
        public int hashCode() {
            int iHashCode;
            synchronized (this.f83035b) {
                iHashCode = m().hashCode();
            }
            return iHashCode;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.f
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public p8<E> m() {
            return (p8) ((Collection) this.f83034a);
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object o10) {
            int iO4;
            synchronized (this.f83035b) {
                iO4 = m().o4(o10);
            }
            return iO4;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class p implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private static final long f83033c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f83034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f83035b;

        p(Object delegate, @tb.a Object mutex) {
            delegate.getClass();
            this.f83034a = delegate;
            this.f83035b = mutex == null ? this : mutex;
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void l(ObjectOutputStream stream) throws IOException {
            synchronized (this.f83035b) {
                stream.defaultWriteObject();
            }
        }

        /* JADX INFO: renamed from: j */
        Object m() {
            return this.f83034a;
        }

        public String toString() {
            String string;
            synchronized (this.f83035b) {
                string = this.f83034a.toString();
            }
            return string;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class q<E> extends f<E> implements Queue<E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f83036e = 0;

        q(Queue<E> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // java.util.Queue
        public E element() {
            E eElement;
            synchronized (this.f83035b) {
                eElement = m().element();
            }
            return eElement;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.f
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Queue<E> m() {
            return (Queue) ((Collection) this.f83034a);
        }

        @Override // java.util.Queue
        public boolean offer(E e10) {
            boolean zOffer;
            synchronized (this.f83035b) {
                zOffer = m().offer(e10);
            }
            return zOffer;
        }

        @Override // java.util.Queue
        @tb.a
        public E peek() {
            E ePeek;
            synchronized (this.f83035b) {
                ePeek = m().peek();
            }
            return ePeek;
        }

        @Override // java.util.Queue
        @tb.a
        public E poll() {
            E ePoll;
            synchronized (this.f83035b) {
                ePoll = m().poll();
            }
            return ePoll;
        }

        @Override // java.util.Queue
        public E remove() {
            E eRemove;
            synchronized (this.f83035b) {
                eRemove = m().remove();
            }
            return eRemove;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class r<E> extends i<E> implements RandomAccess {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f83037f = 0;

        r(List<E> list, @tb.a Object mutex) {
            super((Object) list, mutex);
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class s<E> extends f<E> implements Set<E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f83038e = 0;

        s(Set<E> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        public boolean equals(@tb.a Object o10) {
            boolean zEquals;
            if (o10 == this) {
                return true;
            }
            synchronized (this.f83035b) {
                zEquals = m().equals(o10);
            }
            return zEquals;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int iHashCode;
            synchronized (this.f83035b) {
                iHashCode = m().hashCode();
            }
            return iHashCode;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.f
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Set<E> m() {
            return (Set) ((Collection) this.f83034a);
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class t<K, V> extends l<K, V> implements x9<K, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f83039k = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @tb.a
        transient Set<Map.Entry<K, V>> f83040j;

        t(x9<K, V> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.l
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public x9<K, V> m() {
            return (x9) ((j8) this.f83034a);
        }

        @Override // com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        public Set<V> b(@tb.a Object key) {
            Set<V> setB;
            synchronized (this.f83035b) {
                setB = m().b(key);
            }
            return setB;
        }

        @Override // com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        public Set<V> c(K key, Iterable<? extends V> values) {
            Set<V> setC;
            synchronized (this.f83035b) {
                setC = m().c((Object) key, (Iterable) values);
            }
            return setC;
        }

        @Override // com.google.common.collect.ma.l, com.google.common.collect.j8
        public Set<Map.Entry<K, V>> entries() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.f83035b) {
                try {
                    if (this.f83040j == null) {
                        this.f83040j = new s((Object) m().entries(), this.f83035b);
                    }
                    set = this.f83040j;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public Set<V> v(K key) {
            s sVar;
            synchronized (this.f83035b) {
                sVar = new s((Object) m().v((Object) key), this.f83035b);
            }
            return sVar;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class u<K, V> extends k<K, V> implements SortedMap<K, V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f83041h = 0;

        u(SortedMap<K, V> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator;
            synchronized (this.f83035b) {
                comparator = m().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            K kFirstKey;
            synchronized (this.f83035b) {
                kFirstKey = m().firstKey();
            }
            return kFirstKey;
        }

        public SortedMap<K, V> headMap(K toKey) {
            u uVar;
            synchronized (this.f83035b) {
                uVar = new u((Object) m().headMap(toKey), this.f83035b);
            }
            return uVar;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            K kLastKey;
            synchronized (this.f83035b) {
                kLastKey = m().lastKey();
            }
            return kLastKey;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.k
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public SortedMap<K, V> m() {
            return (SortedMap) ((Map) this.f83034a);
        }

        public SortedMap<K, V> subMap(K fromKey, K toKey) {
            u uVar;
            synchronized (this.f83035b) {
                uVar = new u((Object) m().subMap(fromKey, toKey), this.f83035b);
            }
            return uVar;
        }

        public SortedMap<K, V> tailMap(K fromKey) {
            u uVar;
            synchronized (this.f83035b) {
                uVar = new u((Object) m().tailMap(fromKey), this.f83035b);
            }
            return uVar;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static class v<E> extends s<E> implements SortedSet<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f83042f = 0;

        v(SortedSet<E> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // java.util.SortedSet
        @tb.a
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator;
            synchronized (this.f83035b) {
                comparator = m().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedSet
        public E first() {
            E eFirst;
            synchronized (this.f83035b) {
                eFirst = m().first();
            }
            return eFirst;
        }

        public SortedSet<E> headSet(E toElement) {
            v vVar;
            synchronized (this.f83035b) {
                vVar = new v((Object) m().headSet(toElement), this.f83035b);
            }
            return vVar;
        }

        @Override // java.util.SortedSet
        public E last() {
            E eLast;
            synchronized (this.f83035b) {
                eLast = m().last();
            }
            return eLast;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ma.s
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public SortedSet<E> m() {
            return (SortedSet) super.m();
        }

        public SortedSet<E> subSet(E fromElement, E toElement) {
            v vVar;
            synchronized (this.f83035b) {
                vVar = new v((Object) m().subSet(fromElement, toElement), this.f83035b);
            }
            return vVar;
        }

        public SortedSet<E> tailSet(E fromElement) {
            v vVar;
            synchronized (this.f83035b) {
                vVar = new v((Object) m().tailSet(fromElement), this.f83035b);
            }
            return vVar;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class x<R, C, V> extends p implements na<R, C, V> {

        /* JADX INFO: compiled from: Synchronized.java */
        class a implements com.google.common.base.t<Map<C, V>, Map<C, V>> {
            a() {
            }

            @Override // com.google.common.base.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<C, V> apply(Map<C, V> t10) {
                return new k((Object) t10, x.this.f83035b);
            }
        }

        /* JADX INFO: compiled from: Synchronized.java */
        class b implements com.google.common.base.t<Map<R, V>, Map<R, V>> {
            b() {
            }

            @Override // com.google.common.base.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<R, V> apply(Map<R, V> t10) {
                return new k((Object) t10, x.this.f83035b);
            }
        }

        x(na<R, C, V> delegate, @tb.a Object mutex) {
            super(delegate, mutex);
        }

        @Override // com.google.common.collect.na
        public void A3(na<? extends R, ? extends C, ? extends V> table) {
            synchronized (this.f83035b) {
                ((na) this.f83034a).A3(table);
            }
        }

        @Override // com.google.common.collect.na
        public Map<C, V> I4(@a9 R rowKey) {
            k kVar;
            synchronized (this.f83035b) {
                kVar = new k((Object) ((na) this.f83034a).I4(rowKey), this.f83035b);
            }
            return kVar;
        }

        @Override // com.google.common.collect.na
        public Set<na.a<R, C, V>> U3() {
            s sVar;
            synchronized (this.f83035b) {
                sVar = new s((Object) ((na) this.f83034a).U3(), this.f83035b);
            }
            return sVar;
        }

        @Override // com.google.common.collect.na
        public void clear() {
            synchronized (this.f83035b) {
                ((na) this.f83034a).clear();
            }
        }

        @Override // com.google.common.collect.na
        public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
            boolean zContains;
            synchronized (this.f83035b) {
                zContains = ((na) this.f83034a).contains(rowKey, columnKey);
            }
            return zContains;
        }

        @Override // com.google.common.collect.na
        public boolean containsValue(@tb.a Object value) {
            boolean zContainsValue;
            synchronized (this.f83035b) {
                zContainsValue = ((na) this.f83034a).containsValue(value);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.na
        public boolean equals(@tb.a Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            synchronized (this.f83035b) {
                zEquals = ((na) this.f83034a).equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.na
        @tb.a
        public V get(@tb.a Object obj, @tb.a Object obj2) {
            V v10;
            synchronized (this.f83035b) {
                v10 = (V) ((na) this.f83034a).get(obj, obj2);
            }
            return v10;
        }

        @Override // com.google.common.collect.na
        public int hashCode() {
            int iHashCode;
            synchronized (this.f83035b) {
                iHashCode = ((na) this.f83034a).hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.na
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.f83035b) {
                zIsEmpty = ((na) this.f83034a).isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.ma.p
        /* JADX INFO: renamed from: j */
        Object m() {
            return (na) this.f83034a;
        }

        na<R, C, V> m() {
            return (na) this.f83034a;
        }

        @Override // com.google.common.collect.na
        public Map<C, Map<R, V>> m1() {
            k kVar;
            synchronized (this.f83035b) {
                kVar = new k((Object) new a8.i0(((na) this.f83034a).m1(), new a8.m(new b())), this.f83035b);
            }
            return kVar;
        }

        @Override // com.google.common.collect.na
        public Map<R, Map<C, V>> o() {
            k kVar;
            synchronized (this.f83035b) {
                kVar = new k((Object) new a8.i0(((na) this.f83034a).o(), new a8.m(new a())), this.f83035b);
            }
            return kVar;
        }

        @Override // com.google.common.collect.na
        @tb.a
        public V remove(@tb.a Object obj, @tb.a Object obj2) {
            V v10;
            synchronized (this.f83035b) {
                v10 = (V) ((na) this.f83034a).remove(obj, obj2);
            }
            return v10;
        }

        @Override // com.google.common.collect.na
        public int size() {
            int size;
            synchronized (this.f83035b) {
                size = ((na) this.f83034a).size();
            }
            return size;
        }

        @Override // com.google.common.collect.na
        public Set<R> t() {
            s sVar;
            synchronized (this.f83035b) {
                sVar = new s((Object) ((na) this.f83034a).t(), this.f83035b);
            }
            return sVar;
        }

        @Override // com.google.common.collect.na
        public Map<R, V> u1(@a9 C columnKey) {
            k kVar;
            synchronized (this.f83035b) {
                kVar = new k((Object) ((na) this.f83034a).u1(columnKey), this.f83035b);
            }
            return kVar;
        }

        @Override // com.google.common.collect.na
        public Set<C> u4() {
            s sVar;
            synchronized (this.f83035b) {
                sVar = new s((Object) ((na) this.f83034a).u4(), this.f83035b);
            }
            return sVar;
        }

        @Override // com.google.common.collect.na
        public boolean v0(@tb.a Object columnKey) {
            boolean zV0;
            synchronized (this.f83035b) {
                zV0 = ((na) this.f83034a).v0(columnKey);
            }
            return zV0;
        }

        @Override // com.google.common.collect.na
        public Collection<V> values() {
            f fVar;
            synchronized (this.f83035b) {
                fVar = new f((Object) ((na) this.f83034a).values(), this.f83035b);
            }
            return fVar;
        }

        @Override // com.google.common.collect.na
        public boolean w4(@tb.a Object rowKey) {
            boolean zW4;
            synchronized (this.f83035b) {
                zW4 = ((na) this.f83034a).w4(rowKey);
            }
            return zW4;
        }

        @Override // com.google.common.collect.na
        @tb.a
        public V y1(@a9 R r10, @a9 C c10, @a9 V v10) {
            V v11;
            synchronized (this.f83035b) {
                v11 = (V) ((na) this.f83034a).y1(r10, c10, v10);
            }
            return v11;
        }
    }

    private ma() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Collection<E> A(Collection<E> collection, @tb.a Object mutex) {
        return collection instanceof SortedSet ? new v(collection, mutex) : collection instanceof Set ? new s(collection, mutex) : collection instanceof List ? j((List) collection, mutex) : new f((Object) collection, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Set<E> B(Set<E> set, @tb.a Object mutex) {
        return set instanceof SortedSet ? new v(set, mutex) : new s((Object) set, mutex);
    }

    static SortedSet a(SortedSet sortedSet, Object obj) {
        return new v((Object) sortedSet, obj);
    }

    static Collection e(Collection collection, Object obj) {
        return new f((Object) collection, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> com.google.common.collect.w<K, V> g(com.google.common.collect.w<K, V> wVar, @tb.a Object obj) {
        return ((wVar instanceof e) || (wVar instanceof e6)) ? wVar : new e(wVar, obj, null);
    }

    private static <E> Collection<E> h(Collection<E> collection, @tb.a Object mutex) {
        return new f((Object) collection, mutex);
    }

    static <E> Deque<E> i(Deque<E> deque, @tb.a Object mutex) {
        return new g((Object) deque, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> List<E> j(List<E> list, @tb.a Object mutex) {
        return list instanceof RandomAccess ? new r((Object) list, mutex) : new i((Object) list, mutex);
    }

    static <K, V> v7<K, V> k(v7<K, V> multimap, @tb.a Object mutex) {
        return ((multimap instanceof j) || (multimap instanceof com.google.common.collect.v)) ? multimap : new j((Object) multimap, mutex);
    }

    @com.google.common.annotations.e
    static <K, V> Map<K, V> l(Map<K, V> map, @tb.a Object mutex) {
        return new k((Object) map, mutex);
    }

    static <K, V> j8<K, V> m(j8<K, V> multimap, @tb.a Object mutex) {
        return ((multimap instanceof l) || (multimap instanceof com.google.common.collect.v)) ? multimap : new l((Object) multimap, mutex);
    }

    static <E> p8<E> n(p8<E> multiset, @tb.a Object mutex) {
        return ((multiset instanceof m) || (multiset instanceof s6)) ? multiset : new m((Object) multiset, mutex);
    }

    @com.google.common.annotations.c
    static <K, V> NavigableMap<K, V> o(NavigableMap<K, V> navigableMap) {
        return new n((Object) navigableMap, (Object) null);
    }

    @com.google.common.annotations.c
    static <K, V> NavigableMap<K, V> p(NavigableMap<K, V> navigableMap, @tb.a Object mutex) {
        return new n((Object) navigableMap, mutex);
    }

    @com.google.common.annotations.c
    static <E> NavigableSet<E> q(NavigableSet<E> navigableSet) {
        return new o((Object) navigableSet, (Object) null);
    }

    @com.google.common.annotations.c
    static <E> NavigableSet<E> r(NavigableSet<E> navigableSet, @tb.a Object mutex) {
        return new o((Object) navigableSet, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.common.annotations.c
    @tb.a
    public static <K, V> Map.Entry<K, V> s(@tb.a Map.Entry<K, V> entry, @tb.a Object mutex) {
        if (entry == null) {
            return null;
        }
        return new h((Object) entry, mutex);
    }

    static <E> Queue<E> t(Queue<E> queue, @tb.a Object mutex) {
        return queue instanceof q ? queue : new q((Object) queue, mutex);
    }

    @com.google.common.annotations.e
    static <E> Set<E> u(Set<E> set, @tb.a Object mutex) {
        return new s((Object) set, mutex);
    }

    static <K, V> x9<K, V> v(x9<K, V> multimap, @tb.a Object mutex) {
        return ((multimap instanceof t) || (multimap instanceof com.google.common.collect.v)) ? multimap : new t((Object) multimap, mutex);
    }

    static <K, V> SortedMap<K, V> w(SortedMap<K, V> sortedMap, @tb.a Object mutex) {
        return new u((Object) sortedMap, mutex);
    }

    private static <E> SortedSet<E> x(SortedSet<E> set, @tb.a Object mutex) {
        return new v((Object) set, mutex);
    }

    static <K, V> ia<K, V> y(ia<K, V> multimap, @tb.a Object mutex) {
        return multimap instanceof w ? multimap : new w((Object) multimap, mutex);
    }

    static <R, C, V> na<R, C, V> z(na<R, C, V> table, @tb.a Object mutex) {
        return new x((Object) table, mutex);
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class w<K, V> extends t<K, V> implements ia<K, V> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f83043l = 0;

        w(ia<K, V> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // com.google.common.collect.ia
        @tb.a
        public Comparator<? super V> W0() {
            Comparator<? super V> comparatorW0;
            synchronized (this.f83035b) {
                comparatorW0 = ((ia) super.m()).W0();
            }
            return comparatorW0;
        }

        @Override // com.google.common.collect.ma.t, com.google.common.collect.ma.l, com.google.common.collect.ma.p
        /* JADX INFO: renamed from: j */
        Object m() {
            return (ia) super.m();
        }

        @Override // com.google.common.collect.ma.t, com.google.common.collect.ma.l
        j8 m() {
            return (ia) super.m();
        }

        @Override // com.google.common.collect.ma.t
        /* JADX INFO: renamed from: n */
        x9 m() {
            return (ia) super.m();
        }

        ia<K, V> q() {
            return (ia) super.m();
        }

        @Override // com.google.common.collect.ma.t, com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        public SortedSet<V> b(@tb.a Object key) {
            SortedSet<V> sortedSetB;
            synchronized (this.f83035b) {
                sortedSetB = ((ia) super.m()).b(key);
            }
            return sortedSetB;
        }

        @Override // com.google.common.collect.ma.t, com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        public SortedSet<V> c(K key, Iterable<? extends V> values) {
            SortedSet<V> sortedSetC;
            synchronized (this.f83035b) {
                sortedSetC = ((ia) super.m()).c((Object) key, (Iterable) values);
            }
            return sortedSetC;
        }

        @Override // com.google.common.collect.ma.t, com.google.common.collect.ma.l, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public SortedSet<V> v(K key) {
            v vVar;
            synchronized (this.f83035b) {
                vVar = new v((Object) ((ia) super.m()).v((Object) key), this.f83035b);
            }
            return vVar;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    static final class c<K, V> extends s<Map.Entry<K, Collection<V>>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f83000f = 0;

        /* JADX INFO: compiled from: Synchronized.java */
        class a extends db<Map.Entry<K, Collection<V>>, Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: com.google.common.collect.ma$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Synchronized.java */
            class C0880a extends g5<K, Collection<V>> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f83002a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f83003b;

                C0880a(final a this$1, final Map.Entry val$entry) {
                    this.f83002a = val$entry;
                    this.f83003b = this$1;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.g5, com.google.common.collect.l5
                public Map.Entry<K, Collection<V>> P4() {
                    return this.f83002a;
                }

                @Override // com.google.common.collect.g5, java.util.Map.Entry
                /* JADX INFO: renamed from: T4, reason: merged with bridge method [inline-methods] */
                public Collection<V> getValue() {
                    return ma.A((Collection) this.f83002a.getValue(), c.this.f83035b);
                }
            }

            a(Iterator backingIterator) {
                super(backingIterator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.db
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> a(final Map.Entry<K, Collection<V>> entry) {
                return new C0880a(this, entry);
            }
        }

        c(Set<Map.Entry<K, Collection<V>>> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            boolean zP;
            synchronized (this.f83035b) {
                zP = a8.p(m(), o10);
            }
            return zP;
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c10) {
            boolean zB;
            synchronized (this.f83035b) {
                zB = b3.b(m(), c10);
            }
            return zB;
        }

        @Override // com.google.common.collect.ma.s, java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object o10) {
            boolean zG;
            if (o10 == this) {
                return true;
            }
            synchronized (this.f83035b) {
                zG = y9.g(m(), o10);
            }
            return zG;
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Collection<V>>> iterator() {
            return new a(super.iterator());
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            boolean zK0;
            synchronized (this.f83035b) {
                zK0 = a8.k0(m(), o10);
            }
            return zK0;
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c10) {
            boolean zU;
            synchronized (this.f83035b) {
                zU = o7.U(m().iterator(), c10);
            }
            return zU;
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c10) {
            boolean zW;
            synchronized (this.f83035b) {
                zW = o7.W(m().iterator(), c10);
            }
            return zW;
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object[] objArrL;
            synchronized (this.f83035b) {
                objArrL = w8.l(m());
            }
            return objArrL;
        }

        @Override // com.google.common.collect.ma.f, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.f83035b) {
                tArr2 = (T[]) w8.m(m(), tArr);
            }
            return tArr2;
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.e
    static final class n<K, V> extends u<K, V> implements NavigableMap<K, V> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f83027l = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @tb.a
        transient NavigableSet<K> f83028i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @tb.a
        transient NavigableMap<K, V> f83029j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @tb.a
        transient NavigableSet<K> f83030k;

        n(NavigableMap<K, V> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> ceilingEntry(K key) {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).ceilingEntry(key), this.f83035b);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K ceilingKey(K k10) {
            K k11;
            synchronized (this.f83035b) {
                k11 = (K) ((NavigableMap) super.m()).ceilingKey(k10);
            }
            return k11;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            synchronized (this.f83035b) {
                try {
                    NavigableSet<K> navigableSet = this.f83028i;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    o oVar = new o((Object) ((NavigableMap) super.m()).descendingKeySet(), this.f83035b);
                    this.f83028i = oVar;
                    return oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            synchronized (this.f83035b) {
                try {
                    NavigableMap<K, V> navigableMap = this.f83029j;
                    if (navigableMap != null) {
                        return navigableMap;
                    }
                    n nVar = new n((Object) ((NavigableMap) super.m()).descendingMap(), this.f83035b);
                    this.f83029j = nVar;
                    return nVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> firstEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).firstEntry(), this.f83035b);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> floorEntry(K key) {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).floorEntry(key), this.f83035b);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K floorKey(K k10) {
            K k11;
            synchronized (this.f83035b) {
                k11 = (K) ((NavigableMap) super.m()).floorKey(k10);
            }
            return k11;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K toKey, boolean inclusive) {
            n nVar;
            synchronized (this.f83035b) {
                nVar = new n((Object) ((NavigableMap) super.m()).headMap(toKey, inclusive), this.f83035b);
            }
            return nVar;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> higherEntry(K key) {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).higherEntry(key), this.f83035b);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K higherKey(K k10) {
            K k11;
            synchronized (this.f83035b) {
                k11 = (K) ((NavigableMap) super.m()).higherKey(k10);
            }
            return k11;
        }

        @Override // com.google.common.collect.ma.u, com.google.common.collect.ma.k, com.google.common.collect.ma.p
        /* JADX INFO: renamed from: j */
        Object m() {
            return (NavigableMap) super.m();
        }

        @Override // com.google.common.collect.ma.k, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> lastEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).lastEntry(), this.f83035b);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> lowerEntry(K key) {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).lowerEntry(key), this.f83035b);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K lowerKey(K k10) {
            K k11;
            synchronized (this.f83035b) {
                k11 = (K) ((NavigableMap) super.m()).lowerKey(k10);
            }
            return k11;
        }

        @Override // com.google.common.collect.ma.u, com.google.common.collect.ma.k
        Map m() {
            return (NavigableMap) super.m();
        }

        @Override // com.google.common.collect.ma.u
        /* JADX INFO: renamed from: n */
        SortedMap m() {
            return (NavigableMap) super.m();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            synchronized (this.f83035b) {
                try {
                    NavigableSet<K> navigableSet = this.f83030k;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    o oVar = new o((Object) ((NavigableMap) super.m()).navigableKeySet(), this.f83035b);
                    this.f83030k = oVar;
                    return oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> pollFirstEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).pollFirstEntry(), this.f83035b);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> pollLastEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.f83035b) {
                entryS = ma.s(((NavigableMap) super.m()).pollLastEntry(), this.f83035b);
            }
            return entryS;
        }

        NavigableMap<K, V> q() {
            return (NavigableMap) super.m();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            n nVar;
            synchronized (this.f83035b) {
                nVar = new n((Object) ((NavigableMap) super.m()).subMap(fromKey, fromInclusive, toKey, toInclusive), this.f83035b);
            }
            return nVar;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
            n nVar;
            synchronized (this.f83035b) {
                nVar = new n((Object) ((NavigableMap) super.m()).tailMap(fromKey, inclusive), this.f83035b);
            }
            return nVar;
        }

        @Override // com.google.common.collect.ma.u, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K toKey) {
            return headMap(toKey, false);
        }

        @Override // com.google.common.collect.ma.u, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K fromKey, K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // com.google.common.collect.ma.u, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K fromKey) {
            return tailMap(fromKey, true);
        }
    }

    /* JADX INFO: compiled from: Synchronized.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.e
    static final class o<E> extends v<E> implements NavigableSet<E> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f83031h = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        transient NavigableSet<E> f83032g;

        o(NavigableSet<E> delegate, @tb.a Object mutex) {
            super((Object) delegate, mutex);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E ceiling(E e10) {
            E e11;
            synchronized (this.f83035b) {
                e11 = (E) ((NavigableSet) super.m()).ceiling(e10);
            }
            return e11;
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return ((NavigableSet) super.m()).descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            synchronized (this.f83035b) {
                try {
                    NavigableSet<E> navigableSet = this.f83032g;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    o oVar = new o((Object) ((NavigableSet) super.m()).descendingSet(), this.f83035b);
                    this.f83032g = oVar;
                    return oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E floor(E e10) {
            E e11;
            synchronized (this.f83035b) {
                e11 = (E) ((NavigableSet) super.m()).floor(e10);
            }
            return e11;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E toElement, boolean inclusive) {
            o oVar;
            synchronized (this.f83035b) {
                oVar = new o((Object) ((NavigableSet) super.m()).headSet(toElement, inclusive), this.f83035b);
            }
            return oVar;
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E higher(E e10) {
            E e11;
            synchronized (this.f83035b) {
                e11 = (E) ((NavigableSet) super.m()).higher(e10);
            }
            return e11;
        }

        @Override // com.google.common.collect.ma.v, com.google.common.collect.ma.s, com.google.common.collect.ma.f, com.google.common.collect.ma.p
        /* JADX INFO: renamed from: j */
        Object m() {
            return (NavigableSet) super.m();
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E lower(E e10) {
            E e11;
            synchronized (this.f83035b) {
                e11 = (E) ((NavigableSet) super.m()).lower(e10);
            }
            return e11;
        }

        @Override // com.google.common.collect.ma.v, com.google.common.collect.ma.s, com.google.common.collect.ma.f
        Collection m() {
            return (NavigableSet) super.m();
        }

        @Override // com.google.common.collect.ma.v, com.google.common.collect.ma.s
        /* JADX INFO: renamed from: n */
        Set m() {
            return (NavigableSet) super.m();
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollFirst() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((NavigableSet) super.m()).pollFirst();
            }
            return e10;
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollLast() {
            E e10;
            synchronized (this.f83035b) {
                e10 = (E) ((NavigableSet) super.m()).pollLast();
            }
            return e10;
        }

        @Override // com.google.common.collect.ma.v
        /* JADX INFO: renamed from: q */
        SortedSet m() {
            return (NavigableSet) super.m();
        }

        NavigableSet<E> s() {
            return (NavigableSet) super.m();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            o oVar;
            synchronized (this.f83035b) {
                oVar = new o((Object) ((NavigableSet) super.m()).subSet(fromElement, fromInclusive, toElement, toInclusive), this.f83035b);
            }
            return oVar;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            o oVar;
            synchronized (this.f83035b) {
                oVar = new o((Object) ((NavigableSet) super.m()).tailSet(fromElement, inclusive), this.f83035b);
            }
            return oVar;
        }

        @Override // com.google.common.collect.ma.v, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> headSet(E toElement) {
            return headSet(toElement, false);
        }

        @Override // com.google.common.collect.ma.v, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> subSet(E fromElement, E toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // com.google.common.collect.ma.v, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> tailSet(E fromElement) {
            return tailSet(fromElement, true);
        }
    }
}