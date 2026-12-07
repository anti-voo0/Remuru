.class public final Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;
.source "UnpooledByteBufAllocator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocatorMetricProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledDirectByteBuf;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeDirectByteBuf;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledHeapByteBuf;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeHeapByteBuf;
    }
.end annotation


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;


# instance fields
.field private final disableLeakDetector:Z

.field private final metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

.field private final noCleaner:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->directBufferPreferred()Z

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;-><init>(Z)V

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;

    .line 12
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;-><init>(ZZ)V

    return-void
.end method

.method public constructor <init>(ZZ)V
    .locals 1

    .prologue
    .line 2
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->useDirectBufferNoCleaner()Z

    move-result v0

    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;-><init>(ZZZ)V

    return-void
.end method

.method public constructor <init>(ZZZ)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;-><init>(Z)V

    .line 4
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$1;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

    .line 5
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->disableLeakDetector:Z

    if-eqz p3, :cond_0

    .line 6
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasDirectBufferNoCleanerConstructor()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->noCleaner:Z

    return-void
.end method


# virtual methods
.method public compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;ZI)V

    .line 7
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->disableLeakDetector:Z

    .line 9
    if-eqz p1, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public compositeHeapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;ZI)V

    .line 7
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->disableLeakDetector:Z

    .line 9
    if-eqz p1, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method decrementDirect(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->directCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 5
    neg-int p1, p1

    .line 6
    int-to-long v1, p1

    .line 7
    invoke-interface {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->add(J)V

    .line 10
    return-void
.end method

.method decrementHeap(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->heapCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 5
    neg-int p1, p1

    .line 6
    int-to-long v1, p1

    .line 7
    invoke-interface {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->add(J)V

    .line 10
    return-void
.end method

.method incrementDirect(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->directCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 5
    int-to-long v1, p1

    .line 6
    invoke-interface {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->add(J)V

    .line 9
    return-void
.end method

.method incrementHeap(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->heapCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 5
    int-to-long v1, p1

    .line 6
    invoke-interface {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->add(J)V

    .line 9
    return-void
.end method

.method public isDirectBufferPooled()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public metric()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocatorMetric;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;

    .line 3
    return-object v0
.end method

.method protected newDirectBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->noCleaner:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;II)V

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeDirectByteBuf;

    .line 19
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeDirectByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;II)V

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledDirectByteBuf;

    .line 25
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledDirectByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;II)V

    .line 28
    :goto_0
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->disableLeakDetector:Z

    .line 30
    if-eqz p1, :cond_2

    .line 32
    return-object v0

    .line 33
    :cond_2
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method protected newHeapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeHeapByteBuf;

    .line 9
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeHeapByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;II)V

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledHeapByteBuf;

    .line 15
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$InstrumentedUnpooledHeapByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;II)V

    .line 18
    return-object v0
.end method
