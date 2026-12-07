.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
.source "PendingBytesTracker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "ChannelOutboundBufferPendingBytesTracker"
.end annotation


# instance fields
.field private final buffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$1;)V

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker;->buffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 7
    return-void
.end method


# virtual methods
.method public decrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker;->buffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->decrementPendingOutboundBytes(J)V

    .line 6
    return-void
.end method

.method public incrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker;->buffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->incrementPendingOutboundBytes(J)V

    .line 6
    return-void
.end method
