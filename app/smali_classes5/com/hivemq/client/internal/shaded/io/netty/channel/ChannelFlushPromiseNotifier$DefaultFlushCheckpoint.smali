.class Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$DefaultFlushCheckpoint;
.super Ljava/lang/Object;
.source "ChannelFlushPromiseNotifier.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$FlushCheckpoint;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "DefaultFlushCheckpoint"
.end annotation


# instance fields
.field private checkpoint:J

.field private final future:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method constructor <init>(JLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$DefaultFlushCheckpoint;->checkpoint:J

    .line 6
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$DefaultFlushCheckpoint;->future:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 8
    return-void
.end method


# virtual methods
.method public flushCheckpoint()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$DefaultFlushCheckpoint;->checkpoint:J

    return-wide v0
.end method

.method public flushCheckpoint(J)V
    .locals 0

    .prologue
    .line 2
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$DefaultFlushCheckpoint;->checkpoint:J

    return-void
.end method

.method public promise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$DefaultFlushCheckpoint;->future:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 3
    return-object v0
.end method
