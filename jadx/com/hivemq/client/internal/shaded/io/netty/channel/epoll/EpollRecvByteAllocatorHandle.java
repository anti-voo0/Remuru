package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.PreferredDirectByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: loaded from: classes5.dex */
class EpollRecvByteAllocatorHandle extends RecvByteBufAllocator.DelegatingHandle implements RecvByteBufAllocator.ExtendedHandle {
    private final UncheckedBooleanSupplier defaultMaybeMoreDataSupplier;
    private boolean isEdgeTriggered;
    private final PreferredDirectByteBufAllocator preferredDirectByteBufAllocator;
    private boolean receivedRdHup;

    EpollRecvByteAllocatorHandle(RecvByteBufAllocator.ExtendedHandle extendedHandle) {
        super(extendedHandle);
        this.preferredDirectByteBufAllocator = new PreferredDirectByteBufAllocator();
        this.defaultMaybeMoreDataSupplier = new UncheckedBooleanSupplier() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollRecvByteAllocatorHandle.1
            @Override // com.hivemq.client.internal.shaded.io.netty.util.UncheckedBooleanSupplier, com.hivemq.client.internal.shaded.io.netty.util.BooleanSupplier
            public boolean get() {
                return EpollRecvByteAllocatorHandle.this.maybeMoreDataToRead();
            }
        };
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.DelegatingHandle, com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
    public final ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
        this.preferredDirectByteBufAllocator.updateAllocator(byteBufAllocator);
        return delegate().allocate(this.preferredDirectByteBufAllocator);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.ExtendedHandle
    public final boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier) {
        return ((RecvByteBufAllocator.ExtendedHandle) delegate()).continueReading(uncheckedBooleanSupplier);
    }

    final void edgeTriggered(boolean z10) {
        this.isEdgeTriggered = z10;
    }

    final boolean isEdgeTriggered() {
        return this.isEdgeTriggered;
    }

    final boolean isReceivedRdHup() {
        return this.receivedRdHup;
    }

    boolean maybeMoreDataToRead() {
        if (!this.isEdgeTriggered || lastBytesRead() <= 0) {
            return !this.isEdgeTriggered && lastBytesRead() == attemptedBytesRead();
        }
        return true;
    }

    final void receivedRdHup() {
        this.receivedRdHup = true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.DelegatingHandle, com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
    public final boolean continueReading() {
        return continueReading(this.defaultMaybeMoreDataSupplier);
    }
}