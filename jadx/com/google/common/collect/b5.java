package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: ForwardingIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class b5<T> extends l5 implements Iterator<T> {
    protected b5() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract Iterator<T> P4();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return P4().hasNext();
    }

    @Override // java.util.Iterator
    @a9
    @y5.a
    public T next() {
        return P4().next();
    }

    @Override // java.util.Iterator
    public void remove() {
        P4().remove();
    }
}