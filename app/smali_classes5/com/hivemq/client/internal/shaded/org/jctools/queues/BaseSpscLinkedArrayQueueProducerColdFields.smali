.class abstract Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerColdFields;
.super Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;
.source "BaseSpscLinkedArrayQueue.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields<",
        "TE;>;"
    }
.end annotation


# instance fields
.field protected producerBuffer:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TE;"
        }
    .end annotation
.end field

.field protected producerBufferLimit:J

.field protected producerMask:J


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueProducerFields;-><init>()V

    .line 4
    return-void
.end method
