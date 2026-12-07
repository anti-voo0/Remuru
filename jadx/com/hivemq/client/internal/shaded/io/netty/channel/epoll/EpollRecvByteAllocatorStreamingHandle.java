package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;

/* JADX INFO: loaded from: classes5.dex */
final class EpollRecvByteAllocatorStreamingHandle extends EpollRecvByteAllocatorHandle {
    EpollRecvByteAllocatorStreamingHandle(RecvByteBufAllocator.ExtendedHandle extendedHandle) {
        super(extendedHandle);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollRecvByteAllocatorHandle
    boolean maybeMoreDataToRead() {
        return lastBytesRead() == attemptedBytesRead() || isReceivedRdHup();
    }
}