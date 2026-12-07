package com.google.common.cache;

import com.google.common.base.q0;
import com.google.common.base.w0;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.a;
import com.google.common.cache.d;
import com.google.common.cache.m;
import com.google.common.collect.m6;
import com.google.common.collect.y6;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.d3;
import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.m2;
import com.google.common.util.concurrent.p0;
import com.google.common.util.concurrent.t1;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: LocalCache.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b(emulated = true)
class m<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    static final int A = 16;
    static final Logger B = Logger.getLogger(m.class.getName());
    static final a0<Object, Object> C = new a();
    static final Queue<?> D = new b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f82132w = 1073741824;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f82133x = 65536;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f82134y = 3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f82135z = 63;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f82136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f82137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final r<K, V>[] f82138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f82139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.google.common.base.m<Object> f82140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final com.google.common.base.m<Object> f82141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final t f82142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final t f82143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f82144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final com.google.common.cache.b0<K, V> f82145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final long f82146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f82147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final long f82148m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Queue<com.google.common.cache.z<K, V>> f82149n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final com.google.common.cache.v<K, V> f82150o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final w0 f82151p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final f f82152q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final a.b f82153r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @tb.a
    final CacheLoader<? super K, V> f82154s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    Set<K> f82155t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    Collection<V> f82156u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    Set<Map.Entry<K, V>> f82157v;

    /* JADX INFO: compiled from: LocalCache.java */
    class a implements a0<Object, Object> {
        a() {
        }

        @Override // com.google.common.cache.m.a0
        public boolean a() {
            return false;
        }

        @Override // com.google.common.cache.m.a0
        public int b() {
            return 0;
        }

        @Override // com.google.common.cache.m.a0
        @tb.a
        public com.google.common.cache.t<Object, Object> c() {
            return null;
        }

        @Override // com.google.common.cache.m.a0
        public void d(Object newValue) {
        }

        @Override // com.google.common.cache.m.a0
        @tb.a
        public Object e() {
            return null;
        }

        @Override // com.google.common.cache.m.a0
        public a0<Object, Object> f(ReferenceQueue<Object> queue, @tb.a Object value, com.google.common.cache.t<Object, Object> entry) {
            return this;
        }

        @Override // com.google.common.cache.m.a0
        @tb.a
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.m.a0
        public boolean isActive() {
            return false;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    interface a0<K, V> {
        boolean a();

        int b();

        @tb.a
        com.google.common.cache.t<K, V> c();

        void d(@tb.a V newValue);

        V e() throws ExecutionException;

        a0<K, V> f(ReferenceQueue<V> queue, @tb.a V value, com.google.common.cache.t<K, V> entry);

        @tb.a
        V get();

        boolean isActive();
    }

    /* JADX INFO: compiled from: LocalCache.java */
    class b extends AbstractQueue<Object> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return y6.J().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object o10) {
            return true;
        }

        @Override // java.util.Queue
        @tb.a
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        @tb.a
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    final class b0 extends AbstractCollection<V> {
        b0() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() throws Throwable {
            m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o10) {
            return m.this.containsValue(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m.this.size();
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    abstract class c<T> extends AbstractSet<T> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() throws Throwable {
            m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m.this.size();
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class c0<K, V> extends e0<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f82160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82161e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82162f;

        c0(ReferenceQueue<K> queue, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            super(queue, key, hash, next);
            this.f82160d = Long.MAX_VALUE;
            q qVar = q.INSTANCE;
            this.f82161e = qVar;
            this.f82162f = qVar;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void I(com.google.common.cache.t<K, V> previous) {
            this.f82162f = previous;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void M(long time) {
            this.f82160d = time;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> O() {
            return this.f82162f;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> Q() {
            return this.f82161e;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public long R() {
            return this.f82160d;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void S(com.google.common.cache.t<K, V> next) {
            this.f82161e = next;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static abstract class d<K, V> implements com.google.common.cache.t<K, V> {
        d() {
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<K, V> F() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public int G() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public a0<K, V> H() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void I(com.google.common.cache.t<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<K, V> J() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void K(a0<K, V> valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public long L() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void M(long time) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void N(long time) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<K, V> O() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<K, V> P() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<K, V> Q() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public long R() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void S(com.google.common.cache.t<K, V> next) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void T(com.google.common.cache.t<K, V> next) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void U(com.google.common.cache.t<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public K getKey() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class d0<K, V> extends e0<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f82163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile long f82166g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82167h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82168i;

        d0(ReferenceQueue<K> queue, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            super(queue, key, hash, next);
            this.f82163d = Long.MAX_VALUE;
            q qVar = q.INSTANCE;
            this.f82164e = qVar;
            this.f82165f = qVar;
            this.f82166g = Long.MAX_VALUE;
            this.f82167h = qVar;
            this.f82168i = qVar;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void I(com.google.common.cache.t<K, V> previous) {
            this.f82165f = previous;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> J() {
            return this.f82168i;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public long L() {
            return this.f82166g;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void M(long time) {
            this.f82163d = time;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void N(long time) {
            this.f82166g = time;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> O() {
            return this.f82165f;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> P() {
            return this.f82167h;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> Q() {
            return this.f82164e;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public long R() {
            return this.f82163d;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void S(com.google.common.cache.t<K, V> next) {
            this.f82164e = next;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void T(com.google.common.cache.t<K, V> next) {
            this.f82167h = next;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void U(com.google.common.cache.t<K, V> previous) {
            this.f82168i = previous;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class e<K, V> extends AbstractQueue<com.google.common.cache.t<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.t<K, V> f82169a = new a();

        /* JADX INFO: compiled from: LocalCache.java */
        class a extends d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @f7.m
            com.google.common.cache.t<K, V> f82170a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @f7.m
            com.google.common.cache.t<K, V> f82171b = this;

            a() {
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public void I(com.google.common.cache.t<K, V> previous) {
                this.f82171b = previous;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public void M(long time) {
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public com.google.common.cache.t<K, V> O() {
                return this.f82171b;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public com.google.common.cache.t<K, V> Q() {
                return this.f82170a;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public long R() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public void S(com.google.common.cache.t<K, V> next) {
                this.f82170a = next;
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        class b extends com.google.common.collect.l<com.google.common.cache.t<K, V>> {
            b(com.google.common.cache.t firstOrNull) {
                super(firstOrNull);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.l
            @tb.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.t<K, V> a(com.google.common.cache.t<K, V> previous) {
                com.google.common.cache.t<K, V> tVarQ = previous.Q();
                if (tVarQ == e.this.f82169a) {
                    return null;
                }
                return tVarQ;
            }
        }

        e() {
        }

        public boolean b(com.google.common.cache.t<K, V> entry) {
            m.b(entry.O(), entry.Q());
            m.b(this.f82169a.O(), entry);
            com.google.common.cache.t<K, V> tVar = this.f82169a;
            entry.S(tVar);
            tVar.I(entry);
            return true;
        }

        @Override // java.util.Queue
        @tb.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.t<K, V> peek() {
            com.google.common.cache.t<K, V> tVarQ = this.f82169a.Q();
            if (tVarQ == this.f82169a) {
                return null;
            }
            return tVarQ;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.t<K, V> tVarQ = this.f82169a.Q();
            while (true) {
                com.google.common.cache.t<K, V> tVar = this.f82169a;
                if (tVarQ == tVar) {
                    tVar.S(tVar);
                    com.google.common.cache.t<K, V> tVar2 = this.f82169a;
                    tVar2.I(tVar2);
                    return;
                } else {
                    com.google.common.cache.t<K, V> tVarQ2 = tVarQ.Q();
                    m.D(tVarQ);
                    tVarQ = tVarQ2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o10) {
            return ((com.google.common.cache.t) o10).Q() != q.INSTANCE;
        }

        @Override // java.util.Queue
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.t<K, V> poll() {
            com.google.common.cache.t<K, V> tVarQ = this.f82169a.Q();
            if (tVarQ == this.f82169a) {
                return null;
            }
            remove(tVarQ);
            return tVarQ;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f82169a.Q() == this.f82169a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.t<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ boolean offer(Object entry) {
            b((com.google.common.cache.t) entry);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        @y5.a
        public boolean remove(Object o10) {
            com.google.common.cache.t tVar = (com.google.common.cache.t) o10;
            com.google.common.cache.t<K, V> tVarO = tVar.O();
            com.google.common.cache.t<K, V> tVarQ = tVar.Q();
            m.b(tVarO, tVarQ);
            q qVar = q.INSTANCE;
            tVar.S(qVar);
            tVar.I(qVar);
            return tVarQ != qVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i10 = 0;
            for (com.google.common.cache.t<K, V> tVarQ = this.f82169a.Q(); tVarQ != this.f82169a; tVarQ = tVarQ.Q()) {
                i10++;
            }
            return i10;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class e0<K, V> extends WeakReference<K> implements com.google.common.cache.t<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f82174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        final com.google.common.cache.t<K, V> f82175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile a0<K, V> f82176c;

        e0(ReferenceQueue<K> queue, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            super(key, queue);
            this.f82176c = m.P();
            this.f82174a = hash;
            this.f82175b = next;
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<K, V> F() {
            return this.f82175b;
        }

        @Override // com.google.common.cache.t
        public int G() {
            return this.f82174a;
        }

        @Override // com.google.common.cache.t
        public a0<K, V> H() {
            return this.f82176c;
        }

        public void I(com.google.common.cache.t<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.t<K, V> J() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public void K(a0<K, V> valueReference) {
            this.f82176c = valueReference;
        }

        public long L() {
            throw new UnsupportedOperationException();
        }

        public void M(long time) {
            throw new UnsupportedOperationException();
        }

        public void N(long time) {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.t<K, V> O() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.t<K, V> P() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.t<K, V> Q() {
            throw new UnsupportedOperationException();
        }

        public long R() {
            throw new UnsupportedOperationException();
        }

        public void S(com.google.common.cache.t<K, V> next) {
            throw new UnsupportedOperationException();
        }

        public void T(com.google.common.cache.t<K, V> next) {
            throw new UnsupportedOperationException();
        }

        public void U(com.google.common.cache.t<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.t
        public K getKey() {
            return get();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LocalCache.java */
    static abstract class f {
        private static final /* synthetic */ f[] $VALUES;
        static final int ACCESS_MASK = 1;
        public static final f STRONG;
        public static final f STRONG_ACCESS;
        public static final f STRONG_ACCESS_WRITE;
        public static final f STRONG_WRITE;
        public static final f WEAK;
        public static final f WEAK_ACCESS;
        public static final f WEAK_ACCESS_WRITE;
        static final int WEAK_MASK = 4;
        public static final f WEAK_WRITE;
        static final int WRITE_MASK = 2;
        static final f[] factories;

        /* JADX INFO: compiled from: LocalCache.java */
        enum a extends f {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new w(key, hash, next);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum b extends f {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext, K key) {
                com.google.common.cache.t<K, V> tVarC = super.c(segment, original, newNext, key);
                b(original, tVarC);
                return tVarC;
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new u(key, hash, next);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum c extends f {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext, K key) {
                com.google.common.cache.t<K, V> tVarC = super.c(segment, original, newNext, key);
                d(original, tVarC);
                return tVarC;
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new y(key, hash, next);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum d extends f {
            d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext, K key) {
                com.google.common.cache.t<K, V> tVarC = super.c(segment, original, newNext, key);
                b(original, tVarC);
                d(original, tVarC);
                return tVarC;
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new v(key, hash, next);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum e extends f {
            e(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new e0(segment.f82235h, key, hash, next);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.m$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocalCache.java */
        enum C0857f extends f {
            C0857f(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext, K key) {
                com.google.common.cache.t<K, V> tVarC = super.c(segment, original, newNext, key);
                b(original, tVarC);
                return tVarC;
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new c0(segment.f82235h, key, hash, next);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum g extends f {
            g(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext, K key) {
                com.google.common.cache.t<K, V> tVarC = super.c(segment, original, newNext, key);
                d(original, tVarC);
                return tVarC;
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new g0(segment.f82235h, key, hash, next);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum h extends f {
            h(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext, K key) {
                com.google.common.cache.t<K, V> tVarC = super.c(segment, original, newNext, key);
                b(original, tVarC);
                d(original, tVarC);
                return tVarC;
            }

            @Override // com.google.common.cache.m.f
            <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
                return new d0(segment.f82235h, key, hash, next);
            }
        }

        static {
            a aVar = new a("STRONG", 0);
            STRONG = aVar;
            b bVar = new b("STRONG_ACCESS", 1);
            STRONG_ACCESS = bVar;
            c cVar = new c("STRONG_WRITE", 2);
            STRONG_WRITE = cVar;
            d dVar = new d("STRONG_ACCESS_WRITE", 3);
            STRONG_ACCESS_WRITE = dVar;
            e eVar = new e("WEAK", 4);
            WEAK = eVar;
            C0857f c0857f = new C0857f("WEAK_ACCESS", 5);
            WEAK_ACCESS = c0857f;
            g gVar = new g("WEAK_WRITE", 6);
            WEAK_WRITE = gVar;
            h hVar = new h("WEAK_ACCESS_WRITE", 7);
            WEAK_ACCESS_WRITE = hVar;
            $VALUES = a();
            factories = new f[]{aVar, bVar, cVar, dVar, eVar, c0857f, gVar, hVar};
        }

        private f(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ f[] a() {
            return new f[]{STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE};
        }

        /* JADX WARN: Multi-variable type inference failed */
        static f e(t tVar, boolean z10, boolean z11) {
            return factories[(tVar == t.WEAK ? (char) 4 : (char) 0) | (z10 ? 1 : 0) | (z11 ? 2 : 0)];
        }

        public static f valueOf(String name) {
            return (f) Enum.valueOf(f.class, name);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }

        <K, V> void b(com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newEntry) {
            newEntry.M(original.R());
            m.b(original.O(), newEntry);
            com.google.common.cache.t<K, V> tVarQ = original.Q();
            newEntry.S(tVarQ);
            tVarQ.I(newEntry);
            q qVar = q.INSTANCE;
            original.S(qVar);
            original.I(qVar);
        }

        <K, V> com.google.common.cache.t<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext, K key) {
            return f(segment, key, original.G(), newNext);
        }

        <K, V> void d(com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newEntry) {
            newEntry.N(original.L());
            m.c(original.J(), newEntry);
            com.google.common.cache.t<K, V> tVarP = original.P();
            newEntry.T(tVarP);
            tVarP.U(newEntry);
            q qVar = q.INSTANCE;
            original.T(qVar);
            original.U(qVar);
        }

        abstract <K, V> com.google.common.cache.t<K, V> f(r<K, V> segment, K key, int hash, @tb.a com.google.common.cache.t<K, V> next);

        f(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class f0<K, V> extends WeakReference<V> implements a0<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.t<K, V> f82177a;

        f0(ReferenceQueue<V> queue, V referent, com.google.common.cache.t<K, V> entry) {
            super(referent, queue);
            this.f82177a = entry;
        }

        @Override // com.google.common.cache.m.a0
        public boolean a() {
            return false;
        }

        @Override // com.google.common.cache.m.a0
        public int b() {
            return 1;
        }

        @Override // com.google.common.cache.m.a0
        public com.google.common.cache.t<K, V> c() {
            return this.f82177a;
        }

        @Override // com.google.common.cache.m.a0
        public void d(V newValue) {
        }

        @Override // com.google.common.cache.m.a0
        public V e() {
            return get();
        }

        @Override // com.google.common.cache.m.a0
        public a0<K, V> f(ReferenceQueue<V> queue, V value, com.google.common.cache.t<K, V> entry) {
            return new f0(queue, value, entry);
        }

        @Override // com.google.common.cache.m.a0
        public boolean isActive() {
            return true;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    final class g extends m<K, V>.i<Map.Entry<K, V>> {
        g() {
            super();
        }

        public Map.Entry<K, V> f() {
            return c();
        }

        @Override // com.google.common.cache.m.i, java.util.Iterator
        public Object next() {
            return c();
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class g0<K, V> extends e0<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f82179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82181f;

        g0(ReferenceQueue<K> queue, K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            super(queue, key, hash, next);
            this.f82179d = Long.MAX_VALUE;
            q qVar = q.INSTANCE;
            this.f82180e = qVar;
            this.f82181f = qVar;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> J() {
            return this.f82181f;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public long L() {
            return this.f82179d;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void N(long time) {
            this.f82179d = time;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public com.google.common.cache.t<K, V> P() {
            return this.f82180e;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void T(com.google.common.cache.t<K, V> next) {
            this.f82180e = next;
        }

        @Override // com.google.common.cache.m.e0, com.google.common.cache.t
        public void U(com.google.common.cache.t<K, V> previous) {
            this.f82181f = previous;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    final class h extends m<K, V>.c<Map.Entry<K, V>> {
        h() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o10) {
            Map.Entry entry;
            Object key;
            Object obj;
            return (o10 instanceof Map.Entry) && (key = (entry = (Map.Entry) o10).getKey()) != null && (obj = m.this.get(key)) != null && m.this.f82141f.d(entry.getValue(), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o10) {
            Map.Entry entry;
            Object key;
            return (o10 instanceof Map.Entry) && (key = (entry = (Map.Entry) o10).getKey()) != null && m.this.remove(key, entry.getValue());
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class h0<K, V> extends s<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f82183b;

        h0(ReferenceQueue<V> queue, V referent, com.google.common.cache.t<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.f82183b = weight;
        }

        @Override // com.google.common.cache.m.s, com.google.common.cache.m.a0
        public int b() {
            return this.f82183b;
        }

        @Override // com.google.common.cache.m.s, com.google.common.cache.m.a0
        public a0<K, V> f(ReferenceQueue<V> queue, V value, com.google.common.cache.t<K, V> entry) {
            return new h0(queue, value, entry, this.f82183b);
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    abstract class i<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82185b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        r<K, V> f82186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        AtomicReferenceArray<com.google.common.cache.t<K, V>> f82187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        com.google.common.cache.t<K, V> f82188e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        m<K, V>.l0 f82189f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        m<K, V>.l0 f82190g;

        i() {
            this.f82184a = m.this.f82138c.length - 1;
            a();
        }

        final void a() {
            this.f82189f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i10 = this.f82184a;
                if (i10 < 0) {
                    return;
                }
                r<K, V>[] rVarArr = m.this.f82138c;
                this.f82184a = i10 - 1;
                r<K, V> rVar = rVarArr[i10];
                this.f82186c = rVar;
                if (rVar.f82229b != 0) {
                    this.f82187d = this.f82186c.f82233f;
                    this.f82185b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(com.google.common.cache.t<K, V> entry) {
            try {
                long jA = m.this.f82151p.a();
                K key = entry.getKey();
                Object objR = m.this.r(entry, jA);
                if (objR == null) {
                    this.f82186c.G();
                    return false;
                }
                this.f82189f = new l0(key, objR);
                this.f82186c.G();
                return true;
            } catch (Throwable th) {
                this.f82186c.G();
                throw th;
            }
        }

        m<K, V>.l0 c() {
            m<K, V>.l0 l0Var = this.f82189f;
            if (l0Var == null) {
                throw new NoSuchElementException();
            }
            this.f82190g = l0Var;
            a();
            return this.f82190g;
        }

        boolean d() {
            com.google.common.cache.t<K, V> tVar = this.f82188e;
            if (tVar == null) {
                return false;
            }
            while (true) {
                this.f82188e = tVar.F();
                com.google.common.cache.t<K, V> tVar2 = this.f82188e;
                if (tVar2 == null) {
                    return false;
                }
                if (b(tVar2)) {
                    return true;
                }
                tVar = this.f82188e;
            }
        }

        boolean e() {
            while (true) {
                int i10 = this.f82185b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82187d;
                this.f82185b = i10 - 1;
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(i10);
                this.f82188e = tVar;
                if (tVar != null && (b(tVar) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82189f != null;
        }

        @Override // java.util.Iterator
        public abstract T next();

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.j0.g0(this.f82190g != null);
            m.this.remove(this.f82190g.f82203a);
            this.f82190g = null;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class i0<K, V> extends x<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f82192b;

        i0(V referent, int weight) {
            super(referent);
            this.f82192b = weight;
        }

        @Override // com.google.common.cache.m.x, com.google.common.cache.m.a0
        public int b() {
            return this.f82192b;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    final class j extends m<K, V>.i<K> {
        j() {
            super();
        }

        @Override // com.google.common.cache.m.i, java.util.Iterator
        public K next() {
            return c().f82203a;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class j0<K, V> extends f0<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f82194b;

        j0(ReferenceQueue<V> queue, V referent, com.google.common.cache.t<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.f82194b = weight;
        }

        @Override // com.google.common.cache.m.f0, com.google.common.cache.m.a0
        public int b() {
            return this.f82194b;
        }

        @Override // com.google.common.cache.m.f0, com.google.common.cache.m.a0
        public a0<K, V> f(ReferenceQueue<V> queue, V value, com.google.common.cache.t<K, V> entry) {
            return new j0(queue, value, entry, this.f82194b);
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    final class k extends m<K, V>.c<K> {
        k() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o10) {
            return m.this.containsKey(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o10) {
            return m.this.remove(o10) != null;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class k0<K, V> extends AbstractQueue<com.google.common.cache.t<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.t<K, V> f82196a = new a();

        /* JADX INFO: compiled from: LocalCache.java */
        class a extends d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @f7.m
            com.google.common.cache.t<K, V> f82197a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @f7.m
            com.google.common.cache.t<K, V> f82198b = this;

            a() {
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public com.google.common.cache.t<K, V> J() {
                return this.f82198b;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public long L() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public void N(long time) {
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public com.google.common.cache.t<K, V> P() {
                return this.f82197a;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public void T(com.google.common.cache.t<K, V> next) {
                this.f82197a = next;
            }

            @Override // com.google.common.cache.m.d, com.google.common.cache.t
            public void U(com.google.common.cache.t<K, V> previous) {
                this.f82198b = previous;
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        class b extends com.google.common.collect.l<com.google.common.cache.t<K, V>> {
            b(com.google.common.cache.t firstOrNull) {
                super(firstOrNull);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.l
            @tb.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.t<K, V> a(com.google.common.cache.t<K, V> previous) {
                com.google.common.cache.t<K, V> tVarP = previous.P();
                if (tVarP == k0.this.f82196a) {
                    return null;
                }
                return tVarP;
            }
        }

        k0() {
        }

        public boolean b(com.google.common.cache.t<K, V> entry) {
            m.c(entry.J(), entry.P());
            m.c(this.f82196a.J(), entry);
            com.google.common.cache.t<K, V> tVar = this.f82196a;
            entry.T(tVar);
            tVar.U(entry);
            return true;
        }

        @Override // java.util.Queue
        @tb.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.t<K, V> peek() {
            com.google.common.cache.t<K, V> tVarP = this.f82196a.P();
            if (tVarP == this.f82196a) {
                return null;
            }
            return tVarP;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.t<K, V> tVarP = this.f82196a.P();
            while (true) {
                com.google.common.cache.t<K, V> tVar = this.f82196a;
                if (tVarP == tVar) {
                    tVar.T(tVar);
                    com.google.common.cache.t<K, V> tVar2 = this.f82196a;
                    tVar2.U(tVar2);
                    return;
                } else {
                    com.google.common.cache.t<K, V> tVarP2 = tVarP.P();
                    m.E(tVarP);
                    tVarP = tVarP2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o10) {
            return ((com.google.common.cache.t) o10).P() != q.INSTANCE;
        }

        @Override // java.util.Queue
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.t<K, V> poll() {
            com.google.common.cache.t<K, V> tVarP = this.f82196a.P();
            if (tVarP == this.f82196a) {
                return null;
            }
            remove(tVarP);
            return tVarP;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f82196a.P() == this.f82196a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.t<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ boolean offer(Object entry) {
            b((com.google.common.cache.t) entry);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        @y5.a
        public boolean remove(Object o10) {
            com.google.common.cache.t tVar = (com.google.common.cache.t) o10;
            com.google.common.cache.t<K, V> tVarJ = tVar.J();
            com.google.common.cache.t<K, V> tVarP = tVar.P();
            m.c(tVarJ, tVarP);
            q qVar = q.INSTANCE;
            tVar.T(qVar);
            tVar.U(qVar);
            return tVarP != qVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i10 = 0;
            for (com.google.common.cache.t<K, V> tVarP = this.f82196a.P(); tVarP != this.f82196a; tVarP = tVarP.P()) {
                i10++;
            }
            return i10;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class l<K, V> extends p<K, V> implements com.google.common.cache.l<K, V>, Serializable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final long f82201p = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @tb.a
        transient com.google.common.cache.l<K, V> f82202o;

        l(m<K, V> cache) {
            super(cache);
        }

        private void Q4(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f82202o = (com.google.common.cache.l<K, V>) S4().b(this.f82226l);
        }

        private Object R4() {
            return this.f82202o;
        }

        @Override // com.google.common.cache.l
        public V I2(K key) {
            return this.f82202o.I2(key);
        }

        @Override // com.google.common.cache.l
        public m6<K, V> V2(Iterable<? extends K> keys) throws ExecutionException {
            return this.f82202o.V2(keys);
        }

        @Override // com.google.common.cache.l, com.google.common.base.t
        public V apply(K key) {
            return this.f82202o.apply(key);
        }

        @Override // com.google.common.cache.l
        public V get(K key) throws ExecutionException {
            return this.f82202o.get(key);
        }

        @Override // com.google.common.cache.l
        public void y4(K key) {
            this.f82202o.y4(key);
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    final class l0 implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f82203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        V f82204b;

        l0(K key, V value) {
            this.f82203a = key;
            this.f82204b = value;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@tb.a Object object) {
            if (object instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) object;
                if (this.f82203a.equals(entry.getKey()) && this.f82204b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f82203a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f82204b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f82203a.hashCode() ^ this.f82204b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = (V) m.this.put(this.f82203a, v10);
            this.f82204b = v10;
            return v11;
        }

        public String toString() {
            return this.f82203a + "=" + this.f82204b;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.m$m, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocalCache.java */
    static class C0858m<K, V> implements a0<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile a0<K, V> f82206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final m2<V> f82207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final q0 f82208c;

        public C0858m() {
            this(m.P());
        }

        public static /* synthetic */ Object g(C0858m c0858m, Object obj) {
            c0858m.l(obj);
            return obj;
        }

        private t1<V> i(Throwable t10) {
            return h1.n(t10);
        }

        @Override // com.google.common.cache.m.a0
        public boolean a() {
            return true;
        }

        @Override // com.google.common.cache.m.a0
        public int b() {
            return this.f82206a.b();
        }

        @Override // com.google.common.cache.m.a0
        public com.google.common.cache.t<K, V> c() {
            return null;
        }

        @Override // com.google.common.cache.m.a0
        public void d(@tb.a V newValue) {
            if (newValue != null) {
                l(newValue);
            } else {
                this.f82206a = m.P();
            }
        }

        @Override // com.google.common.cache.m.a0
        public V e() throws ExecutionException {
            return (V) d3.f(this.f82207b);
        }

        @Override // com.google.common.cache.m.a0
        public a0<K, V> f(ReferenceQueue<V> queue, @tb.a V value, com.google.common.cache.t<K, V> entry) {
            return this;
        }

        @Override // com.google.common.cache.m.a0
        public V get() {
            return this.f82206a.get();
        }

        public long h() {
            return this.f82208c.g(TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.m.a0
        public boolean isActive() {
            return this.f82206a.isActive();
        }

        public a0<K, V> j() {
            return this.f82206a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public t1<V> k(K key, CacheLoader<? super K, V> loader) {
            try {
                this.f82208c.k();
                V v10 = this.f82206a.get();
                if (v10 == null) {
                    Object objD = loader.d(key);
                    return l(objD) ? this.f82207b : h1.o(objD);
                }
                t1 t1VarF = loader.f(key, v10);
                return t1VarF == null ? h1.o(null) : h1.z(t1VarF, new com.google.common.base.t() { // from class: com.google.common.cache.n
                    @Override // com.google.common.base.t
                    public final Object apply(Object obj) {
                        this.f82261a.l(obj);
                        return obj;
                    }
                }, a2.c());
            } catch (Throwable th) {
                t1<V> t1VarN = m(th) ? this.f82207b : h1.n(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return t1VarN;
            }
        }

        @y5.a
        public boolean l(@tb.a V newValue) {
            return this.f82207b.set(newValue);
        }

        @y5.a
        public boolean m(Throwable t10) {
            return this.f82207b.setException(t10);
        }

        public C0858m(a0<K, V> oldValue) {
            this.f82207b = m2.a();
            this.f82208c = q0.e();
            this.f82206a = oldValue;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class n<K, V> extends o<K, V> implements com.google.common.cache.l<K, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f82209c = 1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(com.google.common.cache.d<? super K, ? super V> builder, CacheLoader<? super K, V> loader) {
            super(new m(builder, loader), null);
            loader.getClass();
        }

        private void a(ObjectInputStream in) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        @Override // com.google.common.cache.l
        @y5.a
        public V I2(K key) {
            try {
                return get(key);
            } catch (ExecutionException e10) {
                throw new UncheckedExecutionException(e10.getCause());
            }
        }

        @Override // com.google.common.cache.l
        public m6<K, V> V2(Iterable<? extends K> keys) throws ExecutionException {
            return this.f82211a.n(keys);
        }

        @Override // com.google.common.cache.l, com.google.common.base.t
        public final V apply(K key) {
            return I2(key);
        }

        @Override // com.google.common.cache.m.o
        Object b() {
            return new l(this.f82211a);
        }

        @Override // com.google.common.cache.l
        public V get(K key) throws ExecutionException {
            return this.f82211a.s(key);
        }

        @Override // com.google.common.cache.l
        public void y4(K key) {
            this.f82211a.L(key);
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class o<K, V> implements com.google.common.cache.c<K, V>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82210b = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m<K, V> f82211a;

        /* JADX INFO: compiled from: LocalCache.java */
        class a extends CacheLoader<Object, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Callable f82212a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o f82213b;

            a(final o this$0, final Callable val$valueLoader) {
                this.f82212a = val$valueLoader;
                this.f82213b = this$0;
            }

            @Override // com.google.common.cache.CacheLoader
            public V d(Object obj) throws Exception {
                return (V) this.f82212a.call();
            }
        }

        /* synthetic */ o(m mVar, a aVar) {
            this(mVar);
        }

        private void a(ObjectInputStream in) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        @Override // com.google.common.cache.c
        public V E0(K key, final Callable<? extends V> valueLoader) throws ExecutionException {
            valueLoader.getClass();
            return this.f82211a.m(key, new a(this, valueLoader));
        }

        @Override // com.google.common.cache.c
        public com.google.common.cache.g E2() {
            a.C0854a c0854a = new a.C0854a();
            c0854a.g(this.f82211a.f82153r);
            for (r<K, V> rVar : this.f82211a.f82138c) {
                c0854a.g(rVar.f82241n);
            }
            return c0854a.f();
        }

        @Override // com.google.common.cache.c
        @tb.a
        public V I1(Object key) {
            return this.f82211a.q(key);
        }

        @Override // com.google.common.cache.c
        public void J1(Iterable<?> keys) {
            this.f82211a.u(keys);
        }

        @Override // com.google.common.cache.c
        public void L3(Object key) {
            key.getClass();
            this.f82211a.remove(key);
        }

        Object b() {
            return new p(this.f82211a);
        }

        @Override // com.google.common.cache.c
        public ConcurrentMap<K, V> e() {
            return this.f82211a;
        }

        @Override // com.google.common.cache.c
        public void put(K key, V value) {
            this.f82211a.put(key, value);
        }

        @Override // com.google.common.cache.c
        public void putAll(Map<? extends K, ? extends V> m10) {
            this.f82211a.putAll(m10);
        }

        @Override // com.google.common.cache.c
        public void q0() throws Throwable {
            this.f82211a.clear();
        }

        @Override // com.google.common.cache.c
        public long size() {
            return this.f82211a.y();
        }

        @Override // com.google.common.cache.c
        public m6<K, V> u2(Iterable<?> keys) {
            return this.f82211a.o(keys);
        }

        @Override // com.google.common.cache.c
        public void w() {
            this.f82211a.a();
        }

        o(com.google.common.cache.d<? super K, ? super V> builder) {
            this(new m(builder, null));
        }

        private o(m<K, V> localCache) {
            this.f82211a = localCache;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    private enum q implements com.google.common.cache.t<Object, Object> {
        INSTANCE;

        private static /* synthetic */ q[] a() {
            return new q[]{INSTANCE};
        }

        @Override // com.google.common.cache.t
        @tb.a
        public com.google.common.cache.t<Object, Object> F() {
            return null;
        }

        @Override // com.google.common.cache.t
        public int G() {
            return 0;
        }

        @Override // com.google.common.cache.t
        @tb.a
        public a0<Object, Object> H() {
            return null;
        }

        @Override // com.google.common.cache.t
        public void I(com.google.common.cache.t<Object, Object> previous) {
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<Object, Object> J() {
            return this;
        }

        @Override // com.google.common.cache.t
        public void K(a0<Object, Object> valueReference) {
        }

        @Override // com.google.common.cache.t
        public long L() {
            return 0L;
        }

        @Override // com.google.common.cache.t
        public void M(long time) {
        }

        @Override // com.google.common.cache.t
        public void N(long time) {
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<Object, Object> O() {
            return this;
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<Object, Object> P() {
            return this;
        }

        @Override // com.google.common.cache.t
        public com.google.common.cache.t<Object, Object> Q() {
            return this;
        }

        @Override // com.google.common.cache.t
        public long R() {
            return 0L;
        }

        @Override // com.google.common.cache.t
        public void S(com.google.common.cache.t<Object, Object> next) {
        }

        @Override // com.google.common.cache.t
        public void T(com.google.common.cache.t<Object, Object> next) {
        }

        @Override // com.google.common.cache.t
        public void U(com.google.common.cache.t<Object, Object> previous) {
        }

        @Override // com.google.common.cache.t
        @tb.a
        public Object getKey() {
            return null;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class r<K, V> extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final m<K, V> f82228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile int f82229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.a("this")
        long f82230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f82231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f82232e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        volatile AtomicReferenceArray<com.google.common.cache.t<K, V>> f82233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final long f82234g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @tb.a
        final ReferenceQueue<K> f82235h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @tb.a
        final ReferenceQueue<V> f82236i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Queue<com.google.common.cache.t<K, V>> f82237j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicInteger f82238k = new AtomicInteger();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @z5.a("this")
        final Queue<com.google.common.cache.t<K, V>> f82239l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @z5.a("this")
        final Queue<com.google.common.cache.t<K, V>> f82240m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final a.b f82241n;

        r(m<K, V> mVar, int i10, long j10, a.b bVar) {
            this.f82228a = mVar;
            this.f82234g = j10;
            bVar.getClass();
            this.f82241n = bVar;
            z(F(i10));
            this.f82235h = mVar.U() ? new ReferenceQueue<>() : null;
            this.f82236i = mVar.V() ? new ReferenceQueue<>() : null;
            this.f82237j = mVar.S() ? new ConcurrentLinkedQueue() : (Queue<com.google.common.cache.t<K, V>>) m.D;
            this.f82239l = mVar.X() ? new k0() : (Queue<com.google.common.cache.t<K, V>>) m.D;
            this.f82240m = mVar.S() ? new e() : (Queue<com.google.common.cache.t<K, V>>) m.D;
        }

        public static /* synthetic */ void a(r rVar, Object obj, int i10, C0858m c0858m, t1 t1Var) {
            rVar.getClass();
            try {
                rVar.t(obj, i10, c0858m, t1Var);
            } catch (Throwable th) {
                m.B.log(Level.WARNING, "Exception thrown during refresh", th);
                c0858m.m(th);
            }
        }

        /* JADX WARN: Finally extract failed */
        @tb.a
        C0858m<K, V> A(K k10, int i10, boolean z10) {
            lock();
            try {
                long jA = this.f82228a.f82151p.a();
                I(jA);
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = (atomicReferenceArray.length() - 1) & i10;
                com.google.common.cache.t<K, V> tVar = (com.google.common.cache.t) atomicReferenceArray.get(length);
                for (com.google.common.cache.t tVarF = tVar; tVarF != null; tVarF = tVarF.F()) {
                    Object key = tVarF.getKey();
                    if (tVarF.G() == i10 && key != null && this.f82228a.f82140e.d(k10, key)) {
                        a0<K, V> a0VarH = tVarF.H();
                        if (!a0VarH.a() && (!z10 || jA - tVarF.L() >= this.f82228a.f82148m)) {
                            this.f82231d++;
                            C0858m<K, V> c0858m = new C0858m<>(a0VarH);
                            tVarF.K(c0858m);
                            unlock();
                            H();
                            return c0858m;
                        }
                        unlock();
                        H();
                        return null;
                    }
                }
                this.f82231d++;
                C0858m<K, V> c0858m2 = new C0858m<>();
                com.google.common.cache.t<K, V> tVarE = E(k10, i10, tVar);
                tVarE.K(c0858m2);
                atomicReferenceArray.set(length, tVarE);
                unlock();
                H();
                return c0858m2;
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        t1<V> B(final K key, final int hash, final C0858m<K, V> loadingValueReference, CacheLoader<? super K, V> loader) {
            final t1<V> t1VarK = loadingValueReference.k(key, loader);
            t1VarK.addListener(new Runnable() { // from class: com.google.common.cache.o
                @Override // java.lang.Runnable
                public final void run() {
                    m.r.a(this.f82262a, key, hash, loadingValueReference, t1VarK);
                }
            }, a2.c());
            return t1VarK;
        }

        V C(K key, int hash, C0858m<K, V> loadingValueReference, CacheLoader<? super K, V> loader) throws ExecutionException {
            return t(key, hash, loadingValueReference, loadingValueReference.k(key, loader));
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
        
            if (r2 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
        
            r13 = new com.google.common.cache.m.C0858m<>();
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
        
            if (r12 != null) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
        
            r12 = E(r16, r3, r11);
            r12.K(r13);
            r9.set(r10, r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
        
            r12.K(r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
        
            unlock();
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
        
            if (r2 == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00bf, code lost:
        
            monitor-enter(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
        
            r0 = C(r16, r3, r13, r18);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
        
            monitor-exit(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d1, code lost:
        
            r15.f82241n.d(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00d6, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
        
            return g0(r12, r16, r14);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        V D(K key, int hash, CacheLoader<? super K, V> loader) throws ExecutionException {
            boolean z10;
            a0<K, V> a0VarH;
            int i10 = hash;
            lock();
            try {
                long jA = this.f82228a.f82151p.a();
                I(jA);
                int i11 = this.f82229b - 1;
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = i10 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                com.google.common.cache.t<K, V> tVarE = tVar;
                while (true) {
                    C0858m<K, V> c0858m = null;
                    if (tVarE == null) {
                        z10 = true;
                        a0VarH = null;
                        break;
                    }
                    long j10 = jA;
                    K key2 = tVarE.getKey();
                    if (tVarE.G() == i10 && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                        a0VarH = tVarE.H();
                        if (a0VarH.a()) {
                            z10 = false;
                        } else {
                            V v10 = a0VarH.get();
                            if (v10 == null) {
                                n(key2, i10, v10, a0VarH.b(), com.google.common.cache.u.COLLECTED);
                                i10 = hash;
                            } else {
                                if (!this.f82228a.v(tVarE, j10)) {
                                    M(tVarE, j10);
                                    this.f82241n.a(1);
                                    unlock();
                                    H();
                                    return v10;
                                }
                                i10 = hash;
                                n(key2, i10, v10, a0VarH.b(), com.google.common.cache.u.EXPIRED);
                            }
                            this.f82239l.remove(tVarE);
                            this.f82240m.remove(tVarE);
                            this.f82229b = i11;
                            z10 = true;
                        }
                    } else {
                        tVarE = tVarE.F();
                        jA = j10;
                    }
                }
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        @z5.a("this")
        com.google.common.cache.t<K, V> E(K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            f fVar = this.f82228a.f82152q;
            key.getClass();
            return fVar.f(this, key, hash, next);
        }

        AtomicReferenceArray<com.google.common.cache.t<K, V>> F(int size) {
            return new AtomicReferenceArray<>(size);
        }

        void G() {
            if ((this.f82238k.incrementAndGet() & 63) == 0) {
                b();
            }
        }

        void H() {
            a0();
        }

        @z5.a("this")
        void I(long now) {
            Z(now);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
        
            unlock();
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
        
            return null;
         */
        @tb.a
        @y5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        V J(K key, int hash, V value, boolean onlyIfAbsent) {
            com.google.common.cache.t<K, V> tVar;
            int i10;
            lock();
            try {
                long jA = this.f82228a.f82151p.a();
                I(jA);
                if (this.f82229b + 1 > this.f82232e) {
                    p();
                }
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = hash & (atomicReferenceArray.length() - 1);
                com.google.common.cache.t<K, V> tVar2 = atomicReferenceArray.get(length);
                com.google.common.cache.t<K, V> tVarF = tVar2;
                while (true) {
                    if (tVarF == null) {
                        this.f82231d++;
                        com.google.common.cache.t<K, V> tVarE = E(key, hash, tVar2);
                        c0(tVarE, key, value, jA);
                        atomicReferenceArray.set(length, tVarE);
                        this.f82229b++;
                        o(tVarE);
                        break;
                    }
                    K key2 = tVarF.getKey();
                    if (tVarF.G() == hash && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                        a0<K, V> a0VarH = tVarF.H();
                        V v10 = a0VarH.get();
                        if (v10 != null) {
                            long j10 = jA;
                            com.google.common.cache.t<K, V> tVar3 = tVarF;
                            if (onlyIfAbsent) {
                                M(tVar3, j10);
                                unlock();
                                H();
                                return v10;
                            }
                            this.f82231d++;
                            n(key, hash, v10, a0VarH.b(), com.google.common.cache.u.REPLACED);
                            c0(tVar3, key, value, j10);
                            o(tVar3);
                            unlock();
                            H();
                            return v10;
                        }
                        this.f82231d++;
                        if (a0VarH.isActive()) {
                            n(key, hash, v10, a0VarH.b(), com.google.common.cache.u.COLLECTED);
                            com.google.common.cache.t<K, V> tVar4 = tVarF;
                            c0(tVar4, key, value, jA);
                            i10 = this.f82229b;
                            tVar = tVar4;
                        } else {
                            com.google.common.cache.t<K, V> tVar5 = tVarF;
                            c0(tVar5, key, value, jA);
                            tVar = tVar5;
                            i10 = this.f82229b + 1;
                        }
                        this.f82229b = i10;
                        o(tVar);
                    } else {
                        long j11 = jA;
                        tVarF = tVarF.F();
                        jA = j11;
                    }
                }
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        @y5.a
        boolean K(com.google.common.cache.t<K, V> entry, int hash) throws Throwable {
            AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray;
            int length;
            com.google.common.cache.t<K, V> tVar;
            com.google.common.cache.t<K, V> tVarF;
            lock();
            try {
                atomicReferenceArray = this.f82233f;
                length = (atomicReferenceArray.length() - 1) & hash;
                tVar = atomicReferenceArray.get(length);
                tVarF = tVar;
            } catch (Throwable th) {
                th = th;
            }
            while (tVarF != null) {
                if (tVarF == entry) {
                    this.f82231d++;
                    com.google.common.cache.t<K, V> tVarW = W(tVar, tVarF, tVarF.getKey(), hash, tVarF.H().get(), tVarF.H(), com.google.common.cache.u.COLLECTED);
                    int i10 = this.f82229b - 1;
                    atomicReferenceArray.set(length, tVarW);
                    this.f82229b = i10;
                    unlock();
                    H();
                    return true;
                }
                int i11 = hash;
                try {
                    tVarF = tVarF.F();
                    hash = i11;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                unlock();
                H();
                throw th3;
            }
            unlock();
            H();
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
        
            if (r6.H() != r15) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            r12.f82231d++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
        
            r13 = W(r5, r6, r7, r14, r15.get(), r15, com.google.common.cache.u.COLLECTED);
            r14 = r12.f82229b - 1;
            r0.set(r1, r13);
            r12.f82229b = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        
            unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            if (isHeldByCurrentThread() != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
        
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        
            unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
        
            if (isHeldByCurrentThread() != false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
        
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
        
            return false;
         */
        @y5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        boolean L(K key, int hash, a0<K, V> valueReference) throws Throwable {
            com.google.common.cache.t<K, V> tVarF;
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                tVarF = tVar;
            } catch (Throwable th) {
                th = th;
            }
            while (true) {
                if (tVarF != null) {
                    K key2 = tVarF.getKey();
                    if (tVarF.G() == hash && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                        break;
                    }
                    int i10 = hash;
                    a0<K, V> a0Var = valueReference;
                    try {
                        tVarF = tVarF.F();
                        hash = i10;
                        valueReference = a0Var;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    th = th2;
                    Throwable th3 = th;
                    unlock();
                    if (isHeldByCurrentThread()) {
                        throw th3;
                    }
                    H();
                    throw th3;
                }
                unlock();
                if (!isHeldByCurrentThread()) {
                    H();
                }
            }
            return false;
        }

        @z5.a("this")
        void M(com.google.common.cache.t<K, V> entry, long now) {
            if (this.f82228a.I()) {
                entry.M(now);
            }
            this.f82240m.add(entry);
        }

        void N(com.google.common.cache.t<K, V> entry, long now) {
            if (this.f82228a.I()) {
                entry.M(now);
            }
            this.f82237j.add(entry);
        }

        @z5.a("this")
        void O(com.google.common.cache.t<K, V> entry, int weight, long now) {
            k();
            this.f82230c += (long) weight;
            if (this.f82228a.I()) {
                entry.M(now);
            }
            if (this.f82228a.K()) {
                entry.N(now);
            }
            this.f82240m.add(entry);
            this.f82239l.add(entry);
        }

        @tb.a
        @y5.a
        V P(K k10, int i10, CacheLoader<? super K, V> cacheLoader, boolean z10) {
            C0858m<K, V> c0858mA = A(k10, i10, z10);
            if (c0858mA == null) {
                return null;
            }
            t1<V> t1VarB = B(k10, i10, c0858mA, cacheLoader);
            if (!t1VarB.isDone()) {
                return null;
            }
            try {
                return (V) d3.f(t1VarB);
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.H();
            r8 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r8 == null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r12 = com.google.common.cache.u.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r12 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r9.isActive() == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            r12 = com.google.common.cache.u.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            r11.f82231d++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        
            r12 = W(r4, r5, r6, r13, r8, r9, r10);
            r13 = r11.f82229b - 1;
            r0.set(r1, r12);
            r11.f82229b = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
        
            unlock();
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        
            return r8;
         */
        @tb.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        V Q(Object key, int hash) throws Throwable {
            com.google.common.cache.t<K, V> tVarF;
            lock();
            try {
                I(this.f82228a.f82151p.a());
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                tVarF = tVar;
            } catch (Throwable th) {
                th = th;
            }
            while (true) {
                if (tVarF == null) {
                    break;
                }
                K key2 = tVarF.getKey();
                if (tVarF.G() == hash && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                    break;
                }
                int i10 = hash;
                try {
                    tVarF = tVarF.F();
                    hash = i10;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                unlock();
                H();
                throw th3;
            }
            unlock();
            H();
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.H();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.f82228a.f82141f.d(r15, r9) == false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.u.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
        
            r11 = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            r13 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            if (r9 != null) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
        
            if (r10.isActive() == false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            r13 = com.google.common.cache.u.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            r12.f82231d++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        
            r13 = W(r5, r6, r7, r14, r9, r10, r11);
            r14 = r12.f82229b - 1;
            r0.set(r1, r13);
            r12.f82229b = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
        
            if (r11 != com.google.common.cache.u.EXPLICIT) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
        
            unlock();
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        
            return r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        boolean R(Object key, int hash, Object value) throws Throwable {
            com.google.common.cache.t<K, V> tVarF;
            lock();
            try {
                I(this.f82228a.f82151p.a());
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                boolean z10 = true;
                int length = (atomicReferenceArray.length() - 1) & hash;
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                tVarF = tVar;
            } catch (Throwable th) {
                th = th;
            }
            while (true) {
                if (tVarF == null) {
                    break;
                }
                K key2 = tVarF.getKey();
                if (tVarF.G() == hash && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                    break;
                }
                int i10 = hash;
                try {
                    tVarF = tVarF.F();
                    hash = i10;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                unlock();
                H();
                throw th3;
            }
            unlock();
            H();
            return false;
        }

        @z5.a("this")
        void S(com.google.common.cache.t<K, V> entry) {
            n(entry.getKey(), entry.G(), entry.H().get(), entry.H().b(), com.google.common.cache.u.COLLECTED);
            this.f82239l.remove(entry);
            this.f82240m.remove(entry);
        }

        @com.google.common.annotations.e
        @z5.a("this")
        @y5.a
        boolean T(com.google.common.cache.t<K, V> entry, int hash, com.google.common.cache.u cause) {
            AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
            int length = (atomicReferenceArray.length() - 1) & hash;
            com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
            for (com.google.common.cache.t<K, V> tVarF = tVar; tVarF != null; tVarF = tVarF.F()) {
                if (tVarF == entry) {
                    this.f82231d++;
                    com.google.common.cache.t<K, V> tVarW = W(tVar, tVarF, tVarF.getKey(), hash, tVarF.H().get(), tVarF.H(), cause);
                    int i10 = this.f82229b - 1;
                    atomicReferenceArray.set(length, tVarW);
                    this.f82229b = i10;
                    return true;
                }
            }
            return false;
        }

        @z5.a("this")
        @tb.a
        com.google.common.cache.t<K, V> U(com.google.common.cache.t<K, V> first, com.google.common.cache.t<K, V> entry) {
            int i10 = this.f82229b;
            com.google.common.cache.t<K, V> tVarF = entry.F();
            while (first != entry) {
                com.google.common.cache.t<K, V> tVarI = i(first, tVarF);
                if (tVarI != null) {
                    tVarF = tVarI;
                } else {
                    S(first);
                    i10--;
                }
                first = first.F();
            }
            this.f82229b = i10;
            return tVarF;
        }

        @y5.a
        boolean V(K key, int hash, C0858m<K, V> valueReference) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                com.google.common.cache.t<K, V> tVarF = tVar;
                while (true) {
                    if (tVarF == null) {
                        break;
                    }
                    K key2 = tVarF.getKey();
                    if (tVarF.G() != hash || key2 == null || !this.f82228a.f82140e.d(key, key2)) {
                        tVarF = tVarF.F();
                    } else if (tVarF.H() == valueReference) {
                        if (valueReference.isActive()) {
                            tVarF.K(valueReference.j());
                        } else {
                            atomicReferenceArray.set(length, U(tVar, tVarF));
                        }
                        unlock();
                        H();
                        return true;
                    }
                }
                unlock();
                H();
                return false;
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        @z5.a("this")
        @tb.a
        com.google.common.cache.t<K, V> W(com.google.common.cache.t<K, V> first, com.google.common.cache.t<K, V> entry, @tb.a K key, int hash, V value, a0<K, V> valueReference, com.google.common.cache.u cause) {
            n(key, hash, value, valueReference.b(), cause);
            this.f82239l.remove(entry);
            this.f82240m.remove(entry);
            if (!valueReference.a()) {
                return U(first, entry);
            }
            valueReference.d(null);
            return first;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            return null;
         */
        @tb.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        V X(K key, int hash, V newValue) {
            lock();
            try {
                long jA = this.f82228a.f82151p.a();
                I(jA);
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = hash & (atomicReferenceArray.length() - 1);
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                com.google.common.cache.t<K, V> tVarF = tVar;
                while (true) {
                    if (tVarF == null) {
                        break;
                    }
                    K key2 = tVarF.getKey();
                    if (tVarF.G() == hash && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                        long j10 = jA;
                        a0<K, V> a0VarH = tVarF.H();
                        V v10 = a0VarH.get();
                        if (v10 != null) {
                            com.google.common.cache.t<K, V> tVar2 = tVarF;
                            this.f82231d++;
                            n(key, hash, v10, a0VarH.b(), com.google.common.cache.u.REPLACED);
                            c0(tVar2, key, newValue, j10);
                            o(tVar2);
                            unlock();
                            H();
                            return v10;
                        }
                        if (a0VarH.isActive()) {
                            this.f82231d++;
                            com.google.common.cache.t<K, V> tVarW = W(tVar, tVarF, key2, hash, v10, a0VarH, com.google.common.cache.u.COLLECTED);
                            int i10 = this.f82229b - 1;
                            atomicReferenceArray.set(length, tVarW);
                            this.f82229b = i10;
                        }
                    } else {
                        com.google.common.cache.t<K, V> tVar3 = tVar;
                        long j11 = jA;
                        tVarF = tVarF.F();
                        tVar = tVar3;
                        jA = j11;
                    }
                }
            } finally {
                unlock();
                H();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        boolean Y(K key, int hash, V oldValue, V newValue) {
            int i10 = hash;
            lock();
            try {
                long jA = this.f82228a.f82151p.a();
                I(jA);
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = i10 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                com.google.common.cache.t<K, V> tVarF = tVar;
                while (true) {
                    if (tVarF == null) {
                        break;
                    }
                    com.google.common.cache.t<K, V> tVar2 = tVarF;
                    K key2 = tVar2.getKey();
                    if (tVar2.G() == i10 && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                        long j10 = jA;
                        a0<K, V> a0VarH = tVar2.H();
                        V v10 = a0VarH.get();
                        if (v10 == null) {
                            if (a0VarH.isActive()) {
                                this.f82231d++;
                                com.google.common.cache.t<K, V> tVarW = W(tVar, tVar2, key2, i10, v10, a0VarH, com.google.common.cache.u.COLLECTED);
                                int i11 = this.f82229b - 1;
                                atomicReferenceArray.set(length, tVarW);
                                this.f82229b = i11;
                            }
                        } else {
                            if (this.f82228a.f82141f.d(oldValue, v10)) {
                                this.f82231d++;
                                n(key, hash, v10, a0VarH.b(), com.google.common.cache.u.REPLACED);
                                c0(tVar2, key, newValue, j10);
                                o(tVar2);
                                return true;
                            }
                            M(tVar2, j10);
                        }
                    } else {
                        com.google.common.cache.t<K, V> tVar3 = tVar;
                        long j11 = jA;
                        tVarF = tVar2.F();
                        tVar = tVar3;
                        i10 = hash;
                        jA = j11;
                    }
                }
            } finally {
                unlock();
                H();
            }
        }

        void Z(long now) {
            if (tryLock()) {
                try {
                    l();
                    q(now);
                    this.f82238k.set(0);
                } finally {
                    unlock();
                }
            }
        }

        void a0() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.f82228a.F();
        }

        void b() {
            Z(this.f82228a.f82151p.a());
            a0();
        }

        V b0(com.google.common.cache.t<K, V> entry, K key, int hash, V oldValue, long now, CacheLoader<? super K, V> loader) {
            V vP;
            return (!this.f82228a.M() || now - entry.L() <= this.f82228a.f82148m || entry.H().a() || (vP = P(key, hash, loader, true)) == null) ? oldValue : vP;
        }

        void c() throws Throwable {
            if (this.f82229b == 0) {
                return;
            }
            lock();
            try {
                I(this.f82228a.f82151p.a());
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                    for (com.google.common.cache.t<K, V> tVarF = atomicReferenceArray.get(i10); tVarF != null; tVarF = tVarF.F()) {
                        if (tVarF.H().isActive()) {
                            K key = tVarF.getKey();
                            V v10 = tVarF.H().get();
                            try {
                                n(key, tVarF.G(), v10, tVarF.H().b(), (key == null || v10 == null) ? com.google.common.cache.u.COLLECTED : com.google.common.cache.u.EXPLICIT);
                            } catch (Throwable th) {
                                th = th;
                                unlock();
                                H();
                                throw th;
                            }
                        }
                    }
                }
                for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                    atomicReferenceArray.set(i11, null);
                }
                e();
                this.f82239l.clear();
                this.f82240m.clear();
                this.f82238k.set(0);
                this.f82231d++;
                this.f82229b = 0;
                unlock();
                H();
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @z5.a("this")
        void c0(com.google.common.cache.t<K, V> entry, K key, V value, long now) {
            a0<K, V> a0VarH = entry.H();
            this.f82228a.f82145j.getClass();
            entry.K(this.f82228a.f82143h.c(this, entry, value, 1));
            O(entry, 1, now);
            a0VarH.d(value);
        }

        void d() {
            while (this.f82235h.poll() != null) {
            }
        }

        @y5.a
        boolean d0(K key, int hash, C0858m<K, V> oldValueReference, V newValue) {
            lock();
            try {
                long jA = this.f82228a.f82151p.a();
                I(jA);
                int i10 = this.f82229b + 1;
                if (i10 > this.f82232e) {
                    p();
                    i10 = this.f82229b + 1;
                }
                AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                int length = hash & (atomicReferenceArray.length() - 1);
                com.google.common.cache.t<K, V> tVar = atomicReferenceArray.get(length);
                com.google.common.cache.t<K, V> tVarF = tVar;
                while (true) {
                    if (tVarF == null) {
                        this.f82231d++;
                        com.google.common.cache.t<K, V> tVarE = E(key, hash, tVar);
                        c0(tVarE, key, newValue, jA);
                        atomicReferenceArray.set(length, tVarE);
                        this.f82229b = i10;
                        o(tVarE);
                        break;
                    }
                    K key2 = tVarF.getKey();
                    if (tVarF.G() == hash && key2 != null && this.f82228a.f82140e.d(key, key2)) {
                        a0<K, V> a0VarH = tVarF.H();
                        V v10 = a0VarH.get();
                        if (oldValueReference != a0VarH && (v10 != null || a0VarH == m.C)) {
                            n(key, hash, newValue, 0, com.google.common.cache.u.REPLACED);
                            unlock();
                            H();
                            return false;
                        }
                        this.f82231d++;
                        if (oldValueReference.isActive()) {
                            n(key, hash, v10, oldValueReference.b(), v10 == null ? com.google.common.cache.u.COLLECTED : com.google.common.cache.u.REPLACED);
                            i10--;
                        }
                        com.google.common.cache.t<K, V> tVar2 = tVarF;
                        c0(tVar2, key, newValue, jA);
                        this.f82229b = i10;
                        o(tVar2);
                    } else {
                        tVarF = tVarF.F();
                    }
                }
                unlock();
                H();
                return true;
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        void e() {
            if (this.f82228a.U()) {
                d();
            }
            if (this.f82228a.V()) {
                f();
            }
        }

        void e0() {
            if (tryLock()) {
                try {
                    l();
                } finally {
                    unlock();
                }
            }
        }

        void f() {
            while (this.f82236i.poll() != null) {
            }
        }

        void f0(long now) {
            if (tryLock()) {
                try {
                    q(now);
                } finally {
                    unlock();
                }
            }
        }

        boolean g(Object key, int hash) {
            try {
                if (this.f82229b == 0) {
                    return false;
                }
                com.google.common.cache.t<K, V> tVarW = w(key, hash, this.f82228a.f82151p.a());
                if (tVarW == null) {
                    return false;
                }
                return tVarW.H().get() != null;
            } finally {
                G();
            }
        }

        V g0(com.google.common.cache.t<K, V> e10, K key, a0<K, V> valueReference) throws ExecutionException {
            if (!valueReference.a()) {
                throw new AssertionError();
            }
            com.google.common.base.j0.x0(!Thread.holdsLock(e10), "Recursive load of: %s", key);
            try {
                V vE = valueReference.e();
                if (vE != null) {
                    N(e10, this.f82228a.f82151p.a());
                    return vE;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + key + ".");
            } finally {
                this.f82241n.d(1);
            }
        }

        @com.google.common.annotations.e
        boolean h(Object value) {
            try {
                if (this.f82229b != 0) {
                    long jA = this.f82228a.f82151p.a();
                    AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
                    int length = atomicReferenceArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        for (com.google.common.cache.t<K, V> tVarF = atomicReferenceArray.get(i10); tVarF != null; tVarF = tVarF.F()) {
                            V vX = x(tVarF, jA);
                            if (vX != null && this.f82228a.f82141f.d(value, vX)) {
                                G();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                G();
            }
        }

        @z5.a("this")
        @tb.a
        com.google.common.cache.t<K, V> i(com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext) {
            K key = original.getKey();
            if (key == null) {
                return null;
            }
            a0<K, V> a0VarH = original.H();
            V v10 = a0VarH.get();
            if (v10 == null && a0VarH.isActive()) {
                return null;
            }
            com.google.common.cache.t<K, V> tVarC = this.f82228a.f82152q.c(this, original, newNext, key);
            tVarC.K(a0VarH.f(this.f82236i, v10, tVarC));
            return tVarC;
        }

        @z5.a("this")
        void j() throws Throwable {
            int i10 = 0;
            do {
                Reference<? extends K> referencePoll = this.f82235h.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f82228a.G((com.google.common.cache.t) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        @z5.a("this")
        void k() {
            while (true) {
                com.google.common.cache.t<K, V> tVarPoll = this.f82237j.poll();
                if (tVarPoll == null) {
                    return;
                }
                if (this.f82240m.contains(tVarPoll)) {
                    this.f82240m.add(tVarPoll);
                }
            }
        }

        @z5.a("this")
        void l() throws Throwable {
            if (this.f82228a.U()) {
                j();
            }
            if (this.f82228a.V()) {
                m();
            }
        }

        @z5.a("this")
        void m() throws Throwable {
            int i10 = 0;
            do {
                Reference<? extends V> referencePoll = this.f82236i.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f82228a.H((a0) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        @z5.a("this")
        void n(@tb.a K key, int hash, @tb.a V value, int weight, com.google.common.cache.u cause) {
            this.f82230c -= (long) weight;
            if (cause.b()) {
                this.f82241n.b();
            }
            if (this.f82228a.f82149n != m.D) {
                this.f82228a.f82149n.offer(com.google.common.cache.z.a(key, value, cause));
            }
        }

        @z5.a("this")
        void o(com.google.common.cache.t<K, V> newest) {
            if (this.f82228a.i()) {
                k();
                if (newest.H().b() > this.f82234g && !T(newest, newest.G(), com.google.common.cache.u.SIZE)) {
                    throw new AssertionError();
                }
                while (this.f82230c > this.f82234g) {
                    com.google.common.cache.t<K, V> tVarY = y();
                    if (!T(tVarY, tVarY.G(), com.google.common.cache.u.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        @z5.a("this")
        void p() {
            AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = this.f82233f;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f82229b;
            AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArrayF = F(length << 1);
            this.f82232e = (atomicReferenceArrayF.length() * 3) / 4;
            int length2 = atomicReferenceArrayF.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                com.google.common.cache.t<K, V> tVarF = atomicReferenceArray.get(i11);
                if (tVarF != null) {
                    com.google.common.cache.t<K, V> tVarF2 = tVarF.F();
                    int iG = tVarF.G() & length2;
                    if (tVarF2 == null) {
                        atomicReferenceArrayF.set(iG, tVarF);
                    } else {
                        com.google.common.cache.t<K, V> tVar = tVarF;
                        while (tVarF2 != null) {
                            int iG2 = tVarF2.G() & length2;
                            if (iG2 != iG) {
                                tVar = tVarF2;
                                iG = iG2;
                            }
                            tVarF2 = tVarF2.F();
                        }
                        atomicReferenceArrayF.set(iG, tVar);
                        while (tVarF != tVar) {
                            int iG3 = tVarF.G() & length2;
                            com.google.common.cache.t<K, V> tVarI = i(tVarF, atomicReferenceArrayF.get(iG3));
                            if (tVarI != null) {
                                atomicReferenceArrayF.set(iG3, tVarI);
                            } else {
                                S(tVarF);
                                i10--;
                            }
                            tVarF = tVarF.F();
                        }
                    }
                }
            }
            this.f82233f = atomicReferenceArrayF;
            this.f82229b = i10;
        }

        @z5.a("this")
        void q(long now) {
            com.google.common.cache.t<K, V> tVarPeek;
            com.google.common.cache.t<K, V> tVarPeek2;
            k();
            do {
                tVarPeek = this.f82239l.peek();
                if (tVarPeek == null || !this.f82228a.v(tVarPeek, now)) {
                    do {
                        tVarPeek2 = this.f82240m.peek();
                        if (tVarPeek2 == null || !this.f82228a.v(tVarPeek2, now)) {
                            return;
                        }
                    } while (T(tVarPeek2, tVarPeek2.G(), com.google.common.cache.u.EXPIRED));
                    throw new AssertionError();
                }
            } while (T(tVarPeek, tVarPeek.G(), com.google.common.cache.u.EXPIRED));
            throw new AssertionError();
        }

        @tb.a
        V r(Object key, int hash) {
            try {
                if (this.f82229b != 0) {
                    long jA = this.f82228a.f82151p.a();
                    com.google.common.cache.t<K, V> tVarW = w(key, hash, jA);
                    if (tVarW == null) {
                        G();
                        return null;
                    }
                    V v10 = tVarW.H().get();
                    if (v10 != null) {
                        N(tVarW, jA);
                        V vB0 = b0(tVarW, tVarW.getKey(), hash, v10, jA, this.f82228a.f82154s);
                        G();
                        return vB0;
                    }
                    e0();
                }
                G();
                return null;
            } catch (Throwable th) {
                G();
                throw th;
            }
        }

        @y5.a
        V s(K key, int hash, CacheLoader<? super K, V> loader) throws Throwable {
            K k10;
            int i10;
            CacheLoader<? super K, V> cacheLoader;
            com.google.common.cache.t<K, V> tVarU;
            key.getClass();
            loader.getClass();
            try {
                try {
                    try {
                    } catch (ExecutionException e10) {
                        e = e10;
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    G();
                    throw th2;
                }
            } catch (ExecutionException e11) {
                e = e11;
            } catch (Throwable th3) {
                th = th3;
                Throwable th22 = th;
                G();
                throw th22;
            }
            if (this.f82229b != 0 && (tVarU = u(key, hash)) != null) {
                long jA = this.f82228a.f82151p.a();
                V vX = x(tVarU, jA);
                if (vX != null) {
                    N(tVarU, jA);
                    this.f82241n.a(1);
                    V vB0 = b0(tVarU, key, hash, vX, jA, loader);
                    G();
                    return vB0;
                }
                k10 = key;
                i10 = hash;
                cacheLoader = loader;
                a0<K, V> a0VarH = tVarU.H();
                if (a0VarH.a()) {
                    V vG0 = g0(tVarU, k10, a0VarH);
                    G();
                    return vG0;
                }
                ExecutionException executionException = e;
                Throwable cause = executionException.getCause();
                if (cause instanceof Error) {
                    throw new p0(cause);
                }
                if (cause instanceof RuntimeException) {
                    throw new UncheckedExecutionException(cause);
                }
                throw executionException;
            }
            k10 = key;
            i10 = hash;
            cacheLoader = loader;
            V vD = D(k10, i10, cacheLoader);
            G();
            return vD;
        }

        @y5.a
        V t(K k10, int i10, C0858m<K, V> c0858m, t1<V> t1Var) throws Throwable {
            V v10;
            try {
                v10 = (V) d3.f(t1Var);
                try {
                    if (v10 != null) {
                        this.f82241n.c(c0858m.h());
                        d0(k10, i10, c0858m, v10);
                        return v10;
                    }
                    throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + k10 + ".");
                } catch (Throwable th) {
                    th = th;
                    if (v10 == null) {
                        this.f82241n.e(c0858m.h());
                        V(k10, i10, c0858m);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                v10 = null;
            }
        }

        @tb.a
        com.google.common.cache.t<K, V> u(Object key, int hash) {
            for (com.google.common.cache.t<K, V> tVarV = v(hash); tVarV != null; tVarV = tVarV.F()) {
                if (tVarV.G() == hash) {
                    K key2 = tVarV.getKey();
                    if (key2 == null) {
                        e0();
                    } else if (this.f82228a.f82140e.d(key, key2)) {
                        return tVarV;
                    }
                }
            }
            return null;
        }

        com.google.common.cache.t<K, V> v(int hash) {
            return this.f82233f.get(hash & (r0.length() - 1));
        }

        @tb.a
        com.google.common.cache.t<K, V> w(Object key, int hash, long now) {
            com.google.common.cache.t<K, V> tVarU = u(key, hash);
            if (tVarU == null) {
                return null;
            }
            if (!this.f82228a.v(tVarU, now)) {
                return tVarU;
            }
            f0(now);
            return null;
        }

        V x(com.google.common.cache.t<K, V> entry, long now) {
            if (entry.getKey() == null) {
                e0();
                return null;
            }
            V v10 = entry.H().get();
            if (v10 == null) {
                e0();
                return null;
            }
            if (!this.f82228a.v(entry, now)) {
                return v10;
            }
            f0(now);
            return null;
        }

        @z5.a("this")
        com.google.common.cache.t<K, V> y() {
            for (com.google.common.cache.t<K, V> tVar : this.f82240m) {
                if (tVar.H().b() > 0) {
                    return tVar;
                }
            }
            throw new AssertionError();
        }

        void z(AtomicReferenceArray<com.google.common.cache.t<K, V>> newTable) {
            this.f82232e = (newTable.length() * 3) / 4;
            if (!this.f82228a.g()) {
                int i10 = this.f82232e;
                if (i10 == this.f82234g) {
                    this.f82232e = i10 + 1;
                }
            }
            this.f82233f = newTable;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class s<K, V> extends SoftReference<V> implements a0<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.t<K, V> f82242a;

        s(ReferenceQueue<V> queue, V referent, com.google.common.cache.t<K, V> entry) {
            super(referent, queue);
            this.f82242a = entry;
        }

        @Override // com.google.common.cache.m.a0
        public boolean a() {
            return false;
        }

        public int b() {
            return 1;
        }

        @Override // com.google.common.cache.m.a0
        public com.google.common.cache.t<K, V> c() {
            return this.f82242a;
        }

        @Override // com.google.common.cache.m.a0
        public void d(V newValue) {
        }

        @Override // com.google.common.cache.m.a0
        public V e() {
            return get();
        }

        public a0<K, V> f(ReferenceQueue<V> queue, V value, com.google.common.cache.t<K, V> entry) {
            return new s(queue, value, entry);
        }

        @Override // com.google.common.cache.m.a0
        public boolean isActive() {
            return true;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LocalCache.java */
    static abstract class t {
        public static final t STRONG = new a("STRONG", 0);
        public static final t SOFT = new b("SOFT", 1);
        public static final t WEAK = new c("WEAK", 2);
        private static final /* synthetic */ t[] $VALUES = a();

        /* JADX INFO: compiled from: LocalCache.java */
        enum a extends t {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.t
            com.google.common.base.m<Object> b() {
                return com.google.common.base.m.c();
            }

            @Override // com.google.common.cache.m.t
            <K, V> a0<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> entry, V value, int weight) {
                return weight == 1 ? new x(value) : new i0(value, weight);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum b extends t {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.t
            com.google.common.base.m<Object> b() {
                return com.google.common.base.m.g();
            }

            @Override // com.google.common.cache.m.t
            <K, V> a0<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> entry, V value, int weight) {
                return weight == 1 ? new s(segment.f82236i, value, entry) : new h0(segment.f82236i, value, entry, weight);
            }
        }

        /* JADX INFO: compiled from: LocalCache.java */
        enum c extends t {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.cache.m.t
            com.google.common.base.m<Object> b() {
                return com.google.common.base.m.g();
            }

            @Override // com.google.common.cache.m.t
            <K, V> a0<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> entry, V value, int weight) {
                return weight == 1 ? new f0(segment.f82236i, value, entry) : new j0(segment.f82236i, value, entry, weight);
            }
        }

        private t(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ t[] a() {
            return new t[]{STRONG, SOFT, WEAK};
        }

        public static t valueOf(String name) {
            return (t) Enum.valueOf(t.class, name);
        }

        public static t[] values() {
            return (t[]) $VALUES.clone();
        }

        abstract com.google.common.base.m<Object> b();

        abstract <K, V> a0<K, V> c(r<K, V> segment, com.google.common.cache.t<K, V> entry, V value, int weight);

        t(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class u<K, V> extends w<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f82243e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82244f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82245g;

        u(K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            super(key, hash, next);
            this.f82243e = Long.MAX_VALUE;
            q qVar = q.INSTANCE;
            this.f82244f = qVar;
            this.f82245g = qVar;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void I(com.google.common.cache.t<K, V> previous) {
            this.f82245g = previous;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void M(long time) {
            this.f82243e = time;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> O() {
            return this.f82245g;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> Q() {
            return this.f82244f;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public long R() {
            return this.f82243e;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void S(com.google.common.cache.t<K, V> next) {
            this.f82244f = next;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class v<K, V> extends w<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f82246e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82247f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82248g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile long f82249h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82250i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82251j;

        v(K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            super(key, hash, next);
            this.f82246e = Long.MAX_VALUE;
            q qVar = q.INSTANCE;
            this.f82247f = qVar;
            this.f82248g = qVar;
            this.f82249h = Long.MAX_VALUE;
            this.f82250i = qVar;
            this.f82251j = qVar;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void I(com.google.common.cache.t<K, V> previous) {
            this.f82248g = previous;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> J() {
            return this.f82251j;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public long L() {
            return this.f82249h;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void M(long time) {
            this.f82246e = time;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void N(long time) {
            this.f82249h = time;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> O() {
            return this.f82248g;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> P() {
            return this.f82250i;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> Q() {
            return this.f82247f;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public long R() {
            return this.f82246e;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void S(com.google.common.cache.t<K, V> next) {
            this.f82247f = next;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void T(com.google.common.cache.t<K, V> next) {
            this.f82250i = next;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void U(com.google.common.cache.t<K, V> previous) {
            this.f82251j = previous;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class w<K, V> extends d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f82252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f82253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        final com.google.common.cache.t<K, V> f82254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile a0<K, V> f82255d = m.P();

        w(K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            this.f82252a = key;
            this.f82253b = hash;
            this.f82254c = next;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> F() {
            return this.f82254c;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public int G() {
            return this.f82253b;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public a0<K, V> H() {
            return this.f82255d;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void K(a0<K, V> valueReference) {
            this.f82255d = valueReference;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public K getKey() {
            return this.f82252a;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class x<K, V> implements a0<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final V f82256a;

        x(V referent) {
            this.f82256a = referent;
        }

        @Override // com.google.common.cache.m.a0
        public boolean a() {
            return false;
        }

        @Override // com.google.common.cache.m.a0
        public int b() {
            return 1;
        }

        @Override // com.google.common.cache.m.a0
        public com.google.common.cache.t<K, V> c() {
            return null;
        }

        @Override // com.google.common.cache.m.a0
        public void d(V newValue) {
        }

        @Override // com.google.common.cache.m.a0
        public V e() {
            return get();
        }

        @Override // com.google.common.cache.m.a0
        public a0<K, V> f(ReferenceQueue<V> queue, V value, com.google.common.cache.t<K, V> entry) {
            return this;
        }

        @Override // com.google.common.cache.m.a0
        public V get() {
            return this.f82256a;
        }

        @Override // com.google.common.cache.m.a0
        public boolean isActive() {
            return true;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static final class y<K, V> extends w<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f82257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82258f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @f7.m
        com.google.common.cache.t<K, V> f82259g;

        y(K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
            super(key, hash, next);
            this.f82257e = Long.MAX_VALUE;
            q qVar = q.INSTANCE;
            this.f82258f = qVar;
            this.f82259g = qVar;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> J() {
            return this.f82259g;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public long L() {
            return this.f82257e;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void N(long time) {
            this.f82257e = time;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public com.google.common.cache.t<K, V> P() {
            return this.f82258f;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void T(com.google.common.cache.t<K, V> next) {
            this.f82258f = next;
        }

        @Override // com.google.common.cache.m.d, com.google.common.cache.t
        public void U(com.google.common.cache.t<K, V> previous) {
            this.f82259g = previous;
        }
    }

    /* JADX INFO: compiled from: LocalCache.java */
    final class z extends m<K, V>.i<V> {
        z() {
            super();
        }

        @Override // com.google.common.cache.m.i, java.util.Iterator
        public V next() {
            return c().f82204b;
        }
    }

    m(com.google.common.cache.d<? super K, ? super V> dVar, @tb.a CacheLoader<? super K, V> cacheLoader) {
        this.f82139d = Math.min(dVar.l(), 65536);
        t tVarQ = dVar.q();
        this.f82142g = tVarQ;
        this.f82143h = dVar.x();
        this.f82140e = dVar.p();
        this.f82141f = dVar.w();
        long jR = dVar.r();
        this.f82144i = jR;
        this.f82145j = (com.google.common.cache.b0<K, V>) dVar.y();
        this.f82146k = dVar.m();
        this.f82147l = dVar.n();
        this.f82148m = dVar.s();
        d.e eVar = (com.google.common.cache.v<K, V>) dVar.t();
        this.f82150o = eVar;
        this.f82149n = eVar == d.e.INSTANCE ? (Queue<com.google.common.cache.z<K, V>>) D : new ConcurrentLinkedQueue();
        this.f82151p = dVar.v(J());
        this.f82152q = f.e(tVarQ, R(), W());
        this.f82153r = (a.b) dVar.f82099p.get();
        this.f82154s = cacheLoader;
        int iMin = Math.min(dVar.o(), 1073741824);
        if (i() && !g()) {
            iMin = (int) Math.min(iMin, jR);
        }
        int i10 = 1;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i12 < this.f82139d && (!i() || ((long) i12) * 20 <= this.f82144i)) {
            i13++;
            i12 <<= 1;
        }
        this.f82137b = 32 - i13;
        this.f82136a = i12 - 1;
        this.f82138c = new r[i12];
        int i14 = iMin / i12;
        while (i10 < (i14 * i12 < iMin ? i14 + 1 : i14)) {
            i10 <<= 1;
        }
        if (i()) {
            long j10 = this.f82144i;
            long j11 = i12;
            long j12 = (j10 / j11) + 1;
            long j13 = j10 % j11;
            while (true) {
                r<K, V>[] rVarArr = this.f82138c;
                if (i11 >= rVarArr.length) {
                    return;
                }
                if (i11 == j13) {
                    j12--;
                }
                rVarArr[i11] = e(i10, j12, (a.b) dVar.f82099p.get());
                i11++;
            }
        } else {
            while (true) {
                r<K, V>[] rVarArr2 = this.f82138c;
                if (i11 >= rVarArr2.length) {
                    return;
                }
                rVarArr2[i11] = e(i10, -1L, (a.b) dVar.f82099p.get());
                i11++;
            }
        }
    }

    static <K, V> com.google.common.cache.t<K, V> C() {
        return q.INSTANCE;
    }

    static <K, V> void D(com.google.common.cache.t<K, V> nulled) {
        q qVar = q.INSTANCE;
        nulled.S(qVar);
        nulled.I(qVar);
    }

    static <K, V> void E(com.google.common.cache.t<K, V> nulled) {
        q qVar = q.INSTANCE;
        nulled.T(qVar);
        nulled.U(qVar);
    }

    static int N(int h10) {
        int i10 = h10 + ((h10 << 15) ^ (-12931));
        int i11 = i10 ^ (i10 >>> 10);
        int i12 = i11 + (i11 << 3);
        int i13 = i12 ^ (i12 >>> 6);
        int i14 = (i13 << 2) + (i13 << 14) + i13;
        return (i14 >>> 16) ^ i14;
    }

    static <K, V> a0<K, V> P() {
        return (a0<K, V>) C;
    }

    static <K, V> void b(com.google.common.cache.t<K, V> previous, com.google.common.cache.t<K, V> next) {
        previous.S(next);
        next.I(previous);
    }

    static <K, V> void c(com.google.common.cache.t<K, V> previous, com.google.common.cache.t<K, V> next) {
        previous.T(next);
        next.U(previous);
    }

    static <E> Queue<E> h() {
        return (Queue<E>) D;
    }

    final r<K, V>[] A(int ssize) {
        return new r[ssize];
    }

    @com.google.common.annotations.e
    a0<K, V> B(com.google.common.cache.t<K, V> entry, V value, int weight) {
        int iG = entry.G();
        t tVar = this.f82143h;
        r<K, V> rVarO = O(iG);
        value.getClass();
        return tVar.c(rVarO, entry, value, weight);
    }

    void F() {
        while (true) {
            com.google.common.cache.z<K, V> zVarPoll = this.f82149n.poll();
            if (zVarPoll == null) {
                return;
            }
            try {
                this.f82150o.a(zVarPoll);
            } catch (Throwable th) {
                B.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    void G(com.google.common.cache.t<K, V> entry) throws Throwable {
        int iG = entry.G();
        O(iG).K(entry, iG);
    }

    void H(a0<K, V> valueReference) throws Throwable {
        com.google.common.cache.t<K, V> tVarC = valueReference.c();
        int iG = tVarC.G();
        O(iG).L(tVarC.getKey(), iG, valueReference);
    }

    boolean I() {
        return k();
    }

    boolean J() {
        return K() || I();
    }

    boolean K() {
        return l() || M();
    }

    void L(K key) {
        key.getClass();
        int iT = t(key);
        O(iT).P(key, iT, this.f82154s, false);
    }

    boolean M() {
        return this.f82148m > 0;
    }

    r<K, V> O(int hash) {
        return this.f82138c[(hash >>> this.f82137b) & this.f82136a];
    }

    boolean R() {
        return S() || I();
    }

    boolean S() {
        return k() || i();
    }

    boolean U() {
        return this.f82142g != t.STRONG;
    }

    boolean V() {
        return this.f82143h != t.STRONG;
    }

    boolean W() {
        return X() || K();
    }

    boolean X() {
        return l();
    }

    public void a() {
        for (r<K, V> rVar : this.f82138c) {
            rVar.b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() throws Throwable {
        for (r<K, V> rVar : this.f82138c) {
            rVar.c();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tb.a Object key) {
        if (key == null) {
            return false;
        }
        int iT = t(key);
        return O(iT).g(key, iT);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tb.a Object value) {
        if (value != null) {
            long jA = this.f82151p.a();
            r<K, V>[] rVarArr = this.f82138c;
            long j10 = -1;
            int i10 = 0;
            while (i10 < 3) {
                int length = rVarArr.length;
                long j11 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    r<K, V> rVar = rVarArr[i11];
                    int i12 = rVar.f82229b;
                    AtomicReferenceArray<com.google.common.cache.t<K, V>> atomicReferenceArray = rVar.f82233f;
                    for (int i13 = 0; i13 < atomicReferenceArray.length(); i13++) {
                        com.google.common.cache.t<K, V> tVarF = atomicReferenceArray.get(i13);
                        while (tVarF != null) {
                            r<K, V>[] rVarArr2 = rVarArr;
                            V vX = rVar.x(tVarF, jA);
                            com.google.common.cache.t<K, V> tVar = tVarF;
                            if (vX != null && this.f82141f.d(value, vX)) {
                                return true;
                            }
                            tVarF = tVar.F();
                            rVarArr = rVarArr2;
                        }
                    }
                    j11 += (long) rVar.f82231d;
                }
                r<K, V>[] rVarArr3 = rVarArr;
                if (j11 == j10) {
                    return false;
                }
                i10++;
                j10 = j11;
                rVarArr = rVarArr3;
            }
        }
        return false;
    }

    @com.google.common.annotations.e
    com.google.common.cache.t<K, V> d(com.google.common.cache.t<K, V> original, com.google.common.cache.t<K, V> newNext) {
        return O(original.G()).i(original, newNext);
    }

    r<K, V> e(int initialCapacity, long maxSegmentWeight, a.b statsCounter) {
        return new r<>(this, initialCapacity, maxSegmentWeight, statsCounter);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @com.google.common.annotations.c
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f82157v;
        if (set != null) {
            return set;
        }
        h hVar = new h();
        this.f82157v = hVar;
        return hVar;
    }

    boolean g() {
        return this.f82145j != d.f.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V get(@tb.a Object key) {
        if (key == null) {
            return null;
        }
        int iT = t(key);
        return O(iT).r(key, iT);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tb.a
    public V getOrDefault(@tb.a Object key, @tb.a V defaultValue) {
        V v10 = get(key);
        return v10 != null ? v10 : defaultValue;
    }

    boolean i() {
        return this.f82144i >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        r<K, V>[] rVarArr = this.f82138c;
        long j10 = 0;
        for (r<K, V> rVar : rVarArr) {
            if (rVar.f82229b != 0) {
                return false;
            }
            j10 += (long) rVar.f82231d;
        }
        if (j10 == 0) {
            return true;
        }
        for (r<K, V> rVar2 : rVarArr) {
            if (rVar2.f82229b != 0) {
                return false;
            }
            j10 -= (long) rVar2.f82231d;
        }
        return j10 == 0;
    }

    boolean j() {
        return l() || k();
    }

    boolean k() {
        return this.f82146k > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f82155t;
        if (set != null) {
            return set;
        }
        k kVar = new k();
        this.f82155t = kVar;
        return kVar;
    }

    boolean l() {
        return this.f82147l > 0;
    }

    @y5.a
    V m(K key, CacheLoader<? super K, V> loader) throws ExecutionException {
        key.getClass();
        int iT = t(key);
        return O(iT).s(key, iT, loader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    m6<K, V> n(Iterable<? extends K> keys) throws ExecutionException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        int i11 = 0;
        for (K k10 : keys) {
            Object obj = get(k10);
            if (!linkedHashMap.containsKey(k10)) {
                linkedHashMap.put(k10, obj);
                if (obj == null) {
                    i11++;
                    linkedHashSet.add(k10);
                } else {
                    i10++;
                }
            }
        }
        try {
            if (!linkedHashSet.isEmpty()) {
                try {
                    Map mapX = x(Collections.unmodifiableSet(linkedHashSet), this.f82154s);
                    for (Object obj2 : linkedHashSet) {
                        Object obj3 = mapX.get(obj2);
                        if (obj3 == null) {
                            throw new CacheLoader.InvalidCacheLoadException("loadAll failed to return a value for " + obj2);
                        }
                        linkedHashMap.put(obj2, obj3);
                    }
                } catch (CacheLoader.UnsupportedLoadingOperationException unused) {
                    for (Object obj4 : linkedHashSet) {
                        i11--;
                        linkedHashMap.put(obj4, m(obj4, this.f82154s));
                    }
                }
            }
            m6<K, V> m6VarH = m6.h(linkedHashMap);
            this.f82153r.a(i10);
            this.f82153r.d(i11);
            return m6VarH;
        } catch (Throwable th) {
            this.f82153r.a(i10);
            this.f82153r.d(i11);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    m6<K, V> o(Iterable<?> keys) {
        m6.b bVar = new m6.b();
        int i10 = 0;
        int i11 = 0;
        for (Object obj : keys) {
            V v10 = get(obj);
            if (v10 == null) {
                i11++;
            } else {
                bVar.i(obj, v10);
                i10++;
            }
        }
        this.f82153r.a(i10);
        this.f82153r.d(i11);
        return bVar.c();
    }

    @tb.a
    com.google.common.cache.t<K, V> p(@tb.a Object key) {
        if (key == null) {
            return null;
        }
        int iT = t(key);
        return O(iT).u(key, iT);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V put(K key, V value) {
        key.getClass();
        value.getClass();
        int iT = t(key);
        return O(iT).J(key, iT, value, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m10) {
        for (Map.Entry<? extends K, ? extends V> entry : m10.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tb.a
    public V putIfAbsent(K key, V value) {
        key.getClass();
        value.getClass();
        int iT = t(key);
        return O(iT).J(key, iT, value, true);
    }

    @tb.a
    public V q(Object key) {
        key.getClass();
        int iT = t(key);
        V vR = O(iT).r(key, iT);
        if (vR == null) {
            this.f82153r.d(1);
            return vR;
        }
        this.f82153r.a(1);
        return vR;
    }

    @tb.a
    V r(com.google.common.cache.t<K, V> entry, long now) {
        V v10;
        if (entry.getKey() == null || (v10 = entry.H().get()) == null || v(entry, now)) {
            return null;
        }
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V remove(@tb.a Object key) {
        if (key == null) {
            return null;
        }
        int iT = t(key);
        return O(iT).Q(key, iT);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tb.a
    @y5.a
    public V replace(K key, V value) {
        key.getClass();
        value.getClass();
        int iT = t(key);
        return O(iT).X(key, iT, value);
    }

    V s(K key) throws ExecutionException {
        return m(key, this.f82154s);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return com.google.common.primitives.l.A(y());
    }

    int t(@tb.a Object key) {
        return N(this.f82140e.f(key));
    }

    void u(Iterable<?> keys) {
        Iterator<?> it = keys.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    boolean v(com.google.common.cache.t<K, V> entry, long now) {
        entry.getClass();
        if (!k() || now - entry.R() < this.f82146k) {
            return l() && now - entry.L() >= this.f82147l;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f82156u;
        if (collection != null) {
            return collection;
        }
        b0 b0Var = new b0();
        this.f82156u = b0Var;
        return b0Var;
    }

    @com.google.common.annotations.e
    boolean w(com.google.common.cache.t<K, V> entry, long now) {
        return O(entry.G()).x(entry, now) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    @tb.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Map<K, V> x(Set<? extends K> keys, CacheLoader<? super K, V> loader) throws Throwable {
        loader.getClass();
        keys.getClass();
        q0 q0VarC = q0.c();
        boolean z10 = true;
        boolean z11 = false;
        try {
            try {
                try {
                    Map<K, V> mapE = loader.e(keys);
                    if (mapE == null) {
                        this.f82153r.e(q0VarC.g(TimeUnit.NANOSECONDS));
                        throw new CacheLoader.InvalidCacheLoadException(loader + " returned null map from loadAll");
                    }
                    q0VarC.l();
                    for (Map.Entry<K, V> entry : mapE.entrySet()) {
                        K key = entry.getKey();
                        V value = entry.getValue();
                        if (key == null || value == null) {
                            z11 = true;
                        } else {
                            put(key, value);
                        }
                    }
                    if (!z11) {
                        this.f82153r.c(q0VarC.g(TimeUnit.NANOSECONDS));
                        return mapE;
                    }
                    this.f82153r.e(q0VarC.g(TimeUnit.NANOSECONDS));
                    throw new CacheLoader.InvalidCacheLoadException(loader + " returned null keys or values from loadAll");
                } catch (CacheLoader.UnsupportedLoadingOperationException e10) {
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        if (!z10) {
                            this.f82153r.e(q0VarC.g(TimeUnit.NANOSECONDS));
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    throw new ExecutionException(e11);
                }
            } catch (Error e12) {
                throw new p0((Throwable) e12);
            } catch (InterruptedException e13) {
                Thread.currentThread().interrupt();
                throw new ExecutionException(e13);
            } catch (RuntimeException e14) {
                throw new UncheckedExecutionException(e14);
            }
        } catch (Throwable th2) {
            th = th2;
            z10 = false;
            if (!z10) {
            }
            throw th;
        }
    }

    long y() {
        long jMax = 0;
        for (r<K, V> rVar : this.f82138c) {
            jMax += (long) Math.max(0, rVar.f82229b);
        }
        return jMax;
    }

    @com.google.common.annotations.e
    com.google.common.cache.t<K, V> z(K key, int hash, @tb.a com.google.common.cache.t<K, V> next) {
        r<K, V> rVarO = O(hash);
        rVarO.lock();
        try {
            return rVarO.E(key, hash, next);
        } finally {
            rVarO.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @y5.a
    public boolean remove(@tb.a Object key, @tb.a Object value) {
        if (key == null || value == null) {
            return false;
        }
        int iT = t(key);
        return O(iT).R(key, iT, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @y5.a
    public boolean replace(K key, @tb.a V oldValue, V newValue) {
        key.getClass();
        newValue.getClass();
        if (oldValue == null) {
            return false;
        }
        int iT = t(key);
        return O(iT).Y(key, iT, oldValue, newValue);
    }

    /* JADX INFO: compiled from: LocalCache.java */
    static class p<K, V> extends com.google.common.cache.i<K, V> implements Serializable {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f82214n = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t f82215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t f82216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.m<Object> f82217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.google.common.base.m<Object> f82218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f82219e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final long f82220f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final long f82221g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final com.google.common.cache.b0<K, V> f82222h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final int f82223i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final com.google.common.cache.v<? super K, ? super V> f82224j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @tb.a
        final w0 f82225k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final CacheLoader<? super K, V> f82226l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @tb.a
        transient com.google.common.cache.c<K, V> f82227m;

        private p(t keyStrength, t valueStrength, com.google.common.base.m<Object> keyEquivalence, com.google.common.base.m<Object> valueEquivalence, long expireAfterWriteNanos, long expireAfterAccessNanos, long maxWeight, com.google.common.cache.b0<K, V> weigher, int concurrencyLevel, com.google.common.cache.v<? super K, ? super V> removalListener, w0 ticker, CacheLoader<? super K, V> loader) {
            this.f82215a = keyStrength;
            this.f82216b = valueStrength;
            this.f82217c = keyEquivalence;
            this.f82218d = valueEquivalence;
            this.f82219e = expireAfterWriteNanos;
            this.f82220f = expireAfterAccessNanos;
            this.f82221g = maxWeight;
            this.f82222h = weigher;
            this.f82223i = concurrencyLevel;
            this.f82224j = removalListener;
            this.f82225k = (ticker == w0.b() || ticker == com.google.common.cache.d.f82082x) ? null : ticker;
            this.f82226l = loader;
        }

        private void Q4(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f82227m = (com.google.common.cache.c<K, V>) S4().a();
        }

        private Object R4() {
            return this.f82227m;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.cache.i, com.google.common.collect.l5
        public com.google.common.cache.c<K, V> P4() {
            return this.f82227m;
        }

        com.google.common.cache.d<K, V> S4() {
            com.google.common.cache.d<K, V> dVar = (com.google.common.cache.d<K, V>) com.google.common.cache.d.F();
            dVar.K(this.f82215a);
            dVar.L(this.f82216b);
            dVar.B(this.f82217c);
            dVar.P(this.f82218d);
            dVar.e(this.f82223i);
            dVar.J(this.f82224j);
            dVar.f82084a = false;
            long j10 = this.f82219e;
            if (j10 > 0) {
                dVar.h(j10, TimeUnit.NANOSECONDS);
            }
            long j11 = this.f82220f;
            if (j11 > 0) {
                dVar.f(j11, TimeUnit.NANOSECONDS);
            }
            com.google.common.cache.b0 b0Var = this.f82222h;
            if (b0Var != d.f.INSTANCE) {
                dVar.S(b0Var);
                long j12 = this.f82221g;
                if (j12 != -1) {
                    dVar.E(j12);
                }
            } else {
                long j13 = this.f82221g;
                if (j13 != -1) {
                    dVar.D(j13);
                }
            }
            w0 w0Var = this.f82225k;
            if (w0Var != null) {
                dVar.N(w0Var);
            }
            return dVar;
        }

        p(m<K, V> cache) {
            this(cache.f82142g, cache.f82143h, cache.f82140e, cache.f82141f, cache.f82147l, cache.f82146k, cache.f82144i, cache.f82145j, cache.f82139d, cache.f82150o, cache.f82151p, cache.f82154s);
        }
    }
}