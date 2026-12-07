.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;
.source "EpollChannelConfig.java"


# instance fields
.field private volatile maxBytesPerGatheringWrite:J


# direct methods
.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->checkAbstractEpollChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 2
    sget-wide v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Limits;->SSIZE_MAX:J

    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->maxBytesPerGatheringWrite:J

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)V
    .locals 0

    .prologue
    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->checkAbstractEpollChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)V

    .line 4
    sget-wide p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Limits;->SSIZE_MAX:J

    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->maxBytesPerGatheringWrite:J

    return-void
.end method

.method private static checkAbstractEpollChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 3

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    const-string v2, "channel is not AbstractEpollChannel: "

    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v0
.end method

.method private checkChannelNotRegistered()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isRegistered()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    const-string v1, "EpollMode can only be changed before channel is registered"

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    throw v0
.end method


# virtual methods
.method protected final autoReadCleared()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearEpollIn()V

    .line 8
    return-void
.end method

.method public getEpollMode()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 5
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 7
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isFlagSet(I)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;->EDGE_TRIGGERED:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;

    .line 15
    return-object v0

    .line 16
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;->LEVEL_TRIGGERED:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;

    .line 18
    return-object v0
.end method

.method protected final getMaxBytesPerGatheringWrite()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->maxBytesPerGatheringWrite:J

    .line 3
    return-wide v0
.end method

.method public getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->EPOLL_MODE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->getEpollMode()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    :try_start_0
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IntegerUnixChannelOption;

    .line 12
    if-eqz v0, :cond_1

    .line 14
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IntegerUnixChannelOption;

    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 18
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 20
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 22
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->level()I

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->optname()I

    .line 29
    move-result p1

    .line 30
    invoke-virtual {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getIntOpt(II)I

    .line 33
    move-result p1

    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :catch_0
    move-exception p1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/RawUnixChannelOption;

    .line 43
    if-eqz v0, :cond_2

    .line 45
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/RawUnixChannelOption;

    .line 47
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/RawUnixChannelOption;->length()I

    .line 50
    move-result v0

    .line 51
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 57
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 59
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 61
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->level()I

    .line 64
    move-result v2

    .line 65
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->optname()I

    .line 68
    move-result p1

    .line 69
    invoke-virtual {v1, v2, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getRawOpt(IILjava/nio/ByteBuffer;)V

    .line 72
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 75
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    return-object p1

    .line 77
    :cond_2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 84
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 87
    throw v0
.end method

.method public getOptions()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getOptions()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->EPOLL_MODE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 7
    filled-new-array {v1}, [Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getOptions(Ljava/util/Map;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/util/Map;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 1

    .prologue
    .line 1
    const-string v0, "mode"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    :try_start_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig$1;->$SwitchMap$io$netty$channel$epoll$EpollMode:[I

    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 17
    const/4 v0, 0x2

    .line 18
    if-ne p1, v0, :cond_0

    .line 20
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->checkChannelNotRegistered()V

    .line 23
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 25
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 27
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 29
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearFlag(I)V

    .line 32
    return-object p0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/Error;

    .line 37
    invoke-direct {p1}, Ljava/lang/Error;-><init>()V

    .line 40
    throw p1

    .line 41
    :cond_1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->checkChannelNotRegistered()V

    .line 44
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 46
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 48
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 50
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->setFlag(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    return-object p0

    .line 54
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 56
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 59
    throw v0
.end method

.method protected final setMaxBytesPerGatheringWrite(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->maxBytesPerGatheringWrite:J

    .line 3
    return-void
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->validate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->EPOLL_MODE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;

    .line 11
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 14
    return v1

    .line 15
    :cond_0
    :try_start_0
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IntegerUnixChannelOption;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IntegerUnixChannelOption;

    .line 21
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 23
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 25
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 27
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->level()I

    .line 30
    move-result v2

    .line 31
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->optname()I

    .line 34
    move-result p1

    .line 35
    check-cast p2, Ljava/lang/Integer;

    .line 37
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result p2

    .line 41
    invoke-virtual {v0, v2, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setIntOpt(III)V

    .line 44
    return v1

    .line 45
    :catch_0
    move-exception p1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/RawUnixChannelOption;

    .line 49
    if-eqz v0, :cond_2

    .line 51
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/RawUnixChannelOption;

    .line 53
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 55
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 57
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 59
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->level()I

    .line 62
    move-result v2

    .line 63
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->optname()I

    .line 66
    move-result p1

    .line 67
    check-cast p2, Ljava/nio/ByteBuffer;

    .line 69
    invoke-virtual {v0, v2, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setRawOpt(IILjava/nio/ByteBuffer;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    return v1

    .line 73
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z

    .line 76
    move-result p1

    .line 77
    return p1

    .line 78
    :goto_0
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 80
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 83
    throw p2
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 2

    .prologue
    .line 2
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;->newHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    move-result-object v0

    instance-of v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;

    if-eqz v0, :cond_0

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "allocator.newHandle() must return an object of type: "

    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;

    .line 5
    invoke-static {v0, v1}, Landroidx/datastore/preferences/protobuf/o1;->a(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v0

    .line 6
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method protected socket()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    return-object v0
.end method
