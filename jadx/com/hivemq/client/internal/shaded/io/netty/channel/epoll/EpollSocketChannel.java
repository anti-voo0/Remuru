package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelException;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundBuffer;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.InternetProtocolFamily;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.ServerSocketChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannel;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GlobalEventExecutor;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class EpollSocketChannel extends AbstractEpollStreamChannel implements SocketChannel {
    private final EpollSocketChannelConfig config;
    private volatile Collection<InetAddress> tcpMd5SigAddresses;

    private final class EpollSocketChannelUnsafe extends AbstractEpollStreamChannel.EpollStreamUnsafe {
        private EpollSocketChannelUnsafe() {
            super();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.EpollStreamUnsafe, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel.AbstractUnsafe
        protected Executor prepareToClose() {
            try {
                if (!EpollSocketChannel.this.isOpen() || EpollSocketChannel.this.config().getSoLinger() <= 0) {
                    return null;
                }
                ((EpollEventLoop) EpollSocketChannel.this.eventLoop()).remove(EpollSocketChannel.this);
                return GlobalEventExecutor.INSTANCE;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public EpollSocketChannel() {
        super(LinuxSocket.newSocketStream(), false);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel
    boolean doConnect0(SocketAddress socketAddress) throws Exception {
        if (Native.IS_SUPPORTING_TCP_FASTOPEN_CLIENT && this.config.isTcpFastOpenConnect()) {
            ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = unsafe().outboundBuffer();
            channelOutboundBufferOutboundBuffer.addFlush();
            Object objCurrent = channelOutboundBufferOutboundBuffer.current();
            if (objCurrent instanceof ByteBuf) {
                long jDoWriteOrSendBytes = doWriteOrSendBytes((ByteBuf) objCurrent, (InetSocketAddress) socketAddress, true);
                if (jDoWriteOrSendBytes > 0) {
                    channelOutboundBufferOutboundBuffer.removeBytes(jDoWriteOrSendBytes);
                    return true;
                }
            }
        }
        return super.doConnect0(socketAddress);
    }

    void setTcpMd5Sig(Map<InetAddress, byte[]> map) throws IOException {
        synchronized (this) {
            this.tcpMd5SigAddresses = TcpMd5Util.newTcpMd5Sigs(this, this.tcpMd5SigAddresses, map);
        }
    }

    public EpollTcpInfo tcpInfo() {
        return tcpInfo(new EpollTcpInfo());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public InetSocketAddress localAddress() {
        return (InetSocketAddress) super.localAddress();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel, com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    public AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
        return new EpollSocketChannelUnsafe();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public ServerSocketChannel parent() {
        return (ServerSocketChannel) super.parent();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public InetSocketAddress remoteAddress() {
        return (InetSocketAddress) super.remoteAddress();
    }

    public EpollTcpInfo tcpInfo(EpollTcpInfo epollTcpInfo) {
        try {
            this.socket.getTcpInfo(epollTcpInfo);
            return epollTcpInfo;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannel(InternetProtocolFamily internetProtocolFamily) {
        super(LinuxSocket.newSocketStream(internetProtocolFamily), false);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public EpollSocketChannelConfig config() {
        return this.config;
    }

    public EpollSocketChannel(int i10) {
        super(i10);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }

    EpollSocketChannel(LinuxSocket linuxSocket, boolean z10) {
        super(linuxSocket, z10);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }

    EpollSocketChannel(Channel channel, LinuxSocket linuxSocket, InetSocketAddress inetSocketAddress) {
        super(channel, linuxSocket, inetSocketAddress);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
        if (channel instanceof EpollServerSocketChannel) {
            this.tcpMd5SigAddresses = ((EpollServerSocketChannel) channel).tcpMd5SigAddresses();
        }
    }
}