.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedChannelPipeline;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
.source "EmbeddedChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "EmbeddedChannelPipeline"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedChannelPipeline;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 3
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 6
    return-void
.end method


# virtual methods
.method protected onUnhandledInboundException(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedChannelPipeline;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;Ljava/lang/Throwable;)V

    .line 6
    return-void
.end method

.method protected onUnhandledInboundMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedChannelPipeline;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 3
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->handleInboundMessage(Ljava/lang/Object;)V

    .line 6
    return-void
.end method
