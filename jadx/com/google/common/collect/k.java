package com.google.common.collect;

import java.lang.Comparable;
import java.util.Iterator;

/* JADX INFO: compiled from: AbstractRangeSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
abstract class k<C extends Comparable> implements h9<C> {
    k() {
    }

    @Override // com.google.common.collect.h9
    public void a(e9<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h9
    public boolean b(C value) {
        return h(value) != null;
    }

    @Override // com.google.common.collect.h9
    public void clear() {
        a(e9.a());
    }

    @Override // com.google.common.collect.h9
    public boolean e(e9<C> otherRange) {
        return !k(otherRange).isEmpty();
    }

    @Override // com.google.common.collect.h9
    public boolean equals(@tb.a Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h9) {
            return m().equals(((h9) obj).m());
        }
        return false;
    }

    @Override // com.google.common.collect.h9
    public void f(Iterable<e9<C>> ranges) {
        Iterator<e9<C>> it = ranges.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    @Override // com.google.common.collect.h9
    public boolean g(h9<C> other) {
        return j(other.m());
    }

    @Override // com.google.common.collect.h9
    @tb.a
    public abstract e9<C> h(C value);

    @Override // com.google.common.collect.h9
    public final int hashCode() {
        return m().hashCode();
    }

    @Override // com.google.common.collect.h9
    public abstract boolean i(e9<C> otherRange);

    @Override // com.google.common.collect.h9
    public boolean isEmpty() {
        return m().isEmpty();
    }

    @Override // com.google.common.collect.h9
    public boolean j(Iterable<e9<C>> ranges) {
        Iterator<e9<C>> it = ranges.iterator();
        while (it.hasNext()) {
            if (!i(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.collect.h9
    public void n(h9<C> other) {
        f(other.m());
    }

    @Override // com.google.common.collect.h9
    public void o(e9<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h9
    public void p(Iterable<e9<C>> ranges) {
        Iterator<e9<C>> it = ranges.iterator();
        while (it.hasNext()) {
            o(it.next());
        }
    }

    @Override // com.google.common.collect.h9
    public void q(h9<C> other) {
        p(other.m());
    }

    @Override // com.google.common.collect.h9
    public final String toString() {
        return m().toString();
    }
}