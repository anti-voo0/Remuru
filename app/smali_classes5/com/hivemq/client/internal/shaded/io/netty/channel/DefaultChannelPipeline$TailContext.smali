.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
.source "DefaultChannelPipeline.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "TailContext"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->access$400()Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p0, p2, v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/String;Ljava/lang/Class;)V

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setAddComplete()Z

    .line 16
    return-void
.end method


# virtual methods
.method public channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledInboundChannelActive()V

    .line 6
    return-void
.end method

.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledInboundChannelInactive()V

    .line 6
    return-void
.end method

.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledInboundMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledInboundChannelReadComplete()V

    .line 6
    return-void
.end method

.method public channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public channelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public channelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledChannelWritabilityChanged()V

    .line 6
    return-void
.end method

.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledInboundException(Ljava/lang/Throwable;)V

    .line 6
    return-void
.end method

.method public handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledInboundUserEventTriggered(Ljava/lang/Object;)V

    .line 6
    return-void
.end method
