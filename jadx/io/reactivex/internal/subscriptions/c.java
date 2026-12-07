package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import rb.l;

/* JADX INFO: compiled from: BasicIntQueueSubscription.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c<T> extends AtomicInteger implements l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f103316a = -6671519529404341862L;

    @Override // rb.o
    public final boolean f(T t10, T t11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // rb.o
    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}