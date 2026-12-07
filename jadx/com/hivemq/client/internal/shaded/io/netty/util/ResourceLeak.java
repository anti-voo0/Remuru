package com.hivemq.client.internal.shaded.io.netty.util;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface ResourceLeak {
    boolean close();

    void record();

    void record(Object obj);
}