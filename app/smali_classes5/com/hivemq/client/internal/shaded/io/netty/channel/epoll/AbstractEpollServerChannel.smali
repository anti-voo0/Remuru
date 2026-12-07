.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;
.source "AbstractEpollServerChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannel;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;
    }
.end annotation


# static fields
.field private static final METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x10

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;-><init>(ZI)V

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;->METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 11
    return-void
.end method

.method protected constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    const/4 p1, 0x0

    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V
    .locals 1

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isSoErrorZero(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;)Z

    move-result v0

    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    return-void
.end method


# virtual methods
.method protected doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method protected doWrite(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method protected filterOutboundMessage(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public bridge synthetic isActive()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isActive()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method protected isCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 3
    return p1
.end method

.method public bridge synthetic isOpen()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isOpen()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public metadata()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;->METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 3
    return-object v0
.end method

.method protected abstract newChildChannel(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected bridge synthetic newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;->newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    move-result-object v0

    return-object v0
.end method

.method protected newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;)V

    return-object v0
.end method

.method protected remoteAddress0()Ljava/net/InetSocketAddress;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method protected bridge synthetic remoteAddress0()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;->remoteAddress0()Ljava/net/InetSocketAddress;

    move-result-object v0

    return-object v0
.end method
