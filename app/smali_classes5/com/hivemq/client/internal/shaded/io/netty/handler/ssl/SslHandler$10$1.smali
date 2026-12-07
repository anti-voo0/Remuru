.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;
.super Ljava/lang/Object;
.source "SslHandler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

.field final synthetic val$closeNotifyReadTimeout:J


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 3
    iput-wide p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;->val$closeNotifyReadTimeout:J

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 5
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2700(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isDone()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2400()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 21
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 23
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 26
    move-result-object v1

    .line 27
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;->val$closeNotifyReadTimeout:J

    .line 29
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    move-result-object v2

    .line 33
    const-string v3, "{} did not receive close_notify in {}ms; force-closing the connection."

    .line 35
    invoke-interface {v0, v3, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 40
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 42
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 52
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 54
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2500(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 57
    :cond_0
    return-void
.end method
