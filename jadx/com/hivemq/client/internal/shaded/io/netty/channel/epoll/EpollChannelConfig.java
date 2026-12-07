package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import androidx.datastore.preferences.protobuf.o1;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelException;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOption;
import com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig;
import com.hivemq.client.internal.shaded.io.netty.channel.MessageSizeEstimator;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.WriteBufferWaterMark;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.IntegerUnixChannelOption;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.Limits;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.RawUnixChannelOption;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class EpollChannelConfig extends DefaultChannelConfig {
    private volatile long maxBytesPerGatheringWrite;

    /* JADX INFO: renamed from: com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollChannelConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$channel$epoll$EpollMode;

        static {
            int[] iArr = new int[EpollMode.values().length];
            $SwitchMap$io$netty$channel$epoll$EpollMode = iArr;
            try {
                iArr[EpollMode.EDGE_TRIGGERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$channel$epoll$EpollMode[EpollMode.LEVEL_TRIGGERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected EpollChannelConfig(Channel channel) {
        super(checkAbstractEpollChannel(channel));
        this.maxBytesPerGatheringWrite = Limits.SSIZE_MAX;
    }

    private static Channel checkAbstractEpollChannel(Channel channel) {
        if (channel instanceof AbstractEpollChannel) {
            return channel;
        }
        throw new IllegalArgumentException("channel is not AbstractEpollChannel: " + channel.getClass());
    }

    private void checkChannelNotRegistered() {
        if (this.channel.isRegistered()) {
            throw new IllegalStateException("EpollMode can only be changed before channel is registered");
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig
    protected final void autoReadCleared() {
        ((AbstractEpollChannel) this.channel).clearEpollIn();
    }

    public EpollMode getEpollMode() {
        return ((AbstractEpollChannel) this.channel).isFlagSet(Native.EPOLLET) ? EpollMode.EDGE_TRIGGERED : EpollMode.LEVEL_TRIGGERED;
    }

    protected final long getMaxBytesPerGatheringWrite() {
        return this.maxBytesPerGatheringWrite;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public <T> T getOption(ChannelOption<T> channelOption) {
        if (channelOption == EpollChannelOption.EPOLL_MODE) {
            return (T) getEpollMode();
        }
        try {
            if (channelOption instanceof IntegerUnixChannelOption) {
                IntegerUnixChannelOption integerUnixChannelOption = (IntegerUnixChannelOption) channelOption;
                return (T) Integer.valueOf(((AbstractEpollChannel) this.channel).socket.getIntOpt(integerUnixChannelOption.level(), integerUnixChannelOption.optname()));
            }
            if (!(channelOption instanceof RawUnixChannelOption)) {
                return (T) super.getOption(channelOption);
            }
            RawUnixChannelOption rawUnixChannelOption = (RawUnixChannelOption) channelOption;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(rawUnixChannelOption.length());
            ((AbstractEpollChannel) this.channel).socket.getRawOpt(rawUnixChannelOption.level(), rawUnixChannelOption.optname(), byteBufferAllocate);
            return (T) byteBufferAllocate.flip();
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public Map<ChannelOption<?>, Object> getOptions() {
        return getOptions(super.getOptions(), EpollChannelOption.EPOLL_MODE);
    }

    public EpollChannelConfig setEpollMode(EpollMode epollMode) {
        ObjectUtil.checkNotNull(epollMode, "mode");
        try {
            int i10 = AnonymousClass1.$SwitchMap$io$netty$channel$epoll$EpollMode[epollMode.ordinal()];
            if (i10 == 1) {
                checkChannelNotRegistered();
                ((AbstractEpollChannel) this.channel).setFlag(Native.EPOLLET);
                return this;
            }
            if (i10 != 2) {
                throw new Error();
            }
            checkChannelNotRegistered();
            ((AbstractEpollChannel) this.channel).clearFlag(Native.EPOLLET);
            return this;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    protected final void setMaxBytesPerGatheringWrite(long j10) {
        this.maxBytesPerGatheringWrite = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public <T> boolean setOption(ChannelOption<T> channelOption, T t10) {
        validate(channelOption, t10);
        if (channelOption == EpollChannelOption.EPOLL_MODE) {
            setEpollMode((EpollMode) t10);
            return true;
        }
        try {
            if (channelOption instanceof IntegerUnixChannelOption) {
                IntegerUnixChannelOption integerUnixChannelOption = (IntegerUnixChannelOption) channelOption;
                ((AbstractEpollChannel) this.channel).socket.setIntOpt(integerUnixChannelOption.level(), integerUnixChannelOption.optname(), ((Integer) t10).intValue());
                return true;
            }
            if (!(channelOption instanceof RawUnixChannelOption)) {
                return super.setOption(channelOption, t10);
            }
            RawUnixChannelOption rawUnixChannelOption = (RawUnixChannelOption) channelOption;
            ((AbstractEpollChannel) this.channel).socket.setRawOpt(rawUnixChannelOption.level(), rawUnixChannelOption.optname(), (ByteBuffer) t10);
            return true;
        } catch (IOException e10) {
            throw new ChannelException(e10);
        }
    }

    protected LinuxSocket socket() {
        return ((AbstractEpollChannel) this.channel).socket;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollChannelConfig setAllocator(ByteBufAllocator byteBufAllocator) {
        super.setAllocator(byteBufAllocator);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollChannelConfig setAutoRead(boolean z10) {
        super.setAutoRead(z10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollChannelConfig setConnectTimeoutMillis(int i10) {
        super.setConnectTimeoutMillis(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    public EpollChannelConfig setMaxMessagesPerRead(int i10) {
        super.setMaxMessagesPerRead(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
        super.setMessageSizeEstimator(messageSizeEstimator);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
        if (!(recvByteBufAllocator.newHandle() instanceof RecvByteBufAllocator.ExtendedHandle)) {
            throw new IllegalArgumentException(o1.a("allocator.newHandle() must return an object of type: ", RecvByteBufAllocator.ExtendedHandle.class));
        }
        super.setRecvByteBufAllocator(recvByteBufAllocator);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    public EpollChannelConfig setWriteBufferHighWaterMark(int i10) {
        super.setWriteBufferHighWaterMark(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    public EpollChannelConfig setWriteBufferLowWaterMark(int i10) {
        super.setWriteBufferLowWaterMark(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
        super.setWriteBufferWaterMark(writeBufferWaterMark);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    public EpollChannelConfig setWriteSpinCount(int i10) {
        super.setWriteSpinCount(i10);
        return this;
    }

    protected EpollChannelConfig(Channel channel, RecvByteBufAllocator recvByteBufAllocator) {
        super(checkAbstractEpollChannel(channel), recvByteBufAllocator);
        this.maxBytesPerGatheringWrite = Limits.SSIZE_MAX;
    }
}