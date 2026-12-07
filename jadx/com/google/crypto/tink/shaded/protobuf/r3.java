package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.e1;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes5.dex */
class r3<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f87046g = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<r3<K, V>.d> f87047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<K, V> f87048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f87049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile r3<K, V>.f f87050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<K, V> f87051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile r3<K, V>.c f87052f;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    class a<FieldDescriptorType> extends r3<FieldDescriptorType, Object> {
        a() {
            super(null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r3, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object key, Object value) {
            return super.put((Comparable) key, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r3
        public void q() {
            if (!p()) {
                for (int i10 = 0; i10 < l(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryK = k(i10);
                    if (((e1.c) entryK.getKey()).o0()) {
                        entryK.setValue(Collections.unmodifiableList((List) entryK.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : n()) {
                    if (((e1.c) entry.getKey()).o0()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.q();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c extends r3<K, V>.f {
        private c() {
            super(r3.this, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r3.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(r3.this, null);
        }

        /* synthetic */ c(r3 r3Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class d implements Map.Entry<K, V>, Comparable<r3<K, V>.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f87057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f87058b;

        d(final r3 this$0, Map.Entry<K, V> copy) {
            this(copy.getKey(), copy.getValue());
        }

        private boolean b(Object o12, Object o22) {
            return o12 == null ? o22 == null : o12.equals(o22);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(r3<K, V>.d other) {
            return getKey().compareTo(other.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f87057a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o10) {
            if (o10 == this) {
                return true;
            }
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            return b(this.f87057a, entry.getKey()) && b(this.f87058b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f87058b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f87057a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f87058b;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V newValue) {
            r3.this.h();
            V v10 = this.f87058b;
            this.f87058b = newValue;
            return v10;
        }

        public String toString() {
            return this.f87057a + "=" + this.f87058b;
        }

        d(K key, V value) {
            this.f87057a = key;
            this.f87058b = value;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class f extends AbstractSet<Map.Entry<K, V>> {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            r3.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            r3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o10) {
            Map.Entry entry = (Map.Entry) o10;
            Object obj = r3.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj != value) {
                return obj != null && obj.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(r3.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o10) {
            Map.Entry entry = (Map.Entry) o10;
            if (!contains(entry)) {
                return false;
            }
            r3.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return r3.this.size();
        }

        /* synthetic */ f(r3 r3Var, a aVar) {
            this();
        }
    }

    /* synthetic */ r3(a aVar) {
        this();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int g(K key) {
        int i10;
        int i11;
        int size = this.f87047a.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i10 = 0;
            while (i10 <= i12) {
                int i13 = (i10 + i12) / 2;
                int iCompareTo = key.compareTo(this.f87047a.get(i13).getKey());
                if (iCompareTo < 0) {
                    i12 = i13 - 1;
                } else {
                    if (iCompareTo <= 0) {
                        return i13;
                    }
                    i10 = i13 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = key.compareTo(this.f87047a.get(i12).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i12;
                }
                i10 = 0;
                while (i10 <= i12) {
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f87049c) {
            throw new UnsupportedOperationException();
        }
    }

    private void j() {
        h();
        if (!this.f87047a.isEmpty() || (this.f87047a instanceof ArrayList)) {
            return;
        }
        this.f87047a = new ArrayList(16);
    }

    private SortedMap<K, V> o() {
        h();
        if (this.f87048b.isEmpty() && !(this.f87048b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f87048b = treeMap;
            this.f87051e = treeMap.descendingMap();
        }
        return (SortedMap) this.f87048b;
    }

    static <FieldDescriptorType extends e1.c<FieldDescriptorType>> r3<FieldDescriptorType, Object> r() {
        return new a(null);
    }

    static <K extends Comparable<K>, V> r3<K, V> s() {
        return new r3<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V u(int index) {
        h();
        V value = this.f87047a.remove(index).getValue();
        if (!this.f87048b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = o().entrySet().iterator();
            this.f87047a.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (!this.f87047a.isEmpty()) {
            this.f87047a.clear();
        }
        if (this.f87048b.isEmpty()) {
            return;
        }
        this.f87048b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object o10) {
        Comparable comparable = (Comparable) o10;
        return g(comparable) >= 0 || this.f87048b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f87050d == null) {
            this.f87050d = new f(this, null);
        }
        return this.f87050d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (!(o10 instanceof r3)) {
            return super.equals(o10);
        }
        r3 r3Var = (r3) o10;
        int size = size();
        if (size == r3Var.size()) {
            int iL = l();
            if (iL != r3Var.l()) {
                return entrySet().equals(r3Var.entrySet());
            }
            for (int i10 = 0; i10 < iL; i10++) {
                if (k(i10).equals(r3Var.k(i10))) {
                }
            }
            if (iL != size) {
                return this.f87048b.equals(r3Var.f87048b);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object o10) {
        Comparable comparable = (Comparable) o10;
        int iG = g(comparable);
        return iG >= 0 ? this.f87047a.get(iG).getValue() : this.f87048b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iL = l();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            iHashCode += this.f87047a.get(i10).hashCode();
        }
        return m() > 0 ? this.f87048b.hashCode() + iHashCode : iHashCode;
    }

    Set<Map.Entry<K, V>> i() {
        if (this.f87052f == null) {
            this.f87052f = new c(this, null);
        }
        return this.f87052f;
    }

    public Map.Entry<K, V> k(int index) {
        return this.f87047a.get(index);
    }

    public int l() {
        return this.f87047a.size();
    }

    public int m() {
        return this.f87048b.size();
    }

    public Iterable<Map.Entry<K, V>> n() {
        return this.f87048b.isEmpty() ? Collections.EMPTY_SET : this.f87048b.entrySet();
    }

    public boolean p() {
        return this.f87049c;
    }

    public void q() {
        if (this.f87049c) {
            return;
        }
        this.f87048b = this.f87048b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f87048b);
        this.f87051e = this.f87051e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f87051e);
        this.f87049c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object o10) {
        h();
        Comparable comparable = (Comparable) o10;
        int iG = g(comparable);
        if (iG >= 0) {
            return u(iG);
        }
        if (this.f87048b.isEmpty()) {
            return null;
        }
        return this.f87048b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f87048b.size() + this.f87047a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public V put(K k10, V v10) {
        h();
        int iG = g(k10);
        if (iG >= 0) {
            return this.f87047a.get(iG).setValue(v10);
        }
        j();
        int i10 = -(iG + 1);
        if (i10 >= 16) {
            return o().put(k10, v10);
        }
        if (this.f87047a.size() == 16) {
            r3<K, V>.d dVarRemove = this.f87047a.remove(15);
            o().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f87047a.add(i10, new d(k10, v10));
        return null;
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f87053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f87054b;

        private b() {
            this.f87053a = r3.this.f87047a.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f87054b == null) {
                this.f87054b = r3.this.f87051e.entrySet().iterator();
            }
            return this.f87054b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = r3.this.f87047a;
            int i10 = this.f87053a - 1;
            this.f87053a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f87053a;
            return (i10 > 0 && i10 <= r3.this.f87047a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(r3 r3Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f87060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f87061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f87062c;

        private e() {
            this.f87060a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f87062c == null) {
                this.f87062c = r3.this.f87048b.entrySet().iterator();
            }
            return this.f87062c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f87061b = true;
            int i10 = this.f87060a + 1;
            this.f87060a = i10;
            return i10 < r3.this.f87047a.size() ? (Map.Entry) r3.this.f87047a.get(this.f87060a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f87060a + 1 < r3.this.f87047a.size() || (!r3.this.f87048b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f87061b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f87061b = false;
            r3.this.h();
            if (this.f87060a >= r3.this.f87047a.size()) {
                a().remove();
                return;
            }
            r3 r3Var = r3.this;
            int i10 = this.f87060a;
            this.f87060a = i10 - 1;
            r3Var.u(i10);
        }

        /* synthetic */ e(r3 r3Var, a aVar) {
            this();
        }
    }

    private r3() {
        this.f87047a = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f87048b = map;
        this.f87051e = map;
    }
}