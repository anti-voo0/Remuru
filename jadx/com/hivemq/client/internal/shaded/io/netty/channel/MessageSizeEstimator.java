package com.hivemq.client.internal.shaded.io.netty.channel;

/* JADX INFO: loaded from: classes5.dex */
public interface MessageSizeEstimator {

    public interface Handle {
        int size(Object obj);
    }

    Handle newHandle();
}