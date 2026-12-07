.class final Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc;
.super Ljava/lang/Object;
.source "PlatformDependent.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Mpsc"
.end annotation


# static fields
.field private static final USE_MPSC_CHUNKED_ARRAY_QUEUE:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc$1;

    .line 9
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc$1;-><init>()V

    .line 12
    invoke-static {v0}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedAction;)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-nez v0, :cond_1

    .line 20
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->access$200()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 23
    move-result-object v0

    .line 24
    const-string v1, "com.hivemq.client.internal.shaded.org.jctools-core.MpscChunkedArrayQueue: unavailable"

    .line 26
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V

    .line 29
    const/4 v0, 0x0

    .line 30
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc;->USE_MPSC_CHUNKED_ARRAY_QUEUE:Z

    .line 32
    return-void

    .line 33
    :cond_1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->access$200()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 36
    move-result-object v0

    .line 37
    const-string v1, "com.hivemq.client.internal.shaded.org.jctools-core.MpscChunkedArrayQueue: available"

    .line 39
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V

    .line 42
    const/4 v0, 0x1

    .line 43
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc;->USE_MPSC_CHUNKED_ARRAY_QUEUE:Z

    .line 45
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static newChunkedMpscQueue(II)Ljava/util/Queue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II)",
            "Ljava/util/Queue<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc;->USE_MPSC_CHUNKED_ARRAY_QUEUE:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MpscChunkedArrayQueue;

    .line 7
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MpscChunkedArrayQueue;-><init>(II)V

    .line 10
    return-object v0

    .line 11
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscChunkedAtomicArrayQueue;

    .line 13
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscChunkedAtomicArrayQueue;-><init>(II)V

    .line 16
    return-object v0
.end method

.method static newMpscQueue()Ljava/util/Queue;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Ljava/util/Queue<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 3
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc;->USE_MPSC_CHUNKED_ARRAY_QUEUE:Z

    const/16 v1, 0x400

    if-eqz v0, :cond_0

    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MpscUnboundedArrayQueue;

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MpscUnboundedArrayQueue;-><init>(I)V

    return-object v0

    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscUnboundedAtomicArrayQueue;

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscUnboundedAtomicArrayQueue;-><init>(I)V

    return-object v0
.end method

.method static newMpscQueue(I)Ljava/util/Queue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)",
            "Ljava/util/Queue<",
            "TT;>;"
        }
    .end annotation

    .prologue
    const/high16 v0, 0x40000000    # 2.0f

    .line 1
    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    move-result p0

    const/16 v0, 0x800

    invoke-static {p0, v0}, Ljava/lang/Math;->max(II)I

    move-result p0

    const/16 v0, 0x400

    .line 2
    invoke-static {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent$Mpsc;->newChunkedMpscQueue(II)Ljava/util/Queue;

    move-result-object p0

    return-object p0
.end method
