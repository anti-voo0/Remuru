.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
.source "PendingBytesTracker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "DefaultChannelPipelinePendingBytesTracker"
.end annotation


# instance fields
.field private final pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->estimatorHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$1;)V

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 11
    return-void
.end method


# virtual methods
.method public decrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->decrementPendingOutboundBytes(J)V

    .line 6
    return-void
.end method

.method public incrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->incrementPendingOutboundBytes(J)V

    .line 6
    return-void
.end method
