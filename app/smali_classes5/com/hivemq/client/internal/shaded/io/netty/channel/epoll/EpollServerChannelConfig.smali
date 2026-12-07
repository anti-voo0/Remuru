.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
.source "EpollServerChannelConfig.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;


# instance fields
.field private volatile backlog:I

.field private volatile pendingFastOpenRequestsThreshold:I


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)V

    .line 9
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->SOMAXCONN:I

    .line 11
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->backlog:I

    .line 13
    return-void
.end method


# virtual methods
.method public getBacklog()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->backlog:I

    .line 3
    return v0
.end method

.method public getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;
    .locals 1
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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_RCVBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->getReceiveBufferSize()I

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_REUSEADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 16
    if-ne p1, v0, :cond_1

    .line 18
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->isReuseAddress()Z

    .line 21
    move-result p1

    .line 22
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_BACKLOG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 29
    if-ne p1, v0, :cond_2

    .line 31
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->getBacklog()I

    .line 34
    move-result p1

    .line 35
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 42
    if-ne p1, v0, :cond_3

    .line 44
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->getTcpFastopen()I

    .line 47
    move-result p1

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method

.method public getOptions()Ljava/util/Map;
    .locals 5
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
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->getOptions()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_RCVBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 7
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_REUSEADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 9
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_BACKLOG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 11
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 13
    filled-new-array {v1, v2, v3, v4}, [Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getOptions(Ljava/util/Map;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/util/Map;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public getReceiveBufferSize()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getReceiveBufferSize()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getTcpFastopen()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->pendingFastOpenRequestsThreshold:I

    .line 3
    return v0
.end method

.method public isReuseAddress()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isReuseAddress()Z

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 1

    .prologue
    .line 2
    const-string v0, "backlog"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 3
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->backlog:I

    return-object p0
.end method

.method public bridge synthetic setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z
    .locals 1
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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_RCVBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_REUSEADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 20
    if-ne p1, v0, :cond_1

    .line 22
    check-cast p2, Ljava/lang/Boolean;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_BACKLOG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 34
    if-ne p1, v0, :cond_2

    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 38
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 48
    if-ne p1, v0, :cond_3

    .line 50
    check-cast p2, Ljava/lang/Integer;

    .line 52
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 55
    move-result p1

    .line 56
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setTcpFastopen(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    .line 59
    :goto_0
    const/4 p1, 0x1

    .line 60
    return p1

    .line 61
    :cond_3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z

    .line 64
    move-result p1

    .line 65
    return p1
.end method

.method public setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setReceiveBufferSize(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setReuseAddress(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setTcpFastopen(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 1

    .prologue
    .line 1
    const-string v0, "pendingFastOpenRequestsThreshold"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->pendingFastOpenRequestsThreshold:I

    .line 9
    return-object p0
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    move-result-object p1

    return-object p1
.end method
