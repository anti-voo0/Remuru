package com.google.common.collect;

import com.google.common.collect.a8;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class f5<K, V> extends l5 implements Map<K, V> {

    /* JADX INFO: compiled from: ForwardingMap.java */
    protected abstract class a extends a8.s<K, V> {
        protected a() {
        }

        @Override // com.google.common.collect.a8.s
        Map<K, V> i() {
            return f5.this;
        }
    }

    /* JADX INFO: compiled from: ForwardingMap.java */
    protected class b extends a8.b0<K, V> {
        public b() {
            super(f5.this);
        }
    }

    /* JADX INFO: compiled from: ForwardingMap.java */
    protected class c extends a8.q0<K, V> {
        public c() {
            super(f5.this);
        }
    }

    protected f5() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract Map<K, V> P4();

    protected void Q4() {
        o7.g(entrySet().iterator());
    }

    protected boolean R4(@tb.a Object key) {
        return a8.q(this, key);
    }

    protected boolean S4(@tb.a Object value) {
        return a8.r(this, value);
    }

    protected boolean T4(@tb.a Object object) {
        return a8.w(this, object);
    }

    protected int U4() {
        return y9.k(entrySet());
    }

    protected boolean V4() {
        return !entrySet().iterator().hasNext();
    }

    protected void W4(Map<? extends K, ? extends V> map) {
        a8.j0(this, map);
    }

    @tb.a
    protected V X4(@tb.a Object key) {
        Iterator<Map.Entry<K, V>> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (com.google.common.base.d0.a(next.getKey(), key)) {
                V value = next.getValue();
                it.remove();
                return value;
            }
        }
        return null;
    }

    protected String Y4() {
        return a8.y0(this);
    }

    public void clear() {
        P4().clear();
    }

    public boolean containsKey(@tb.a Object key) {
        return P4().containsKey(key);
    }

    public boolean containsValue(@tb.a Object value) {
        return P4().containsValue(value);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return P4().entrySet();
    }

    public boolean equals(@tb.a Object object) {
        return object == this || P4().equals(object);
    }

    @tb.a
    public V get(@tb.a Object key) {
        return P4().get(key);
    }

    public int hashCode() {
        return P4().hashCode();
    }

    public boolean isEmpty() {
        return P4().isEmpty();
    }

    public Set<K> keySet() {
        return P4().keySet();
    }

    @tb.a
    @y5.a
    public V put(@a9 K key, @a9 V value) {
        return P4().put(key, value);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        P4().putAll(map);
    }

    @tb.a
    @y5.a
    public V remove(@tb.a Object key) {
        return P4().remove(key);
    }

    public int size() {
        return P4().size();
    }

    public Collection<V> values() {
        return P4().values();
    }
}