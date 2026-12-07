.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$ImmediateProgressivePromise;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;
.source "ImmediateEventExecutor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "ImmediateProgressivePromise"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise<",
        "TV;>;"
    }
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 4
    return-void
.end method


# virtual methods
.method protected checkDeadLock()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
