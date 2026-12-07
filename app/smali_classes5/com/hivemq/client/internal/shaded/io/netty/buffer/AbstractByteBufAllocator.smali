.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;
.super Ljava/lang/Object;
.source "AbstractByteBufAllocator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;


# static fields
.field static final CALCULATE_THRESHOLD:I = 0x400000

.field static final DEFAULT_INITIAL_CAPACITY:I = 0x100

.field static final DEFAULT_MAX_CAPACITY:I = 0x7fffffff

.field static final DEFAULT_MAX_COMPONENTS:I = 0x10


# instance fields
.field private final directByDefault:Z

.field private final emptyBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "toLeakAwareBuffer"

    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;

    .line 9
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->addExclusions(Ljava/lang/Class;[Ljava/lang/String;)V

    .line 12
    return-void
.end method

.method protected constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;-><init>(Z)V

    return-void
.end method

.method protected constructor <init>(Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directByDefault:Z

    .line 4
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/EmptyByteBuf;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/EmptyByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->emptyBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-void
.end method

.method protected static toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator$1;->$SwitchMap$io$netty$util$ResourceLeakDetector$Level:[I

    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->getLevel()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->leakDetector:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->track(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;

    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-object v1

    .line 4
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->leakDetector:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->track(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-object v1

    :cond_2
    :goto_0
    return-object p0
.end method

.method protected static toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 2

    .prologue
    .line 6
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator$1;->$SwitchMap$io$netty$util$ResourceLeakDetector$Level:[I

    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->getLevel()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 7
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->leakDetector:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->track(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 8
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;

    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-object v1

    .line 9
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->leakDetector:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->track(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 10
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;

    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-object v1

    :cond_2
    :goto_0
    return-object p0
.end method

.method private static validate(II)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "initialCapacity"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 6
    if-gt p0, p1, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 11
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object p1

    .line 19
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 22
    move-result-object p0

    .line 23
    const-string p1, "initialCapacity: %d (expected: not greater than maxCapacity(%d)"

    .line 25
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0
.end method


# virtual methods
.method public buffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directByDefault:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 4
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directByDefault:Z

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public buffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directByDefault:Z

    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public calculateNewCapacity(II)I
    .locals 2

    .prologue
    .line 1
    const-string v0, "minNewCapacity"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 6
    if-gt p1, p2, :cond_3

    .line 8
    const/high16 v0, 0x400000

    .line 10
    if-ne p1, v0, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    if-le p1, v0, :cond_2

    .line 15
    div-int/2addr p1, v0

    .line 16
    mul-int/2addr p1, v0

    .line 17
    sub-int v1, p2, v0

    .line 19
    if-le p1, v1, :cond_1

    .line 21
    return p2

    .line 22
    :cond_1
    add-int/2addr p1, v0

    .line 23
    return p1

    .line 24
    :cond_2
    const/16 v0, 0x40

    .line 26
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 29
    move-result p1

    .line 30
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/MathUtil;->findNextPositivePowerOfTwo(I)I

    .line 33
    move-result p1

    .line 34
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object p2

    .line 49
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    const-string p2, "minNewCapacity: %d (expected: not greater than maxCapacity(%d)"

    .line 55
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    move-result-object p1

    .line 59
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    throw v0
.end method

.method public compositeBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directByDefault:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->compositeDirectBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->compositeHeapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public compositeBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 4
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directByDefault:Z

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->compositeHeapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public compositeDirectBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    const/16 v0, 0x10

    .line 1
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;ZI)V

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public compositeHeapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    const/16 v0, 0x10

    .line 1
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->compositeHeapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public compositeHeapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;ZI)V

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public directBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    const/16 v0, 0x100

    const v1, 0x7fffffff

    .line 1
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    const v0, 0x7fffffff

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    if-nez p1, :cond_0

    if-nez p2, :cond_0

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->emptyBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p1

    .line 4
    :cond_0
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->validate(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->newDirectBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public heapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    const/16 v0, 0x100

    const v1, 0x7fffffff

    .line 1
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    const v0, 0x7fffffff

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    if-nez p1, :cond_0

    if-nez p2, :cond_0

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->emptyBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p1

    .line 4
    :cond_0
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->validate(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->newHeapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public ioBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    move-result v0

    const/16 v1, 0x100

    if-nez v0, :cond_1

    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->isDirectBufferPooled()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0

    .line 3
    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public ioBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->isDirectBufferPooled()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1

    .line 6
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public ioBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->isDirectBufferPooled()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1

    .line 9
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method protected abstract newDirectBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method protected abstract newHeapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public toString()Ljava/lang/String;
    .locals 3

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
    const-string v1, "(directByDefault: "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->directByDefault:Z

    .line 20
    const/16 v2, 0x29

    .line 22
    invoke-static {v0, v1, v2}, Landroidx/camera/core/impl/r3;->a(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method
