package com.google.common.util.concurrent;

import com.google.common.collect.m5;
import java.util.Collection;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingBlockingQueue.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class w0<E> extends m5<E> implements BlockingQueue<E> {
    protected w0() {
    }

    @Override // java.util.concurrent.BlockingQueue
    @y5.a
    public int drainTo(Collection<? super E> c10, int maxElements) {
        return P4().drainTo(c10, maxElements);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m5
    /* JADX INFO: renamed from: f5, reason: merged with bridge method [inline-methods] */
    public abstract BlockingQueue<E> P4();

    @Override // java.util.concurrent.BlockingQueue
    @y5.a
    public boolean offer(E e10, long timeout, TimeUnit unit) throws InterruptedException {
        return P4().offer(e10, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingQueue
    @y5.a
    @tb.a
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        return P4().poll(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e10) throws InterruptedException {
        P4().put(e10);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return P4().remainingCapacity();
    }

    @Override // java.util.concurrent.BlockingQueue
    @y5.a
    public E take() throws InterruptedException {
        return P4().take();
    }

    @Override // java.util.concurrent.BlockingQueue
    @y5.a
    public int drainTo(Collection<? super E> c10) {
        return P4().drainTo(c10);
    }
}