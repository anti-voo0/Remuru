.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$2;
.super Ljava/lang/Object;
.source "SslHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener<",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

.field final synthetic val$closeNotifyReadTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$2;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$2;->val$closeNotifyReadTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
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
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$2;->val$closeNotifyReadTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$2;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 11
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 13
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$2;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 23
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 25
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2500(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 28
    return-void
.end method
