package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ListenableFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@y5.f("Use the methods in Futures (like immediateFuture) or SettableFuture")
public interface t1<V> extends Future<V> {
    void addListener(Runnable listener, Executor executor);
}