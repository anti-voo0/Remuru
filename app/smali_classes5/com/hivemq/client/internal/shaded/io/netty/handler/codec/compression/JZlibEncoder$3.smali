.class Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;
.super Ljava/lang/Object;
.source "JZlibEncoder.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

.field final synthetic val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

.field final synthetic val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 1

    .prologue
    .line 2
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    invoke-interface {p1}, Ljava/util/concurrent/Future;->isDone()Z

    move-result p1

    if-nez p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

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

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder$3;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method
