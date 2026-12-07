.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelHandlerContext;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
.source "DefaultChannelHandlerContext.java"


# instance fields
.field private final handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/String;Ljava/lang/Class;)V

    .line 8
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelHandlerContext;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    return-void
.end method


# virtual methods
.method public handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelHandlerContext;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 3
    return-object v0
.end method
