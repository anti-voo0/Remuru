package com.google.common.collect;

import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: compiled from: ForwardingDeque.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@com.google.common.annotations.d
public abstract class w4<E> extends m5<E> implements Deque<E> {
    protected w4() {
    }

    @Override // java.util.Deque
    public void addFirst(@a9 E e10) {
        P4().addFirst(e10);
    }

    @Override // java.util.Deque
    public void addLast(@a9 E e10) {
        P4().addLast(e10);
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return P4().descendingIterator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m5
    /* JADX INFO: renamed from: f5, reason: merged with bridge method [inline-methods] */
    public abstract Deque<E> P4();

    @Override // java.util.Deque
    @a9
    public E getFirst() {
        return P4().getFirst();
    }

    @Override // java.util.Deque
    @a9
    public E getLast() {
        return P4().getLast();
    }

    @Override // java.util.Deque
    @y5.a
    public boolean offerFirst(@a9 E e10) {
        return P4().offerFirst(e10);
    }

    @Override // java.util.Deque
    @y5.a
    public boolean offerLast(@a9 E e10) {
        return P4().offerLast(e10);
    }

    @Override // java.util.Deque
    @tb.a
    public E peekFirst() {
        return P4().peekFirst();
    }

    @Override // java.util.Deque
    @tb.a
    public E peekLast() {
        return P4().peekLast();
    }

    @Override // java.util.Deque
    @tb.a
    @y5.a
    public E pollFirst() {
        return P4().pollFirst();
    }

    @Override // java.util.Deque
    @tb.a
    @y5.a
    public E pollLast() {
        return P4().pollLast();
    }

    @Override // java.util.Deque
    @a9
    @y5.a
    public E pop() {
        return P4().pop();
    }

    @Override // java.util.Deque
    public void push(@a9 E e10) {
        P4().push(e10);
    }

    @Override // java.util.Deque
    @a9
    @y5.a
    public E removeFirst() {
        return P4().removeFirst();
    }

    @Override // java.util.Deque
    @y5.a
    public boolean removeFirstOccurrence(@tb.a Object o10) {
        return P4().removeFirstOccurrence(o10);
    }

    @Override // java.util.Deque
    @a9
    @y5.a
    public E removeLast() {
        return P4().removeLast();
    }

    @Override // java.util.Deque
    @y5.a
    public boolean removeLastOccurrence(@tb.a Object o10) {
        return P4().removeLastOccurrence(o10);
    }
}