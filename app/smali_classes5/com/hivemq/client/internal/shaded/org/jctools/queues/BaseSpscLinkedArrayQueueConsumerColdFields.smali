.class abstract Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueueConsumerColdFields;
.super Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueuePrePad;
.source "BaseSpscLinkedArrayQueue.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueuePrePad<",
        "TE;>;"
    }
.end annotation


# instance fields
.field protected consumerBuffer:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TE;"
        }
    .end annotation
.end field

.field protected consumerMask:J


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/org/jctools/queues/BaseSpscLinkedArrayQueuePrePad;-><init>()V

    .line 4
    return-void
.end method
