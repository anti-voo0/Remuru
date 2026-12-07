package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: LinkedHashTreeMap.java */
/* JADX INFO: loaded from: classes3.dex */
final class f<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<Comparable> f70700i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ boolean f70701j = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Comparator<? super K> f70702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    g<K, V>[] f70703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g<K, V> f70704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f70705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f70706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f70707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f<K, V>.d f70708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f<K, V>.e f70709h;

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    static final class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f70710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f70711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f70713d;

        b() {
        }

        void a(g<K, V> gVar) {
            gVar.f70725c = null;
            gVar.f70723a = null;
            gVar.f70724b = null;
            gVar.f70731i = 1;
            int i10 = this.f70711b;
            if (i10 > 0) {
                int i11 = this.f70713d;
                if ((i11 & 1) == 0) {
                    this.f70713d = i11 + 1;
                    this.f70711b = i10 - 1;
                    this.f70712c++;
                }
            }
            gVar.f70723a = this.f70710a;
            this.f70710a = gVar;
            int i12 = this.f70713d;
            int i13 = i12 + 1;
            this.f70713d = i13;
            int i14 = this.f70711b;
            if (i14 > 0 && (i13 & 1) == 0) {
                this.f70713d = i12 + 2;
                this.f70711b = i14 - 1;
                this.f70712c++;
            }
            int i15 = 4;
            while (true) {
                int i16 = i15 - 1;
                if ((this.f70713d & i16) != i16) {
                    return;
                }
                int i17 = this.f70712c;
                if (i17 == 0) {
                    g<K, V> gVar2 = this.f70710a;
                    g<K, V> gVar3 = gVar2.f70723a;
                    g<K, V> gVar4 = gVar3.f70723a;
                    gVar3.f70723a = gVar4.f70723a;
                    this.f70710a = gVar3;
                    gVar3.f70724b = gVar4;
                    gVar3.f70725c = gVar2;
                    gVar3.f70731i = gVar2.f70731i + 1;
                    gVar4.f70723a = gVar3;
                    gVar2.f70723a = gVar3;
                } else if (i17 == 1) {
                    g<K, V> gVar5 = this.f70710a;
                    g<K, V> gVar6 = gVar5.f70723a;
                    this.f70710a = gVar6;
                    gVar6.f70725c = gVar5;
                    gVar6.f70731i = gVar5.f70731i + 1;
                    gVar5.f70723a = gVar6;
                    this.f70712c = 0;
                } else if (i17 == 2) {
                    this.f70712c = 0;
                }
                i15 *= 2;
            }
        }

        void b(int i10) {
            this.f70711b = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
            this.f70713d = 0;
            this.f70712c = 0;
            this.f70710a = null;
        }

        g<K, V> c() {
            g<K, V> gVar = this.f70710a;
            if (gVar.f70723a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    static class c<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f70714a;

        c() {
        }

        public g<K, V> a() {
            g<K, V> gVar = this.f70714a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.f70723a;
            gVar.f70723a = null;
            g<K, V> gVar3 = gVar.f70725c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                if (gVar2 == null) {
                    this.f70714a = gVar4;
                    return gVar;
                }
                gVar2.f70723a = gVar4;
                gVar3 = gVar2.f70724b;
            }
        }

        void b(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.f70723a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f70724b;
            }
            this.f70714a = gVar2;
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    final class d extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: compiled from: LinkedHashTreeMap.java */
        class a extends f<K, V>.AbstractC0712f<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && f.this.e((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g<K, V> gVarE;
            if (!(obj instanceof Map.Entry) || (gVarE = f.this.e((Map.Entry) obj)) == null) {
                return false;
            }
            f.this.i(gVarE, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f.this.f70705d;
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    final class e extends AbstractSet<K> {

        /* JADX INFO: compiled from: LinkedHashTreeMap.java */
        class a extends f<K, V>.AbstractC0712f<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f70728f;
            }
        }

        e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return f.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return f.this.j(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f.this.f70705d;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.moshi.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    abstract class AbstractC0712f<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f70719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f70720b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f70721c;

        AbstractC0712f() {
            this.f70719a = f.this.f70704c.f70726d;
            this.f70721c = f.this.f70706e;
        }

        final g<K, V> a() {
            g<K, V> gVar = this.f70719a;
            f fVar = f.this;
            if (gVar == fVar.f70704c) {
                throw new NoSuchElementException();
            }
            if (fVar.f70706e != this.f70721c) {
                throw new ConcurrentModificationException();
            }
            this.f70719a = gVar.f70726d;
            this.f70720b = gVar;
            return gVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f70719a != f.this.f70704c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> gVar = this.f70720b;
            if (gVar == null) {
                throw new IllegalStateException();
            }
            f.this.i(gVar, true);
            this.f70720b = null;
            this.f70721c = f.this.f70706e;
        }
    }

    f() {
        this(null);
    }

    private void a() {
        g<K, V>[] gVarArrB = b(this.f70703b);
        this.f70703b = gVarArrB;
        this.f70707f = (gVarArrB.length / 4) + (gVarArrB.length / 2);
    }

    static <K, V> g<K, V>[] b(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i10 = 0; i10 < length; i10++) {
            g<K, V> gVar = gVarArr[i10];
            if (gVar != null) {
                cVar.b(gVar);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    g<K, V> gVarA = cVar.a();
                    if (gVarA == null) {
                        break;
                    }
                    if ((gVarA.f70729g & length) == 0) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                bVar.b(i11);
                bVar2.b(i12);
                cVar.b(gVar);
                while (true) {
                    g<K, V> gVarA2 = cVar.a();
                    if (gVarA2 == null) {
                        break;
                    }
                    if ((gVarA2.f70729g & length) == 0) {
                        bVar.a(gVarA2);
                    } else {
                        bVar2.a(gVarA2);
                    }
                }
                gVarArr2[i10] = i11 > 0 ? bVar.c() : null;
                gVarArr2[i10 + length] = i12 > 0 ? bVar2.c() : null;
            }
        }
        return gVarArr2;
    }

    private boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void h(g<K, V> gVar, boolean z10) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.f70724b;
            g<K, V> gVar3 = gVar.f70725c;
            int i10 = gVar2 != null ? gVar2.f70731i : 0;
            int i11 = gVar3 != null ? gVar3.f70731i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                g<K, V> gVar4 = gVar3.f70724b;
                g<K, V> gVar5 = gVar3.f70725c;
                int i13 = (gVar4 != null ? gVar4.f70731i : 0) - (gVar5 != null ? gVar5.f70731i : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    l(gVar);
                } else {
                    m(gVar3);
                    l(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                g<K, V> gVar6 = gVar2.f70724b;
                g<K, V> gVar7 = gVar2.f70725c;
                int i14 = (gVar6 != null ? gVar6.f70731i : 0) - (gVar7 != null ? gVar7.f70731i : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    m(gVar);
                } else {
                    l(gVar2);
                    m(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                gVar.f70731i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                gVar.f70731i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            gVar = gVar.f70723a;
        }
    }

    private void k(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.f70723a;
        gVar.f70723a = null;
        if (gVar2 != null) {
            gVar2.f70723a = gVar3;
        }
        if (gVar3 == null) {
            int i10 = gVar.f70729g;
            this.f70703b[i10 & (r0.length - 1)] = gVar2;
        } else if (gVar3.f70724b == gVar) {
            gVar3.f70724b = gVar2;
        } else {
            gVar3.f70725c = gVar2;
        }
    }

    private void l(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f70724b;
        g<K, V> gVar3 = gVar.f70725c;
        g<K, V> gVar4 = gVar3.f70724b;
        g<K, V> gVar5 = gVar3.f70725c;
        gVar.f70725c = gVar4;
        if (gVar4 != null) {
            gVar4.f70723a = gVar;
        }
        k(gVar, gVar3);
        gVar3.f70724b = gVar;
        gVar.f70723a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f70731i : 0, gVar4 != null ? gVar4.f70731i : 0) + 1;
        gVar.f70731i = iMax;
        gVar3.f70731i = Math.max(iMax, gVar5 != null ? gVar5.f70731i : 0) + 1;
    }

    private void m(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f70724b;
        g<K, V> gVar3 = gVar.f70725c;
        g<K, V> gVar4 = gVar2.f70724b;
        g<K, V> gVar5 = gVar2.f70725c;
        gVar.f70724b = gVar5;
        if (gVar5 != null) {
            gVar5.f70723a = gVar;
        }
        k(gVar, gVar2);
        gVar2.f70725c = gVar;
        gVar.f70723a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f70731i : 0, gVar5 != null ? gVar5.f70731i : 0) + 1;
        gVar.f70731i = iMax;
        gVar2.f70731i = Math.max(iMax, gVar4 != null ? gVar4.f70731i : 0) + 1;
    }

    private static int n(int i10) {
        int i11 = i10 ^ ((i10 >>> 20) ^ (i10 >>> 12));
        return (i11 >>> 4) ^ ((i11 >>> 7) ^ i11);
    }

    private Object o() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f70703b, (Object) null);
        this.f70705d = 0;
        this.f70706e++;
        g<K, V> gVar = this.f70704c;
        g<K, V> gVar2 = gVar.f70726d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.f70726d;
            gVar2.f70727e = null;
            gVar2.f70726d = null;
            gVar2 = gVar3;
        }
        gVar.f70727e = gVar;
        gVar.f70726d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return g(obj) != null;
    }

    g<K, V> d(K k10, boolean z10) {
        int iCompareTo;
        g<K, V> gVar;
        Comparator<? super K> comparator = this.f70702a;
        g<K, V>[] gVarArr = this.f70703b;
        int iN = n(k10.hashCode());
        int length = (gVarArr.length - 1) & iN;
        g<K, V> gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator == f70700i ? (Comparable) k10 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(gVar2.f70728f) : comparator.compare(k10, gVar2.f70728f);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g<K, V> gVar3 = iCompareTo < 0 ? gVar2.f70724b : gVar2.f70725c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i10 = iCompareTo;
        if (!z10) {
            return null;
        }
        g<K, V> gVar4 = this.f70704c;
        if (gVar2 != null) {
            g<K, V> gVar5 = gVar2;
            gVar = new g<>(gVar5, k10, iN, gVar4, gVar4.f70727e);
            if (i10 < 0) {
                gVar5.f70724b = gVar;
            } else {
                gVar5.f70725c = gVar;
            }
            h(gVar5, true);
        } else {
            if (comparator == f70700i && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName().concat(" is not Comparable"));
            }
            gVar = new g<>(gVar2, k10, iN, gVar4, gVar4.f70727e);
            gVarArr[length] = gVar;
        }
        int i11 = this.f70705d;
        this.f70705d = i11 + 1;
        if (i11 > this.f70707f) {
            a();
        }
        this.f70706e++;
        return gVar;
    }

    g<K, V> e(Map.Entry<?, ?> entry) {
        g<K, V> gVarG = g(entry.getKey());
        if (gVarG == null || !c(gVarG.f70730h, entry.getValue())) {
            return null;
        }
        return gVarG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        f<K, V>.d dVar = this.f70708g;
        if (dVar != null) {
            return dVar;
        }
        f<K, V>.d dVar2 = new d();
        this.f70708g = dVar2;
        return dVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    g<K, V> g(Object obj) {
        if (obj != 0) {
            try {
                return d(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g<K, V> gVarG = g(obj);
        if (gVarG != null) {
            return gVarG.f70730h;
        }
        return null;
    }

    void i(g<K, V> gVar, boolean z10) {
        int i10;
        if (z10) {
            g<K, V> gVar2 = gVar.f70727e;
            gVar2.f70726d = gVar.f70726d;
            gVar.f70726d.f70727e = gVar2;
            gVar.f70727e = null;
            gVar.f70726d = null;
        }
        g<K, V> gVar3 = gVar.f70724b;
        g<K, V> gVar4 = gVar.f70725c;
        g<K, V> gVar5 = gVar.f70723a;
        int i11 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                k(gVar, gVar3);
                gVar.f70724b = null;
            } else if (gVar4 != null) {
                k(gVar, gVar4);
                gVar.f70725c = null;
            } else {
                k(gVar, null);
            }
            h(gVar5, false);
            this.f70705d--;
            this.f70706e++;
            return;
        }
        g<K, V> gVarB = gVar3.f70731i > gVar4.f70731i ? gVar3.b() : gVar4.a();
        i(gVarB, false);
        g<K, V> gVar6 = gVar.f70724b;
        if (gVar6 != null) {
            i10 = gVar6.f70731i;
            gVarB.f70724b = gVar6;
            gVar6.f70723a = gVarB;
            gVar.f70724b = null;
        } else {
            i10 = 0;
        }
        g<K, V> gVar7 = gVar.f70725c;
        if (gVar7 != null) {
            i11 = gVar7.f70731i;
            gVarB.f70725c = gVar7;
            gVar7.f70723a = gVarB;
            gVar.f70725c = null;
        }
        gVarB.f70731i = Math.max(i10, i11) + 1;
        k(gVar, gVarB);
    }

    g<K, V> j(Object obj) {
        g<K, V> gVarG = g(obj);
        if (gVarG != null) {
            i(gVarG, true);
        }
        return gVarG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        f<K, V>.e eVar = this.f70709h;
        if (eVar != null) {
            return eVar;
        }
        f<K, V>.e eVar2 = new e();
        this.f70709h = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        g<K, V> gVarD = d(k10, true);
        V v11 = gVarD.f70730h;
        gVarD.f70730h = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g<K, V> gVarJ = j(obj);
        if (gVarJ != null) {
            return gVarJ.f70730h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f70705d;
    }

    f(Comparator<? super K> comparator) {
        this.f70705d = 0;
        this.f70706e = 0;
        this.f70702a = comparator == null ? f70700i : comparator;
        this.f70704c = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.f70703b = gVarArr;
        this.f70707f = (gVarArr.length / 4) + (gVarArr.length / 2);
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    static final class g<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f70723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f70724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f70725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        g<K, V> f70726d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g<K, V> f70727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f70728f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f70729g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        V f70730h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f70731i;

        g() {
            this.f70728f = null;
            this.f70729g = -1;
            this.f70727e = this;
            this.f70726d = this;
        }

        public g<K, V> a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f70724b; gVar2 != null; gVar2 = gVar2.f70724b) {
                gVar = gVar2;
            }
            return gVar;
        }

        public g<K, V> b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f70725c; gVar2 != null; gVar2 = gVar2.f70725c) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f70728f;
                if (k10 != null ? k10.equals(entry.getKey()) : entry.getKey() == null) {
                    V v10 = this.f70730h;
                    if (v10 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v10.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f70728f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f70730h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f70728f;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f70730h;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = this.f70730h;
            this.f70730h = v10;
            return v11;
        }

        public String toString() {
            return this.f70728f + "=" + this.f70730h;
        }

        g(g<K, V> gVar, K k10, int i10, g<K, V> gVar2, g<K, V> gVar3) {
            this.f70723a = gVar;
            this.f70728f = k10;
            this.f70729g = i10;
            this.f70731i = 1;
            this.f70726d = gVar2;
            this.f70727e = gVar3;
            gVar3.f70726d = this;
            gVar2.f70727e = this;
        }
    }
}