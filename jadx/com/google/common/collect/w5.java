package com.google.common.collect;

import com.google.common.collect.la;
import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: HashBasedTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
public class w5<R, C, V> extends la<R, C, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f83431i = 0;

    /* JADX INFO: compiled from: HashBasedTable.java */
    private static class a<C, V> implements com.google.common.base.s0<Map<C, V>>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83432b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f83433a;

        a(int expectedSize) {
            this.f83433a = expectedSize;
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map<C, V> get() {
            return a8.e0(this.f83433a);
        }
    }

    w5(Map<R, Map<C, V>> backingMap, a<C, V> factory) {
        super(backingMap, factory);
    }

    public static <R, C, V> w5<R, C, V> n() {
        return new w5<>((Map) new LinkedHashMap(), (com.google.common.base.s0) new a(0));
    }

    public static <R, C, V> w5<R, C, V> p(int expectedRows, int expectedCellsPerRow) {
        a3.b(expectedCellsPerRow, "expectedCellsPerRow");
        return new w5<>((Map) a8.e0(expectedRows), (com.google.common.base.s0) new a(expectedCellsPerRow));
    }

    public static <R, C, V> w5<R, C, V> q(na<? extends R, ? extends C, ? extends V> table) {
        w5<R, C, V> w5VarN = n();
        super.A3(table);
        return w5VarN;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ void A3(na table) {
        super.A3(table);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public Map I4(Object rowKey) {
        return new la.g(rowKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Set U3() {
        return super.U3();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
        return super.contains(rowKey, columnKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean containsValue(@tb.a Object value) {
        return super.containsValue(value);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean equals(@tb.a Object obj) {
        return ab.c(this, obj);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    public /* bridge */ /* synthetic */ Object get(@tb.a Object rowKey, @tb.a Object columnKey) {
        return super.get(rowKey, columnKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public boolean isEmpty() {
        return this.f82854c.isEmpty();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Map m1() {
        return super.m1();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Map o() {
        return super.o();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object remove(@tb.a Object rowKey, @tb.a Object columnKey) {
        return super.remove(rowKey, columnKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Set t() {
        return super.t();
    }

    @Override // com.google.common.collect.q
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public Map u1(Object columnKey) {
        return new la.c(columnKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Set u4() {
        return super.u4();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean v0(@tb.a Object columnKey) {
        return super.v0(columnKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean w4(@tb.a Object rowKey) {
        return super.w4(rowKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object y1(Object rowKey, Object columnKey, Object value) {
        return super.y1(rowKey, columnKey, value);
    }
}