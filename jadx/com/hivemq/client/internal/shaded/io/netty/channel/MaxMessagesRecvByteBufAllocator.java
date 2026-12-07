package com.hivemq.client.internal.shaded.io.netty.channel;

/* JADX INFO: loaded from: classes5.dex */
public interface MaxMessagesRecvByteBufAllocator extends RecvByteBufAllocator {
    int maxMessagesPerRead();

    MaxMessagesRecvByteBufAllocator maxMessagesPerRead(int i10);
}