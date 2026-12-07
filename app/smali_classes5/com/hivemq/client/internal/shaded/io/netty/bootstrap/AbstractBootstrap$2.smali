.class final Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;
.super Ljava/lang/Object;
.source "AbstractBootstrap.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->doBind0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field final synthetic val$localAddress:Ljava/net/SocketAddress;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field final synthetic val$regFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$regFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$localAddress:Ljava/net/SocketAddress;

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$regFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->isSuccess()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$localAddress:Ljava/net/SocketAddress;

    .line 13
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 15
    invoke-interface {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;->CLOSE_ON_FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 21
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 27
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;->val$regFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 29
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 36
    return-void
.end method
