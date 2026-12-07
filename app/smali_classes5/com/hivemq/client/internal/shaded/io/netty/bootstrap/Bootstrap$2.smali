.class Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;
.super Ljava/lang/Object;
.source "Bootstrap.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doResolveAndConnect0(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener<",
        "Ljava/net/SocketAddress;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

.field final synthetic val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field final synthetic val$localAddress:Ljava/net/SocketAddress;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/net/SocketAddress;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->val$localAddress:Ljava/net/SocketAddress;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Ljava/net/SocketAddress;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 14
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 21
    return-void

    .line 22
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->getNow()Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/net/SocketAddress;

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->val$localAddress:Ljava/net/SocketAddress;

    .line 30
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 32
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->access$100(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 35
    return-void
.end method
