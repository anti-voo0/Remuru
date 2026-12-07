package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundBuffer;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPipeline;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.DomainSocketAddress;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.DomainSocketChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.DomainSocketReadMode;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.FileDescriptor;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.PeerCredentials;
import java.io.IOException;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public final class EpollDomainSocketChannel extends AbstractEpollStreamChannel implements DomainSocketChannel {
    private final EpollDomainSocketChannelConfig config;
    private volatile DomainSocketAddress local;
    private volatile DomainSocketAddress remote;

    /* JADX INFO: renamed from: com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollDomainSocketChannel$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$channel$unix$DomainSocketReadMode;

        static {
            int[] iArr = new int[DomainSocketReadMode.values().length];
            $SwitchMap$io$netty$channel$unix$DomainSocketReadMode = iArr;
            try {
                iArr[DomainSocketReadMode.BYTES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$channel$unix$DomainSocketReadMode[DomainSocketReadMode.FILE_DESCRIPTORS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private final class EpollDomainUnsafe extends AbstractEpollStreamChannel.EpollStreamUnsafe {
        private EpollDomainUnsafe() {
            super();
        }

        private void epollInReadFd() {
            if (EpollDomainSocketChannel.this.socket.isInputShutdown()) {
                clearEpollIn0();
                return;
            }
            EpollDomainSocketChannelConfig epollDomainSocketChannelConfigConfig = EpollDomainSocketChannel.this.config();
            EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
            epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(EpollDomainSocketChannel.this.isFlagSet(Native.EPOLLET));
            ChannelPipeline channelPipelinePipeline = EpollDomainSocketChannel.this.pipeline();
            epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollDomainSocketChannelConfigConfig);
            epollInBefore();
            do {
                try {
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(EpollDomainSocketChannel.this.socket.recvFd());
                    int iLastBytesRead = epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead();
                    if (iLastBytesRead == -1) {
                        close(voidPromise());
                        return;
                    } else {
                        if (iLastBytesRead == 0) {
                            break;
                        }
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                        this.readPending = false;
                        channelPipelinePipeline.fireChannelRead((Object) new FileDescriptor(epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead()));
                    }
                } catch (Throwable th) {
                    try {
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
                        channelPipelinePipeline.fireChannelReadComplete();
                        channelPipelinePipeline.fireExceptionCaught(th);
                        return;
                    } finally {
                        epollInFinally(epollDomainSocketChannelConfigConfig);
                    }
                }
            } while (epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading());
            epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
            channelPipelinePipeline.fireChannelReadComplete();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.EpollStreamUnsafe, com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel.AbstractEpollUnsafe
        void epollInReady() {
            int i10 = AnonymousClass1.$SwitchMap$io$netty$channel$unix$DomainSocketReadMode[EpollDomainSocketChannel.this.config().getReadMode().ordinal()];
            if (i10 == 1) {
                super.epollInReady();
            } else {
                if (i10 != 2) {
                    throw new Error();
                }
                epollInReadFd();
            }
        }

        /* synthetic */ EpollDomainUnsafe(EpollDomainSocketChannel epollDomainSocketChannel, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public EpollDomainSocketChannel() {
        super(LinuxSocket.newSocketDomain(), false);
        this.config = new EpollDomainSocketChannelConfig(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doBind(SocketAddress socketAddress) throws Exception {
        this.socket.bind(socketAddress);
        this.local = (DomainSocketAddress) socketAddress;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel
    protected boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        if (!super.doConnect(socketAddress, socketAddress2)) {
            return false;
        }
        this.local = socketAddress2 != null ? (DomainSocketAddress) socketAddress2 : this.socket.localDomainSocketAddress();
        this.remote = (DomainSocketAddress) socketAddress;
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel
    protected int doWriteSingle(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        Object objCurrent = channelOutboundBuffer.current();
        if (!(objCurrent instanceof FileDescriptor) || this.socket.sendFd(((FileDescriptor) objCurrent).intValue()) <= 0) {
            return super.doWriteSingle(channelOutboundBuffer);
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected Object filterOutboundMessage(Object obj) {
        return obj instanceof FileDescriptor ? obj : super.filterOutboundMessage(obj);
    }

    public PeerCredentials peerCredentials() throws IOException {
        return this.socket.getPeerCredentials();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public DomainSocketAddress localAddress() {
        return (DomainSocketAddress) super.localAddress();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    public DomainSocketAddress localAddress0() {
        return this.local;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel, com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    public AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
        return new EpollDomainUnsafe(this, null);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public DomainSocketAddress remoteAddress() {
        return (DomainSocketAddress) super.remoteAddress();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    public DomainSocketAddress remoteAddress0() {
        return this.remote;
    }

    EpollDomainSocketChannel(Channel channel, FileDescriptor fileDescriptor) {
        this(channel, new LinuxSocket(fileDescriptor.intValue()));
    }

    public EpollDomainSocketChannel(int i10) {
        super(i10);
        this.config = new EpollDomainSocketChannelConfig(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public EpollDomainSocketChannelConfig config() {
        return this.config;
    }

    public EpollDomainSocketChannel(Channel channel, LinuxSocket linuxSocket) {
        super(channel, linuxSocket);
        this.config = new EpollDomainSocketChannelConfig(this);
        this.local = linuxSocket.localDomainSocketAddress();
        this.remote = linuxSocket.remoteDomainSocketAddress();
    }

    public EpollDomainSocketChannel(int i10, boolean z10) {
        super(new LinuxSocket(i10), z10);
        this.config = new EpollDomainSocketChannelConfig(this);
    }
}