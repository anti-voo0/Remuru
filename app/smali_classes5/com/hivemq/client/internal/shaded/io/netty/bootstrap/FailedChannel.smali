.class final Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;
.source "FailedChannel.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel$FailedChannelUnsafe;
    }
.end annotation


# static fields
.field private static final METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;


# instance fields
.field private final config:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;-><init>(Z)V

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;->METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 9
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;

    .line 7
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 12
    return-void
.end method


# virtual methods
.method public config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 3
    return-object v0
.end method

.method protected doBeginRead()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method protected doBind(Ljava/net/SocketAddress;)V
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method protected doClose()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method protected doDisconnect()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method protected doWrite(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;)V
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public isActive()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected isCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public isOpen()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected localAddress0()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public metadata()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;->METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 3
    return-object v0
.end method

.method protected newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel$FailedChannelUnsafe;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel$FailedChannelUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel$1;)V

    .line 7
    return-object v0
.end method

.method protected remoteAddress0()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
