package com.google.common.collect;

import com.google.common.collect.a8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: AbstractBiMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
abstract class a<K, V> extends f5<K, V> implements w<K, V>, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f82276f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Map<K, V> f82277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @f7.j
    transient a<V, K> f82278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<K> f82279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<V> f82280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<Map.Entry<K, V>> f82281e;

    /* JADX INFO: renamed from: com.google.common.collect.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractBiMap.java */
    class C0859a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        Map.Entry<K, V> f82282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator f82283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f82284c;

        C0859a(final a this$0, final Iterator val$iterator) {
            this.f82283b = val$iterator;
            this.f82284c = this$0;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            Map.Entry<K, V> entry = (Map.Entry) this.f82283b.next();
            this.f82282a = entry;
            return new b(entry);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82283b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            Map.Entry<K, V> entry = this.f82282a;
            if (entry == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            V value = entry.getValue();
            this.f82283b.remove();
            this.f82284c.j5(value);
            this.f82282a = null;
        }
    }

    /* JADX INFO: compiled from: AbstractBiMap.java */
    class b extends g5<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map.Entry<K, V> f82285a;

        b(Map.Entry<K, V> delegate) {
            this.f82285a = delegate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.g5, com.google.common.collect.l5
        public Map.Entry<K, V> P4() {
            return this.f82285a;
        }

        @Override // com.google.common.collect.g5, java.util.Map.Entry
        public V setValue(V value) {
            a.this.e5(value);
            com.google.common.base.j0.h0(a.this.entrySet().contains(this), "entry no longer in map");
            if (com.google.common.base.d0.a(value, getValue())) {
                return value;
            }
            com.google.common.base.j0.u(!a.this.containsValue(value), "value already present: %s", value);
            V value2 = this.f82285a.setValue(value);
            com.google.common.base.j0.h0(com.google.common.base.d0.a(value, a.this.get(getKey())), "entry no longer in map");
            a.this.m5(getKey(), true, value2, value);
            return value2;
        }
    }

    /* JADX INFO: compiled from: AbstractBiMap.java */
    private class c extends n5<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<Map.Entry<K, V>> f82287a;

        private c() {
            this.f82287a = a.this.f82277a.entrySet();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5 */
        public Set<Map.Entry<K, V>> P4() {
            return this.f82287a;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public void clear() {
            a.this.clear();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            return a8.p(P4(), o10);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c10) {
            return T4(c10);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return a.this.f5();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object object) {
            if (!this.f82287a.contains(object) || !(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            ((a) a.this.f82278b).f82277a.remove(entry.getValue());
            this.f82287a.remove(entry);
            return true;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c10) {
            return W4(c10);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c10) {
            return X4(c10);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return Y4();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Z4(tArr);
        }

        /* synthetic */ c(a aVar, C0859a c0859a) {
            this();
        }
    }

    /* JADX INFO: compiled from: AbstractBiMap.java */
    static class d<K, V> extends a<K, V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private static final long f82289g = 0;

        d(Map<K, V> backward, a<V, K> forward) {
            super(backward, forward, null);
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void n5(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            l5((a) object);
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void p5(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(w2());
        }

        @Override // com.google.common.collect.a, com.google.common.collect.f5, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected /* bridge */ /* synthetic */ Object P4() {
            return super.P4();
        }

        @Override // com.google.common.collect.a
        @a9
        K d5(@a9 K key) {
            return this.f82278b.e5(key);
        }

        @Override // com.google.common.collect.a
        @a9
        V e5(@a9 V value) {
            return this.f82278b.d5(value);
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object o5() {
            return w2().w2();
        }

        @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    /* JADX INFO: compiled from: AbstractBiMap.java */
    private class f extends n5<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<V> f82291a;

        private f() {
            this.f82291a = a.this.f82278b.keySet();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5 */
        public Set<V> P4() {
            return this.f82291a;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new a8.f(a.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return Y4();
        }

        @Override // com.google.common.collect.l5
        public String toString() {
            return a5();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Z4(tArr);
        }

        /* synthetic */ f(a aVar, C0859a c0859a) {
            this();
        }
    }

    private a(Map<K, V> backward, a<V, K> forward) {
        this.f82277a = backward;
        this.f82278b = forward;
    }

    @tb.a
    private V h5(@a9 K key, @a9 V value, boolean force) {
        d5(key);
        e5(value);
        boolean zContainsKey = containsKey(key);
        if (zContainsKey && com.google.common.base.d0.a(value, get(key))) {
            return value;
        }
        if (force) {
            w2().remove(value);
        } else {
            com.google.common.base.j0.u(!containsValue(value), "value already present: %s", value);
        }
        V vPut = this.f82277a.put(key, value);
        m5(key, zContainsKey, vPut, value);
        return vPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @a9
    @y5.a
    public V i5(@tb.a Object key) {
        V vRemove = this.f82277a.remove(key);
        j5(vRemove);
        return vRemove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j5(@a9 V oldValue) {
        this.f82278b.f82277a.remove(oldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m5(@a9 K key, boolean containedKey, @tb.a V oldValue, @a9 V newValue) {
        if (containedKey) {
            j5(oldValue);
        }
        this.f82278b.f82277a.put(newValue, key);
    }

    @Override // com.google.common.collect.w
    @tb.a
    @y5.a
    public V N1(@a9 K key, @a9 V value) {
        return h5(key, value, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.f5, com.google.common.collect.l5
    public Map<K, V> P4() {
        return this.f82277a;
    }

    @Override // com.google.common.collect.f5, java.util.Map
    public void clear() {
        this.f82277a.clear();
        this.f82278b.f82277a.clear();
    }

    @Override // com.google.common.collect.f5, java.util.Map
    public boolean containsValue(@tb.a Object value) {
        return this.f82278b.containsKey(value);
    }

    @a9
    @y5.a
    K d5(@a9 K key) {
        return key;
    }

    @a9
    @y5.a
    V e5(@a9 V value) {
        return value;
    }

    @Override // com.google.common.collect.f5, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f82281e;
        if (set != null) {
            return set;
        }
        c cVar = new c(this, null);
        this.f82281e = cVar;
        return cVar;
    }

    Iterator<Map.Entry<K, V>> f5() {
        return new C0859a(this, this.f82277a.entrySet().iterator());
    }

    a<V, K> g5(Map<V, K> backward) {
        return new d(backward, this, null);
    }

    void k5(Map<K, V> forward, Map<V, K> backward) {
        com.google.common.base.j0.g0(this.f82277a == null);
        com.google.common.base.j0.g0(this.f82278b == null);
        com.google.common.base.j0.d(forward.isEmpty());
        com.google.common.base.j0.d(backward.isEmpty());
        com.google.common.base.j0.d(forward != backward);
        this.f82277a = forward;
        this.f82278b = g5(backward);
    }

    @Override // com.google.common.collect.f5, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f82279c;
        if (set != null) {
            return set;
        }
        e eVar = new e(this, null);
        this.f82279c = eVar;
        return eVar;
    }

    void l5(a<V, K> inverse) {
        this.f82278b = inverse;
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @tb.a
    @y5.a
    public V put(@a9 K key, @a9 V value) {
        return h5(key, value, false);
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.f5, java.util.Map
    @tb.a
    @y5.a
    public V remove(@tb.a Object key) {
        if (containsKey(key)) {
            return i5(key);
        }
        return null;
    }

    @Override // com.google.common.collect.w
    public w<V, K> w2() {
        return this.f82278b;
    }

    /* JADX INFO: compiled from: AbstractBiMap.java */
    private class e extends n5<K> {
        private e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5 */
        public Set<K> P4() {
            return a.this.f82277a.keySet();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public void clear() {
            a.this.clear();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a8.e(a.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object key) {
            if (!contains(key)) {
                return false;
            }
            a.this.i5(key);
            return true;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> keysToRemove) {
            return W4(keysToRemove);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> keysToRetain) {
            return X4(keysToRetain);
        }

        /* synthetic */ e(a aVar, C0859a c0859a) {
            this();
        }
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    public Set<V> values() {
        Set<V> set = this.f82280d;
        if (set != null) {
            return set;
        }
        f fVar = new f(this, null);
        this.f82280d = fVar;
        return fVar;
    }

    a(Map<K, V> forward, Map<V, K> backward) {
        k5(forward, backward);
    }

    /* synthetic */ a(Map map, a aVar, C0859a c0859a) {
        this(map, aVar);
    }
}