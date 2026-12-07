.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;
.super Ljava/lang/Object;
.source "UnpooledByteBufAllocator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocatorMetric;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "UnpooledByteBufAllocatorMetric"
.end annotation


# instance fields
.field final directCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

.field final heapCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newLongCounter()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->directCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newLongCounter()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->heapCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$1;)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;-><init>()V

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "(usedHeapMemory: "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->usedHeapMemory()J

    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, "; usedDirectMemory: "

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->usedDirectMemory()J

    .line 33
    move-result-wide v1

    .line 34
    const/16 v3, 0x29

    .line 36
    invoke-static {v0, v1, v2, v3}, Landroidx/activity/l;->a(Ljava/lang/StringBuilder;JC)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public usedDirectMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->directCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public usedHeapMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric;->heapCounter:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
