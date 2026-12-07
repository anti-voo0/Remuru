package com.google.common.collect;

import com.google.common.collect.m8;
import com.google.common.collect.y9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: LinkedListMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public class u7<K, V> extends com.google.common.collect.h<K, V> implements v7<K, V>, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f83379k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.a
    private transient g<K, V> f83380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @tb.a
    private transient g<K, V> f83381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Map<K, f<K, V>> f83382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int f83383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f83384j;

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    class a extends AbstractSequentialList<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f83385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f83386b;

        a(final u7 this$0, final Object val$key) {
            this.f83385a = val$key;
            this.f83386b = this$0;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int index) {
            return new i(this.f83385a, index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            f fVar = (f) this.f83386b.f83382h.get(this.f83385a);
            if (fVar == null) {
                return 0;
            }
            return fVar.f83399c;
        }
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    class b extends AbstractSequentialList<Map.Entry<K, V>> {
        b() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Map.Entry<K, V>> listIterator(int index) {
            return new h(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return u7.this.f83383i;
        }
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    class c extends y9.k<K> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object key) {
            return u7.this.containsKey(key);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(u7.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            return !u7.this.b(o10).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return u7.this.f83382h.size();
        }
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    class d extends AbstractSequentialList<V> {

        /* JADX INFO: compiled from: LinkedListMultimap.java */
        class a extends eb<Map.Entry<K, V>, V> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f83390b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f83391c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(final d this$1, ListIterator backingIterator, final h val$nodeItr) {
                super((Iterator) backingIterator);
                this.f83390b = val$nodeItr;
                this.f83391c = this$1;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.db
            @a9
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public V a(Map.Entry<K, V> entry) {
                return entry.getValue();
            }

            @Override // com.google.common.collect.eb, java.util.ListIterator
            public void set(@a9 V value) {
                this.f83390b.f(value);
            }
        }

        d() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int index) {
            h hVar = new h(index);
            return new a(this, hVar, hVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return u7.this.f83383i;
        }
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    private static class f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f83397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f83398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f83399c;

        f(g<K, V> firstNode) {
            this.f83397a = firstNode;
            this.f83398b = firstNode;
            firstNode.f83405f = null;
            firstNode.f83404e = null;
            this.f83399c = 1;
        }
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    static final class g<K, V> extends com.google.common.collect.g<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final K f83400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @a9
        V f83401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        g<K, V> f83402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        g<K, V> f83403d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        g<K, V> f83404e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        g<K, V> f83405f;

        g(@a9 K key, @a9 V value) {
            this.f83400a = key;
            this.f83401b = value;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public K getKey() {
            return this.f83400a;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V getValue() {
            return this.f83401b;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V setValue(@a9 V newValue) {
            V v10 = this.f83401b;
            this.f83401b = newValue;
            return v10;
        }
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    private class h implements ListIterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        g<K, V> f83407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        g<K, V> f83408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        g<K, V> f83409d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f83410e;

        h(int index) {
            this.f83410e = u7.this.f83384j;
            int size = u7.this.size();
            com.google.common.base.j0.d0(index, size);
            if (index < size / 2) {
                this.f83407b = u7.this.f83380f;
                while (true) {
                    int i10 = index - 1;
                    if (index <= 0) {
                        break;
                    }
                    next();
                    index = i10;
                }
            } else {
                this.f83409d = u7.this.f83381g;
                this.f83406a = size;
                while (true) {
                    int i11 = index + 1;
                    if (index >= size) {
                        break;
                    }
                    previous();
                    index = i11;
                }
            }
            this.f83408c = null;
        }

        private void b() {
            if (u7.this.f83384j != this.f83410e) {
                throw new ConcurrentModificationException();
            }
        }

        public void a(Map.Entry<K, V> e10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Object e10) {
            a((Map.Entry) e10);
            throw null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @y5.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g<K, V> next() {
            b();
            g<K, V> gVar = this.f83407b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f83408c = gVar;
            this.f83409d = gVar;
            this.f83407b = gVar.f83402c;
            this.f83406a++;
            return gVar;
        }

        @Override // java.util.ListIterator
        @y5.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public g<K, V> previous() {
            b();
            g<K, V> gVar = this.f83409d;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f83408c = gVar;
            this.f83407b = gVar;
            this.f83409d = gVar.f83403d;
            this.f83406a--;
            return gVar;
        }

        public void e(Map.Entry<K, V> e10) {
            throw new UnsupportedOperationException();
        }

        void f(@a9 V value) {
            com.google.common.base.j0.g0(this.f83408c != null);
            this.f83408c.f83401b = value;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            b();
            return this.f83407b != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            b();
            return this.f83409d != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f83406a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f83406a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            com.google.common.base.j0.h0(this.f83408c != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.f83408c;
            if (gVar != this.f83407b) {
                this.f83409d = gVar.f83403d;
                this.f83406a--;
            } else {
                this.f83407b = gVar.f83402c;
            }
            u7.this.E(gVar);
            this.f83408c = null;
            this.f83410e = u7.this.f83384j;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Object e10) {
            e((Map.Entry) e10);
            throw null;
        }
    }

    private u7(int expectedKeys) {
        this.f83382h = c3.x(expectedKeys);
    }

    private List<V> B(@a9 K key) {
        return Collections.unmodifiableList(w7.s(new i(key)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void C(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.f83382h = f3.h0();
        int i10 = stream.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(@a9 K key) {
        o7.g(new i(key));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(g<K, V> node) {
        g<K, V> gVar = node.f83403d;
        if (gVar != null) {
            gVar.f83402c = node.f83402c;
        } else {
            this.f83380f = node.f83402c;
        }
        g<K, V> gVar2 = node.f83402c;
        if (gVar2 != null) {
            gVar2.f83403d = gVar;
        } else {
            this.f83381g = gVar;
        }
        if (node.f83405f == null && node.f83404e == null) {
            f<K, V> fVarRemove = this.f83382h.remove(node.f83400a);
            Objects.requireNonNull(fVarRemove);
            fVarRemove.f83399c = 0;
            this.f83384j++;
        } else {
            f<K, V> fVar = this.f83382h.get(node.f83400a);
            Objects.requireNonNull(fVar);
            fVar.f83399c--;
            g<K, V> gVar3 = node.f83405f;
            if (gVar3 == null) {
                g<K, V> gVar4 = node.f83404e;
                Objects.requireNonNull(gVar4);
                fVar.f83397a = gVar4;
            } else {
                gVar3.f83404e = node.f83404e;
            }
            g<K, V> gVar5 = node.f83404e;
            if (gVar5 == null) {
                g<K, V> gVar6 = node.f83405f;
                Objects.requireNonNull(gVar6);
                fVar.f83398b = gVar6;
            } else {
                gVar5.f83405f = node.f83405f;
            }
        }
        this.f83383i--;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void G(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @y5.a
    public g<K, V> t(@a9 K key, @a9 V value, @tb.a g<K, V> nextSibling) {
        g<K, V> gVar = new g<>(key, value);
        if (this.f83380f == null) {
            this.f83381g = gVar;
            this.f83380f = gVar;
            this.f83382h.put(key, new f<>(gVar));
            this.f83384j++;
        } else if (nextSibling == null) {
            g<K, V> gVar2 = this.f83381g;
            Objects.requireNonNull(gVar2);
            gVar2.f83402c = gVar;
            gVar.f83403d = this.f83381g;
            this.f83381g = gVar;
            f<K, V> fVar = this.f83382h.get(key);
            if (fVar == null) {
                this.f83382h.put(key, new f<>(gVar));
                this.f83384j++;
            } else {
                fVar.f83399c++;
                g<K, V> gVar3 = fVar.f83398b;
                gVar3.f83404e = gVar;
                gVar.f83405f = gVar3;
                fVar.f83398b = gVar;
            }
        } else {
            f<K, V> fVar2 = this.f83382h.get(key);
            Objects.requireNonNull(fVar2);
            fVar2.f83399c++;
            gVar.f83403d = nextSibling.f83403d;
            gVar.f83405f = nextSibling.f83405f;
            gVar.f83402c = nextSibling;
            gVar.f83404e = nextSibling;
            g<K, V> gVar4 = nextSibling.f83405f;
            if (gVar4 == null) {
                fVar2.f83397a = gVar;
            } else {
                gVar4.f83404e = gVar;
            }
            g<K, V> gVar5 = nextSibling.f83403d;
            if (gVar5 == null) {
                this.f83380f = gVar;
            } else {
                gVar5.f83402c = gVar;
            }
            nextSibling.f83403d = gVar;
            nextSibling.f83405f = gVar;
        }
        this.f83383i++;
        return gVar;
    }

    public static <K, V> u7<K, V> u() {
        return new u7<>();
    }

    public static <K, V> u7<K, V> v(int expectedKeys) {
        return new u7<>(expectedKeys);
    }

    public static <K, V> u7<K, V> w(j8<? extends K, ? extends V> multimap) {
        return new u7<>(multimap);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public List<V> values() {
        return (List) super.values();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean F4(@tb.a Object key, @tb.a Object value) {
        return super.F4(key, value);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean G3(@a9 Object key, Iterable values) {
        return super.G3(key, values);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean S0(j8 multimap) {
        return super.S0(multimap);
    }

    @Override // com.google.common.collect.h
    Map<K, Collection<V>> a() {
        return new m8.a(this);
    }

    @Override // com.google.common.collect.j8
    public void clear() {
        this.f83380f = null;
        this.f83381g = null;
        this.f83382h.clear();
        this.f83383i = 0;
        this.f83384j++;
    }

    @Override // com.google.common.collect.j8
    public boolean containsKey(@tb.a Object key) {
        return this.f83382h.containsKey(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public boolean containsValue(@tb.a Object value) {
        return values().contains(value);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public /* bridge */ /* synthetic */ Map e() {
        return super.e();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    @Override // com.google.common.collect.h
    Set<K> f() {
        return new c();
    }

    @Override // com.google.common.collect.h
    p8<K> g() {
        return new m8.g(this);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public boolean isEmpty() {
        return this.f83380f == null;
    }

    @Override // com.google.common.collect.h
    Iterator<Map.Entry<K, V>> j() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public boolean put(@a9 K key, @a9 V value) {
        t(key, value, null);
        return true;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean remove(@tb.a Object key, @tb.a Object value) {
        return super.remove(key, value);
    }

    @Override // com.google.common.collect.j8
    public int size() {
        return this.f83383i;
    }

    @Override // com.google.common.collect.h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public List<Map.Entry<K, V>> d() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public List<V> h() {
        return new d();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ p8 z() {
        return super.z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public List<V> b(@tb.a Object key) {
        List<V> listB = B(key);
        D(key);
        return listB;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public List<V> c(@a9 K key, Iterable<? extends V> values) {
        List<V> listB = B(key);
        i iVar = new i(key);
        Iterator<? extends V> it = values.iterator();
        while (iVar.hasNext() && it.hasNext()) {
            iVar.next();
            iVar.set(it.next());
        }
        while (iVar.hasNext()) {
            iVar.next();
            iVar.remove();
        }
        while (it.hasNext()) {
            iVar.add(it.next());
        }
        return listB;
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public List<V> v(@a9 final K key) {
        return new a(this, key);
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    private class e implements Iterator<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<K> f83392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        g<K, V> f83393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        g<K, V> f83394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f83395d;

        private e() {
            this.f83392a = y9.y(u7.this.keySet().size());
            this.f83393b = u7.this.f83380f;
            this.f83395d = u7.this.f83384j;
        }

        private void a() {
            if (u7.this.f83384j != this.f83395d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f83393b != null;
        }

        @Override // java.util.Iterator
        @a9
        public K next() {
            g<K, V> gVar;
            a();
            g<K, V> gVar2 = this.f83393b;
            if (gVar2 == null) {
                throw new NoSuchElementException();
            }
            this.f83394c = gVar2;
            this.f83392a.add(gVar2.f83400a);
            do {
                gVar = this.f83393b.f83402c;
                this.f83393b = gVar;
                if (gVar == null) {
                    break;
                }
            } while (!this.f83392a.add(gVar.f83400a));
            return this.f83394c.f83400a;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            com.google.common.base.j0.h0(this.f83394c != null, "no calls to next() since the last call to remove()");
            u7.this.D(this.f83394c.f83400a);
            this.f83394c = null;
            this.f83395d = u7.this.f83384j;
        }

        /* synthetic */ e(u7 u7Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: LinkedListMultimap.java */
    private class i implements ListIterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final K f83412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f83413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        g<K, V> f83414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        g<K, V> f83415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        g<K, V> f83416e;

        i(@a9 K key) {
            this.f83412a = key;
            f fVar = (f) u7.this.f83382h.get(key);
            this.f83414c = fVar == null ? null : fVar.f83397a;
        }

        @Override // java.util.ListIterator
        public void add(@a9 V value) {
            this.f83416e = u7.this.t(this.f83412a, value, this.f83414c);
            this.f83413b++;
            this.f83415d = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f83414c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f83416e != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @a9
        @y5.a
        public V next() {
            g<K, V> gVar = this.f83414c;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f83415d = gVar;
            this.f83416e = gVar;
            this.f83414c = gVar.f83404e;
            this.f83413b++;
            return gVar.f83401b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f83413b;
        }

        @Override // java.util.ListIterator
        @a9
        @y5.a
        public V previous() {
            g<K, V> gVar = this.f83416e;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f83415d = gVar;
            this.f83414c = gVar;
            this.f83416e = gVar.f83405f;
            this.f83413b--;
            return gVar.f83401b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f83413b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            com.google.common.base.j0.h0(this.f83415d != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.f83415d;
            if (gVar != this.f83414c) {
                this.f83416e = gVar.f83405f;
                this.f83413b--;
            } else {
                this.f83414c = gVar.f83404e;
            }
            u7.this.E(gVar);
            this.f83415d = null;
        }

        @Override // java.util.ListIterator
        public void set(@a9 V value) {
            com.google.common.base.j0.g0(this.f83415d != null);
            this.f83415d.f83401b = value;
        }

        public i(@a9 K key, int index) {
            f fVar = (f) u7.this.f83382h.get(key);
            int i10 = fVar == null ? 0 : fVar.f83399c;
            com.google.common.base.j0.d0(index, i10);
            if (index >= i10 / 2) {
                this.f83416e = fVar == null ? null : fVar.f83398b;
                this.f83413b = i10;
                while (true) {
                    int i11 = index + 1;
                    if (index >= i10) {
                        break;
                    }
                    previous();
                    index = i11;
                }
            } else {
                this.f83414c = fVar == null ? null : fVar.f83397a;
                while (true) {
                    int i12 = index - 1;
                    if (index <= 0) {
                        break;
                    }
                    next();
                    index = i12;
                }
            }
            this.f83412a = key;
            this.f83415d = null;
        }
    }

    u7() {
        this(12);
    }

    private u7(j8<? extends K, ? extends V> multimap) {
        this(multimap.keySet().size());
        S0(multimap);
    }
}