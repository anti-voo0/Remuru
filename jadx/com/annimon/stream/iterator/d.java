package com.annimon.stream.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LsaIterator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d<T> implements Iterator<T> {
    public abstract T a();

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            return a();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}