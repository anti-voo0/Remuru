package com.google.common.collect;

import java.util.Queue;

/* JADX INFO: compiled from: ConsumingQueueIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class q3<T> extends c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<T> f83172c;

    q3(Queue<T> queue) {
        queue.getClass();
        this.f83172c = queue;
    }

    @Override // com.google.common.collect.c
    @tb.a
    protected T a() {
        if (!this.f83172c.isEmpty()) {
            return this.f83172c.remove();
        }
        b();
        return null;
    }
}