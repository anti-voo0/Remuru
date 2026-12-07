.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$NoopPendingBytesTracker;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
.source "PendingBytesTracker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "NoopPendingBytesTracker"
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingBytesTracker$1;)V

    .line 5
    return-void
.end method


# virtual methods
.method public decrementPendingOutboundBytes(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public incrementPendingOutboundBytes(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
