.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;
.source "EpollSocketChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannel;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;
    }
.end annotation


# instance fields
.field private final config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

.field private volatile tcpMd5SigAddresses:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newSocketStream()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    .line 2
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 7
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(I)V

    .line 8
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 9
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Ljava/net/InetSocketAddress;)V
    .locals 0

    .prologue
    .line 13
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Ljava/net/SocketAddress;)V

    .line 14
    sget-object p2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 15
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    invoke-direct {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 16
    instance-of p2, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    if-eqz p2, :cond_0

    .line 17
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->tcpMd5SigAddresses()Ljava/util/Collection;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    :cond_0
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V
    .locals 0

    .prologue
    .line 10
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    .line 11
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 12
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)V
    .locals 1

    .prologue
    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newSocketStream(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    .line 5
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 6
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    return-void
.end method


# virtual methods
.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method public config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    return-object v0
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method doConnect0(Ljava/net/SocketAddress;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_TCP_FASTOPEN_CLIENT:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isTcpFastOpenConnect()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->addFlush()V

    .line 24
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->current()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    instance-of v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 30
    if-eqz v2, :cond_0

    .line 32
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 34
    move-object v2, p1

    .line 35
    check-cast v2, Ljava/net/InetSocketAddress;

    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-virtual {p0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doWriteOrSendBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/net/InetSocketAddress;Z)J

    .line 41
    move-result-wide v1

    .line 42
    const-wide/16 v4, 0x0

    .line 44
    cmp-long v4, v1, v4

    .line 46
    if-lez v4, :cond_0

    .line 48
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->removeBytes(J)V

    .line 51
    return v3

    .line 52
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doConnect0(Ljava/net/SocketAddress;)Z

    .line 55
    move-result p1

    .line 56
    return p1
.end method

.method public localAddress()Ljava/net/InetSocketAddress;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress()Ljava/net/SocketAddress;

    move-result-object v0

    check-cast v0, Ljava/net/InetSocketAddress;

    return-object v0
.end method

.method public bridge synthetic localAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->localAddress()Ljava/net/InetSocketAddress;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    move-result-object v0

    return-object v0
.end method

.method protected newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$1;)V

    return-object v0
.end method

.method public bridge synthetic parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannel;

    move-result-object v0

    return-object v0
.end method

.method public parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannel;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannel;

    return-object v0
.end method

.method public remoteAddress()Ljava/net/InetSocketAddress;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress()Ljava/net/SocketAddress;

    move-result-object v0

    check-cast v0, Ljava/net/InetSocketAddress;

    return-object v0
.end method

.method public bridge synthetic remoteAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->remoteAddress()Ljava/net/InetSocketAddress;

    move-result-object v0

    return-object v0
.end method

.method setTcpMd5Sig(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/net/InetAddress;",
            "[B>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 4
    invoke-static {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/TcpMd5Util;->newTcpMd5Sigs(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/Collection;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw p1
.end method

.method public tcpInfo()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;

    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;-><init>()V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->tcpInfo(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;

    move-result-object v0

    return-object v0
.end method

.method public tcpInfo(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpInfo(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method
