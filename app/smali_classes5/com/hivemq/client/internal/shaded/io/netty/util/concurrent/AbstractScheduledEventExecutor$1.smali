.class final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor$1;
.super Ljava/lang/Object;
.source "AbstractScheduledEventExecutor.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask<",
        "*>;>;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public compare(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask<",
            "*>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask<",
            "*>;)I"
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;->compareTo(Ljava/util/concurrent/Delayed;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;

    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor$1;->compare(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;)I

    move-result p1

    return p1
.end method
