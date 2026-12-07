package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelException;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOption;
import com.hivemq.client.internal.shaded.io.netty.channel.MessageSizeEstimator;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.WriteBufferWaterMark;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig;
import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class EpollSocketChannelConfig extends EpollChannelConfig implements SocketChannelConfig {
    private volatile boolean allowHalfClosure;
    private volatile boolean tcpFastopen;

    EpollSocketChannelConfig(EpollSocketChannel epollSocketChannel) {
        super(epollSocketChannel);
        if (PlatformDependent.canEnableTcpNoDelayByDefault()) {
            setTcpNoDelay(true);
        }
        calculateMaxBytesPerGatheringWrite();
    }

    private void calculateMaxBytesPerGatheringWrite() {
        int sendBufferSize = getSendBufferSize() << 1;
        if (sendBufferSize > 0) {
            setMaxBytesPerGatheringWrite(sendBufferSize);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public <T> T getOption(ChannelOption<T> channelOption) {
        return channelOption == ChannelOption.SO_RCVBUF ? (T) Integer.valueOf(getReceiveBufferSize()) : channelOption == ChannelOption.SO_SNDBUF ? (T) Integer.valueOf(getSendBufferSize()) : channelOption == ChannelOption.TCP_NODELAY ? (T) Boolean.valueOf(isTcpNoDelay()) : channelOption == ChannelOption.SO_KEEPALIVE ? (T) Boolean.valueOf(isKeepAlive()) : channelOption == ChannelOption.SO_REUSEADDR ? (T) Boolean.valueOf(isReuseAddress()) : channelOption == ChannelOption.SO_LINGER ? (T) Integer.valueOf(getSoLinger()) : channelOption == ChannelOption.IP_TOS ? (T) Integer.valueOf(getTrafficClass()) : channelOption == ChannelOption.ALLOW_HALF_CLOSURE ? (T) Boolean.valueOf(isAllowHalfClosure()) : channelOption == EpollChannelOption.TCP_CORK ? (T) Boolean.valueOf(isTcpCork()) : channelOption == EpollChannelOption.TCP_NOTSENT_LOWAT ? (T) Long.valueOf(getTcpNotSentLowAt()) : channelOption == EpollChannelOption.TCP_KEEPIDLE ? (T) Integer.valueOf(getTcpKeepIdle()) : channelOption == EpollChannelOption.TCP_KEEPINTVL ? (T) Integer.valueOf(getTcpKeepIntvl()) : channelOption == EpollChannelOption.TCP_KEEPCNT ? (T) Integer.valueOf(getTcpKeepCnt()) : channelOption == EpollChannelOption.TCP_USER_TIMEOUT ? (T) Integer.valueOf(getTcpUserTimeout()) : channelOption == EpollChannelOption.TCP_QUICKACK ? (T) Boolean.valueOf(isTcpQuickAck()) : channelOption == EpollChannelOption.IP_TRANSPARENT ? (T) Boolean.valueOf(isIpTransparent()) : channelOption == ChannelOption.TCP_FASTOPEN_CONNECT ? (T) Boolean.valueOf(isTcpFastOpenConnect()) : channelOption == EpollChannelOption.SO_BUSY_POLL ? (T) Integer.valueOf(getSoBusyPoll()) : (T) super.getOption(channelOption);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public Map<ChannelOption<?>, Object> getOptions() {
        return getOptions(super.getOptions(), ChannelOption.SO_RCVBUF, ChannelOption.SO_SNDBUF, ChannelOption.TCP_NODELAY, ChannelOption.SO_KEEPALIVE, ChannelOption.SO_REUSEADDR, ChannelOption.SO_LINGER, ChannelOption.IP_TOS, ChannelOption.ALLOW_HALF_CLOSURE, EpollChannelOption.TCP_CORK, EpollChannelOption.TCP_NOTSENT_LOWAT, EpollChannelOption.TCP_KEEPCNT, EpollChannelOption.TCP_KEEPIDLE, EpollChannelOption.TCP_KEEPINTVL, EpollChannelOption.TCP_MD5SIG, EpollChannelOption.TCP_QUICKACK, EpollChannelOption.IP_TRANSPARENT, ChannelOption.TCP_FASTOPEN_CONNECT, EpollChannelOption.SO_BUSY_POLL);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public int getReceiveBufferSize() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getReceiveBufferSize();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public int getSendBufferSize() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getSendBufferSize();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public int getSoBusyPoll() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getSoBusyPoll();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public int getSoLinger() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getSoLinger();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public int getTcpKeepCnt() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getTcpKeepCnt();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public int getTcpKeepIdle() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getTcpKeepIdle();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public int getTcpKeepIntvl() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getTcpKeepIntvl();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public long getTcpNotSentLowAt() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getTcpNotSentLowAt();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public int getTcpUserTimeout() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getTcpUserTimeout();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public int getTrafficClass() {
        try {
            return ((EpollSocketChannel) this.channel).socket.getTrafficClass();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig
    public boolean isAllowHalfClosure() {
        return this.allowHalfClosure;
    }

    public boolean isIpTransparent() {
        try {
            return ((EpollSocketChannel) this.channel).socket.isIpTransparent();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public boolean isKeepAlive() {
        try {
            return ((EpollSocketChannel) this.channel).socket.isKeepAlive();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public boolean isReuseAddress() {
        try {
            return ((EpollSocketChannel) this.channel).socket.isReuseAddress();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public boolean isTcpCork() {
        try {
            return ((EpollSocketChannel) this.channel).socket.isTcpCork();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public boolean isTcpFastOpenConnect() {
        return this.tcpFastopen;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public boolean isTcpNoDelay() {
        try {
            return ((EpollSocketChannel) this.channel).socket.isTcpNoDelay();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public boolean isTcpQuickAck() {
        try {
            return ((EpollSocketChannel) this.channel).socket.isTcpQuickAck();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setIpTransparent(boolean z10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setIpTransparent(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public <T> boolean setOption(ChannelOption<T> channelOption, T t10) {
        validate(channelOption, t10);
        if (channelOption == ChannelOption.SO_RCVBUF) {
            setReceiveBufferSize(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == ChannelOption.SO_SNDBUF) {
            setSendBufferSize(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == ChannelOption.TCP_NODELAY) {
            setTcpNoDelay(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption == ChannelOption.SO_KEEPALIVE) {
            setKeepAlive(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption == ChannelOption.SO_REUSEADDR) {
            setReuseAddress(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption == ChannelOption.SO_LINGER) {
            setSoLinger(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == ChannelOption.IP_TOS) {
            setTrafficClass(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == ChannelOption.ALLOW_HALF_CLOSURE) {
            setAllowHalfClosure(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_CORK) {
            setTcpCork(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_NOTSENT_LOWAT) {
            setTcpNotSentLowAt(((Long) t10).longValue());
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_KEEPIDLE) {
            setTcpKeepIdle(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_KEEPCNT) {
            setTcpKeepCnt(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_KEEPINTVL) {
            setTcpKeepIntvl(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_USER_TIMEOUT) {
            setTcpUserTimeout(((Integer) t10).intValue());
            return true;
        }
        if (channelOption == EpollChannelOption.IP_TRANSPARENT) {
            setIpTransparent(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_MD5SIG) {
            setTcpMd5Sig((Map) t10);
            return true;
        }
        if (channelOption == EpollChannelOption.TCP_QUICKACK) {
            setTcpQuickAck(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption == ChannelOption.TCP_FASTOPEN_CONNECT) {
            setTcpFastOpenConnect(((Boolean) t10).booleanValue());
            return true;
        }
        if (channelOption != EpollChannelOption.SO_BUSY_POLL) {
            return super.setOption(channelOption, t10);
        }
        setSoBusyPoll(((Integer) t10).intValue());
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setPerformancePreferences(int i10, int i11, int i12) {
        return this;
    }

    public EpollSocketChannelConfig setSoBusyPoll(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setSoBusyPoll(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setTcpCork(boolean z10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpCork(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setTcpFastOpenConnect(boolean z10) {
        this.tcpFastopen = z10;
        return this;
    }

    public EpollSocketChannelConfig setTcpKeepCnt(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpKeepCnt(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Deprecated
    public EpollSocketChannelConfig setTcpKeepCntl(int i10) {
        return setTcpKeepCnt(i10);
    }

    public EpollSocketChannelConfig setTcpKeepIdle(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpKeepIdle(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setTcpKeepIntvl(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpKeepIntvl(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setTcpMd5Sig(Map<InetAddress, byte[]> map) {
        try {
            ((EpollSocketChannel) this.channel).setTcpMd5Sig(map);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setTcpNotSentLowAt(long j10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpNotSentLowAt(j10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setTcpQuickAck(boolean z10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpQuickAck(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    public EpollSocketChannelConfig setTcpUserTimeout(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpUserTimeout(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig
    public EpollSocketChannelConfig setEpollMode(EpollMode epollMode) {
        super.setEpollMode(epollMode);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setKeepAlive(boolean z10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setKeepAlive(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setReceiveBufferSize(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setReceiveBufferSize(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setReuseAddress(boolean z10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setReuseAddress(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setSendBufferSize(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setSendBufferSize(i10);
            calculateMaxBytesPerGatheringWrite();
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setSoLinger(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setSoLinger(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setTcpNoDelay(boolean z10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTcpNoDelay(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig
    public EpollSocketChannelConfig setTrafficClass(int i10) {
        try {
            ((EpollSocketChannel) this.channel).socket.setTrafficClass(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig
    public EpollSocketChannelConfig setAllowHalfClosure(boolean z10) {
        this.allowHalfClosure = z10;
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    public EpollSocketChannelConfig setWriteBufferHighWaterMark(int i10) {
        super.setWriteBufferHighWaterMark(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    public EpollSocketChannelConfig setWriteBufferLowWaterMark(int i10) {
        super.setWriteBufferLowWaterMark(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setAutoClose(boolean z10) {
        super.setAutoClose(z10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setConnectTimeoutMillis(int i10) {
        super.setConnectTimeoutMillis(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator) {
        super.setAllocator(byteBufAllocator);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setAutoRead(boolean z10) {
        super.setAutoRead(z10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    public EpollSocketChannelConfig setMaxMessagesPerRead(int i10) {
        super.setMaxMessagesPerRead(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
        super.setMessageSizeEstimator(messageSizeEstimator);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
        super.setRecvByteBufAllocator(recvByteBufAllocator);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
        super.setWriteBufferWaterMark(writeBufferWaterMark);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollSocketChannelConfig setWriteSpinCount(int i10) {
        super.setWriteSpinCount(i10);
        return this;
    }
}