.class abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
.super Ljava/lang/Object;
.source "PendingBytesTracker.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$NoopPendingBytesTracker;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker;
    }
.end annotation


# instance fields
.field private final estimatorHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, "estimatorHandle"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;->estimatorHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;)V

    return-void
.end method

.method static newTracker(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker;

    .line 11
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 17
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;)V

    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getMessageSizeEstimator()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;

    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;->newHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 40
    move-result-object p0

    .line 41
    if-nez v0, :cond_1

    .line 43
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$NoopPendingBytesTracker;

    .line 45
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$NoopPendingBytesTracker;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;)V

    .line 48
    return-object v0

    .line 49
    :cond_1
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker;

    .line 51
    invoke-direct {v1, v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;)V

    .line 54
    return-object v1
.end method


# virtual methods
.method public abstract decrementPendingOutboundBytes(J)V
.end method

.method public abstract incrementPendingOutboundBytes(J)V
.end method

.method public final size(Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;->estimatorHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;->size(Ljava/lang/Object;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
