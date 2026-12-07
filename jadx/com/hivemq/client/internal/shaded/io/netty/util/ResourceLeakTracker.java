package com.hivemq.client.internal.shaded.io.netty.util;

/* JADX INFO: loaded from: classes5.dex */
public interface ResourceLeakTracker<T> {
    boolean close(T t10);

    void record();

    void record(Object obj);
}