package androidx.collection;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends o3<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    a<K, V>.C0026a f5885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    a<K, V>.c f5886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    a<K, V>.e f5887f;

    /* JADX INFO: renamed from: androidx.collection.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayMap.java */
    final class C0026a extends AbstractSet<Map.Entry<K, V>> {
        C0026a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @androidx.annotation.o0
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a.this.size();
        }
    }

    /* JADX INFO: compiled from: ArrayMap.java */
    final class b extends e0<K> {
        b() {
            super(a.this.size());
        }

        @Override // androidx.collection.e0
        protected K a(int i10) {
            return a.this.h(i10);
        }

        @Override // androidx.collection.e0
        protected void b(int i10) {
            a.this.j(i10);
        }
    }

    /* JADX INFO: compiled from: ArrayMap.java */
    final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5892b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5893c;

        d() {
            this.f5891a = a.this.size() - 1;
        }

        public Map.Entry<K, V> a() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f5892b++;
            this.f5893c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f5893c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Intrinsics.g(entry.getKey(), a.this.h(this.f5892b)) && Intrinsics.g(entry.getValue(), a.this.l(this.f5892b));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f5893c) {
                return a.this.h(this.f5892b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f5893c) {
                return a.this.l(this.f5892b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5892b < this.f5891a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f5893c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            K kH = a.this.h(this.f5892b);
            V vL = a.this.l(this.f5892b);
            return (kH == null ? 0 : kH.hashCode()) ^ (vL != null ? vL.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            a();
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f5893c) {
                throw new IllegalStateException();
            }
            a.this.j(this.f5892b);
            this.f5892b--;
            this.f5891a--;
            this.f5893c = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            if (this.f5893c) {
                return a.this.k(this.f5892b, v10);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: compiled from: ArrayMap.java */
    final class f extends e0<V> {
        f() {
            super(a.this.size());
        }

        @Override // androidx.collection.e0
        protected V a(int i10) {
            return a.this.l(i10);
        }

        @Override // androidx.collection.e0
        protected void b(int i10) {
            a.this.j(i10);
        }
    }

    public a() {
    }

    static <T> boolean n(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.o3, java.util.Map
    public boolean containsKey(@androidx.annotation.q0 Object obj) {
        return super.containsKey(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.o3, java.util.Map
    public boolean containsValue(@androidx.annotation.q0 Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    @androidx.annotation.o0
    public Set<Map.Entry<K, V>> entrySet() {
        a<K, V>.C0026a c0026a = this.f5885d;
        if (c0026a != null) {
            return c0026a;
        }
        a<K, V>.C0026a c0026a2 = new C0026a();
        this.f5885d = c0026a2;
        return c0026a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.o3, java.util.Map
    public V get(@androidx.annotation.q0 Object obj) {
        return (V) super.get(obj);
    }

    @Override // java.util.Map
    @androidx.annotation.o0
    public Set<K> keySet() {
        a<K, V>.c cVar = this.f5886e;
        if (cVar != null) {
            return cVar;
        }
        a<K, V>.c cVar2 = new c();
        this.f5886e = cVar2;
        return cVar2;
    }

    public boolean m(@androidx.annotation.o0 Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean o(@androidx.annotation.o0 Collection<?> collection) {
        int size = size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean p(@androidx.annotation.o0 Collection<?> collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(h(size2))) {
                j(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(@androidx.annotation.o0 Map<? extends K, ? extends V> map) {
        b(map.size() + size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.o3, java.util.Map
    public V remove(@androidx.annotation.q0 Object obj) {
        return (V) super.remove(obj);
    }

    @Override // java.util.Map
    @androidx.annotation.o0
    public Collection<V> values() {
        a<K, V>.e eVar = this.f5887f;
        if (eVar != null) {
            return eVar;
        }
        a<K, V>.e eVar2 = new e();
        this.f5887f = eVar2;
        return eVar2;
    }

    public a(int i10) {
        super(i10);
    }

    public a(@androidx.annotation.q0 o3 o3Var) {
        super(o3Var);
    }

    /* JADX INFO: compiled from: ArrayMap.java */
    final class c implements Set<K> {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(@androidx.annotation.o0 Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@androidx.annotation.o0 Collection<?> collection) {
            return a.this.m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return a.n(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = a.this.size() - 1; size >= 0; size--) {
                K kH = a.this.h(size);
                iHashCode += kH == null ? 0 : kH.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @androidx.annotation.o0
        public Iterator<K> iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iE = a.this.e(obj);
            if (iE < 0) {
                return false;
            }
            a.this.j(iE);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(@androidx.annotation.o0 Collection<?> collection) {
            return a.this.o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(@androidx.annotation.o0 Collection<?> collection) {
            return a.this.p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        @androidx.annotation.o0
        public <T> T[] toArray(@androidx.annotation.o0 T[] tArr) {
            int size = a.this.size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i10 = 0; i10 < size; i10++) {
                tArr[i10] = a.this.h(i10);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }

        @Override // java.util.Set, java.util.Collection
        @androidx.annotation.o0
        public Object[] toArray() {
            int size = a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = a.this.h(i10);
            }
            return objArr;
        }
    }

    /* JADX INFO: compiled from: ArrayMap.java */
    final class e implements Collection<V> {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(V v10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(@androidx.annotation.o0 Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return a.this.a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @androidx.annotation.o0
        public Iterator<V> iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iA = a.this.a(obj);
            if (iA < 0) {
                return false;
            }
            a.this.j(iA);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(@androidx.annotation.o0 Collection<?> collection) {
            int size = a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (collection.contains(a.this.l(i10))) {
                    a.this.j(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public boolean retainAll(@androidx.annotation.o0 Collection<?> collection) {
            int size = a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (!collection.contains(a.this.l(i10))) {
                    a.this.j(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public int size() {
            return a.this.size();
        }

        @Override // java.util.Collection
        @androidx.annotation.o0
        public <T> T[] toArray(@androidx.annotation.o0 T[] tArr) {
            int size = a.this.size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i10 = 0; i10 < size; i10++) {
                tArr[i10] = a.this.l(i10);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }

        @Override // java.util.Collection
        @androidx.annotation.o0
        public Object[] toArray() {
            int size = a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = a.this.l(i10);
            }
            return objArr;
        }
    }
}