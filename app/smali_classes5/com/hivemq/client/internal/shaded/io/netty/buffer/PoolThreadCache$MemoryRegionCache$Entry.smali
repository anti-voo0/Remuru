.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;
.super Ljava/lang/Object;
.source "PoolThreadCache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Entry"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;"
        }
    .end annotation
.end field

.field handle:J

.field nioBuffer:Ljava/nio/ByteBuffer;

.field normCapacity:I

.field final recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide/16 v0, -0x1

    .line 6
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->handle:J

    .line 8
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 10
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 12
    return-void
.end method


# virtual methods
.method recycle()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 4
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->nioBuffer:Ljava/nio/ByteBuffer;

    .line 6
    const-wide/16 v0, -0x1

    .line 8
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->handle:J

    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 12
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;->recycle(Ljava/lang/Object;)V

    .line 15
    return-void
.end method

.method unguardedRecycle()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 4
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->nioBuffer:Ljava/nio/ByteBuffer;

    .line 6
    const-wide/16 v0, -0x1

    .line 8
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->handle:J

    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache$Entry;->recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 12
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;->unguardedRecycle(Ljava/lang/Object;)V

    .line 15
    return-void
.end method
