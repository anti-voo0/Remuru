.class abstract Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;
.super Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;
.source "BaseSpscLinkedArrayQueue.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;
.implements Lcom/hivemq/client/internal/shaded/org/jctools/queues/QueueProgressIndicators;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields<",
        "TE;>;",
        "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue<",
        "TE;>;",
        "Lcom/hivemq/client/internal/shaded/org/jctools/queues/QueueProgressIndicators;"
    }
.end annotation


# static fields
.field private static final JUMP:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->JUMP:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;-><init>()V

    .line 4
    return-void
.end method

.method private newBufferPeek([Ljava/lang/Object;J)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;J)TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->lvNextArrayAndUnlink([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerBuffer:[Ljava/lang/Object;

    .line 7
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/LinkedArrayQueueUtil;->length([Ljava/lang/Object;)I

    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x2

    .line 13
    int-to-long v0, v0

    .line 14
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerMask:J

    .line 16
    invoke-static {p2, p3, v0, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    .line 19
    move-result-wide p2

    .line 20
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->lvElement([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method private newBufferPoll([Ljava/lang/Object;J)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;J)TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->lvNextArrayAndUnlink([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerBuffer:[Ljava/lang/Object;

    .line 7
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/LinkedArrayQueueUtil;->length([Ljava/lang/Object;)I

    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x2

    .line 13
    int-to-long v0, v0

    .line 14
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerMask:J

    .line 16
    invoke-static {p2, p3, v0, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    .line 19
    move-result-wide v0

    .line 20
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->lvElement([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const-wide/16 v3, 0x1

    .line 28
    add-long/2addr p2, v3

    .line 29
    invoke-virtual {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerField;->soConsumerIndex(J)V

    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-static {p1, v0, v1, p2}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->soElement([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 36
    return-object v2

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 39
    const-string p2, "new buffer must have at least one element"

    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p1
.end method


# virtual methods
.method public currentConsumerIndex()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerField;->lvConsumerIndex()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public currentProducerIndex()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->lvProducerIndex()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "TE;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueueUtil;->drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;)I

    move-result p1

    return p1
.end method

.method public drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "TE;>;I)I"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueueUtil;->drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;I)I

    move-result p1

    return p1
.end method

.method public drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "TE;>;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;",
            ")V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-static {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueueUtil;->drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V

    return-void
.end method

.method public fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "TE;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue;->capacity()I

    move-result v0

    const-wide/16 v1, 0x0

    .line 2
    :cond_0
    sget v3, Lcom/hivemq/client/internal/shaded/org/jctools/util/PortableJvmInfo;->RECOMENDED_OFFER_BATCH:I

    invoke-virtual {p0, p1, v3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;I)I

    move-result v3

    if-nez v3, :cond_1

    long-to-int p1, v1

    return p1

    :cond_1
    int-to-long v3, v3

    add-long/2addr v1, v3

    int-to-long v3, v0

    cmp-long v3, v1, v3

    if-lez v3, :cond_0

    long-to-int p1, v1

    return p1
.end method

.method public fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;I)I
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "TE;>;I)I"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_2

    .line 3
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBuffer:[Ljava/lang/Object;

    .line 4
    iget-wide v4, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->producerIndex:J

    move-wide v5, v4

    .line 5
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerMask:J

    .line 6
    invoke-static {v5, v6, v3, v4}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    move-result-wide v7

    .line 7
    iget-wide v9, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBufferLimit:J

    cmp-long v1, v5, v9

    if-gez v1, :cond_0

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;->get()Ljava/lang/Object;

    move-result-object v3

    move-object v1, p0

    move-wide v4, v5

    move-wide v6, v7

    invoke-virtual/range {v1 .. v7}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->writeToQueue([Ljava/lang/Object;Ljava/lang/Object;JJ)V

    move-object v10, p1

    goto :goto_1

    :cond_0
    const/4 v9, 0x0

    move-object v1, p0

    move-object v10, p1

    .line 9
    invoke-virtual/range {v1 .. v10}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->offerColdPath([Ljava/lang/Object;JJJLjava/lang/Object;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)Z

    move-result p1

    if-nez p1, :cond_1

    return v0

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    move-object p1, v10

    goto :goto_0

    :cond_2
    return p2
.end method

.method public fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "TE;>;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;",
            ")V"
        }
    .end annotation

    .prologue
    .line 10
    :cond_0
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;->keepRunning()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 11
    :goto_0
    sget v0, Lcom/hivemq/client/internal/shaded/org/jctools/util/PortableJvmInfo;->RECOMENDED_OFFER_BATCH:I

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;I)I

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;->keepRunning()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 12
    :goto_1
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;->keepRunning()Z

    move-result v1

    if-eqz v1, :cond_0

    sget v1, Lcom/hivemq/client/internal/shaded/org/jctools/util/PortableJvmInfo;->RECOMENDED_OFFER_BATCH:I

    invoke-virtual {p0, p1, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;I)I

    move-result v1

    if-nez v1, :cond_0

    .line 13
    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;->idle(I)I

    move-result v0

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final isEmpty()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/IndexedQueueSizeUtil;->isEmpty(Lcom/hivemq/client/internal/shaded/org/jctools/queues/IndexedQueueSizeUtil$IndexedQueue;)Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method final linkOldToNew(J[Ljava/lang/Object;J[Ljava/lang/Object;JLjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[TE;J[TE;JTE;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p6, p7, p8, p9}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->soElement([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 4
    invoke-virtual {p0, p3, p6}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->soNext([Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 7
    sget-object p6, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->JUMP:Ljava/lang/Object;

    .line 9
    invoke-static {p3, p4, p5, p6}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->soElement([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 12
    const-wide/16 p3, 0x1

    .line 14
    add-long/2addr p1, p3

    .line 15
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->soProducerIndex(J)V

    .line 18
    return-void
.end method

.method protected final lvNextArrayAndUnlink([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;)[TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/LinkedArrayQueueUtil;->nextArrayOffset([Ljava/lang/Object;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->lvElement([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 8
    move-result-object v2

    .line 9
    check-cast v2, [Ljava/lang/Object;

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {p1, v0, v1, v3}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->soElement([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 15
    return-object v2
.end method

.method public offer(Ljava/lang/Object;)Z
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBuffer:[Ljava/lang/Object;

    .line 5
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->producerIndex:J

    .line 7
    iget-wide v7, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerMask:J

    .line 9
    invoke-static {v3, v4, v7, v8}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    .line 12
    move-result-wide v5

    .line 13
    iget-wide v9, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBufferLimit:J

    .line 15
    cmp-long v0, v3, v9

    .line 17
    if-gez v0, :cond_0

    .line 19
    move-object v0, p0

    .line 20
    move-object v2, p1

    .line 21
    invoke-virtual/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->writeToQueue([Ljava/lang/Object;Ljava/lang/Object;JJ)V

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    move-object v2, p1

    .line 27
    const/4 v9, 0x0

    .line 28
    move-object v0, p0

    .line 29
    move-wide v11, v7

    .line 30
    move-object v8, v2

    .line 31
    move-wide v6, v5

    .line 32
    move-wide v4, v3

    .line 33
    move-wide v2, v11

    .line 34
    invoke-virtual/range {v0 .. v9}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->offerColdPath([Ljava/lang/Object;JJJLjava/lang/Object;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)Z

    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    throw p1
.end method

.method abstract offerColdPath([Ljava/lang/Object;JJJLjava/lang/Object;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;JJJTE;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "+TE;>;)Z"
        }
    .end annotation
.end method

.method public peek()Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerBuffer:[Ljava/lang/Object;

    .line 3
    iget-wide v1, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerField;->consumerIndex:J

    .line 5
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerMask:J

    .line 7
    invoke-static {v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    .line 10
    move-result-wide v3

    .line 11
    invoke-static {v0, v3, v4}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->lvElement([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 14
    move-result-object v3

    .line 15
    sget-object v4, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->JUMP:Ljava/lang/Object;

    .line 17
    if-ne v3, v4, :cond_0

    .line 19
    invoke-direct {p0, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->newBufferPeek([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    return-object v3
.end method

.method public poll()Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerBuffer:[Ljava/lang/Object;

    .line 3
    iget-wide v1, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerField;->consumerIndex:J

    .line 5
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerMask:J

    .line 7
    invoke-static {v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    .line 10
    move-result-wide v3

    .line 11
    invoke-static {v0, v3, v4}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->lvElement([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 14
    move-result-object v5

    .line 15
    sget-object v6, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->JUMP:Ljava/lang/Object;

    .line 17
    if-ne v5, v6, :cond_0

    .line 19
    const/4 v6, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v6, 0x0

    .line 22
    :goto_0
    const/4 v7, 0x0

    .line 23
    if-eqz v5, :cond_1

    .line 25
    if-nez v6, :cond_1

    .line 27
    const-wide/16 v8, 0x1

    .line 29
    add-long/2addr v1, v8

    .line 30
    invoke-virtual {p0, v1, v2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerField;->soConsumerIndex(J)V

    .line 33
    invoke-static {v0, v3, v4, v7}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->soElement([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 36
    return-object v5

    .line 37
    :cond_1
    if-eqz v6, :cond_2

    .line 39
    invoke-direct {p0, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->newBufferPoll([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    return-object v0

    .line 44
    :cond_2
    return-object v7
.end method

.method public relaxedOffer(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->offer(Ljava/lang/Object;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public relaxedPeek()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->peek()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public relaxedPoll()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->poll()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final size()I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/IndexedQueueSizeUtil;->size(Lcom/hivemq/client/internal/shaded/org/jctools/queues/IndexedQueueSizeUtil$IndexedQueue;)I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method protected final soNext([Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;[TE;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/LinkedArrayQueueUtil;->nextArrayOffset([Ljava/lang/Object;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1, v0, v1, p2}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->soElement([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 8
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method final writeToQueue([Ljava/lang/Object;Ljava/lang/Object;JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;TE;JJ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p5, p6, p2}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->soElement([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 4
    const-wide/16 p1, 0x1

    .line 6
    add-long/2addr p3, p1

    .line 7
    invoke-virtual {p0, p3, p4}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->soProducerIndex(J)V

    .line 10
    return-void
.end method
