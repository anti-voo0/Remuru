.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;
.source "EpollDomainSocketChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannel;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;
    }
.end annotation


# instance fields
.field private final config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

.field private volatile local:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

.field private volatile remote:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newSocketDomain()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(I)V

    .line 5
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 1

    .prologue
    .line 10
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    invoke-direct {p0, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    .line 11
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V
    .locals 0

    .prologue
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V

    .line 7
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    .line 8
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->localDomainSocketAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->local:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 9
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->remoteDomainSocketAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->remote:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)V
    .locals 1

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result p2

    invoke-direct {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method public config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    return-object v0
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->bind(Ljava/net/SocketAddress;)V

    .line 6
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 8
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->local:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 10
    return-void
.end method

.method protected doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    if-eqz p2, :cond_0

    .line 9
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 14
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->localDomainSocketAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 17
    move-result-object p2

    .line 18
    :goto_0
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->local:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 20
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 22
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->remote:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method protected doWriteSingle(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->current()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 11
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 13
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 16
    move-result v0

    .line 17
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->sendFd(I)I

    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_0

    .line 23
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->remove()Z

    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->doWriteSingle(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;)I

    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method protected filterOutboundMessage(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->filterOutboundMessage(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public localAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress()Ljava/net/SocketAddress;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    return-object v0
.end method

.method public bridge synthetic localAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->localAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    move-result-object v0

    return-object v0
.end method

.method protected localAddress0()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->local:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    return-object v0
.end method

.method protected bridge synthetic localAddress0()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->localAddress0()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    move-result-object v0

    return-object v0
.end method

.method protected newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$1;)V

    return-object v0
.end method

.method public peerCredentials()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PeerCredentials;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getPeerCredentials()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PeerCredentials;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public remoteAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress()Ljava/net/SocketAddress;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    return-object v0
.end method

.method public bridge synthetic remoteAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->remoteAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    move-result-object v0

    return-object v0
.end method

.method protected remoteAddress0()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->remote:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    return-object v0
.end method

.method protected bridge synthetic remoteAddress0()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->remoteAddress0()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;

    move-result-object v0

    return-object v0
.end method
