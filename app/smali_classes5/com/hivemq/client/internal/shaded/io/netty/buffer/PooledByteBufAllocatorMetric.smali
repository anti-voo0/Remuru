.class public final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;
.super Ljava/lang/Object;
.source "PooledByteBufAllocatorMetric.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocatorMetric;


# instance fields
.field private final allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 6
    return-void
.end method


# virtual methods
.method public chunkSize()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->chunkSize()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public directArenas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public heapArenas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public normalCacheSize()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->normalCacheSize()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public numDirectArenas()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->numDirectArenas()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public numHeapArenas()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->numHeapArenas()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public numThreadLocalCaches()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->numThreadLocalCaches()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public smallCacheSize()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->smallCacheSize()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public tinyCacheSize()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->tinyCacheSize()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x100

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, "(usedHeapMemory: "

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->usedHeapMemory()J

    .line 23
    move-result-wide v1

    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, "; usedDirectMemory: "

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->usedDirectMemory()J

    .line 35
    move-result-wide v1

    .line 36
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 39
    const-string v1, "; numHeapArenas: "

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->numHeapArenas()I

    .line 47
    move-result v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    const-string v1, "; numDirectArenas: "

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->numDirectArenas()I

    .line 59
    move-result v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, "; smallCacheSize: "

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->smallCacheSize()I

    .line 71
    move-result v1

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    const-string v1, "; normalCacheSize: "

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->normalCacheSize()I

    .line 83
    move-result v1

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 87
    const-string v1, "; numThreadLocalCaches: "

    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->numThreadLocalCaches()I

    .line 95
    move-result v1

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    const-string v1, "; chunkSize: "

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->chunkSize()I

    .line 107
    move-result v1

    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    const/16 v1, 0x29

    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    move-result-object v0

    .line 120
    return-object v0
.end method

.method public usedDirectMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->usedDirectMemory()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public usedHeapMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->usedHeapMemory()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
