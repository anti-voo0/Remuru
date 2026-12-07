.class final Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;
.super Ljava/lang/Object;
.source "Bootstrap.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field final synthetic val$connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field final synthetic val$localAddress:Ljava/net/SocketAddress;

.field final synthetic val$remoteAddress:Ljava/net/SocketAddress;


# direct methods
.method constructor <init>(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$localAddress:Ljava/net/SocketAddress;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$remoteAddress:Ljava/net/SocketAddress;

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$localAddress:Ljava/net/SocketAddress;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$remoteAddress:Ljava/net/SocketAddress;

    .line 9
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 11
    invoke-interface {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 17
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$remoteAddress:Ljava/net/SocketAddress;

    .line 19
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 21
    invoke-interface {v1, v2, v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 24
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;->val$connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 26
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;->CLOSE_ON_FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 28
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 31
    return-void
.end method
