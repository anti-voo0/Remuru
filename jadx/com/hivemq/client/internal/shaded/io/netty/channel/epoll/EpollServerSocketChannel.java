package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.InternetProtocolFamily;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.ServerSocketChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.NativeInetAddress;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class EpollServerSocketChannel extends AbstractEpollServerChannel implements ServerSocketChannel {
    private final EpollServerSocketChannelConfig config;
    private volatile Collection<InetAddress> tcpMd5SigAddresses;

    public EpollServerSocketChannel() {
        this((InternetProtocolFamily) null);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doBind(SocketAddress socketAddress) throws Exception {
        int tcpFastopen;
        super.doBind(socketAddress);
        if (Native.IS_SUPPORTING_TCP_FASTOPEN_SERVER && (tcpFastopen = this.config.getTcpFastopen()) > 0) {
            this.socket.setTcpFastOpen(tcpFastopen);
        }
        this.socket.listen(this.config.getBacklog());
        this.active = true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollServerChannel, com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected boolean isCompatible(EventLoop eventLoop) {
        return eventLoop instanceof EpollEventLoop;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollServerChannel
    protected Channel newChildChannel(int i10, byte[] bArr, int i11, int i12) throws Exception {
        return new EpollSocketChannel(this, new LinuxSocket(i10), NativeInetAddress.address(bArr, i11, i12));
    }

    void setTcpMd5Sig(Map<InetAddress, byte[]> map) throws IOException {
        synchronized (this) {
            this.tcpMd5SigAddresses = TcpMd5Util.newTcpMd5Sigs(this, this.tcpMd5SigAddresses, map);
        }
    }

    Collection<InetAddress> tcpMd5SigAddresses() {
        return this.tcpMd5SigAddresses;
    }

    public EpollServerSocketChannel(InternetProtocolFamily internetProtocolFamily) {
        super(LinuxSocket.newSocketStream(internetProtocolFamily), false);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollServerSocketChannelConfig(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public InetSocketAddress localAddress() {
        return (InetSocketAddress) super.localAddress();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public InetSocketAddress remoteAddress() {
        return (InetSocketAddress) super.remoteAddress();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public EpollServerSocketChannelConfig config() {
        return this.config;
    }

    public EpollServerSocketChannel(int i10) {
        this(new LinuxSocket(i10));
    }

    EpollServerSocketChannel(LinuxSocket linuxSocket) {
        super(linuxSocket);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollServerSocketChannelConfig(this);
    }

    EpollServerSocketChannel(LinuxSocket linuxSocket, boolean z10) {
        super(linuxSocket, z10);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollServerSocketChannelConfig(this);
    }
}