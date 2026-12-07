package com.google.common.util.concurrent;

import com.google.common.collect.w4;
import java.util.Collection;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingBlockingDeque.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class v0<E> extends w4<E> implements BlockingDeque<E> {
    protected v0() {
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c10) {
        return P4().drainTo(c10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.w4
    /* JADX INFO: renamed from: g5, reason: merged with bridge method [inline-methods] */
    public abstract BlockingDeque<E> P4();

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public boolean offer(E e10, long timeout, TimeUnit unit) throws InterruptedException {
        return P4().offer(e10, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerFirst(E e10, long timeout, TimeUnit unit) throws InterruptedException {
        return P4().offerFirst(e10, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerLast(E e10, long timeout, TimeUnit unit) throws InterruptedException {
        return P4().offerLast(e10, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    @tb.a
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        return P4().poll(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    @tb.a
    public E pollFirst(long timeout, TimeUnit unit) throws InterruptedException {
        return P4().pollFirst(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    @tb.a
    public E pollLast(long timeout, TimeUnit unit) throws InterruptedException {
        return P4().pollLast(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public void put(E e10) throws InterruptedException {
        P4().put(e10);
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putFirst(E e10) throws InterruptedException {
        P4().putFirst(e10);
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putLast(E e10) throws InterruptedException {
        P4().putLast(e10);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return P4().remainingCapacity();
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        return P4().take();
    }

    @Override // java.util.concurrent.BlockingDeque
    public E takeFirst() throws InterruptedException {
        return P4().takeFirst();
    }

    @Override // java.util.concurrent.BlockingDeque
    public E takeLast() throws InterruptedException {
        return P4().takeLast();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c10, int maxElements) {
        return P4().drainTo(c10, maxElements);
    }
}