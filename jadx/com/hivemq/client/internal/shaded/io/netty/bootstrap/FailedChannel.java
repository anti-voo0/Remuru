package com.hivemq.client.internal.shaded.io.netty.bootstrap;

import com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelMetadata;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundBuffer;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes5.dex */
final class FailedChannel extends AbstractChannel {
    private static final ChannelMetadata METADATA = new ChannelMetadata(false);
    private final ChannelConfig config;

    private final class FailedChannelUnsafe extends AbstractChannel.AbstractUnsafe {
        private FailedChannelUnsafe() {
            super();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel.Unsafe
        public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
            channelPromise.setFailure((Throwable) new UnsupportedOperationException());
        }
    }

    FailedChannel() {
        super(null);
        this.config = new DefaultChannelConfig(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public ChannelConfig config() {
        return this.config;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doBeginRead() {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doBind(SocketAddress socketAddress) {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doClose() {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doDisconnect() {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doWrite(ChannelOutboundBuffer channelOutboundBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public boolean isActive() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected boolean isCompatible(EventLoop eventLoop) {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public boolean isOpen() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected SocketAddress localAddress0() {
        return null;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public ChannelMetadata metadata() {
        return METADATA;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected AbstractChannel.AbstractUnsafe newUnsafe() {
        return new FailedChannelUnsafe();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected SocketAddress remoteAddress0() {
        return null;
    }
}