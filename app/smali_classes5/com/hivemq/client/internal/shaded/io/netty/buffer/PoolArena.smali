.class abstract Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;
.source "PoolArena.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$HeapArena;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final HAS_UNSAFE:Z


# instance fields
.field private final activeBytesHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

.field private final allocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

.field private allocationsNormal:J

.field private final allocationsSmall:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

.field private final chunkListMetrics:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkListMetric;",
            ">;"
        }
    .end annotation
.end field

.field private final deallocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

.field private deallocationsNormal:J

.field private deallocationsSmall:J

.field final directMemoryCacheAlignment:I

.field private final lock:Ljava/util/concurrent/locks/ReentrantLock;

.field final numSmallSubpagePools:I

.field final numThreadCaches:Ljava/util/concurrent/atomic/AtomicInteger;

.field final parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

.field private final q000:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final q025:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final q050:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final q075:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final q100:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final qInit:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 4
    move-result v0

    .line 5
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->HAS_UNSAFE:Z

    .line 7
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;IIII)V
    .locals 11

    .prologue
    .line 1
    move/from16 v0, p5

    .line 3
    invoke-direct {p0, p2, p3, p4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;-><init>(IIII)V

    .line 6
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newLongCounter()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 9
    move-result-object p2

    .line 10
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsSmall:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 12
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newLongCounter()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 15
    move-result-object p2

    .line 16
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 18
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newLongCounter()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->activeBytesHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 24
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newLongCounter()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 27
    move-result-object p2

    .line 28
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 30
    new-instance p2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 32
    invoke-direct {p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 35
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numThreadCaches:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 37
    new-instance p2, Ljava/util/concurrent/locks/ReentrantLock;

    .line 39
    invoke-direct {p2}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 42
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 44
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 46
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->directMemoryCacheAlignment:I

    .line 48
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->nSubpages:I

    .line 50
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numSmallSubpagePools:I

    .line 52
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->newSubpagePoolArray(I)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 58
    const/4 p1, 0x0

    .line 59
    :goto_0
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 61
    array-length p3, p2

    .line 62
    if-ge p1, p3, :cond_0

    .line 64
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->newSubpagePoolHead()Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 67
    move-result-object p3

    .line 68
    aput-object p3, p2, p1

    .line 70
    add-int/lit8 p1, p1, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 75
    const/16 v3, 0x64

    .line 77
    const v4, 0x7fffffff

    .line 80
    const/4 v2, 0x0

    .line 81
    move-object v1, p0

    .line 82
    move v5, p4

    .line 83
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;III)V

    .line 86
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q100:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 88
    new-instance v7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 90
    const/16 v3, 0x4b

    .line 92
    const/16 v4, 0x64

    .line 94
    move-object v2, v0

    .line 95
    move-object v0, v7

    .line 96
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;III)V

    .line 99
    move-object v0, v2

    .line 100
    iput-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q075:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 102
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 104
    const/16 v8, 0x32

    .line 106
    const/16 v9, 0x64

    .line 108
    move-object v6, p0

    .line 109
    move v10, p4

    .line 110
    invoke-direct/range {v5 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;III)V

    .line 113
    move-object p1, v7

    .line 114
    iput-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q050:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 116
    new-instance v7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 118
    const/16 v8, 0x19

    .line 120
    const/16 v9, 0x4b

    .line 122
    move-object v6, v7

    .line 123
    move-object v7, v5

    .line 124
    move-object v5, v6

    .line 125
    move-object v6, p0

    .line 126
    invoke-direct/range {v5 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;III)V

    .line 129
    move-object p2, v7

    .line 130
    iput-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q025:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 132
    new-instance v7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 134
    const/4 v8, 0x1

    .line 135
    const/16 v9, 0x32

    .line 137
    move-object v6, v7

    .line 138
    move-object v7, v5

    .line 139
    move-object v5, v6

    .line 140
    move-object v6, p0

    .line 141
    invoke-direct/range {v5 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;III)V

    .line 144
    move-object p3, v7

    .line 145
    iput-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q000:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 147
    move-object v7, v5

    .line 148
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 150
    const/high16 v8, -0x80000000

    .line 152
    const/16 v9, 0x19

    .line 154
    invoke-direct/range {v5 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;III)V

    .line 157
    move-object p4, v5

    .line 158
    move-object v5, v7

    .line 159
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->qInit:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 161
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->prevList(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 164
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->prevList(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 167
    invoke-virtual {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->prevList(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 170
    invoke-virtual {p3, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->prevList(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 173
    const/4 v1, 0x0

    .line 174
    invoke-virtual {v5, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->prevList(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 177
    invoke-virtual {p4, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->prevList(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 180
    new-instance v1, Ljava/util/ArrayList;

    .line 182
    const/4 v2, 0x6

    .line 183
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 186
    invoke-virtual {v1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 195
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 198
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 201
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 204
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 207
    move-result-object p1

    .line 208
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->chunkListMetrics:Ljava/util/List;

    .line 210
    return-void
.end method

.method static synthetic access$000()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->HAS_UNSAFE:Z

    .line 3
    return v0
.end method

.method private allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->size2SizeIdx(I)I

    move-result v0

    .line 4
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->smallMaxSizeIdx:I

    if-gt v0, v1, :cond_0

    .line 5
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->tcacheAllocateSmall(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;II)V

    return-void

    .line 6
    :cond_0
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->nSizes:I

    if-ge v0, v1, :cond_1

    .line 7
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->tcacheAllocateNormal(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;II)V

    return-void

    .line 8
    :cond_1
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->directMemoryCacheAlignment:I

    if-lez p1, :cond_2

    .line 9
    invoke-virtual {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->normalizeSize(I)I

    move-result p3

    .line 10
    :cond_2
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocateHuge(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V

    return-void
.end method

.method private allocateHuge(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->newUnpooledChunk(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->activeBytesHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->chunkSize()I

    .line 10
    move-result v2

    .line 11
    int-to-long v2, v2

    .line 12
    invoke-interface {v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->add(J)V

    .line 15
    invoke-virtual {p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->initUnpooled(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;I)V

    .line 18
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 20
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->increment()V

    .line 23
    return-void
.end method

.method private allocateNormal(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;II",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q050:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q025:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 11
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q000:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 19
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->qInit:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 27
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 33
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q075:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 35
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->pageSize:I

    .line 44
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->nPSizes:I

    .line 46
    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->pageShifts:I

    .line 48
    iget v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SizeClasses;->chunkSize:I

    .line 50
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->newChunk(IIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)Z

    .line 57
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->qInit:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 59
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->add(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;)V

    .line 62
    :cond_1
    :goto_0
    return-void
.end method

.method private static appendPoolSubPages(Ljava/lang/StringBuilder;[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/StringBuilder;",
            "[",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_3

    .line 5
    aget-object v1, p1, v0

    .line 7
    iget-object v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->next:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 9
    if-eq v2, v1, :cond_2

    .line 11
    if-nez v2, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 16
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    const-string v2, ": "

    .line 24
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    iget-object v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->next:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 29
    :cond_1
    if-eqz v2, :cond_2

    .line 31
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    iget-object v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->next:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 36
    if-ne v2, v1, :cond_1

    .line 38
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    return-void
.end method

.method private varargs destroyPoolChunkLists([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    aget-object v2, p1, v1

    .line 7
    invoke-virtual {v2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->destroy(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;)V

    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method private static destroyPoolSubPages([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    aget-object v2, p0, v1

    .line 7
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->destroy()V

    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method private incSmallAllocation()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsSmall:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->increment()V

    .line 6
    return-void
.end method

.method private newSubpagePoolArray(I)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)[",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-array p1, p1, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 3
    return-object p1
.end method

.method private newSubpagePoolHead()Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;-><init>()V

    .line 6
    iput-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->prev:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 8
    iput-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->next:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 10
    return-object v0
.end method

.method private static sizeClass(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->isSubpage(J)Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->Small:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->Normal:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 12
    return-object p0
.end method

.method private static subPageMetricList([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage<",
            "*>;)",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpageMetric;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 10
    aget-object v3, p0, v2

    .line 12
    iget-object v4, v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->next:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 14
    if-ne v4, v3, :cond_0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    iget-object v4, v4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->next:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 22
    if-ne v4, v3, :cond_0

    .line 24
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-object v0
.end method

.method private tcacheAllocateNormal(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p0, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->allocateNormal(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;II)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 11
    :try_start_0
    invoke-direct {p0, p2, p3, p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocateNormal(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V

    .line 14
    iget-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsNormal:J

    .line 16
    const-wide/16 p3, 0x1

    .line 18
    add-long/2addr p1, p3

    .line 19
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsNormal:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 29
    throw p1
.end method

.method private tcacheAllocateSmall(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;II)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p0, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->allocateSmall(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;II)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->findSubpagePoolHead(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->lock()V

    .line 15
    :try_start_0
    iget-object v0, v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->next:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 17
    if-ne v0, v1, :cond_1

    .line 19
    const/4 v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-nez v2, :cond_2

    .line 24
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->allocate()J

    .line 27
    move-result-wide v6

    .line 28
    iget-object v3, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 30
    const/4 v5, 0x0

    .line 31
    move-object v9, p1

    .line 32
    move-object v4, p2

    .line 33
    move v8, p3

    .line 34
    invoke-virtual/range {v3 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->initBufWithSubpage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;Ljava/nio/ByteBuffer;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    goto :goto_1

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    move-object p1, v0

    .line 40
    goto :goto_3

    .line 41
    :cond_2
    move-object v9, p1

    .line 42
    move-object v4, p2

    .line 43
    move v8, p3

    .line 44
    :goto_1
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->unlock()V

    .line 47
    if-eqz v2, :cond_3

    .line 49
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 52
    :try_start_1
    invoke-direct {p0, v4, v8, p4, v9}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocateNormal(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;IILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 55
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 58
    goto :goto_2

    .line 59
    :catchall_1
    move-exception v0

    .line 60
    move-object p1, v0

    .line 61
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 64
    throw p1

    .line 65
    :cond_3
    :goto_2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->incSmallAllocation()V

    .line 68
    return-void

    .line 69
    :goto_3
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;->unlock()V

    .line 72
    throw p1
.end method


# virtual methods
.method allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            "II)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->newByteBuf(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;

    move-result-object p3

    .line 2
    invoke-direct {p0, p1, p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V

    return-object p3
.end method

.method public chunkLists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkListMetric;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->chunkListMetrics:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method protected abstract destroyChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method protected final finalize()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->finalize()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->destroyPoolSubPages([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;)V

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->qInit:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 11
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q000:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 13
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q025:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 15
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q050:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 17
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q075:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 19
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q100:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 21
    filled-new-array/range {v1 .. v6}, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->destroyPoolChunkLists([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 32
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->destroyPoolSubPages([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;)V

    .line 35
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->qInit:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 37
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q000:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 39
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q025:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 41
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q050:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 43
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q075:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 45
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q100:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 47
    filled-new-array/range {v2 .. v7}, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 50
    move-result-object v1

    .line 51
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->destroyPoolChunkLists([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;)V

    .line 54
    throw v0
.end method

.method findSubpagePoolHead(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 3
    aget-object p1, v0, p1

    .line 5
    return-object p1
.end method

.method free(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;",
            "Ljava/nio/ByteBuffer;",
            "JI",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->decrementPinnedMemory(I)V

    .line 4
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->unpooled:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->chunkSize()I

    .line 11
    move-result p2

    .line 12
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->destroyChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;)V

    .line 15
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->activeBytesHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 17
    neg-int p2, p2

    .line 18
    int-to-long p2, p2

    .line 19
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->add(J)V

    .line 22
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 24
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->increment()V

    .line 27
    return-void

    .line 28
    :cond_0
    invoke-static {p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->sizeClass(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 31
    move-result-object v5

    .line 32
    if-eqz p6, :cond_2

    .line 34
    move-object v1, p0

    .line 35
    move-object v2, p1

    .line 36
    move-object v3, p2

    .line 37
    move v6, p5

    .line 38
    move-object v0, p6

    .line 39
    move-object v7, v5

    .line 40
    move-wide v4, p3

    .line 41
    invoke-virtual/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->add(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;)Z

    .line 44
    move-result p1

    .line 45
    move-object v1, v2

    .line 46
    if-eqz p1, :cond_1

    .line 48
    return-void

    .line 49
    :cond_1
    move v8, v6

    .line 50
    move-object v6, v3

    .line 51
    move-wide v2, v4

    .line 52
    move v4, v8

    .line 53
    move-object v5, v7

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    move-object v1, p1

    .line 56
    move-object v6, p2

    .line 57
    move-wide v2, p3

    .line 58
    move v4, p5

    .line 59
    :goto_0
    const/4 v7, 0x0

    .line 60
    move-object v0, p0

    .line 61
    invoke-virtual/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->freeChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;Ljava/nio/ByteBuffer;Z)V

    .line 64
    return-void
.end method

.method freeChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;Ljava/nio/ByteBuffer;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;JI",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;",
            "Ljava/nio/ByteBuffer;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    if-nez p7, :cond_0

    .line 6
    :try_start_0
    sget-object p7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$1;->$SwitchMap$io$netty$buffer$PoolArena$SizeClass:[I

    .line 8
    invoke-virtual {p5}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p5

    .line 12
    aget p5, p7, p5

    .line 14
    const/4 p7, 0x1

    .line 15
    const-wide/16 v0, 0x1

    .line 17
    if-eq p5, p7, :cond_2

    .line 19
    const/4 p7, 0x2

    .line 20
    if-ne p5, p7, :cond_1

    .line 22
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsSmall:J

    .line 24
    add-long/2addr v2, v0

    .line 25
    iput-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsSmall:J

    .line 27
    :cond_0
    :goto_0
    move-object p7, p6

    .line 28
    move p6, p4

    .line 29
    move-wide p4, p2

    .line 30
    goto :goto_1

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    move-object p1, v0

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    new-instance p1, Ljava/lang/Error;

    .line 36
    invoke-direct {p1}, Ljava/lang/Error;-><init>()V

    .line 39
    throw p1

    .line 40
    :cond_2
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsNormal:J

    .line 42
    add-long/2addr v2, v0

    .line 43
    iput-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsNormal:J

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iget-object p2, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 48
    move-object p3, p1

    .line 49
    invoke-virtual/range {p2 .. p7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;->free(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;JILjava/nio/ByteBuffer;)Z

    .line 52
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 56
    if-nez p1, :cond_3

    .line 58
    invoke-virtual {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->destroyChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;)V

    .line 61
    :cond_3
    return-void

    .line 62
    :goto_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 65
    throw p1
.end method

.method abstract isDirect()Z
.end method

.method lock()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 6
    return-void
.end method

.method protected abstract memoryCopy(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;I)V"
        }
    .end annotation
.end method

.method protected abstract newByteBuf(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;"
        }
    .end annotation
.end method

.method protected abstract newChunk(IIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;"
        }
    .end annotation
.end method

.method protected abstract newUnpooledChunk(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;"
        }
    .end annotation
.end method

.method public numActiveAllocations()J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsSmall:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 9
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 12
    move-result-wide v2

    .line 13
    add-long/2addr v2, v0

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 16
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 19
    move-result-wide v0

    .line 20
    sub-long/2addr v2, v0

    .line 21
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 24
    :try_start_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsNormal:J

    .line 26
    iget-wide v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsSmall:J

    .line 28
    iget-wide v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsNormal:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    add-long/2addr v4, v6

    .line 31
    sub-long/2addr v0, v4

    .line 32
    add-long/2addr v0, v2

    .line 33
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 36
    const-wide/16 v2, 0x0

    .line 38
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 41
    move-result-wide v0

    .line 42
    return-wide v0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 47
    throw v0
.end method

.method public numActiveBytes()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->activeBytesHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    :try_start_0
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->chunkListMetrics:Ljava/util/List;

    .line 13
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_1

    .line 19
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->chunkListMetrics:Ljava/util/List;

    .line 21
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkListMetric;

    .line 27
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object v3

    .line 31
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 37
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkMetric;

    .line 43
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkMetric;->chunkSize()I

    .line 46
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    int-to-long v4, v4

    .line 48
    add-long/2addr v0, v4

    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto :goto_2

    .line 52
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 58
    const-wide/16 v2, 0x0

    .line 60
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 63
    move-result-wide v0

    .line 64
    return-wide v0

    .line 65
    :goto_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 68
    throw v0
.end method

.method public numActiveHugeAllocations()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numHugeAllocations()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numHugeDeallocations()J

    .line 8
    move-result-wide v2

    .line 9
    sub-long/2addr v0, v2

    .line 10
    const-wide/16 v2, 0x0

    .line 12
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 15
    move-result-wide v0

    .line 16
    return-wide v0
.end method

.method public numActiveNormalAllocations()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    :try_start_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsNormal:J

    .line 6
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsNormal:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    sub-long/2addr v0, v2

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 12
    const-wide/16 v2, 0x0

    .line 14
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 17
    move-result-wide v0

    .line 18
    return-wide v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 23
    throw v0
.end method

.method public numActiveSmallAllocations()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numSmallAllocations()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numSmallDeallocations()J

    .line 8
    move-result-wide v2

    .line 9
    sub-long/2addr v0, v2

    .line 10
    const-wide/16 v2, 0x0

    .line 12
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 15
    move-result-wide v0

    .line 16
    return-wide v0
.end method

.method public numActiveTinyAllocations()J
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    return-wide v0
.end method

.method public numAllocations()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    :try_start_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsNormal:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 9
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsSmall:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 11
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 14
    move-result-wide v2

    .line 15
    add-long/2addr v2, v0

    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 18
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 21
    move-result-wide v0

    .line 22
    add-long/2addr v0, v2

    .line 23
    return-wide v0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 28
    throw v0
.end method

.method public numChunkLists()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->chunkListMetrics:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public numDeallocations()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    :try_start_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsSmall:J

    .line 6
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsNormal:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    add-long/2addr v0, v2

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 12
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 14
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 17
    move-result-wide v2

    .line 18
    add-long/2addr v2, v0

    .line 19
    return-wide v2

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 24
    throw v0
.end method

.method public numHugeAllocations()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public numHugeDeallocations()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public numNormalAllocations()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    :try_start_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsNormal:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 9
    return-wide v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 14
    throw v0
.end method

.method public numNormalDeallocations()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    :try_start_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsNormal:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 9
    return-wide v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 14
    throw v0
.end method

.method public numPinnedBytes()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->activeBytesHuge:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    :try_start_0
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->chunkListMetrics:Ljava/util/List;

    .line 13
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_1

    .line 19
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->chunkListMetrics:Ljava/util/List;

    .line 21
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkListMetric;

    .line 27
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object v3

    .line 31
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 37
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkMetric;

    .line 43
    check-cast v4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 45
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->pinnedBytes()I

    .line 48
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    int-to-long v4, v4

    .line 50
    add-long/2addr v0, v4

    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto :goto_2

    .line 54
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 60
    const-wide/16 v2, 0x0

    .line 62
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 65
    move-result-wide v0

    .line 66
    return-wide v0

    .line 67
    :goto_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 70
    throw v0
.end method

.method public numSmallAllocations()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocationsSmall:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/LongCounter;->value()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public numSmallDeallocations()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    :try_start_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->deallocationsSmall:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 9
    return-wide v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 14
    throw v0
.end method

.method public numSmallSubpages()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public numThreadCaches()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numThreadCaches:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public numTinyAllocations()J
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    return-wide v0
.end method

.method public numTinyDeallocations()J
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    return-wide v0
.end method

.method public numTinySubpages()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method reallocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    iget v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->length:I

    .line 4
    if-ne v0, p2, :cond_0

    .line 6
    monitor-exit p1

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    move-object p2, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 13
    iget-object v3, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->tmpNioBuf:Ljava/nio/ByteBuffer;

    .line 15
    iget-wide v4, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->handle:J

    .line 17
    iget-object v1, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 19
    iget v6, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->offset:I

    .line 21
    move v7, v6

    .line 22
    iget v6, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->maxLength:I

    .line 24
    move v8, v7

    .line 25
    iget-object v7, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 27
    iget-object v9, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 29
    invoke-virtual {v9}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache()Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 32
    move-result-object v9

    .line 33
    invoke-direct {p0, v9, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V

    .line 36
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    if-le p2, v0, :cond_1

    .line 39
    move p2, v0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->trimIndicesToCapacity(I)V

    .line 44
    :goto_0
    invoke-virtual {p0, v1, v8, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->memoryCopy(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V

    .line 47
    move-object v1, p0

    .line 48
    invoke-virtual/range {v1 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->free(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V

    .line 51
    return-void

    .line 52
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw p2
.end method

.method public smallSubpages()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpageMetric;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->subPageMetricList([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public tinySubpages()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpageMetric;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock()V

    .line 4
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    const-string v1, "Chunk(s) at 0~25%:"

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->qInit:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string v2, "Chunk(s) at 0~50%:"

    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q000:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    const-string v2, "Chunk(s) at 25~75%:"

    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q025:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    const-string v2, "Chunk(s) at 50~100%:"

    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q050:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 69
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    const-string v2, "Chunk(s) at 75~100%:"

    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q075:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 85
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    const-string v2, "Chunk(s) at 100%:"

    .line 93
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->q100:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunkList;

    .line 101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    const-string v2, "small subpages:"

    .line 109
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->smallSubpagePools:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;

    .line 114
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->appendPoolSubPages(Ljava/lang/StringBuilder;[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolSubpage;)V

    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 127
    return-object v0

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->unlock()V

    .line 132
    throw v0
.end method

.method unlock()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 6
    return-void
.end method
