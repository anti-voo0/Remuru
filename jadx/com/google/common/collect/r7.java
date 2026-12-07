package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.y9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: LinkedHashMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public final class r7<K, V> extends s7<K, V> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f83251l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f83252m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @com.google.common.annotations.e
    static final double f83253n = 1.0d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f83254o = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @com.google.common.annotations.e
    transient int f83255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient b<K, V> f83256k;

    /* JADX INFO: compiled from: LinkedHashMultimap.java */
    class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b<K, V> f83257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        b<K, V> f83258b;

        a() {
            this.f83257a = r7.this.f83256k.d();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            b<K, V> bVar = this.f83257a;
            this.f83258b = bVar;
            this.f83257a = bVar.d();
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83257a != r7.this.f83256k;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.j0.h0(this.f83258b != null, "no calls to next() since the last call to remove()");
            r7 r7Var = r7.this;
            b<K, V> bVar = this.f83258b;
            r7Var.remove(bVar.f82638a, bVar.f82639b);
            this.f83258b = null;
        }
    }

    /* JADX INFO: compiled from: LinkedHashMultimap.java */
    @com.google.common.annotations.e
    static final class b<K, V> extends h6<K, V> implements d<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f83260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        b<K, V> f83261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        private d<K, V> f83262f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        private d<K, V> f83263g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @tb.a
        private b<K, V> f83264h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @tb.a
        private b<K, V> f83265i;

        b(@a9 K key, @a9 V value, int smearedValueHash, @tb.a b<K, V> nextInValueBucket) {
            super(key, value);
            this.f83260d = smearedValueHash;
            this.f83261e = nextInValueBucket;
        }

        static <K, V> b<K, V> h() {
            return new b<>(null, null, 0, null);
        }

        public b<K, V> a() {
            b<K, V> bVar = this.f83264h;
            Objects.requireNonNull(bVar);
            return bVar;
        }

        @Override // com.google.common.collect.r7.d
        public d<K, V> b() {
            d<K, V> dVar = this.f83262f;
            Objects.requireNonNull(dVar);
            return dVar;
        }

        @Override // com.google.common.collect.r7.d
        public void c(d<K, V> entry) {
            this.f83263g = entry;
        }

        public b<K, V> d() {
            b<K, V> bVar = this.f83265i;
            Objects.requireNonNull(bVar);
            return bVar;
        }

        @Override // com.google.common.collect.r7.d
        public void e(d<K, V> entry) {
            this.f83262f = entry;
        }

        @Override // com.google.common.collect.r7.d
        public d<K, V> f() {
            d<K, V> dVar = this.f83263g;
            Objects.requireNonNull(dVar);
            return dVar;
        }

        boolean g(@tb.a Object v10, int smearedVHash) {
            return this.f83260d == smearedVHash && com.google.common.base.d0.a(this.f82639b, v10);
        }

        public void i(b<K, V> multimapPredecessor) {
            this.f83264h = multimapPredecessor;
        }

        public void j(b<K, V> multimapSuccessor) {
            this.f83265i = multimapSuccessor;
        }
    }

    /* JADX INFO: compiled from: LinkedHashMultimap.java */
    @com.google.common.annotations.e
    final class c extends y9.k<V> implements d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        private final K f83266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.common.annotations.e
        b<K, V>[] f83267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f83268c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f83269d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d<K, V> f83270e = this;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d<K, V> f83271f = this;

        /* JADX INFO: compiled from: LinkedHashMultimap.java */
        class a implements Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            d<K, V> f83273a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @tb.a
            b<K, V> f83274b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f83275c;

            a() {
                this.f83273a = c.this.f83270e;
                this.f83275c = c.this.f83269d;
            }

            private void a() {
                if (c.this.f83269d != this.f83275c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                return this.f83273a != c.this;
            }

            @Override // java.util.Iterator
            @a9
            public V next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                b<K, V> bVar = (b) this.f83273a;
                V v10 = (V) bVar.f82639b;
                this.f83274b = bVar;
                this.f83273a = bVar.f();
                return v10;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                com.google.common.base.j0.h0(this.f83274b != null, "no calls to next() since the last call to remove()");
                c.this.remove(this.f83274b.f82639b);
                this.f83275c = c.this.f83269d;
                this.f83274b = null;
            }
        }

        c(@a9 K key, int expectedValues) {
            this.f83266a = key;
            this.f83267b = new b[b6.a(expectedValues, 1.0d)];
        }

        private int l() {
            return this.f83267b.length - 1;
        }

        private void m() {
            if (b6.b(this.f83268c, this.f83267b.length, 1.0d)) {
                int length = this.f83267b.length * 2;
                b<K, V>[] bVarArr = new b[length];
                this.f83267b = bVarArr;
                int i10 = length - 1;
                for (d<K, V> dVarF = this.f83270e; dVarF != this; dVarF = dVarF.f()) {
                    b<K, V> bVar = (b) dVarF;
                    int i11 = bVar.f83260d & i10;
                    bVar.f83261e = bVarArr[i11];
                    bVarArr[i11] = bVar;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(@a9 V value) {
            int iD = b6.d(value);
            int iL = l() & iD;
            b<K, V> bVar = this.f83267b[iL];
            for (b<K, V> bVar2 = bVar; bVar2 != null; bVar2 = bVar2.f83261e) {
                if (bVar2.g(value, iD)) {
                    return false;
                }
            }
            b<K, V> bVar3 = new b<>(this.f83266a, value, iD, bVar);
            r7.U(this.f83271f, bVar3);
            r7.U(bVar3, this);
            r7.T(r7.this.f83256k.a(), bVar3);
            r7.T(bVar3, r7.this.f83256k);
            this.f83267b[iL] = bVar3;
            this.f83268c++;
            this.f83269d++;
            m();
            return true;
        }

        @Override // com.google.common.collect.r7.d
        public d<K, V> b() {
            return this.f83271f;
        }

        @Override // com.google.common.collect.r7.d
        public void c(d<K, V> entry) {
            this.f83270e = entry;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.f83267b, (Object) null);
            this.f83268c = 0;
            for (d<K, V> dVarF = this.f83270e; dVarF != this; dVarF = dVarF.f()) {
                r7.Q((b) dVarF);
            }
            r7.U(this, this);
            this.f83269d++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            int iD = b6.d(o10);
            for (b<K, V> bVar = this.f83267b[l() & iD]; bVar != null; bVar = bVar.f83261e) {
                if (bVar.g(o10, iD)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.r7.d
        public void e(d<K, V> entry) {
            this.f83271f = entry;
        }

        @Override // com.google.common.collect.r7.d
        public d<K, V> f() {
            return this.f83270e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @y5.a
        public boolean remove(@tb.a Object o10) {
            int iD = b6.d(o10);
            int iL = l() & iD;
            b<K, V> bVar = null;
            for (b<K, V> bVar2 = this.f83267b[iL]; bVar2 != null; bVar2 = bVar2.f83261e) {
                if (bVar2.g(o10, iD)) {
                    if (bVar == null) {
                        this.f83267b[iL] = bVar2.f83261e;
                    } else {
                        bVar.f83261e = bVar2.f83261e;
                    }
                    r7.R(bVar2);
                    r7.Q(bVar2);
                    this.f83268c--;
                    this.f83269d++;
                    return true;
                }
                bVar = bVar2;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f83268c;
        }
    }

    /* JADX INFO: compiled from: LinkedHashMultimap.java */
    private interface d<K, V> {
        d<K, V> b();

        void c(d<K, V> entry);

        void e(d<K, V> entry);

        d<K, V> f();
    }

    private r7(int keyCapacity, int valueSetCapacity) {
        super(f3.i0(keyCapacity));
        this.f83255j = 2;
        a3.b(valueSetCapacity, "expectedValuesPerKey");
        this.f83255j = valueSetCapacity;
        b<K, V> bVarH = b.h();
        this.f83256k = bVarH;
        T(bVarH, bVarH);
    }

    public static <K, V> r7<K, V> N() {
        return new r7<>(16, 2);
    }

    public static <K, V> r7<K, V> O(int expectedKeys, int expectedValuesPerKey) {
        return new r7<>(a8.o(expectedKeys), a8.o(expectedValuesPerKey));
    }

    public static <K, V> r7<K, V> P(j8<? extends K, ? extends V> multimap) {
        r7<K, V> r7VarO = O(multimap.keySet().size(), 2);
        super.S0(multimap);
        return r7VarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void Q(b<K, V> entry) {
        b<K, V> bVarA = entry.a();
        b<K, V> bVarD = entry.d();
        bVarA.j(bVarD);
        bVarD.i(bVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void R(d<K, V> entry) {
        U(entry.b(), entry.f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void S(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        b<K, V> bVarH = b.h();
        this.f83256k = bVarH;
        T(bVarH, bVarH);
        this.f83255j = 2;
        int i10 = stream.readInt();
        f3 f3VarI0 = f3.i0(12);
        for (int i11 = 0; i11 < i10; i11++) {
            Object object = stream.readObject();
            f3VarI0.put(object, u(object));
        }
        int i12 = stream.readInt();
        for (int i13 = 0; i13 < i12; i13++) {
            Object object2 = stream.readObject();
            Object object3 = stream.readObject();
            Collection collection = (Collection) f3VarI0.get(object2);
            Objects.requireNonNull(collection);
            collection.add(object3);
        }
        C(f3VarI0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void T(b<K, V> pred, b<K, V> succ) {
        pred.j(succ);
        succ.i(pred);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void U(d<K, V> pred, d<K, V> succ) {
        pred.c(succ);
        succ.e(pred);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void V(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(super.keySet().size());
        Iterator it = super.keySet().iterator();
        while (it.hasNext()) {
            stream.writeObject(it.next());
        }
        stream.writeInt(super.size());
        for (Map.Entry entry : super.entries()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean F4(@tb.a Object key, @tb.a Object value) {
        return super.F4(key, value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.m
    /* JADX INFO: renamed from: G */
    public Set<V> t() {
        return g3.l0(this.f83255j);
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

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public /* bridge */ /* synthetic */ Set b(@tb.a Object key) {
        return super.b(key);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public Collection c(@a9 Object key, Iterable values) {
        return super.c(key, values);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8
    public void clear() {
        super.clear();
        b<K, V> bVar = this.f83256k;
        T(bVar, bVar);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean containsKey(@tb.a Object key) {
        return super.containsKey(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean containsValue(@tb.a Object value) {
        return super.containsValue(value);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public /* bridge */ /* synthetic */ Map e() {
        return super.e();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public Collection entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public /* bridge */ /* synthetic */ Set v(@a9 Object key) {
        return super.v(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h
    Iterator<Map.Entry<K, V>> j() {
        return new a();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h
    Iterator<V> k() {
        return new a8.f(new a());
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public Set<K> keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean put(@a9 Object key, @a9 Object value) {
        return super.put(key, value);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean remove(@tb.a Object key, @tb.a Object value) {
        return super.remove(key, value);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e
    Collection t() {
        return g3.l0(this.f83255j);
    }

    @Override // com.google.common.collect.h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.e
    Collection<V> u(@a9 K key) {
        return new c(key, this.f83255j);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ p8 z() {
        return super.z();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public Set<V> c(@a9 K key, Iterable<? extends V> values) {
        return super.c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }
}