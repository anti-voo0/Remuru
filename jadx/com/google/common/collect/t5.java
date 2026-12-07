package com.google.common.collect;

import com.google.common.collect.na;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class t5<R, C, V> extends l5 implements na<R, C, V> {
    protected t5() {
    }

    public void A3(na<? extends R, ? extends C, ? extends V> table) {
        P4().A3(table);
    }

    public Map<C, V> I4(@a9 R rowKey) {
        return P4().I4(rowKey);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract na<R, C, V> P4();

    public Set<na.a<R, C, V>> U3() {
        return P4().U3();
    }

    public void clear() {
        P4().clear();
    }

    @Override // com.google.common.collect.na
    public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
        return P4().contains(rowKey, columnKey);
    }

    @Override // com.google.common.collect.na
    public boolean containsValue(@tb.a Object value) {
        return P4().containsValue(value);
    }

    @Override // com.google.common.collect.na
    public boolean equals(@tb.a Object obj) {
        return obj == this || P4().equals(obj);
    }

    @Override // com.google.common.collect.na
    @tb.a
    public V get(@tb.a Object rowKey, @tb.a Object columnKey) {
        return P4().get(rowKey, columnKey);
    }

    @Override // com.google.common.collect.na
    public int hashCode() {
        return P4().hashCode();
    }

    @Override // com.google.common.collect.na
    public boolean isEmpty() {
        return P4().isEmpty();
    }

    public Map<C, Map<R, V>> m1() {
        return P4().m1();
    }

    public Map<R, Map<C, V>> o() {
        return P4().o();
    }

    @tb.a
    @y5.a
    public V remove(@tb.a Object rowKey, @tb.a Object columnKey) {
        return P4().remove(rowKey, columnKey);
    }

    @Override // com.google.common.collect.na
    public int size() {
        return P4().size();
    }

    public Set<R> t() {
        return P4().t();
    }

    public Map<R, V> u1(@a9 C columnKey) {
        return P4().u1(columnKey);
    }

    public Set<C> u4() {
        return P4().u4();
    }

    @Override // com.google.common.collect.na
    public boolean v0(@tb.a Object columnKey) {
        return P4().v0(columnKey);
    }

    public Collection<V> values() {
        return P4().values();
    }

    @Override // com.google.common.collect.na
    public boolean w4(@tb.a Object rowKey) {
        return P4().w4(rowKey);
    }

    @tb.a
    @y5.a
    public V y1(@a9 R rowKey, @a9 C columnKey, @a9 V value) {
        return P4().y1(rowKey, columnKey, value);
    }
}