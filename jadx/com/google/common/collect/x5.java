package com.google.common.collect;

import com.google.common.collect.g6;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: HashBiMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public final class x5<K, V> extends AbstractMap<K, V> implements w<K, V>, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f83481q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f83482r = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient K[] f83483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient V[] f83484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f83485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f83486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f83487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int[] f83488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int[] f83489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int[] f83490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int f83491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f83492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int[] f83493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private transient int[] f83494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @z5.b
    private transient Set<K> f83495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @z5.b
    private transient Set<V> f83496n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @z5.b
    private transient Set<Map.Entry<K, V>> f83497o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient w<V, K> f83498p;

    /* JADX INFO: compiled from: HashBiMap.java */
    final class a extends com.google.common.collect.g<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final K f83499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f83500b;

        a(int index) {
            this.f83499a = x5.this.f83483a[index];
            this.f83500b = index;
        }

        void a() {
            int i10 = this.f83500b;
            if (i10 != -1) {
                x5 x5Var = x5.this;
                if (i10 <= x5Var.f83485c && com.google.common.base.d0.a(x5Var.f83483a[i10], this.f83499a)) {
                    return;
                }
            }
            this.f83500b = x5.this.q(this.f83499a);
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public K getKey() {
            return this.f83499a;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V getValue() {
            a();
            int i10 = this.f83500b;
            if (i10 == -1) {
                return null;
            }
            return x5.this.f83484b[i10];
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V setValue(@a9 V value) {
            a();
            int i10 = this.f83500b;
            if (i10 == -1) {
                x5.this.z(this.f83499a, value, false);
                return null;
            }
            V v10 = x5.this.f83484b[i10];
            if (com.google.common.base.d0.a(v10, value)) {
                return value;
            }
            x5.this.I(this.f83500b, value, false);
            return v10;
        }
    }

    /* JADX INFO: compiled from: HashBiMap.java */
    static final class b<K, V> extends com.google.common.collect.g<V, K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final x5<K, V> f83502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @a9
        final V f83503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f83504c;

        b(x5<K, V> biMap, int index) {
            this.f83502a = biMap;
            this.f83503b = biMap.f83484b[index];
            this.f83504c = index;
        }

        private void a() {
            int i10 = this.f83504c;
            if (i10 != -1) {
                x5<K, V> x5Var = this.f83502a;
                if (i10 <= x5Var.f83485c && com.google.common.base.d0.a(this.f83503b, x5Var.f83484b[i10])) {
                    return;
                }
            }
            this.f83504c = this.f83502a.s(this.f83503b);
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V getKey() {
            return this.f83503b;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public K getValue() {
            a();
            int i10 = this.f83504c;
            if (i10 == -1) {
                return null;
            }
            return this.f83502a.f83483a[i10];
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public K setValue(@a9 K key) {
            a();
            int i10 = this.f83504c;
            if (i10 == -1) {
                this.f83502a.A(this.f83503b, key, false);
                return null;
            }
            K k10 = this.f83502a.f83483a[i10];
            if (com.google.common.base.d0.a(k10, key)) {
                return key;
            }
            this.f83502a.H(this.f83504c, key, false);
            return k10;
        }
    }

    /* JADX INFO: compiled from: HashBiMap.java */
    final class c extends h<K, V, Map.Entry<K, V>> {
        c() {
            super(x5.this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.x5.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int entry) {
            return new a(entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (o10 instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) o10;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iQ = x5.this.q(key);
                if (iQ != -1 && com.google.common.base.d0.a(value, x5.this.f83484b[iQ])) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @y5.a
        public boolean remove(@tb.a Object o10) {
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = b6.d(key);
            int iR = x5.this.r(key, iD);
            if (iR == -1 || !com.google.common.base.d0.a(value, x5.this.f83484b[iR])) {
                return false;
            }
            x5.this.E(iR, iD);
            return true;
        }
    }

    /* JADX INFO: compiled from: HashBiMap.java */
    static class d<K, V> extends AbstractMap<V, K> implements w<V, K>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x5<K, V> f83506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient Set<Map.Entry<V, K>> f83507b;

        d(x5<K, V> forward) {
            this.f83506a = forward;
        }

        @com.google.common.annotations.c("serialization")
        private void a(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            ((x5) this.f83506a).f83498p = this;
        }

        @Override // com.google.common.collect.w
        @tb.a
        @y5.a
        public K N1(@a9 V value, @a9 K key) {
            return this.f83506a.A(value, key, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f83506a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return this.f83506a.containsValue(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(@tb.a Object value) {
            return this.f83506a.containsKey(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.f83507b;
            if (set != null) {
                return set;
            }
            e eVar = new e(this.f83506a);
            this.f83507b = eVar;
            return eVar;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public K get(@tb.a Object key) {
            return this.f83506a.u(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.f83506a.values();
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.w
        @tb.a
        @y5.a
        public K put(@a9 V value, @a9 K key) {
            return this.f83506a.A(value, key, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        @y5.a
        public K remove(@tb.a Object value) {
            return this.f83506a.G(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f83506a.f83485c;
        }

        @Override // com.google.common.collect.w
        public w<K, V> w2() {
            return this.f83506a;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.w
        public Set<K> values() {
            return this.f83506a.keySet();
        }
    }

    /* JADX INFO: compiled from: HashBiMap.java */
    static class e<K, V> extends h<K, V, Map.Entry<V, K>> {
        e(x5<K, V> biMap) {
            super(biMap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.x5.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<V, K> b(int entry) {
            return new b(this.f83510a, entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (o10 instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) o10;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iS = this.f83510a.s(key);
                if (iS != -1 && com.google.common.base.d0.a(this.f83510a.f83483a[iS], value)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = b6.d(key);
            int iT = this.f83510a.t(key, iD);
            if (iT == -1 || !com.google.common.base.d0.a(this.f83510a.f83483a[iT], value)) {
                return false;
            }
            this.f83510a.F(iT, iD);
            return true;
        }
    }

    /* JADX INFO: compiled from: HashBiMap.java */
    final class f extends h<K, V, K> {
        f() {
            super(x5.this);
        }

        @Override // com.google.common.collect.x5.h
        @a9
        K b(int entry) {
            return x5.this.f83483a[entry];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            return x5.this.containsKey(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            int iD = b6.d(o10);
            int iR = x5.this.r(o10, iD);
            if (iR == -1) {
                return false;
            }
            x5.this.E(iR, iD);
            return true;
        }
    }

    /* JADX INFO: compiled from: HashBiMap.java */
    final class g extends h<K, V, V> {
        g() {
            super(x5.this);
        }

        @Override // com.google.common.collect.x5.h
        @a9
        V b(int entry) {
            return x5.this.f83484b[entry];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            return x5.this.containsValue(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            int iD = b6.d(o10);
            int iT = x5.this.t(o10, iD);
            if (iT == -1) {
                return false;
            }
            x5.this.F(iT, iD);
            return true;
        }
    }

    /* JADX INFO: compiled from: HashBiMap.java */
    static abstract class h<K, V, T> extends AbstractSet<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final x5<K, V> f83510a;

        /* JADX INFO: compiled from: HashBiMap.java */
        class a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f83511a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f83512b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f83513c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f83514d;

            a() {
                this.f83511a = ((x5) h.this.f83510a).f83491i;
                x5<K, V> x5Var = h.this.f83510a;
                this.f83513c = x5Var.f83486d;
                this.f83514d = x5Var.f83485c;
            }

            private void a() {
                if (h.this.f83510a.f83486d != this.f83513c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                return this.f83511a != -2 && this.f83514d > 0;
            }

            @Override // java.util.Iterator
            @a9
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T t10 = (T) h.this.b(this.f83511a);
                this.f83512b = this.f83511a;
                this.f83511a = ((x5) h.this.f83510a).f83494l[this.f83511a];
                this.f83514d--;
                return t10;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                a3.e(this.f83512b != -1);
                h.this.f83510a.C(this.f83512b);
                int i10 = this.f83511a;
                x5<K, V> x5Var = h.this.f83510a;
                if (i10 == x5Var.f83485c) {
                    this.f83511a = this.f83512b;
                }
                this.f83512b = -1;
                this.f83513c = x5Var.f83486d;
            }
        }

        h(x5<K, V> biMap) {
            this.f83510a = biMap;
        }

        @a9
        abstract T b(int entry);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f83510a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f83510a.f83485c;
        }
    }

    private x5(int expectedSize) {
        v(expectedSize);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void B(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i10 = stream.readInt();
        v(16);
        w9.c(this, stream, i10);
    }

    private void D(int entry, int keyHash, int valueHash) {
        com.google.common.base.j0.d(entry != -1);
        l(entry, keyHash);
        m(entry, valueHash);
        J(this.f83493k[entry], this.f83494l[entry]);
        y(this.f83485c - 1, entry);
        K[] kArr = this.f83483a;
        int i10 = this.f83485c;
        kArr[i10 - 1] = null;
        this.f83484b[i10 - 1] = null;
        this.f83485c = i10 - 1;
        this.f83486d++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(int entry, @a9 K newKey, boolean force) {
        int i10;
        com.google.common.base.j0.d(entry != -1);
        int iD = b6.d(newKey);
        int iR = r(newKey, iD);
        int i11 = this.f83492j;
        if (iR == -1) {
            i10 = -2;
        } else {
            if (!force) {
                throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Key already present in map: ", newKey));
            }
            i11 = this.f83493k[iR];
            i10 = this.f83494l[iR];
            E(iR, iD);
            if (entry == this.f83485c) {
                entry = iR;
            }
        }
        if (i11 == entry) {
            i11 = this.f83493k[entry];
        } else if (i11 == this.f83485c) {
            i11 = iR;
        }
        if (i10 == entry) {
            iR = this.f83494l[entry];
        } else if (i10 != this.f83485c) {
            iR = i10;
        }
        J(this.f83493k[entry], this.f83494l[entry]);
        l(entry, b6.d(this.f83483a[entry]));
        this.f83483a[entry] = newKey;
        w(entry, b6.d(newKey));
        J(i11, entry);
        J(entry, iR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int entry, @a9 V newValue, boolean force) {
        com.google.common.base.j0.d(entry != -1);
        int iD = b6.d(newValue);
        int iT = t(newValue, iD);
        if (iT != -1) {
            if (!force) {
                throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Value already present in map: ", newValue));
            }
            F(iT, iD);
            if (entry == this.f83485c) {
                entry = iT;
            }
        }
        m(entry, b6.d(this.f83484b[entry]));
        this.f83484b[entry] = newValue;
        x(entry, iD);
    }

    private void J(int prev, int next) {
        if (prev == -2) {
            this.f83491i = next;
        } else {
            this.f83494l[prev] = next;
        }
        if (next == -2) {
            this.f83492j = prev;
        } else {
            this.f83493k[next] = prev;
        }
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void K(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        w9.i(this, stream);
    }

    private int g(int hash) {
        return hash & (this.f83487e.length - 1);
    }

    public static <K, V> x5<K, V> h() {
        return new x5<>(16);
    }

    public static <K, V> x5<K, V> i(int expectedSize) {
        return new x5<>(expectedSize);
    }

    public static <K, V> x5<K, V> j(Map<? extends K, ? extends V> map) {
        x5<K, V> x5Var = new x5<>(map.size());
        x5Var.putAll(map);
        return x5Var;
    }

    private static int[] k(int size) {
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void l(int entry, int keyHash) {
        com.google.common.base.j0.d(entry != -1);
        int iG = g(keyHash);
        int[] iArr = this.f83487e;
        int i10 = iArr[iG];
        if (i10 == entry) {
            int[] iArr2 = this.f83489g;
            iArr[iG] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int i11 = this.f83489g[i10];
        while (true) {
            int i12 = i10;
            i10 = i11;
            if (i10 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.f83483a[entry]);
            }
            if (i10 == entry) {
                int[] iArr3 = this.f83489g;
                iArr3[i12] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            i11 = this.f83489g[i10];
        }
    }

    private void m(int entry, int valueHash) {
        com.google.common.base.j0.d(entry != -1);
        int iG = g(valueHash);
        int[] iArr = this.f83488f;
        int i10 = iArr[iG];
        if (i10 == entry) {
            int[] iArr2 = this.f83490h;
            iArr[iG] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int i11 = this.f83490h[i10];
        while (true) {
            int i12 = i10;
            i10 = i11;
            if (i10 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.f83484b[entry]);
            }
            if (i10 == entry) {
                int[] iArr3 = this.f83490h;
                iArr3[i12] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            i11 = this.f83490h[i10];
        }
    }

    private void n(int i10) {
        int[] iArr = this.f83489g;
        if (iArr.length < i10) {
            int iF = g6.b.f(iArr.length, i10);
            this.f83483a = (K[]) Arrays.copyOf(this.f83483a, iF);
            this.f83484b = (V[]) Arrays.copyOf(this.f83484b, iF);
            this.f83489g = o(this.f83489g, iF);
            this.f83490h = o(this.f83490h, iF);
            this.f83493k = o(this.f83493k, iF);
            this.f83494l = o(this.f83494l, iF);
        }
        if (this.f83487e.length < i10) {
            int iA = b6.a(i10, 1.0d);
            this.f83487e = k(iA);
            this.f83488f = k(iA);
            for (int i11 = 0; i11 < this.f83485c; i11++) {
                int iG = g(b6.d(this.f83483a[i11]));
                int[] iArr2 = this.f83489g;
                int[] iArr3 = this.f83487e;
                iArr2[i11] = iArr3[iG];
                iArr3[iG] = i11;
                int iG2 = g(b6.d(this.f83484b[i11]));
                int[] iArr4 = this.f83490h;
                int[] iArr5 = this.f83488f;
                iArr4[i11] = iArr5[iG2];
                iArr5[iG2] = i11;
            }
        }
    }

    private static int[] o(int[] array, int newSize) {
        int length = array.length;
        int[] iArrCopyOf = Arrays.copyOf(array, newSize);
        Arrays.fill(iArrCopyOf, length, newSize, -1);
        return iArrCopyOf;
    }

    private void w(int entry, int keyHash) {
        com.google.common.base.j0.d(entry != -1);
        int iG = g(keyHash);
        int[] iArr = this.f83489g;
        int[] iArr2 = this.f83487e;
        iArr[entry] = iArr2[iG];
        iArr2[iG] = entry;
    }

    private void x(int entry, int valueHash) {
        com.google.common.base.j0.d(entry != -1);
        int iG = g(valueHash);
        int[] iArr = this.f83490h;
        int[] iArr2 = this.f83488f;
        iArr[entry] = iArr2[iG];
        iArr2[iG] = entry;
    }

    private void y(int src, int dest) {
        int i10;
        int i11;
        if (src == dest) {
            return;
        }
        int i12 = this.f83493k[src];
        int i13 = this.f83494l[src];
        J(i12, dest);
        J(dest, i13);
        K[] kArr = this.f83483a;
        K k10 = kArr[src];
        V[] vArr = this.f83484b;
        V v10 = vArr[src];
        kArr[dest] = k10;
        vArr[dest] = v10;
        int iG = g(b6.d(k10));
        int[] iArr = this.f83487e;
        int i14 = iArr[iG];
        if (i14 == src) {
            iArr[iG] = dest;
        } else {
            int i15 = this.f83489g[i14];
            while (true) {
                i10 = i14;
                i14 = i15;
                if (i14 == src) {
                    break;
                } else {
                    i15 = this.f83489g[i14];
                }
            }
            this.f83489g[i10] = dest;
        }
        int[] iArr2 = this.f83489g;
        iArr2[dest] = iArr2[src];
        iArr2[src] = -1;
        int iG2 = g(b6.d(v10));
        int[] iArr3 = this.f83488f;
        int i16 = iArr3[iG2];
        if (i16 == src) {
            iArr3[iG2] = dest;
        } else {
            int i17 = this.f83490h[i16];
            while (true) {
                i11 = i16;
                i16 = i17;
                if (i16 == src) {
                    break;
                } else {
                    i17 = this.f83490h[i16];
                }
            }
            this.f83490h[i11] = dest;
        }
        int[] iArr4 = this.f83490h;
        iArr4[dest] = iArr4[src];
        iArr4[src] = -1;
    }

    @tb.a
    @y5.a
    K A(@a9 V value, @a9 K key, boolean force) {
        int iD = b6.d(value);
        int iT = t(value, iD);
        if (iT != -1) {
            K k10 = this.f83483a[iT];
            if (com.google.common.base.d0.a(k10, key)) {
                return key;
            }
            H(iT, key, force);
            return k10;
        }
        int i10 = this.f83492j;
        int iD2 = b6.d(key);
        int iR = r(key, iD2);
        if (!force) {
            com.google.common.base.j0.u(iR == -1, "Key already present: %s", key);
        } else if (iR != -1) {
            i10 = this.f83493k[iR];
            E(iR, iD2);
        }
        n(this.f83485c + 1);
        K[] kArr = this.f83483a;
        int i11 = this.f83485c;
        kArr[i11] = key;
        this.f83484b[i11] = value;
        w(i11, iD2);
        x(this.f83485c, iD);
        int i12 = i10 == -2 ? this.f83491i : this.f83494l[i10];
        J(i10, this.f83485c);
        J(this.f83485c, i12);
        this.f83485c++;
        this.f83486d++;
        return null;
    }

    void C(int entry) {
        E(entry, b6.d(this.f83483a[entry]));
    }

    void E(int entry, int keyHash) {
        D(entry, keyHash, b6.d(this.f83484b[entry]));
    }

    void F(int entry, int valueHash) {
        D(entry, b6.d(this.f83483a[entry]), valueHash);
    }

    @tb.a
    K G(@tb.a Object value) {
        int iD = b6.d(value);
        int iT = t(value, iD);
        if (iT == -1) {
            return null;
        }
        K k10 = this.f83483a[iT];
        F(iT, iD);
        return k10;
    }

    @Override // com.google.common.collect.w
    @tb.a
    @y5.a
    public V N1(@a9 K key, @a9 V value) {
        return z(key, value, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f83483a, 0, this.f83485c, (Object) null);
        Arrays.fill(this.f83484b, 0, this.f83485c, (Object) null);
        Arrays.fill(this.f83487e, -1);
        Arrays.fill(this.f83488f, -1);
        Arrays.fill(this.f83489g, 0, this.f83485c, -1);
        Arrays.fill(this.f83490h, 0, this.f83485c, -1);
        Arrays.fill(this.f83493k, 0, this.f83485c, -1);
        Arrays.fill(this.f83494l, 0, this.f83485c, -1);
        this.f83485c = 0;
        this.f83491i = -2;
        this.f83492j = -2;
        this.f83486d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tb.a Object key) {
        return q(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tb.a Object value) {
        return s(value) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f83497o;
        if (set != null) {
            return set;
        }
        c cVar = new c();
        this.f83497o = cVar;
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    public V get(@tb.a Object key) {
        int iQ = q(key);
        if (iQ == -1) {
            return null;
        }
        return this.f83484b[iQ];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f83495m;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.f83495m = fVar;
        return fVar;
    }

    int p(@tb.a Object o10, int oHash, int[] hashTable, int[] nextInBucket, Object[] array) {
        int i10 = hashTable[g(oHash)];
        while (i10 != -1) {
            if (com.google.common.base.d0.a(array[i10], o10)) {
                return i10;
            }
            i10 = nextInBucket[i10];
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.w
    @tb.a
    @y5.a
    public V put(@a9 K key, @a9 V value) {
        return z(key, value, false);
    }

    int q(@tb.a Object key) {
        return r(key, b6.d(key));
    }

    int r(@tb.a Object key, int keyHash) {
        return p(key, keyHash, this.f83487e, this.f83489g, this.f83483a);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V remove(@tb.a Object key) {
        int iD = b6.d(key);
        int iR = r(key, iD);
        if (iR == -1) {
            return null;
        }
        V v10 = this.f83484b[iR];
        E(iR, iD);
        return v10;
    }

    int s(@tb.a Object value) {
        return t(value, b6.d(value));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f83485c;
    }

    int t(@tb.a Object value, int valueHash) {
        return p(value, valueHash, this.f83488f, this.f83490h, this.f83484b);
    }

    @tb.a
    K u(@tb.a Object value) {
        int iS = s(value);
        if (iS == -1) {
            return null;
        }
        return this.f83483a[iS];
    }

    void v(int i10) {
        a3.b(i10, "expectedSize");
        int iA = b6.a(i10, 1.0d);
        this.f83485c = 0;
        this.f83483a = (K[]) new Object[i10];
        this.f83484b = (V[]) new Object[i10];
        this.f83487e = k(iA);
        this.f83488f = k(iA);
        this.f83489g = k(i10);
        this.f83490h = k(i10);
        this.f83491i = -2;
        this.f83492j = -2;
        this.f83493k = k(i10);
        this.f83494l = k(i10);
    }

    @Override // com.google.common.collect.w
    public w<V, K> w2() {
        w<V, K> wVar = this.f83498p;
        if (wVar != null) {
            return wVar;
        }
        d dVar = new d(this);
        this.f83498p = dVar;
        return dVar;
    }

    @tb.a
    V z(@a9 K key, @a9 V value, boolean force) {
        int iD = b6.d(key);
        int iR = r(key, iD);
        if (iR != -1) {
            V v10 = this.f83484b[iR];
            if (com.google.common.base.d0.a(v10, value)) {
                return value;
            }
            I(iR, value, force);
            return v10;
        }
        int iD2 = b6.d(value);
        int iT = t(value, iD2);
        if (!force) {
            com.google.common.base.j0.u(iT == -1, "Value already present: %s", value);
        } else if (iT != -1) {
            F(iT, iD2);
        }
        n(this.f83485c + 1);
        K[] kArr = this.f83483a;
        int i10 = this.f83485c;
        kArr[i10] = key;
        this.f83484b[i10] = value;
        w(i10, iD);
        x(this.f83485c, iD2);
        J(this.f83492j, this.f83485c);
        J(this.f83485c, -2);
        this.f83485c++;
        this.f83486d++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.w
    public Set<V> values() {
        Set<V> set = this.f83496n;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.f83496n = gVar;
        return gVar;
    }
}