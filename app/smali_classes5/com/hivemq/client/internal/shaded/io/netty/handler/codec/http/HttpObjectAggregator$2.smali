.class Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$2;
.super Ljava/lang/Object;
.source "HttpObjectAggregator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->handleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;

.field final synthetic val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$2;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->isSuccess()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    move-result-object v0

    const-string v1, "Failed to send a 413 Request Entity Too Large."

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$2;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    :cond_0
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

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$2;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method
