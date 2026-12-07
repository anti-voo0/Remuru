.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
.source "EpollServerSocketChannelConfig.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 8
    return-void
.end method


# virtual methods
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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;->SO_REUSEPORT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->isReusePort()Z

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_FREEBIND:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 16
    if-ne p1, v0, :cond_1

    .line 18
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->isFreeBind()Z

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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 29
    if-ne p1, v0, :cond_2

    .line 31
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->isIpTransparent()Z

    .line 34
    move-result p1

    .line 35
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_DEFER_ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 42
    if-ne p1, v0, :cond_3

    .line 44
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->getTcpDeferAccept()I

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
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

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
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->getOptions()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;->SO_REUSEPORT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 7
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_FREEBIND:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 9
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 11
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_DEFER_ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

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

.method public getTcpDeferAccept()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpDeferAccept()I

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

.method public isFreeBind()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isIpFreeBind()Z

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

.method public isIpTransparent()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isIpTransparent()Z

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

.method public isReusePort()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isReusePort()Z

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
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setBacklog(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setFreeBind(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setIpFreeBind(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setIpTransparent(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setIpTransparent(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;->SO_REUSEPORT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    check-cast p2, Ljava/lang/Boolean;

    .line 10
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setReusePort(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_FREEBIND:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 20
    if-ne p1, v0, :cond_1

    .line 22
    check-cast p2, Ljava/lang/Boolean;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setFreeBind(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 34
    if-ne p1, v0, :cond_2

    .line 36
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setIpTransparent(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_MD5SIG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 48
    if-ne p1, v0, :cond_3

    .line 50
    check-cast p2, Ljava/util/Map;

    .line 52
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setTcpMd5Sig(Ljava/util/Map;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 55
    goto :goto_0

    .line 56
    :cond_3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_DEFER_ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 58
    if-ne p1, v0, :cond_4

    .line 60
    check-cast p2, Ljava/lang/Integer;

    .line 62
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 65
    move-result p1

    .line 66
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setTcpDeferAccept(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 69
    :goto_0
    const/4 p1, 0x1

    .line 70
    return p1

    .line 71
    :cond_4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z

    .line 74
    move-result p1

    .line 75
    return p1
.end method

.method public bridge synthetic setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setReusePort(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setReusePort(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTcpDeferAccept(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpDeferAccept(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTcpMd5Sig(Ljava/util/Map;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/net/InetAddress;",
            "[B>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    .line 5
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->setTcpMd5Sig(Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    return-object p0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 12
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 15
    throw v0
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method
