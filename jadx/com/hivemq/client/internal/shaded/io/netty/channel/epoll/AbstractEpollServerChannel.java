package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelMetadata;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundBuffer;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPipeline;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.channel.ServerChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractEpollServerChannel extends AbstractEpollChannel implements ServerChannel {
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);

    final class EpollServerSocketUnsafe extends AbstractEpollChannel.AbstractEpollUnsafe {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final byte[] acceptedAddress;

        EpollServerSocketUnsafe() {
            super();
            this.acceptedAddress = new byte[26];
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel.AbstractEpollUnsafe, com.hivemq.client.internal.shaded.io.netty.channel.Channel.Unsafe
        public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
            channelPromise.setFailure((Throwable) new UnsupportedOperationException());
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel.AbstractEpollUnsafe
        void epollInReady() {
            EpollChannelConfig epollChannelConfigConfig = AbstractEpollServerChannel.this.config();
            if (AbstractEpollServerChannel.this.shouldBreakEpollInReady(epollChannelConfigConfig)) {
                clearEpollIn0();
                return;
            }
            EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
            epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(AbstractEpollServerChannel.this.isFlagSet(Native.EPOLLET));
            ChannelPipeline channelPipelinePipeline = AbstractEpollServerChannel.this.pipeline();
            epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollChannelConfigConfig);
            epollRecvByteAllocatorHandleRecvBufAllocHandle.attemptedBytesRead(1);
            epollInBefore();
            do {
                try {
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(AbstractEpollServerChannel.this.socket.accept(this.acceptedAddress));
                    if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() == -1) {
                        break;
                    }
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                    this.readPending = false;
                    AbstractEpollServerChannel abstractEpollServerChannel = AbstractEpollServerChannel.this;
                    int iLastBytesRead = epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead();
                    byte[] bArr = this.acceptedAddress;
                    channelPipelinePipeline.fireChannelRead((Object) abstractEpollServerChannel.newChildChannel(iLastBytesRead, bArr, 1, bArr[0]));
                } catch (Throwable th) {
                    th = th;
                }
            } while (epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading());
            th = null;
            try {
                epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
                channelPipelinePipeline.fireChannelReadComplete();
                if (th != null) {
                    channelPipelinePipeline.fireExceptionCaught(th);
                }
            } finally {
                epollInFinally(epollChannelConfigConfig);
            }
        }
    }

    protected AbstractEpollServerChannel(int i10) {
        this(new LinuxSocket(i10), false);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel
    protected boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected Object filterOutboundMessage(Object obj) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public /* bridge */ /* synthetic */ boolean isActive() {
        return super.isActive();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected boolean isCompatible(EventLoop eventLoop) {
        return eventLoop instanceof EpollEventLoop;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public /* bridge */ /* synthetic */ boolean isOpen() {
        return super.isOpen();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public ChannelMetadata metadata() {
        return METADATA;
    }

    protected abstract Channel newChildChannel(int i10, byte[] bArr, int i11, int i12) throws Exception;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    public InetSocketAddress remoteAddress0() {
        return null;
    }

    protected AbstractEpollServerChannel(LinuxSocket linuxSocket) {
        this(linuxSocket, AbstractEpollChannel.isSoErrorZero(linuxSocket));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    public AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
        return new EpollServerSocketUnsafe();
    }

    protected AbstractEpollServerChannel(LinuxSocket linuxSocket, boolean z10) {
        super((Channel) null, linuxSocket, z10);
    }
}