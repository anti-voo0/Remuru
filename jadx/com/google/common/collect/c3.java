package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: CompactHashMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
class c3<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f82444j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @com.google.common.annotations.e
    static final double f82445k = 0.001d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f82446l = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    private transient Object f82447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    transient int[] f82448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    transient Object[] f82449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    transient Object[] f82450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f82451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f82452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<K> f82453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<Map.Entry<K, V>> f82454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Collection<V> f82455i;

    /* JADX INFO: compiled from: CompactHashMap.java */
    class a extends c3<K, V>.e<K> {
        a() {
            super(c3.this, null);
        }

        @Override // com.google.common.collect.c3.e
        @a9
        K b(int i10) {
            return (K) c3.b(c3.this, i10);
        }
    }

    /* JADX INFO: compiled from: CompactHashMap.java */
    class b extends c3<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(c3.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.c3.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int entry) {
            return new g(entry);
        }
    }

    /* JADX INFO: compiled from: CompactHashMap.java */
    class c extends c3<K, V>.e<V> {
        c() {
            super(c3.this, null);
        }

        @Override // com.google.common.collect.c3.e
        @a9
        V b(int i10) {
            return (V) c3.k(c3.this, i10);
        }
    }

    /* JADX INFO: compiled from: CompactHashMap.java */
    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            Map<K, V> mapY = c3.this.y();
            if (mapY != null) {
                return mapY.entrySet().contains(o10);
            }
            if (o10 instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) o10;
                int iF = c3.this.F(entry.getKey());
                if (iF != -1 && com.google.common.base.d0.a(c3.k(c3.this, iF), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return c3.this.A();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            int iD;
            int iF;
            Map<K, V> mapY = c3.this.y();
            if (mapY != null) {
                return mapY.entrySet().remove(o10);
            }
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            if (c3.this.L() || (iF = e3.f(entry.getKey(), entry.getValue(), (iD = c3.this.D()), c3.m(c3.this), c3.this.O(), c3.this.P(), c3.this.S())) == -1) {
                return false;
            }
            c3.this.K(iF, iD);
            c3.e(c3.this);
            c3.this.E();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c3.this.size();
        }
    }

    /* JADX INFO: compiled from: CompactHashMap.java */
    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            return c3.this.containsKey(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return c3.this.J();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            Map<K, V> mapY = c3.this.y();
            return mapY != null ? mapY.keySet().remove(o10) : c3.this.N(o10) != c3.f82444j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c3.this.size();
        }
    }

    /* JADX INFO: compiled from: CompactHashMap.java */
    final class g extends com.google.common.collect.g<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        private final K f82465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f82466b;

        g(int i10) {
            this.f82465a = (K) c3.b(c3.this, i10);
            this.f82466b = i10;
        }

        private void a() {
            int i10 = this.f82466b;
            if (i10 == -1 || i10 >= c3.this.size() || !com.google.common.base.d0.a(this.f82465a, c3.b(c3.this, this.f82466b))) {
                this.f82466b = c3.this.F(this.f82465a);
            }
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public K getKey() {
            return this.f82465a;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V getValue() {
            Map<K, V> mapY = c3.this.y();
            if (mapY != null) {
                return mapY.get(this.f82465a);
            }
            a();
            int i10 = this.f82466b;
            if (i10 == -1) {
                return null;
            }
            return (V) c3.k(c3.this, i10);
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V setValue(@a9 V v10) {
            Map<K, V> mapY = c3.this.y();
            if (mapY != null) {
                return mapY.put(this.f82465a, v10);
            }
            a();
            int i10 = this.f82466b;
            if (i10 == -1) {
                c3.this.put(this.f82465a, v10);
                return null;
            }
            V v11 = (V) c3.k(c3.this, i10);
            c3.this.a0(this.f82466b, v10);
            return v11;
        }
    }

    /* JADX INFO: compiled from: CompactHashMap.java */
    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            c3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return c3.this.e0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return c3.this.size();
        }
    }

    c3() {
        G(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int D() {
        return (1 << (this.f82451e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F(@tb.a Object key) {
        if (L()) {
            return -1;
        }
        int iD = b6.d(key);
        int iD2 = D();
        Object obj = this.f82447a;
        Objects.requireNonNull(obj);
        int iH = e3.h(obj, iD & iD2);
        if (iH == 0) {
            return -1;
        }
        int i10 = ~iD2;
        int i11 = iD & i10;
        do {
            int i12 = iH - 1;
            int i13 = O()[i12];
            if ((i13 & i10) == i11 && com.google.common.base.d0.a(key, P()[i12])) {
                return i12;
            }
            iH = i13 & iD2;
        } while (iH != 0);
        return -1;
    }

    private K I(int i10) {
        return (K) P()[i10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.d
    private void M(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i10 = stream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(android.support.v4.media.a.a("Invalid size: ", i10));
        }
        G(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object N(@tb.a Object key) {
        if (L()) {
            return f82444j;
        }
        int iD = D();
        Object obj = this.f82447a;
        Objects.requireNonNull(obj);
        int iF = e3.f(key, null, iD, obj, O(), P(), null);
        if (iF == -1) {
            return f82444j;
        }
        Object obj2 = S()[iF];
        K(iF, iD);
        this.f82452f--;
        E();
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] O() {
        int[] iArr = this.f82448b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] P() {
        Object[] objArr = this.f82449c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private Object R() {
        Object obj = this.f82447a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] S() {
        Object[] objArr = this.f82450d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void V(int newSize) {
        int iMin;
        int length = O().length;
        if (newSize <= length || (iMin = Math.min(kotlinx.coroutines.internal.f0.f110419j, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        U(iMin);
    }

    @y5.a
    private int W(int oldMask, int newCapacity, int targetHash, int targetEntryIndex) {
        Object objA = e3.a(newCapacity);
        int i10 = newCapacity - 1;
        if (targetEntryIndex != 0) {
            e3.i(objA, targetHash & i10, targetEntryIndex + 1);
        }
        Object obj = this.f82447a;
        Objects.requireNonNull(obj);
        int[] iArrO = O();
        for (int i11 = 0; i11 <= oldMask; i11++) {
            int iH = e3.h(obj, i11);
            while (iH != 0) {
                int i12 = iH - 1;
                int i13 = iArrO[i12];
                int i14 = ((~oldMask) & i13) | i11;
                int i15 = i14 & i10;
                int iH2 = e3.h(objA, i15);
                e3.i(objA, i15, iH);
                iArrO[i12] = e3.d(i14, iH2, i10);
                iH = i13 & oldMask;
            }
        }
        this.f82447a = objA;
        Y(i10);
        return i10;
    }

    private void X(int i10, int value) {
        O()[i10] = value;
    }

    private void Y(int mask) {
        this.f82451e = e3.d(this.f82451e, 32 - Integer.numberOfLeadingZeros(mask), 31);
    }

    private void Z(int i10, K key) {
        P()[i10] = key;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(int i10, V value) {
        S()[i10] = value;
    }

    static Object b(c3 c3Var, int i10) {
        return c3Var.P()[i10];
    }

    private V d0(int i10) {
        return (V) S()[i10];
    }

    static /* synthetic */ int e(c3 c3Var) {
        int i10 = c3Var.f82452f;
        c3Var.f82452f = i10 - 1;
        return i10;
    }

    @com.google.common.annotations.d
    private void g0(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<Map.Entry<K, V>> itA = A();
        while (itA.hasNext()) {
            Map.Entry<K, V> next = itA.next();
            stream.writeObject(next.getKey());
            stream.writeObject(next.getValue());
        }
    }

    static Object k(c3 c3Var, int i10) {
        return c3Var.S()[i10];
    }

    static Object m(c3 c3Var) {
        Object obj = c3Var.f82447a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static <K, V> c3<K, V> s() {
        return new c3<>();
    }

    public static <K, V> c3<K, V> x(int expectedSize) {
        return new c3<>(expectedSize);
    }

    private int z(int i10) {
        return O()[i10];
    }

    Iterator<Map.Entry<K, V>> A() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.entrySet().iterator() : new b();
    }

    int B() {
        return isEmpty() ? -1 : 0;
    }

    int C(int entryIndex) {
        int i10 = entryIndex + 1;
        if (i10 < this.f82452f) {
            return i10;
        }
        return -1;
    }

    void E() {
        this.f82451e += 32;
    }

    void G(int expectedSize) {
        com.google.common.base.j0.e(expectedSize >= 0, "Expected size must be >= 0");
        this.f82451e = com.google.common.primitives.l.h(expectedSize, 1, kotlinx.coroutines.internal.f0.f110419j);
    }

    void H(int entryIndex, @a9 K key, @a9 V value, int hash, int mask) {
        X(entryIndex, e3.d(hash, 0, mask));
        Z(entryIndex, key);
        a0(entryIndex, value);
    }

    Iterator<K> J() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.keySet().iterator() : new a();
    }

    void K(int dstIndex, int mask) {
        Object obj = this.f82447a;
        Objects.requireNonNull(obj);
        int[] iArrO = O();
        Object[] objArrP = P();
        Object[] objArrS = S();
        int size = size();
        int i10 = size - 1;
        if (dstIndex >= i10) {
            objArrP[dstIndex] = null;
            objArrS[dstIndex] = null;
            iArrO[dstIndex] = 0;
            return;
        }
        Object obj2 = objArrP[i10];
        objArrP[dstIndex] = obj2;
        objArrS[dstIndex] = objArrS[i10];
        objArrP[i10] = null;
        objArrS[i10] = null;
        iArrO[dstIndex] = iArrO[i10];
        iArrO[i10] = 0;
        int iD = b6.d(obj2) & mask;
        int iH = e3.h(obj, iD);
        if (iH == size) {
            e3.i(obj, iD, dstIndex + 1);
            return;
        }
        while (true) {
            int i11 = iH - 1;
            int i12 = iArrO[i11];
            int i13 = i12 & mask;
            if (i13 == size) {
                iArrO[i11] = e3.d(i12, dstIndex + 1, mask);
                return;
            }
            iH = i13;
        }
    }

    boolean L() {
        return this.f82447a == null;
    }

    void U(int newCapacity) {
        this.f82448b = Arrays.copyOf(O(), newCapacity);
        this.f82449c = Arrays.copyOf(P(), newCapacity);
        this.f82450d = Arrays.copyOf(S(), newCapacity);
    }

    public void b0() {
        if (L()) {
            return;
        }
        Map<K, V> mapY = y();
        if (mapY != null) {
            Map<K, V> mapU = u(size());
            mapU.putAll(mapY);
            this.f82447a = mapU;
            return;
        }
        int i10 = this.f82452f;
        if (i10 < O().length) {
            U(i10);
        }
        int iJ = e3.j(i10);
        int iD = D();
        if (iJ < iD) {
            W(iD, iJ, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (L()) {
            return;
        }
        E();
        Map<K, V> mapY = y();
        if (mapY != null) {
            this.f82451e = com.google.common.primitives.l.h(size(), 3, kotlinx.coroutines.internal.f0.f110419j);
            mapY.clear();
            this.f82447a = null;
            this.f82452f = 0;
            return;
        }
        Arrays.fill(P(), 0, this.f82452f, (Object) null);
        Arrays.fill(S(), 0, this.f82452f, (Object) null);
        Object obj = this.f82447a;
        Objects.requireNonNull(obj);
        e3.g(obj);
        Arrays.fill(O(), 0, this.f82452f, 0);
        this.f82452f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tb.a Object key) {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.containsKey(key) : F(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tb.a Object value) {
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.containsValue(value);
        }
        for (int i10 = 0; i10 < this.f82452f; i10++) {
            if (com.google.common.base.d0.a(value, S()[i10])) {
                return true;
            }
        }
        return false;
    }

    Iterator<V> e0() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f82454h;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setT = t();
        this.f82454h = setT;
        return setT;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    public V get(@tb.a Object obj) {
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.get(obj);
        }
        int iF = F(obj);
        if (iF == -1) {
            return null;
        }
        o(iF);
        return (V) S()[iF];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f82453g;
        if (set != null) {
            return set;
        }
        Set<K> setV = v();
        this.f82453g = setV;
        return setV;
    }

    void o(int index) {
    }

    int p(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V put(@a9 K k10, @a9 V v10) {
        if (L()) {
            q();
        }
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.put(k10, v10);
        }
        int[] iArrO = O();
        Object[] objArrP = P();
        Object[] objArrS = S();
        int i10 = this.f82452f;
        int i11 = i10 + 1;
        int iD = b6.d(k10);
        int iD2 = D();
        int i12 = iD & iD2;
        Object obj = this.f82447a;
        Objects.requireNonNull(obj);
        int iH = e3.h(obj, i12);
        if (iH != 0) {
            int i13 = ~iD2;
            int i14 = iD & i13;
            int i15 = 0;
            while (true) {
                int i16 = iH - 1;
                int i17 = iArrO[i16];
                if ((i17 & i13) == i14 && com.google.common.base.d0.a(k10, objArrP[i16])) {
                    V v11 = (V) objArrS[i16];
                    objArrS[i16] = v10;
                    o(i16);
                    return v11;
                }
                int i18 = i17 & iD2;
                i15++;
                if (i18 != 0) {
                    k10 = k10;
                    v10 = v10;
                    iH = i18;
                } else {
                    if (i15 >= 9) {
                        return r().put(k10, v10);
                    }
                    if (i11 > iD2) {
                        iD2 = W(iD2, e3.e(iD2), iD, i10);
                    } else {
                        iArrO[i16] = e3.d(i17, i11, iD2);
                    }
                }
            }
        } else if (i11 > iD2) {
            iD2 = W(iD2, e3.e(iD2), iD, i10);
        } else {
            Object obj2 = this.f82447a;
            Objects.requireNonNull(obj2);
            e3.i(obj2, i12, i11);
        }
        int i19 = iD2;
        V(i11);
        H(i10, k10, v10, iD, i19);
        this.f82452f = i11;
        E();
        return null;
    }

    @y5.a
    int q() {
        com.google.common.base.j0.h0(L(), "Arrays already allocated");
        int i10 = this.f82451e;
        int iJ = e3.j(i10);
        this.f82447a = e3.a(iJ);
        Y(iJ - 1);
        this.f82448b = new int[i10];
        this.f82449c = new Object[i10];
        this.f82450d = new Object[i10];
        return i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @y5.a
    Map<K, V> r() {
        Map<K, V> mapU = u(D() + 1);
        int iB = B();
        while (iB >= 0) {
            mapU.put(P()[iB], S()[iB]);
            iB = C(iB);
        }
        this.f82447a = mapU;
        this.f82448b = null;
        this.f82449c = null;
        this.f82450d = null;
        E();
        return mapU;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    @y5.a
    public V remove(@tb.a Object obj) {
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.remove(obj);
        }
        V v10 = (V) N(obj);
        if (v10 == f82444j) {
            return null;
        }
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.size() : this.f82452f;
    }

    Set<Map.Entry<K, V>> t() {
        return new d();
    }

    Map<K, V> u(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f);
    }

    Set<K> v() {
        return new f();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f82455i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionW = w();
        this.f82455i = collectionW;
        return collectionW;
    }

    Collection<V> w() {
        return new h();
    }

    @com.google.common.annotations.e
    @tb.a
    Map<K, V> y() {
        Object obj = this.f82447a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    c3(int expectedSize) {
        G(expectedSize);
    }

    /* JADX INFO: compiled from: CompactHashMap.java */
    private abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f82462c;

        private e() {
            this.f82460a = c3.this.f82451e;
            this.f82461b = c3.this.B();
            this.f82462c = -1;
        }

        private void a() {
            if (c3.this.f82451e != this.f82460a) {
                throw new ConcurrentModificationException();
            }
        }

        @a9
        abstract T b(int entry);

        void c() {
            this.f82460a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82461b >= 0;
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f82461b;
            this.f82462c = i10;
            T tB = b(i10);
            this.f82461b = c3.this.C(this.f82461b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            a3.e(this.f82462c >= 0);
            c();
            c3 c3Var = c3.this;
            c3Var.remove(c3.b(c3Var, this.f82462c));
            this.f82461b = c3.this.p(this.f82461b, this.f82462c);
            this.f82462c = -1;
        }

        /* synthetic */ e(c3 c3Var, a aVar) {
            this();
        }
    }
}