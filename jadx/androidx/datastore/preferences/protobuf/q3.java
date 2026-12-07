package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.c1;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes2.dex */
class q3<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<q3<K, V>.e> f45054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f45055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f45056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile q3<K, V>.g f45057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<K, V> f45058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile q3<K, V>.c f45059g;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    static class a<FieldDescriptorType> extends q3<FieldDescriptorType, Object> {
        a(int i10) {
            super(i10, null);
        }

        @Override // androidx.datastore.preferences.protobuf.q3, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return put((c1.c) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.q3
        public void r() {
            if (!q()) {
                for (int i10 = 0; i10 < l(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryK = k(i10);
                    if (((c1.c) entryK.getKey()).o0()) {
                        entryK.setValue(Collections.unmodifiableList((List) entryK.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : n()) {
                    if (((c1.c) entry.getKey()).o0()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.r();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c extends q3<K, V>.g {
        private c() {
            super(q3.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.q3.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(q3.this, null);
        }

        /* synthetic */ c(q3 q3Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f45064a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f45065b = new b();

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f45064a;
            }
        }

        private d() {
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f45065b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e implements Map.Entry<K, V>, Comparable<q3<K, V>.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f45066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f45067b;

        e(q3 q3Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(q3<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f45066a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f45066a, entry.getKey()) && b(this.f45067b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f45067b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f45066a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f45067b;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            q3.this.h();
            V v11 = this.f45067b;
            this.f45067b = v10;
            return v11;
        }

        public String toString() {
            return this.f45066a + "=" + this.f45067b;
        }

        e(K k10, V v10) {
            this.f45066a = k10;
            this.f45067b = v10;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            q3.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            q3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = q3.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(q3.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            q3.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return q3.this.size();
        }

        /* synthetic */ g(q3 q3Var, a aVar) {
            this();
        }
    }

    /* synthetic */ q3(int i10, a aVar) {
        this(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int g(K k10) {
        int i10;
        int i11;
        int size = this.f45054b.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i10 = 0;
            while (i10 <= i12) {
                int i13 = (i10 + i12) / 2;
                int iCompareTo = k10.compareTo(this.f45054b.get(i13).getKey());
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
            int iCompareTo2 = k10.compareTo(this.f45054b.get(i12).getKey());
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
        if (this.f45056d) {
            throw new UnsupportedOperationException();
        }
    }

    private void j() {
        h();
        if (!this.f45054b.isEmpty() || (this.f45054b instanceof ArrayList)) {
            return;
        }
        this.f45054b = new ArrayList(this.f45053a);
    }

    private SortedMap<K, V> p() {
        h();
        if (this.f45055c.isEmpty() && !(this.f45055c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f45055c = treeMap;
            this.f45058f = treeMap.descendingMap();
        }
        return (SortedMap) this.f45055c;
    }

    static <FieldDescriptorType extends c1.c<FieldDescriptorType>> q3<FieldDescriptorType, Object> s(int i10) {
        return new a(i10, null);
    }

    static <K extends Comparable<K>, V> q3<K, V> t(int i10) {
        return new q3<>(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V v(int i10) {
        h();
        V value = this.f45054b.remove(i10).getValue();
        if (!this.f45055c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = p().entrySet().iterator();
            this.f45054b.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (!this.f45054b.isEmpty()) {
            this.f45054b.clear();
        }
        if (this.f45055c.isEmpty()) {
            return;
        }
        this.f45055c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return g(comparable) >= 0 || this.f45055c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f45057e == null) {
            this.f45057e = new g(this, null);
        }
        return this.f45057e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q3)) {
            return super.equals(obj);
        }
        q3 q3Var = (q3) obj;
        int size = size();
        if (size == q3Var.size()) {
            int iL = l();
            if (iL != q3Var.l()) {
                return entrySet().equals(q3Var.entrySet());
            }
            for (int i10 = 0; i10 < iL; i10++) {
                if (k(i10).equals(q3Var.k(i10))) {
                }
            }
            if (iL != size) {
                return this.f45055c.equals(q3Var.f45055c);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        return iG >= 0 ? this.f45054b.get(iG).getValue() : this.f45055c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iL = l();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            iHashCode += this.f45054b.get(i10).hashCode();
        }
        return m() > 0 ? this.f45055c.hashCode() + iHashCode : iHashCode;
    }

    Set<Map.Entry<K, V>> i() {
        if (this.f45059g == null) {
            this.f45059g = new c(this, null);
        }
        return this.f45059g;
    }

    public Map.Entry<K, V> k(int i10) {
        return this.f45054b.get(i10);
    }

    public int l() {
        return this.f45054b.size();
    }

    public int m() {
        return this.f45055c.size();
    }

    public Iterable<Map.Entry<K, V>> n() {
        return this.f45055c.isEmpty() ? d.b() : this.f45055c.entrySet();
    }

    Iterable<Map.Entry<K, V>> o() {
        return this.f45058f.isEmpty() ? d.b() : this.f45058f.entrySet();
    }

    public boolean q() {
        return this.f45056d;
    }

    public void r() {
        if (this.f45056d) {
            return;
        }
        this.f45055c = this.f45055c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f45055c);
        this.f45058f = this.f45058f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f45058f);
        this.f45056d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        if (iG >= 0) {
            return v(iG);
        }
        if (this.f45055c.isEmpty()) {
            return null;
        }
        return this.f45055c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f45055c.size() + this.f45054b.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public V put(K k10, V v10) {
        h();
        int iG = g(k10);
        if (iG >= 0) {
            return this.f45054b.get(iG).setValue(v10);
        }
        j();
        int i10 = -(iG + 1);
        if (i10 >= this.f45053a) {
            return p().put(k10, v10);
        }
        int size = this.f45054b.size();
        int i11 = this.f45053a;
        if (size == i11) {
            q3<K, V>.e eVarRemove = this.f45054b.remove(i11 - 1);
            p().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f45054b.add(i10, new e(k10, v10));
        return null;
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f45061b;

        private b() {
            this.f45060a = q3.this.f45054b.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f45061b == null) {
                this.f45061b = q3.this.f45058f.entrySet().iterator();
            }
            return this.f45061b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = q3.this.f45054b;
            int i10 = this.f45060a - 1;
            this.f45060a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f45060a;
            return (i10 > 0 && i10 <= q3.this.f45054b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(q3 q3Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class f implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f45070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f45071c;

        private f() {
            this.f45069a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f45071c == null) {
                this.f45071c = q3.this.f45055c.entrySet().iterator();
            }
            return this.f45071c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f45070b = true;
            int i10 = this.f45069a + 1;
            this.f45069a = i10;
            return i10 < q3.this.f45054b.size() ? (Map.Entry) q3.this.f45054b.get(this.f45069a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45069a + 1 < q3.this.f45054b.size() || (!q3.this.f45055c.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f45070b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f45070b = false;
            q3.this.h();
            if (this.f45069a >= q3.this.f45054b.size()) {
                a().remove();
                return;
            }
            q3 q3Var = q3.this;
            int i10 = this.f45069a;
            this.f45069a = i10 - 1;
            q3Var.v(i10);
        }

        /* synthetic */ f(q3 q3Var, a aVar) {
            this();
        }
    }

    private q3(int i10) {
        this.f45053a = i10;
        this.f45054b = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f45055c = map;
        this.f45058f = map;
    }
}