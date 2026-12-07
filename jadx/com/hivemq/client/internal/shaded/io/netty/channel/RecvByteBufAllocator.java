package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.util.UncheckedBooleanSupplier;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;

/* JADX INFO: loaded from: classes5.dex */
public interface RecvByteBufAllocator {

    public static class DelegatingHandle implements Handle {
        private final Handle delegate;

        public DelegatingHandle(Handle handle) {
            this.delegate = (Handle) ObjectUtil.checkNotNull(handle, "delegate");
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
            return this.delegate.allocate(byteBufAllocator);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public int attemptedBytesRead() {
            return this.delegate.attemptedBytesRead();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public boolean continueReading() {
            return this.delegate.continueReading();
        }

        protected final Handle delegate() {
            return this.delegate;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public int guess() {
            return this.delegate.guess();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public void incMessagesRead(int i10) {
            this.delegate.incMessagesRead(i10);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public void lastBytesRead(int i10) {
            this.delegate.lastBytesRead(i10);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public void readComplete() {
            this.delegate.readComplete();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public void reset(ChannelConfig channelConfig) {
            this.delegate.reset(channelConfig);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public void attemptedBytesRead(int i10) {
            this.delegate.attemptedBytesRead(i10);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
        public int lastBytesRead() {
            return this.delegate.lastBytesRead();
        }
    }

    public interface ExtendedHandle extends Handle {
        boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier);
    }

    @Deprecated
    public interface Handle {
        ByteBuf allocate(ByteBufAllocator byteBufAllocator);

        int attemptedBytesRead();

        void attemptedBytesRead(int i10);

        boolean continueReading();

        int guess();

        void incMessagesRead(int i10);

        int lastBytesRead();

        void lastBytesRead(int i10);

        void readComplete();

        void reset(ChannelConfig channelConfig);
    }

    Handle newHandle();
}