package com.google.common.collect;

import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: compiled from: ForwardingQueue.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class m5<E> extends u4<E> implements Queue<E> {
    protected m5() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.u4
    /* JADX INFO: renamed from: b5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract Queue<E> P4();

    protected boolean c5(@a9 E e10) {
        try {
            return add(e10);
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    @tb.a
    protected E d5() {
        try {
            return element();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    @tb.a
    protected E e5() {
        try {
            return remove();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    @Override // java.util.Queue
    @a9
    public E element() {
        return P4().element();
    }

    @y5.a
    public boolean offer(@a9 E o10) {
        return P4().offer(o10);
    }

    @Override // java.util.Queue
    @tb.a
    public E peek() {
        return P4().peek();
    }

    @Override // java.util.Queue
    @tb.a
    @y5.a
    public E poll() {
        return P4().poll();
    }

    @Override // java.util.Queue
    @a9
    @y5.a
    public E remove() {
        return P4().remove();
    }
}