package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class n5<E> extends u4<E> implements Set<E> {
    protected n5() {
    }

    @Override // com.google.common.collect.u4
    protected boolean W4(Collection<?> collection) {
        collection.getClass();
        return y9.I(this, collection);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.u4
    public abstract Set<E> P4();

    protected boolean c5(@tb.a Object object) {
        return y9.g(this, object);
    }

    protected int d5() {
        return y9.k(this);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@tb.a Object object) {
        return object == this || b5().equals(object);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return b5().hashCode();
    }
}