.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;
.source "EpollServerSocketChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannel;


# instance fields
.field private final config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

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
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V
    .locals 0

    .prologue
    .line 6
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V

    .line 7
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 8
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V
    .locals 0

    .prologue
    .line 9
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    .line 10
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 11
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)V
    .locals 1

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newSocketStream(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    .line 3
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 4
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    return-void
.end method


# virtual methods
.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method public config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    return-object v0
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ServerSocketChannelConfig;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method protected doBind(Ljava/net/SocketAddress;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doBind(Ljava/net/SocketAddress;)V

    .line 4
    sget-boolean p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_TCP_FASTOPEN_SERVER:Z

    .line 6
    if-eqz p1, :cond_0

    .line 8
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->getTcpFastopen()I

    .line 13
    move-result p1

    .line 14
    if-lez p1, :cond_0

    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 18
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpFastOpen(I)V

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 23
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannelConfig;

    .line 25
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerChannelConfig;->getBacklog()I

    .line 28
    move-result v0

    .line 29
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->listen(I)V

    .line 32
    const/4 p1, 0x1

    .line 33
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->active:Z

    .line 35
    return-void
.end method

.method protected isCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 3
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->localAddress()Ljava/net/InetSocketAddress;

    move-result-object v0

    return-object v0
.end method

.method protected newChildChannel(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 5
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    .line 8
    invoke-static {p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address([BII)Ljava/net/InetSocketAddress;

    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Ljava/net/InetSocketAddress;)V

    .line 15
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->remoteAddress()Ljava/net/InetSocketAddress;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 4
    invoke-static {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/TcpMd5Util;->newTcpMd5Sigs(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/Collection;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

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

.method tcpMd5SigAddresses()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollServerSocketChannel;->tcpMd5SigAddresses:Ljava/util/Collection;

    .line 3
    return-object v0
.end method
