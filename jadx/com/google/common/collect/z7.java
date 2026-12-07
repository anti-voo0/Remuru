package com.google.common.collect;

import com.google.common.collect.y7;
import com.google.common.collect.z7.j;
import com.google.common.collect.z7.n;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: MapMakerInternalMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
class z7<K, V, E extends j<K, V, E>, S extends n<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f83659j = 1073741824;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f83660k = 65536;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f83661l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f83662m = 63;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f83663n = 16;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final g0<Object, Object, f> f83664o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f83665p = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f83666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f83667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient n<K, V, E, S>[] f83668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f83669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.google.common.base.m<Object> f83670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient k<K, V, E, S> f83671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @z5.b
    @tb.a
    transient Set<K> f83672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @z5.b
    @tb.a
    transient Collection<V> f83673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z5.b
    @tb.a
    transient Set<Map.Entry<K, V>> f83674i;

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    class a implements g0<Object, Object, f> {
        a() {
        }

        @Override // com.google.common.collect.z7.g0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g0<Object, Object, f> a(ReferenceQueue<Object> queue, f entry) {
            return this;
        }

        @Override // com.google.common.collect.z7.g0
        @tb.a
        public /* bridge */ /* synthetic */ j c() {
            return null;
        }

        @Override // com.google.common.collect.z7.g0
        public void clear() {
        }

        @tb.a
        public f d() {
            return null;
        }

        @Override // com.google.common.collect.z7.g0
        @tb.a
        public Object get() {
            return null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class a0<K> extends n<K, y7.a, z<K>, a0<K>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<K> f83675g;

        a0(z7<K, y7.a, z<K>, a0<K>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.f83675g = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.z7.n
        n Q() {
            return this;
        }

        public z<K> X(j<K, y7.a, ?> entry) {
            return (z) entry;
        }

        a0<K> Y() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        public j a(j entry) {
            return (z) entry;
        }

        @Override // com.google.common.collect.z7.n
        ReferenceQueue<K> o() {
            return this.f83675g;
        }

        @Override // com.google.common.collect.z7.n
        void w() {
            c(this.f83675g);
        }

        @Override // com.google.common.collect.z7.n
        void x() {
            i(this.f83675g);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class b<K, V> extends v4<K, V> implements Serializable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f83676g = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p f83677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p f83678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.m<Object> f83679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.google.common.base.m<Object> f83680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f83681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        transient ConcurrentMap<K, V> f83682f;

        b(p keyStrength, p valueStrength, com.google.common.base.m<Object> keyEquivalence, com.google.common.base.m<Object> valueEquivalence, int concurrencyLevel, ConcurrentMap<K, V> delegate) {
            this.f83677a = keyStrength;
            this.f83678b = valueStrength;
            this.f83679c = keyEquivalence;
            this.f83680d = valueEquivalence;
            this.f83681e = concurrencyLevel;
            this.f83682f = delegate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.v4, com.google.common.collect.f5
        /* JADX INFO: renamed from: Z4, reason: merged with bridge method [inline-methods] */
        public ConcurrentMap<K, V> P4() {
            return this.f83682f;
        }

        @com.google.common.annotations.d
        void a5(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.f83682f.put((K) object, (V) objectInputStream.readObject());
            }
        }

        @com.google.common.annotations.d
        y7 b5(ObjectInputStream in) throws IOException {
            int i10 = in.readInt();
            y7 y7Var = new y7();
            y7Var.g(i10);
            y7Var.j(this.f83677a);
            y7Var.k(this.f83678b);
            y7Var.h(this.f83679c);
            y7Var.a(this.f83681e);
            return y7Var;
        }

        void c5(ObjectOutputStream out) throws IOException {
            out.writeInt(this.f83682f.size());
            for (Map.Entry<K, V> entry : this.f83682f.entrySet()) {
                out.writeObject(entry.getKey());
                out.writeObject(entry.getValue());
            }
            out.writeObject(null);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class b0<K, V> extends d<K, V, b0<K, V>> implements w<K, V, b0<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        private volatile V f83683b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements k<K, V, b0<K, V>, c0<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f83684a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f83684a;
            }

            @Override // com.google.common.collect.z7.k
            public n a(z7 map, int initialCapacity) {
                return new c0(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            public void b(n segment, j entry, Object value) {
                ((b0) entry).f83683b = value;
            }

            @Override // com.google.common.collect.z7.k
            public p c() {
                return p.WEAK;
            }

            @Override // com.google.common.collect.z7.k
            public p e() {
                return p.STRONG;
            }

            @Override // com.google.common.collect.z7.k
            @tb.a
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public b0<K, V> d(c0<K, V> segment, b0<K, V> entry, @tb.a b0<K, V> newNext) {
                K k10 = entry.get();
                if (k10 == null) {
                    return null;
                }
                b0<K, V> b0VarF = f(segment, k10, entry.f83689a, newNext);
                ((b0) b0VarF).f83683b = ((b0) entry).f83683b;
                return b0VarF;
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public b0<K, V> f(c0<K, V> segment, K key, int hash, @tb.a b0<K, V> next) {
                return next == null ? new b0<>(((c0) segment).f83688g, key, hash, null) : new b(((c0) segment).f83688g, key, hash, next, null);
            }

            public c0<K, V> j(z7<K, V, b0<K, V>, c0<K, V>> map, int initialCapacity) {
                return new c0<>(map, initialCapacity);
            }

            public void k(c0<K, V> segment, b0<K, V> entry, V value) {
                ((b0) entry).f83683b = value;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends b0<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final b0<K, V> f83685c;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i10, b0 b0Var, a aVar) {
                this(referenceQueue, obj, i10, b0Var);
            }

            @Override // com.google.common.collect.z7.d, com.google.common.collect.z7.j
            public j F() {
                return this.f83685c;
            }

            public b0<K, V> c() {
                return this.f83685c;
            }

            private b(ReferenceQueue<K> queue, K key, int hash, b0<K, V> next) {
                super(queue, key, hash, null);
                this.f83685c = next;
            }
        }

        /* synthetic */ b0(ReferenceQueue referenceQueue, Object obj, int i10, a aVar) {
            this(referenceQueue, obj, i10);
        }

        @Override // com.google.common.collect.z7.j
        @tb.a
        public final V getValue() {
            return this.f83683b;
        }

        private b0(ReferenceQueue<K> queue, K key, int hash) {
            super(queue, key, hash);
            this.f83683b = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class c<K, V, E extends j<K, V, E>> implements j<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f83686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83687b;

        c(K key, int hash) {
            this.f83686a = key;
            this.f83687b = hash;
        }

        @Override // com.google.common.collect.z7.j
        @tb.a
        public E F() {
            return null;
        }

        @Override // com.google.common.collect.z7.j
        public final int G() {
            return this.f83687b;
        }

        @Override // com.google.common.collect.z7.j
        public final K getKey() {
            return this.f83686a;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class c0<K, V> extends n<K, V, b0<K, V>, c0<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<K> f83688g;

        c0(z7<K, V, b0<K, V>, c0<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.f83688g = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.z7.n
        n Q() {
            return this;
        }

        public b0<K, V> X(j<K, V, ?> entry) {
            return (b0) entry;
        }

        c0<K, V> Y() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        public j a(j entry) {
            return (b0) entry;
        }

        @Override // com.google.common.collect.z7.n
        ReferenceQueue<K> o() {
            return this.f83688g;
        }

        @Override // com.google.common.collect.z7.n
        void w() {
            c(this.f83688g);
        }

        @Override // com.google.common.collect.z7.n
        void x() {
            i(this.f83688g);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class d<K, V, E extends j<K, V, E>> extends WeakReference<K> implements j<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f83689a;

        d(ReferenceQueue<K> queue, K key, int hash) {
            super(key, queue);
            this.f83689a = hash;
        }

        @tb.a
        public E F() {
            return null;
        }

        @Override // com.google.common.collect.z7.j
        public final int G() {
            return this.f83689a;
        }

        @Override // com.google.common.collect.z7.j
        public final K getKey() {
            return get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class d0<K, V> extends d<K, V, d0<K, V>> implements f0<K, V, d0<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile g0<K, V, d0<K, V>> f83690b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements k<K, V, d0<K, V>, e0<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f83691a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f83691a;
            }

            @Override // com.google.common.collect.z7.k
            public n a(z7 map, int initialCapacity) {
                return new e0(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            public p c() {
                return p.WEAK;
            }

            @Override // com.google.common.collect.z7.k
            public p e() {
                return p.WEAK;
            }

            @Override // com.google.common.collect.z7.k
            @tb.a
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public d0<K, V> d(e0<K, V> segment, d0<K, V> entry, @tb.a d0<K, V> newNext) {
                K k10 = entry.get();
                if (k10 == null || n.v(entry)) {
                    return null;
                }
                d0<K, V> d0VarF = f(segment, k10, entry.f83689a, newNext);
                ((d0) d0VarF).f83690b = ((d0) entry).f83690b.a(((e0) segment).f83695h, d0VarF);
                return d0VarF;
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public d0<K, V> f(e0<K, V> segment, K key, int hash, @tb.a d0<K, V> next) {
                return next == null ? new d0<>(((e0) segment).f83694g, key, hash) : new b(((e0) segment).f83694g, key, hash, next);
            }

            public e0<K, V> j(z7<K, V, d0<K, V>, e0<K, V>> map, int initialCapacity) {
                return new e0<>(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void b(e0<K, V> segment, d0<K, V> entry, V value) {
                g0 g0Var = ((d0) entry).f83690b;
                ((d0) entry).f83690b = new h0(((e0) segment).f83695h, value, entry);
                g0Var.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends d0<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final d0<K, V> f83692c;

            b(ReferenceQueue<K> queue, K key, int hash, d0<K, V> next) {
                super(queue, key, hash);
                this.f83692c = next;
            }

            @Override // com.google.common.collect.z7.d, com.google.common.collect.z7.j
            public j F() {
                return this.f83692c;
            }

            public d0<K, V> c() {
                return this.f83692c;
            }
        }

        d0(ReferenceQueue<K> queue, K key, int hash) {
            super(queue, key, hash);
            this.f83690b = z7.q();
        }

        @Override // com.google.common.collect.z7.f0
        public final g0<K, V, d0<K, V>> H() {
            return this.f83690b;
        }

        @Override // com.google.common.collect.z7.j
        public final V getValue() {
            return this.f83690b.get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<z7<?, ?, ?, ?>> f83693a;

        public e(z7<?, ?, ?, ?> map) {
            this.f83693a = new WeakReference<>(map);
        }

        @Override // java.lang.Runnable
        public void run() {
            z7<?, ?, ?, ?> z7Var = this.f83693a.get();
            if (z7Var == null) {
                throw new CancellationException();
            }
            for (n<?, ?, E, S> nVar : z7Var.f83668c) {
                nVar.O();
            }
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class e0<K, V> extends n<K, V, d0<K, V>, e0<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<K> f83694g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ReferenceQueue<V> f83695h;

        e0(z7<K, V, d0<K, V>, e0<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.f83694g = new ReferenceQueue<>();
            this.f83695h = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.z7.n
        public g0<K, V, d0<K, V>> A(j<K, V, ?> e10, V value) {
            return new h0(this.f83695h, value, (d0) e10);
        }

        @Override // com.google.common.collect.z7.n
        n Q() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        public void U(j<K, V, ?> e10, g0<K, V, ? extends j<K, V, ?>> valueReference) {
            d0 d0Var = (d0) e10;
            g0 g0Var = d0Var.f83690b;
            d0Var.f83690b = valueReference;
            g0Var.clear();
        }

        @tb.a
        public d0<K, V> Y(@tb.a j<K, V, ?> entry) {
            return (d0) entry;
        }

        e0<K, V> Z() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        @tb.a
        public j a(@tb.a j entry) {
            return (d0) entry;
        }

        @Override // com.google.common.collect.z7.n
        ReferenceQueue<K> o() {
            return this.f83694g;
        }

        @Override // com.google.common.collect.z7.n
        ReferenceQueue<V> s() {
            return this.f83695h;
        }

        @Override // com.google.common.collect.z7.n
        public g0<K, V, d0<K, V>> t(j<K, V, ?> e10) {
            return ((d0) e10).H();
        }

        @Override // com.google.common.collect.z7.n
        void w() {
            c(this.f83694g);
        }

        @Override // com.google.common.collect.z7.n
        void x() {
            i(this.f83694g);
            j(this.f83695h);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class f implements j<Object, Object, f> {
        private f() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.z7.j
        public j F() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.z7.j
        public int G() {
            throw new AssertionError();
        }

        public f a() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.z7.j
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.z7.j
        public Object getValue() {
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface f0<K, V, E extends j<K, V, E>> extends j<K, V, E> {
        g0<K, V, E> H();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class g extends z7<K, V, E, S>.i<Map.Entry<K, V>> {
        g() {
            super();
        }

        public Map.Entry<K, V> f() {
            return c();
        }

        @Override // com.google.common.collect.z7.i, java.util.Iterator
        public Object next() {
            return c();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface g0<K, V, E extends j<K, V, E>> {
        g0<K, V, E> a(ReferenceQueue<V> queue, E entry);

        E c();

        void clear();

        @tb.a
        V get();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class h extends AbstractSet<Map.Entry<K, V>> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            z7.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o10) {
            Map.Entry entry;
            Object key;
            Object obj;
            return (o10 instanceof Map.Entry) && (key = (entry = (Map.Entry) o10).getKey()) != null && (obj = z7.this.get(key)) != null && z7.this.r().d(entry.getValue(), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return z7.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o10) {
            Map.Entry entry;
            Object key;
            return (o10 instanceof Map.Entry) && (key = (entry = (Map.Entry) o10).getKey()) != null && z7.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z7.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class h0<K, V, E extends j<K, V, E>> extends WeakReference<V> implements g0<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final E f83698a;

        h0(ReferenceQueue<V> queue, V referent, E entry) {
            super(referent, queue);
            this.f83698a = entry;
        }

        @Override // com.google.common.collect.z7.g0
        public g0<K, V, E> a(ReferenceQueue<V> queue, E entry) {
            return new h0(queue, get(), entry);
        }

        @Override // com.google.common.collect.z7.g0
        public E c() {
            return this.f83698a;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    abstract class i<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f83700b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        n<K, V, E, S> f83701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        AtomicReferenceArray<E> f83702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        E f83703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        z7<K, V, E, S>.i0 f83704f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        z7<K, V, E, S>.i0 f83705g;

        i() {
            this.f83699a = z7.this.f83668c.length - 1;
            a();
        }

        final void a() {
            this.f83704f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i10 = this.f83699a;
                if (i10 < 0) {
                    return;
                }
                n<K, V, E, S>[] nVarArr = z7.this.f83668c;
                this.f83699a = i10 - 1;
                n<K, V, E, S> nVar = nVarArr[i10];
                this.f83701c = nVar;
                if (nVar.f83713b != 0) {
                    this.f83702d = this.f83701c.f83716e;
                    this.f83700b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(E entry) {
            try {
                Object key = entry.getKey();
                Object objG = z7.this.g(entry);
                if (objG == null) {
                    this.f83701c.B();
                    return false;
                }
                this.f83704f = new i0(key, objG);
                this.f83701c.B();
                return true;
            } catch (Throwable th) {
                this.f83701c.B();
                throw th;
            }
        }

        z7<K, V, E, S>.i0 c() {
            z7<K, V, E, S>.i0 i0Var = this.f83704f;
            if (i0Var == null) {
                throw new NoSuchElementException();
            }
            this.f83705g = i0Var;
            a();
            return this.f83705g;
        }

        boolean d() {
            E e10 = this.f83703e;
            if (e10 == null) {
                return false;
            }
            while (true) {
                this.f83703e = (E) e10.F();
                E e11 = this.f83703e;
                if (e11 == null) {
                    return false;
                }
                if (b(e11)) {
                    return true;
                }
                e10 = this.f83703e;
            }
        }

        boolean e() {
            while (true) {
                int i10 = this.f83700b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f83702d;
                this.f83700b = i10 - 1;
                E e10 = atomicReferenceArray.get(i10);
                this.f83703e = e10;
                if (e10 != null && (b(e10) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83704f != null;
        }

        @Override // java.util.Iterator
        public abstract T next();

        @Override // java.util.Iterator
        public void remove() {
            a3.e(this.f83705g != null);
            z7.this.remove(this.f83705g.f83707a);
            this.f83705g = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class i0 extends com.google.common.collect.g<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f83707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        V f83708b;

        i0(K key, V value) {
            this.f83707a = key;
            this.f83708b = value;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        public boolean equals(@tb.a Object object) {
            if (object instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) object;
                if (this.f83707a.equals(entry.getKey()) && this.f83708b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        public K getKey() {
            return this.f83707a;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        public V getValue() {
            return this.f83708b;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        public int hashCode() {
            return this.f83707a.hashCode() ^ this.f83708b.hashCode();
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = (V) z7.this.put(this.f83707a, v10);
            this.f83708b = v10;
            return v11;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface j<K, V, E extends j<K, V, E>> {
        E F();

        int G();

        K getKey();

        V getValue();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface k<K, V, E extends j<K, V, E>, S extends n<K, V, E, S>> {
        S a(z7<K, V, E, S> map, int initialCapacity);

        void b(S segment, E entry, V value);

        p c();

        E d(S segment, E entry, @tb.a E newNext);

        p e();

        E f(S segment, K key, int hash, @tb.a E next);
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class l extends z7<K, V, E, S>.i<K> {
        l() {
            super();
        }

        @Override // com.google.common.collect.z7.i, java.util.Iterator
        public K next() {
            return c().f83707a;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class m extends AbstractSet<K> {
        m() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            z7.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o10) {
            return z7.this.containsKey(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return z7.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o10) {
            return z7.this.remove(o10) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z7.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class n<K, V, E extends j<K, V, E>, S extends n<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final z7<K, V, E, S> f83712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile int f83713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f83714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f83715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        volatile AtomicReferenceArray<E> f83716e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicInteger f83717f = new AtomicInteger();

        n(z7<K, V, E, S> map, int initialCapacity) {
            this.f83712a = map;
            u(y(initialCapacity));
        }

        static <K, V, E extends j<K, V, E>> boolean v(E entry) {
            return entry.getValue() == null;
        }

        g0<K, V, E> A(j<K, V, ?> entry, V value) {
            throw new AssertionError();
        }

        void B() {
            if ((this.f83717f.incrementAndGet() & 63) == 0) {
                O();
            }
        }

        @z5.a("this")
        void C() {
            P();
        }

        @tb.a
        V D(K k10, int i10, V v10, boolean z10) {
            lock();
            try {
                C();
                int i11 = this.f83713b + 1;
                if (i11 > this.f83715d) {
                    k();
                    i11 = this.f83713b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (j jVarF = e10; jVarF != null; jVarF = jVarF.F()) {
                    Object key = jVarF.getKey();
                    if (jVarF.G() == i10 && key != null && this.f83712a.f83670e.d(k10, key)) {
                        V v11 = (V) jVarF.getValue();
                        if (v11 == null) {
                            this.f83714c++;
                            S(jVarF, v10);
                            this.f83713b = this.f83713b;
                            unlock();
                            return null;
                        }
                        if (z10) {
                            unlock();
                            return v11;
                        }
                        this.f83714c++;
                        S(jVarF, v10);
                        unlock();
                        return v11;
                    }
                }
                this.f83714c++;
                j jVarF2 = this.f83712a.f83671f.f(Q(), k10, i10, e10);
                S(jVarF2, v10);
                atomicReferenceArray.set(length, (E) jVarF2);
                this.f83713b = i11;
                unlock();
                return null;
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }

        @y5.a
        boolean E(E e10, int i10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = i10 & (atomicReferenceArray.length() - 1);
                E e11 = atomicReferenceArray.get(length);
                for (j jVarF = e11; jVarF != null; jVarF = jVarF.F()) {
                    if (jVarF == e10) {
                        this.f83714c++;
                        j jVarJ = J(e11, jVarF);
                        int i11 = this.f83713b - 1;
                        atomicReferenceArray.set(length, (E) jVarJ);
                        this.f83713b = i11;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        @y5.a
        boolean F(K k10, int i10, g0<K, V, E> g0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (j jVarF = e10; jVarF != null; jVarF = jVarF.F()) {
                    Object key = jVarF.getKey();
                    if (jVarF.G() == i10 && key != null && this.f83712a.f83670e.d(k10, key)) {
                        if (((f0) jVarF).H() != g0Var) {
                            return false;
                        }
                        this.f83714c++;
                        j jVarJ = J(e10, jVarF);
                        int i11 = this.f83713b - 1;
                        atomicReferenceArray.set(length, (E) jVarJ);
                        this.f83713b = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        @tb.a
        @y5.a
        V G(Object obj, int i10) {
            lock();
            try {
                C();
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (j jVarF = e10; jVarF != null; jVarF = jVarF.F()) {
                    Object key = jVarF.getKey();
                    if (jVarF.G() == i10 && key != null && this.f83712a.f83670e.d(obj, key)) {
                        V v10 = (V) jVarF.getValue();
                        if (v10 == null && jVarF.getValue() != null) {
                            return null;
                        }
                        this.f83714c++;
                        j jVarJ = J(e10, jVarF);
                        int i11 = this.f83713b - 1;
                        atomicReferenceArray.set(length, (E) jVarJ);
                        this.f83713b = i11;
                        return v10;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.f83712a.r().d(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r4.getValue() != null) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r8.f83714c++;
            r9 = J(r3, r4);
            r10 = r8.f83713b - 1;
            r0.set(r1, (E) r9);
            r8.f83713b = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        boolean H(Object obj, int i10, Object obj2) {
            lock();
            try {
                C();
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                j jVarF = e10;
                while (true) {
                    boolean z10 = false;
                    if (jVarF == null) {
                        return false;
                    }
                    Object key = jVarF.getKey();
                    if (jVarF.G() == i10 && key != null && this.f83712a.f83670e.d(obj, key)) {
                        break;
                    }
                    jVarF = jVarF.F();
                }
            } finally {
                unlock();
            }
        }

        @z5.a("this")
        boolean I(E e10) {
            int iG = e10.G();
            AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
            int length = iG & (atomicReferenceArray.length() - 1);
            E e11 = atomicReferenceArray.get(length);
            for (j jVarF = e11; jVarF != null; jVarF = jVarF.F()) {
                if (jVarF == e10) {
                    this.f83714c++;
                    j jVarJ = J(e11, jVarF);
                    int i10 = this.f83713b - 1;
                    atomicReferenceArray.set(length, (E) jVarJ);
                    this.f83713b = i10;
                    return true;
                }
            }
            return false;
        }

        @z5.a("this")
        @tb.a
        E J(E e10, E e11) {
            int i10 = this.f83713b;
            E e12 = (E) e11.F();
            while (e10 != e11) {
                j jVarG = g(e10, e12);
                if (jVarG != null) {
                    e12 = (E) jVarG;
                } else {
                    i10--;
                }
                e10 = (E) e10.F();
            }
            this.f83713b = i10;
            return e12;
        }

        @tb.a
        E K(j<K, V, ?> jVar, j<K, V, ?> jVar2) {
            return (E) J(a(jVar), a(jVar2));
        }

        @y5.a
        boolean L(j<K, V, ?> entry) {
            return I(a(entry));
        }

        @tb.a
        V M(K k10, int i10, V v10) {
            lock();
            try {
                C();
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (j jVarF = e10; jVarF != null; jVarF = jVarF.F()) {
                    Object key = jVarF.getKey();
                    if (jVarF.G() == i10 && key != null && this.f83712a.f83670e.d(k10, key)) {
                        V v11 = (V) jVarF.getValue();
                        if (v11 != null) {
                            this.f83714c++;
                            S(jVarF, v10);
                            return v11;
                        }
                        if (jVarF.getValue() == null) {
                            this.f83714c++;
                            j jVarJ = J(e10, jVarF);
                            int i11 = this.f83713b - 1;
                            atomicReferenceArray.set(length, (E) jVarJ);
                            this.f83713b = i11;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        boolean N(K k10, int i10, V v10, V v11) {
            lock();
            try {
                C();
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (j jVarF = e10; jVarF != null; jVarF = jVarF.F()) {
                    Object key = jVarF.getKey();
                    if (jVarF.G() == i10 && key != null && this.f83712a.f83670e.d(k10, key)) {
                        Object value = jVarF.getValue();
                        if (value != null) {
                            if (!this.f83712a.r().d(v10, value)) {
                                return false;
                            }
                            this.f83714c++;
                            S(jVarF, v11);
                            return true;
                        }
                        if (jVarF.getValue() == null) {
                            this.f83714c++;
                            j jVarJ = J(e10, jVarF);
                            int i11 = this.f83713b - 1;
                            atomicReferenceArray.set(length, (E) jVarJ);
                            this.f83713b = i11;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        void O() {
            P();
        }

        void P() {
            if (tryLock()) {
                try {
                    x();
                    this.f83717f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        abstract S Q();

        void R(int i10, j<K, V, ?> jVar) {
            this.f83716e.set(i10, (E) a(jVar));
        }

        void S(E entry, V value) {
            this.f83712a.f83671f.b(Q(), entry, value);
        }

        void T(j<K, V, ?> entry, V value) {
            this.f83712a.f83671f.b(Q(), a(entry), value);
        }

        void U(j<K, V, ?> entry, g0<K, V, ? extends j<K, V, ?>> valueReference) {
            throw new AssertionError();
        }

        void V() {
            if (tryLock()) {
                try {
                    x();
                } finally {
                    unlock();
                }
            }
        }

        abstract E a(j<K, V, ?> entry);

        void b() {
            if (this.f83713b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    w();
                    this.f83717f.set(0);
                    this.f83714c++;
                    this.f83713b = 0;
                    unlock();
                } catch (Throwable th) {
                    unlock();
                    throw th;
                }
            }
        }

        <T> void c(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        @y5.a
        boolean d(K k10, int i10, g0<K, V, ? extends j<K, V, ?>> g0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (j jVarF = e10; jVarF != null; jVarF = jVarF.F()) {
                    Object key = jVarF.getKey();
                    if (jVarF.G() == i10 && key != null && this.f83712a.f83670e.d(k10, key)) {
                        if (((f0) jVarF).H() != g0Var) {
                            return false;
                        }
                        atomicReferenceArray.set(length, (E) J(e10, jVarF));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        boolean e(Object key, int hash) {
            try {
                boolean z10 = false;
                if (this.f83713b == 0) {
                    return false;
                }
                j jVarP = p(key, hash);
                if (jVarP != null) {
                    if (jVarP.getValue() != null) {
                        z10 = true;
                    }
                }
                return z10;
            } finally {
                B();
            }
        }

        @com.google.common.annotations.e
        boolean f(Object value) {
            try {
                if (this.f83713b != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
                    int length = atomicReferenceArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        for (E eF = atomicReferenceArray.get(i10); eF != null; eF = eF.F()) {
                            V vQ = q(eF);
                            if (vQ != null && this.f83712a.r().d(value, vQ)) {
                                B();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                B();
            }
        }

        @tb.a
        E g(E e10, E e11) {
            return (E) this.f83712a.f83671f.d(Q(), e10, e11);
        }

        E h(j<K, V, ?> jVar, @tb.a j<K, V, ?> jVar2) {
            return (E) this.f83712a.f83671f.d(Q(), a(jVar), a(jVar2));
        }

        @z5.a("this")
        void i(ReferenceQueue<K> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f83712a.m((j) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        @z5.a("this")
        void j(ReferenceQueue<V> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f83712a.n((g0) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        @z5.a("this")
        void k() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f83716e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f83713b;
            AtomicReferenceArray<E> atomicReferenceArrayY = y(length << 1);
            this.f83715d = (atomicReferenceArrayY.length() * 3) / 4;
            int length2 = atomicReferenceArrayY.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E eF = atomicReferenceArray.get(i11);
                if (eF != null) {
                    j jVarF = eF.F();
                    int iG = eF.G() & length2;
                    if (jVarF == null) {
                        atomicReferenceArrayY.set(iG, eF);
                    } else {
                        j jVar = eF;
                        while (jVarF != null) {
                            int iG2 = jVarF.G() & length2;
                            if (iG2 != iG) {
                                jVar = jVarF;
                                iG = iG2;
                            }
                            jVarF = jVarF.F();
                        }
                        atomicReferenceArrayY.set(iG, jVar);
                        while (eF != jVar) {
                            int iG3 = eF.G() & length2;
                            j jVarG = g(eF, (j) atomicReferenceArrayY.get(iG3));
                            if (jVarG != null) {
                                atomicReferenceArrayY.set(iG3, jVarG);
                            } else {
                                i10--;
                            }
                            eF = eF.F();
                        }
                    }
                }
            }
            this.f83716e = atomicReferenceArrayY;
            this.f83713b = i10;
        }

        @tb.a
        V l(Object obj, int i10) {
            try {
                j jVarP = p(obj, i10);
                if (jVarP == null) {
                    B();
                    return null;
                }
                V v10 = (V) jVarP.getValue();
                if (v10 == null) {
                    V();
                }
                return v10;
            } finally {
                B();
            }
        }

        @tb.a
        E m(Object obj, int i10) {
            if (this.f83713b == 0) {
                return null;
            }
            for (E e10 = (E) n(i10); e10 != null; e10 = (E) e10.F()) {
                if (e10.G() == i10) {
                    Object key = e10.getKey();
                    if (key == null) {
                        V();
                    } else if (this.f83712a.f83670e.d(obj, key)) {
                        return e10;
                    }
                }
            }
            return null;
        }

        @tb.a
        E n(int hash) {
            return this.f83716e.get(hash & (r0.length() - 1));
        }

        ReferenceQueue<K> o() {
            throw new AssertionError();
        }

        @tb.a
        E p(Object obj, int i10) {
            return (E) m(obj, i10);
        }

        @tb.a
        V q(E e10) {
            if (e10.getKey() == null) {
                V();
                return null;
            }
            V v10 = (V) e10.getValue();
            if (v10 != null) {
                return v10;
            }
            V();
            return null;
        }

        @tb.a
        V r(j<K, V, ?> entry) {
            return q(a(entry));
        }

        ReferenceQueue<V> s() {
            throw new AssertionError();
        }

        g0<K, V, E> t(j<K, V, ?> entry) {
            throw new AssertionError();
        }

        void u(AtomicReferenceArray<E> newTable) {
            this.f83715d = (newTable.length() * 3) / 4;
            this.f83716e = newTable;
        }

        void w() {
        }

        @z5.a("this")
        void x() {
        }

        AtomicReferenceArray<E> y(int size) {
            return new AtomicReferenceArray<>(size);
        }

        E z(K k10, int i10, @tb.a j<K, V, ?> jVar) {
            return (E) this.f83712a.f83671f.f(Q(), k10, i10, a(jVar));
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    private static final class o<K, V> extends b<K, V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f83718h = 3;

        o(p keyStrength, p valueStrength, com.google.common.base.m<Object> keyEquivalence, com.google.common.base.m<Object> valueEquivalence, int concurrencyLevel, ConcurrentMap<K, V> delegate) {
            super(keyStrength, valueStrength, keyEquivalence, valueEquivalence, concurrencyLevel, delegate);
        }

        @com.google.common.annotations.d
        private void d5(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.f83682f = b5(in).i();
            a5(in);
        }

        private Object e5() {
            return this.f83682f;
        }

        private void f5(ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            c5(out);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class p {
        public static final p STRONG = new a("STRONG", 0);
        public static final p WEAK = new b("WEAK", 1);
        private static final /* synthetic */ p[] $VALUES = a();

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        enum a extends p {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.z7.p
            com.google.common.base.m<Object> b() {
                return com.google.common.base.m.c();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        enum b extends p {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.z7.p
            com.google.common.base.m<Object> b() {
                return com.google.common.base.m.g();
            }
        }

        private p(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ p[] a() {
            return new p[]{STRONG, WEAK};
        }

        public static p valueOf(String name) {
            return (p) Enum.valueOf(p.class, name);
        }

        public static p[] values() {
            return (p[]) $VALUES.clone();
        }

        abstract com.google.common.base.m<Object> b();

        p(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class q<K> extends c<K, y7.a, q<K>> implements w<K, y7.a, q<K>> {

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K> implements k<K, y7.a, q<K>, r<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?> f83719a = new a<>();

            a() {
            }

            static <K> a<K> h() {
                return (a<K>) f83719a;
            }

            @Override // com.google.common.collect.z7.k
            public n a(z7 map, int initialCapacity) {
                return new r(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            public /* bridge */ /* synthetic */ void b(n segment, j entry, y7.a value) {
            }

            @Override // com.google.common.collect.z7.k
            public p c() {
                return p.STRONG;
            }

            @Override // com.google.common.collect.z7.k
            public p e() {
                return p.STRONG;
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public q<K> d(r<K> segment, q<K> entry, @tb.a q<K> newNext) {
                return f(segment, entry.f83686a, entry.f83687b, newNext);
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public q<K> f(r<K> segment, K key, int hash, @tb.a q<K> next) {
                return next == null ? new q<>(key, hash) : new b(key, hash, next);
            }

            public r<K> j(z7<K, y7.a, q<K>, r<K>> map, int initialCapacity) {
                return new r<>(map, initialCapacity);
            }

            public void k(r<K> segment, q<K> entry, y7.a value) {
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K> extends q<K> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final q<K> f83720c;

            b(K key, int hash, q<K> next) {
                super(key, hash);
                this.f83720c = next;
            }

            @Override // com.google.common.collect.z7.c, com.google.common.collect.z7.j
            public j F() {
                return this.f83720c;
            }

            public q<K> b() {
                return this.f83720c;
            }

            @Override // com.google.common.collect.z7.q, com.google.common.collect.z7.j
            public Object getValue() {
                return y7.a.VALUE;
            }
        }

        private q(K key, int hash) {
            super(key, hash);
        }

        public final y7.a a() {
            return y7.a.VALUE;
        }

        @Override // com.google.common.collect.z7.j
        public Object getValue() {
            return y7.a.VALUE;
        }

        q(Object obj, int i10, a aVar) {
            super(obj, i10);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class r<K> extends n<K, y7.a, q<K>, r<K>> {
        r(z7<K, y7.a, q<K>, r<K>> map, int initialCapacity) {
            super(map, initialCapacity);
        }

        @Override // com.google.common.collect.z7.n
        n Q() {
            return this;
        }

        public q<K> W(j<K, y7.a, ?> entry) {
            return (q) entry;
        }

        r<K> X() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        public j a(j entry) {
            return (q) entry;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class s<K, V> extends c<K, V, s<K, V>> implements w<K, V, s<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        private volatile V f83721c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements k<K, V, s<K, V>, t<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f83722a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f83722a;
            }

            @Override // com.google.common.collect.z7.k
            public n a(z7 map, int initialCapacity) {
                return new t(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            public void b(n segment, j entry, Object value) {
                ((s) entry).f83721c = value;
            }

            @Override // com.google.common.collect.z7.k
            public p c() {
                return p.STRONG;
            }

            @Override // com.google.common.collect.z7.k
            public p e() {
                return p.STRONG;
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public s<K, V> d(t<K, V> segment, s<K, V> entry, @tb.a s<K, V> newNext) {
                s<K, V> sVarF = f(segment, entry.f83686a, entry.f83687b, newNext);
                ((s) sVarF).f83721c = ((s) entry).f83721c;
                return sVarF;
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public s<K, V> f(t<K, V> segment, K key, int hash, @tb.a s<K, V> next) {
                return next == null ? new s<>(key, hash, null) : new b(key, hash, next);
            }

            public t<K, V> j(z7<K, V, s<K, V>, t<K, V>> map, int initialCapacity) {
                return new t<>(map, initialCapacity);
            }

            public void k(t<K, V> segment, s<K, V> entry, V value) {
                ((s) entry).f83721c = value;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends s<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final s<K, V> f83723d;

            b(K key, int hash, s<K, V> next) {
                super(key, hash, null);
                this.f83723d = next;
            }

            @Override // com.google.common.collect.z7.c, com.google.common.collect.z7.j
            public j F() {
                return this.f83723d;
            }

            public s<K, V> c() {
                return this.f83723d;
            }
        }

        /* synthetic */ s(Object obj, int i10, a aVar) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.z7.j
        @tb.a
        public final V getValue() {
            return this.f83721c;
        }

        private s(K key, int hash) {
            super(key, hash);
            this.f83721c = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class t<K, V> extends n<K, V, s<K, V>, t<K, V>> {
        t(z7<K, V, s<K, V>, t<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
        }

        @Override // com.google.common.collect.z7.n
        n Q() {
            return this;
        }

        @tb.a
        public s<K, V> W(@tb.a j<K, V, ?> entry) {
            return (s) entry;
        }

        t<K, V> X() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        @tb.a
        public j a(@tb.a j entry) {
            return (s) entry;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class u<K, V> extends c<K, V, u<K, V>> implements f0<K, V, u<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile g0<K, V, u<K, V>> f83724c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements k<K, V, u<K, V>, v<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f83725a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f83725a;
            }

            @Override // com.google.common.collect.z7.k
            public n a(z7 map, int initialCapacity) {
                return new v(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            public p c() {
                return p.STRONG;
            }

            @Override // com.google.common.collect.z7.k
            public p e() {
                return p.WEAK;
            }

            @Override // com.google.common.collect.z7.k
            @tb.a
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public u<K, V> d(v<K, V> segment, u<K, V> entry, @tb.a u<K, V> newNext) {
                if (n.v(entry)) {
                    return null;
                }
                u<K, V> uVarF = f(segment, entry.f83686a, entry.f83687b, newNext);
                ((u) uVarF).f83724c = ((u) entry).f83724c.a(((v) segment).f83727g, uVarF);
                return uVarF;
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public u<K, V> f(v<K, V> segment, K key, int hash, @tb.a u<K, V> next) {
                return next == null ? new u<>(key, hash, null) : new b(key, hash, next);
            }

            public v<K, V> j(z7<K, V, u<K, V>, v<K, V>> map, int initialCapacity) {
                return new v<>(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void b(v<K, V> segment, u<K, V> entry, V value) {
                g0 g0Var = ((u) entry).f83724c;
                ((u) entry).f83724c = new h0(((v) segment).f83727g, value, entry);
                g0Var.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends u<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final u<K, V> f83726d;

            b(K key, int hash, u<K, V> next) {
                super(key, hash, null);
                this.f83726d = next;
            }

            @Override // com.google.common.collect.z7.c, com.google.common.collect.z7.j
            public j F() {
                return this.f83726d;
            }

            public u<K, V> c() {
                return this.f83726d;
            }
        }

        /* synthetic */ u(Object obj, int i10, a aVar) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.z7.f0
        public final g0<K, V, u<K, V>> H() {
            return this.f83724c;
        }

        @Override // com.google.common.collect.z7.j
        @tb.a
        public final V getValue() {
            return this.f83724c.get();
        }

        private u(K key, int hash) {
            super(key, hash);
            this.f83724c = z7.q();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class v<K, V> extends n<K, V, u<K, V>, v<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<V> f83727g;

        v(z7<K, V, u<K, V>, v<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.f83727g = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.z7.n
        public g0<K, V, u<K, V>> A(j<K, V, ?> e10, V value) {
            return new h0(this.f83727g, value, (u) e10);
        }

        @Override // com.google.common.collect.z7.n
        n Q() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        public void U(j<K, V, ?> e10, g0<K, V, ? extends j<K, V, ?>> valueReference) {
            u uVar = (u) e10;
            g0 g0Var = uVar.f83724c;
            uVar.f83724c = valueReference;
            g0Var.clear();
        }

        @tb.a
        public u<K, V> X(@tb.a j<K, V, ?> entry) {
            return (u) entry;
        }

        v<K, V> Y() {
            return this;
        }

        @Override // com.google.common.collect.z7.n
        @tb.a
        public j a(@tb.a j entry) {
            return (u) entry;
        }

        @Override // com.google.common.collect.z7.n
        ReferenceQueue<V> s() {
            return this.f83727g;
        }

        @Override // com.google.common.collect.z7.n
        public g0<K, V, u<K, V>> t(j<K, V, ?> e10) {
            return ((u) e10).H();
        }

        @Override // com.google.common.collect.z7.n
        void w() {
            c(this.f83727g);
        }

        @Override // com.google.common.collect.z7.n
        void x() {
            j(this.f83727g);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface w<K, V, E extends j<K, V, E>> extends j<K, V, E> {
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class x extends z7<K, V, E, S>.i<V> {
        x() {
            super();
        }

        @Override // com.google.common.collect.z7.i, java.util.Iterator
        public V next() {
            return c().f83708b;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class y extends AbstractCollection<V> {
        y() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            z7.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o10) {
            return z7.this.containsValue(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return z7.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new x();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return z7.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class z<K> extends d<K, y7.a, z<K>> implements w<K, y7.a, z<K>> {

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K> implements k<K, y7.a, z<K>, a0<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?> f83730a = new a<>();

            a() {
            }

            static <K> a<K> h() {
                return (a<K>) f83730a;
            }

            @Override // com.google.common.collect.z7.k
            public n a(z7 map, int initialCapacity) {
                return new a0(map, initialCapacity);
            }

            @Override // com.google.common.collect.z7.k
            public /* bridge */ /* synthetic */ void b(n segment, j entry, y7.a value) {
            }

            @Override // com.google.common.collect.z7.k
            public p c() {
                return p.WEAK;
            }

            @Override // com.google.common.collect.z7.k
            public p e() {
                return p.STRONG;
            }

            @Override // com.google.common.collect.z7.k
            @tb.a
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public z<K> d(a0<K> segment, z<K> entry, @tb.a z<K> newNext) {
                K k10 = entry.get();
                if (k10 == null) {
                    return null;
                }
                return f(segment, k10, entry.f83689a, newNext);
            }

            @Override // com.google.common.collect.z7.k
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public z<K> f(a0<K> segment, K key, int hash, @tb.a z<K> next) {
                return next == null ? new z<>(((a0) segment).f83675g, key, hash) : new b(((a0) segment).f83675g, key, hash, next, null);
            }

            public a0<K> j(z7<K, y7.a, z<K>, a0<K>> map, int initialCapacity) {
                return new a0<>(map, initialCapacity);
            }

            public void k(a0<K> segment, z<K> entry, y7.a value) {
            }
        }

        private z(ReferenceQueue<K> queue, K key, int hash) {
            super(queue, key, hash);
        }

        public final y7.a a() {
            return y7.a.VALUE;
        }

        @Override // com.google.common.collect.z7.j
        public Object getValue() {
            return y7.a.VALUE;
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K> extends z<K> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final z<K> f83731b;

            private b(ReferenceQueue<K> queue, K key, int hash, z<K> next) {
                super(queue, key, hash);
                this.f83731b = next;
            }

            @Override // com.google.common.collect.z7.d, com.google.common.collect.z7.j
            public j F() {
                return this.f83731b;
            }

            public z<K> b() {
                return this.f83731b;
            }

            @Override // com.google.common.collect.z7.z, com.google.common.collect.z7.j
            public Object getValue() {
                return y7.a.VALUE;
            }

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i10, z zVar, a aVar) {
                this(referenceQueue, obj, i10, zVar);
            }
        }

        z(ReferenceQueue referenceQueue, Object obj, int i10, a aVar) {
            super(referenceQueue, obj, i10);
        }
    }

    private z7(y7 builder, k<K, V, E, S> entryHelper) {
        this.f83669d = Math.min(builder.b(), 65536);
        this.f83670e = builder.d();
        this.f83671f = entryHelper;
        int iMin = Math.min(builder.c(), 1073741824);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.f83669d) {
            i12++;
            i13 <<= 1;
        }
        this.f83667b = 32 - i12;
        this.f83666a = i13 - 1;
        this.f83668c = new n[i13];
        int i14 = iMin / i13;
        while (i11 < (i13 * i14 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        while (true) {
            n<K, V, E, S>[] nVarArr = this.f83668c;
            if (i10 >= nVarArr.length) {
                return;
            }
            nVarArr[i10] = c(i11);
            i10++;
        }
    }

    static <K, V> z7<K, V, ? extends j<K, V, ?>, ?> b(y7 builder) {
        p pVarE = builder.e();
        p pVar = p.STRONG;
        if (pVarE == pVar && builder.f() == pVar) {
            return new z7<>(builder, s.a.h());
        }
        if (builder.e() == pVar && builder.f() == p.WEAK) {
            return new z7<>(builder, u.a.h());
        }
        p pVarE2 = builder.e();
        p pVar2 = p.WEAK;
        if (pVarE2 == pVar2 && builder.f() == pVar) {
            return new z7<>(builder, b0.a.h());
        }
        if (builder.e() == pVar2 && builder.f() == pVar2) {
            return new z7<>(builder, d0.a.h());
        }
        throw new AssertionError();
    }

    static <K> z7<K, y7.a, ? extends j<K, y7.a, ?>, ?> d(y7 builder) {
        p pVarE = builder.e();
        p pVar = p.STRONG;
        if (pVarE == pVar && builder.f() == pVar) {
            return new z7<>(builder, q.a.h());
        }
        p pVarE2 = builder.e();
        p pVar2 = p.WEAK;
        if (pVarE2 == pVar2 && builder.f() == pVar) {
            return new z7<>(builder, z.a.h());
        }
        if (builder.f() == pVar2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    @com.google.common.annotations.d
    private void l(ObjectInputStream in) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    static int o(int h10) {
        int i10 = h10 + ((h10 << 15) ^ (-12931));
        int i11 = i10 ^ (i10 >>> 10);
        int i12 = i11 + (i11 << 3);
        int i13 = i12 ^ (i12 >>> 6);
        int i14 = (i13 << 2) + (i13 << 14) + i13;
        return (i14 >>> 16) ^ i14;
    }

    static <K, V, E extends j<K, V, E>> g0<K, V, E> q() {
        return (g0<K, V, E>) f83664o;
    }

    @com.google.common.annotations.e
    E a(E e10, E e11) {
        return (E) p(e10.G()).g(e10, e11);
    }

    n<K, V, E, S> c(int initialCapacity) {
        return this.f83671f.a(this, initialCapacity);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (n<K, V, E, S> nVar : this.f83668c) {
            nVar.b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tb.a Object key) {
        if (key == null) {
            return false;
        }
        int iH = h(key);
        return p(iH).e(key, iH);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tb.a Object value) {
        if (value != null) {
            n<K, V, E, S>[] nVarArr = this.f83668c;
            long j10 = -1;
            int i10 = 0;
            while (i10 < 3) {
                long j11 = 0;
                for (n<K, V, E, S> nVar : nVarArr) {
                    int i11 = nVar.f83713b;
                    AtomicReferenceArray<E> atomicReferenceArray = nVar.f83716e;
                    for (int i12 = 0; i12 < atomicReferenceArray.length(); i12++) {
                        for (E eF = atomicReferenceArray.get(i12); eF != null; eF = eF.F()) {
                            V vQ = nVar.q(eF);
                            if (vQ != null && r().d(value, vQ)) {
                                return true;
                            }
                        }
                    }
                    j11 += (long) nVar.f83714c;
                }
                if (j11 == j10) {
                    return false;
                }
                i10++;
                j10 = j11;
            }
        }
        return false;
    }

    @tb.a
    E e(@tb.a Object obj) {
        if (obj == null) {
            return null;
        }
        int iH = h(obj);
        return (E) p(iH).m(obj, iH);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f83674i;
        if (set != null) {
            return set;
        }
        h hVar = new h();
        this.f83674i = hVar;
        return hVar;
    }

    @tb.a
    V g(E e10) {
        if (e10.getKey() == null) {
            return null;
        }
        return (V) e10.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    public V get(@tb.a Object key) {
        if (key == null) {
            return null;
        }
        int iH = h(key);
        return p(iH).l(key, iH);
    }

    int h(Object key) {
        return o(this.f83670e.f(key));
    }

    @com.google.common.annotations.e
    boolean i(j<K, V, ?> entry) {
        return p(entry.G()).r(entry) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        n<K, V, E, S>[] nVarArr = this.f83668c;
        long j10 = 0;
        for (int i10 = 0; i10 < nVarArr.length; i10++) {
            if (nVarArr[i10].f83713b != 0) {
                return false;
            }
            j10 += (long) nVarArr[i10].f83714c;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < nVarArr.length; i11++) {
            if (nVarArr[i11].f83713b != 0) {
                return false;
            }
            j10 -= (long) nVarArr[i11].f83714c;
        }
        return j10 == 0;
    }

    @com.google.common.annotations.e
    p j() {
        return this.f83671f.c();
    }

    final n<K, V, E, S>[] k(int ssize) {
        return new n[ssize];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f83672g;
        if (set != null) {
            return set;
        }
        m mVar = new m();
        this.f83672g = mVar;
        return mVar;
    }

    void m(E entry) {
        int iG = entry.G();
        p(iG).E(entry, iG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void n(g0<K, V, E> g0Var) {
        j jVarC = g0Var.c();
        int iG = jVarC.G();
        p(iG).F(jVarC.getKey(), iG, g0Var);
    }

    n<K, V, E, S> p(int hash) {
        return this.f83668c[(hash >>> this.f83667b) & this.f83666a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V put(K key, V value) {
        key.getClass();
        value.getClass();
        int iH = h(key);
        return p(iH).D(key, iH, value, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m10) {
        for (Map.Entry<? extends K, ? extends V> entry : m10.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tb.a
    @y5.a
    public V putIfAbsent(K key, V value) {
        key.getClass();
        value.getClass();
        int iH = h(key);
        return p(iH).D(key, iH, value, true);
    }

    @com.google.common.annotations.e
    com.google.common.base.m<Object> r() {
        return this.f83671f.e().b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V remove(@tb.a Object key) {
        if (key == null) {
            return null;
        }
        int iH = h(key);
        return p(iH).G(key, iH);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tb.a
    @y5.a
    public V replace(K key, V value) {
        key.getClass();
        value.getClass();
        int iH = h(key);
        return p(iH).M(key, iH, value);
    }

    @com.google.common.annotations.e
    p s() {
        return this.f83671f.e();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j10 = 0;
        for (n<K, V, E, S> nVar : this.f83668c) {
            j10 += (long) nVar.f83713b;
        }
        return com.google.common.primitives.l.A(j10);
    }

    Object t() {
        return new o(this.f83671f.c(), this.f83671f.e(), this.f83670e, this.f83671f.e().b(), this.f83669d, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f83673h;
        if (collection != null) {
            return collection;
        }
        y yVar = new y();
        this.f83673h = yVar;
        return yVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @y5.a
    public boolean remove(@tb.a Object key, @tb.a Object value) {
        if (key == null || value == null) {
            return false;
        }
        int iH = h(key);
        return p(iH).H(key, iH, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @y5.a
    public boolean replace(K key, @tb.a V oldValue, V newValue) {
        key.getClass();
        newValue.getClass();
        if (oldValue == null) {
            return false;
        }
        int iH = h(key);
        return p(iH).N(key, iH, oldValue, newValue);
    }
}