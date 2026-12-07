package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: ForwardingMapEntry.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class g5<K, V> extends l5 implements Map.Entry<K, V> {
    protected g5() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract Map.Entry<K, V> b5();

    protected boolean Q4(@tb.a Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) object;
        return com.google.common.base.d0.a(getKey(), entry.getKey()) && com.google.common.base.d0.a(getValue(), entry.getValue());
    }

    protected int R4() {
        K key = getKey();
        V value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    protected String S4() {
        return getKey() + "=" + getValue();
    }

    @Override // java.util.Map.Entry
    public boolean equals(@tb.a Object object) {
        return P4().equals(object);
    }

    @Override // java.util.Map.Entry
    @a9
    public K getKey() {
        return P4().getKey();
    }

    @Override // java.util.Map.Entry
    @a9
    public V getValue() {
        return P4().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return P4().hashCode();
    }

    @a9
    @y5.a
    public V setValue(@a9 V value) {
        return P4().setValue(value);
    }
}