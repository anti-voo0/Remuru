.class Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;
.super Ljava/lang/Object;
.source "AbstractBootstrap.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->doBind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

.field final synthetic val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field final synthetic val$localAddress:Ljava/net/SocketAddress;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;

.field final synthetic val$regFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$regFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 9
    iput-object p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$localAddress:Ljava/net/SocketAddress;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;->registered()V

    .line 5
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$regFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$localAddress:Ljava/net/SocketAddress;

    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;

    invoke-static {p1, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-void
.end method

.method public bridge synthetic operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method
