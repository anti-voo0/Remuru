.class public Lcom/hivemq/client/internal/shaded/org/jctools/queues/SpscUnboundedArrayQueue;
.super Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;
.source "SpscUnboundedArrayQueue.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue<",
        "TE;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(I)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;-><init>()V

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/org/jctools/util/Pow2;->roundToPowerOfTwo(I)I

    .line 7
    move-result p1

    .line 8
    const/16 v0, 0x10

    .line 10
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 13
    move-result p1

    .line 14
    add-int/lit8 v0, p1, -0x1

    .line 16
    int-to-long v0, v0

    .line 17
    add-int/lit8 p1, p1, 0x1

    .line 19
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->allocate(I)[Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBuffer:[Ljava/lang/Object;

    .line 25
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerMask:J

    .line 27
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerBuffer:[Ljava/lang/Object;

    .line 29
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;->consumerMask:J

    .line 31
    const-wide/16 v2, 0x1

    .line 33
    sub-long/2addr v0, v2

    .line 34
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBufferLimit:J

    .line 36
    return-void
.end method


# virtual methods
.method public capacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public bridge synthetic currentConsumerIndex()J
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->currentConsumerIndex()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public bridge synthetic currentProducerIndex()J
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->currentProducerIndex()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public bridge synthetic drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;I)I
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V
    .locals 0

    .prologue
    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->drain(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V

    return-void
.end method

.method public bridge synthetic fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;I)I
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V
    .locals 0

    .prologue
    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->fill(Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V

    return-void
.end method

.method public bridge synthetic offer(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->offer(Ljava/lang/Object;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method final offerColdPath([Ljava/lang/Object;JJJLjava/lang/Object;Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;JJJTE;",
            "Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "+TE;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x1

    .line 3
    add-long v2, p2, v0

    .line 5
    const-wide/16 v4, 0x4

    .line 7
    div-long/2addr v2, v4

    .line 8
    add-long/2addr v2, p4

    .line 9
    invoke-static {v2, v3, p2, p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    .line 12
    move-result-wide v4

    .line 13
    invoke-static {p1, v4, v5}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->lvElement([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    if-nez v4, :cond_1

    .line 19
    sub-long/2addr v2, v0

    .line 20
    iput-wide v2, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBufferLimit:J

    .line 22
    if-nez p8, :cond_0

    .line 24
    invoke-interface/range {p9 .. p9}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;->get()Ljava/lang/Object;

    .line 27
    move-result-object p2

    .line 28
    move-object v2, p2

    .line 29
    :goto_0
    move-object v0, p0

    .line 30
    move-object v1, p1

    .line 31
    move-wide v3, p4

    .line 32
    move-wide/from16 v5, p6

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    move-object/from16 v2, p8

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    invoke-virtual/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->writeToQueue([Ljava/lang/Object;Ljava/lang/Object;JJ)V

    .line 41
    goto :goto_5

    .line 42
    :cond_1
    add-long v4, p4, v0

    .line 44
    invoke-static {v4, v5, p2, p3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->calcElementOffset(JJ)J

    .line 47
    move-result-wide v4

    .line 48
    invoke-static {p1, v4, v5}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeRefArrayAccess;->lvElement([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    if-nez v2, :cond_3

    .line 54
    if-nez p8, :cond_2

    .line 56
    invoke-interface/range {p9 .. p9}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;->get()Ljava/lang/Object;

    .line 59
    move-result-object p2

    .line 60
    move-object v2, p2

    .line 61
    :goto_2
    move-object v0, p0

    .line 62
    move-object v1, p1

    .line 63
    move-wide v3, p4

    .line 64
    move-wide/from16 v5, p6

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    move-object/from16 v2, p8

    .line 69
    goto :goto_2

    .line 70
    :goto_3
    invoke-virtual/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->writeToQueue([Ljava/lang/Object;Ljava/lang/Object;JJ)V

    .line 73
    goto :goto_5

    .line 74
    :cond_3
    const-wide/16 v3, 0x2

    .line 76
    add-long/2addr v3, p2

    .line 77
    long-to-int v3, v3

    .line 78
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/CircularArrayOffsetCalculator;->allocate(I)[Ljava/lang/Object;

    .line 81
    move-result-object v6

    .line 82
    iput-object v6, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBuffer:[Ljava/lang/Object;

    .line 84
    add-long/2addr p2, p4

    .line 85
    sub-long/2addr p2, v0

    .line 86
    iput-wide p2, p0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;->producerBufferLimit:J

    .line 88
    if-nez p8, :cond_4

    .line 90
    invoke-interface/range {p9 .. p9}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;->get()Ljava/lang/Object;

    .line 93
    move-result-object p2

    .line 94
    move-object v9, p2

    .line 95
    goto :goto_4

    .line 96
    :cond_4
    move-object/from16 v9, p8

    .line 98
    :goto_4
    move-wide/from16 v7, p6

    .line 100
    move-object v0, p0

    .line 101
    move-object v3, p1

    .line 102
    move-wide v1, p4

    .line 103
    move-wide/from16 v4, p6

    .line 105
    invoke-virtual/range {v0 .. v9}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->linkOldToNew(J[Ljava/lang/Object;J[Ljava/lang/Object;JLjava/lang/Object;)V

    .line 108
    :goto_5
    const/4 p1, 0x1

    .line 109
    return p1
.end method

.method public bridge synthetic peek()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->peek()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic poll()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->poll()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic relaxedOffer(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->relaxedOffer(Ljava/lang/Object;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic relaxedPeek()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->relaxedPeek()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic relaxedPoll()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->relaxedPoll()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueue;->toString()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
