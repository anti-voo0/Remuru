.class public final Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueueUtil;
.super Ljava/lang/Object;
.source "MessagePassingQueueUtil.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue<",
            "+TE;>;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "-TE;>;)I"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 3
    :goto_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;->relaxedPoll()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    add-int/lit8 v0, v0, 0x1

    .line 4
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return v0
.end method

.method public static drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue<",
            "+TE;>;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "-TE;>;I)I"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_0

    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;->relaxedPoll()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 2
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;->accept(Ljava/lang/Object;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return v0
.end method

.method public static drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue<",
            "+TE;>;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "-TE;>;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;",
            ")V"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    :goto_0
    move v1, v0

    .line 5
    :goto_1
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;->keepRunning()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 6
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;->relaxedPoll()Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    .line 7
    invoke-interface {p2, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;->idle(I)I

    move-result v1

    goto :goto_1

    .line 8
    :cond_0
    invoke-interface {p1, v2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    return-void
.end method
