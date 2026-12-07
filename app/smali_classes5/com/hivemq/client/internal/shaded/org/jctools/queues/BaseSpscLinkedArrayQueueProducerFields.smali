.class abstract Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;
.super Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueL2Pad;
.source "BaseSpscLinkedArrayQueue.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueL2Pad<",
        "TE;>;"
    }
.end annotation


# static fields
.field private static final P_INDEX_OFFSET:J


# instance fields
.field protected producerIndex:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;

    .line 3
    const-string v1, "producerIndex"

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeAccess;->fieldOffset(Ljava/lang/Class;Ljava/lang/String;)J

    .line 8
    move-result-wide v0

    .line 9
    sput-wide v0, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->P_INDEX_OFFSET:J

    .line 11
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueL2Pad;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final lvProducerIndex()J
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeAccess;->UNSAFE:Lsun/misc/Unsafe;

    .line 3
    sget-wide v1, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->P_INDEX_OFFSET:J

    .line 5
    invoke-virtual {v0, p0, v1, v2}, Lsun/misc/Unsafe;->getLongVolatile(Ljava/lang/Object;J)J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method final soProducerIndex(J)V
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/org/jctools/util/UnsafeAccess;->UNSAFE:Lsun/misc/Unsafe;

    .line 3
    sget-wide v2, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;->P_INDEX_OFFSET:J

    .line 5
    move-object v1, p0

    .line 6
    move-wide v4, p1

    .line 7
    invoke-virtual/range {v0 .. v5}, Lsun/misc/Unsafe;->putOrderedLong(Ljava/lang/Object;JJ)V

    .line 10
    return-void
.end method
