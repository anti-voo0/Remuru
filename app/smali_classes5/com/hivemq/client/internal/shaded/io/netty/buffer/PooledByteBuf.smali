.class abstract Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;
.source "PooledByteBuf.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

.field cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

.field protected chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;"
        }
    .end annotation
.end field

.field protected handle:J

.field protected length:I

.field maxLength:I

.field protected memory:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field protected offset:I

.field private final recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field tmpNioBuf:Ljava/nio/ByteBuffer;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;-><init>(I)V

    .line 4
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 6
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 8
    return-void
.end method

.method private init0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JIIILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;",
            "Ljava/nio/ByteBuffer;",
            "JIII",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->incrementPinnedMemory(I)V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 6
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->memory:Ljava/lang/Object;

    .line 8
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 10
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->tmpNioBuf:Ljava/nio/ByteBuffer;

    .line 12
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->arena:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 14
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 16
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 18
    iput-object p8, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 20
    iput-wide p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->handle:J

    .line 22
    iput p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->offset:I

    .line 24
    iput p6, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->length:I

    .line 26
    iput p7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->maxLength:I

    .line 28
    return-void
.end method


# virtual methods
.method final _internalNioBuffer(IIZ)Ljava/nio/ByteBuffer;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 4
    move-result p1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    iget-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 9
    invoke-virtual {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->newInternalNioBuffer(Ljava/lang/Object;)Ljava/nio/ByteBuffer;

    .line 12
    move-result-object p3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->internalNioBuffer()Ljava/nio/ByteBuffer;

    .line 17
    move-result-object p3

    .line 18
    :goto_0
    add-int/2addr p2, p1

    .line 19
    invoke-virtual {p3, p2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2, p1}, Ljava/nio/Buffer;->position(I)Ljava/nio/Buffer;

    .line 26
    return-object p3
.end method

.method public final alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 3
    return-object v0
.end method

.method public final capacity()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->length:I

    return v0
.end method

.method public final capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 2
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->length:I

    if-ne p1, v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->ensureAccessible()V

    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkNewCapacity(I)V

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->unpooled:Z

    if-nez v1, :cond_3

    .line 6
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->length:I

    if-le p1, v1, :cond_1

    .line 7
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->maxLength:I

    if-gt p1, v1, :cond_3

    .line 8
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->length:I

    return-object p0

    .line 9
    :cond_1
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->maxLength:I

    ushr-int/lit8 v2, v1, 0x1

    if-le p1, v2, :cond_3

    const/16 v2, 0x200

    if-gt v1, v2, :cond_2

    add-int/lit8 v1, v1, -0x10

    if-le p1, v1, :cond_3

    .line 10
    :cond_2
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->length:I

    .line 11
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->trimIndicesToCapacity(I)V

    return-object p0

    .line 12
    :cond_3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->arena:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->reallocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V

    return-object p0
.end method

.method protected final deallocate()V
    .locals 8

    .prologue
    .line 1
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->handle:J

    .line 3
    const-wide/16 v0, 0x0

    .line 5
    cmp-long v0, v3, v0

    .line 7
    if-ltz v0, :cond_0

    .line 9
    const-wide/16 v0, -0x1

    .line 11
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->handle:J

    .line 13
    const/4 v7, 0x0

    .line 14
    iput-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 16
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 18
    iget-object v0, v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->arena:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 20
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->tmpNioBuf:Ljava/nio/ByteBuffer;

    .line 22
    iget v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->maxLength:I

    .line 24
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 26
    invoke-virtual/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->free(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V

    .line 29
    iput-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->tmpNioBuf:Ljava/nio/ByteBuffer;

    .line 31
    iput-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->chunk:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 33
    iput-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 35
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 37
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;->unguardedRecycle(Ljava/lang/Object;)V

    .line 40
    :cond_0
    return-void
.end method

.method duplicateInternalNioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->_internalNioBuffer(IIZ)Ljava/nio/ByteBuffer;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final getBytes(ILjava/nio/channels/FileChannel;JI)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->duplicateInternalNioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-virtual {p2, p1, p3, p4}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;J)I

    move-result p1

    return p1
.end method

.method public final getBytes(ILjava/nio/channels/GatheringByteChannel;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->duplicateInternalNioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/nio/channels/WritableByteChannel;->write(Ljava/nio/ByteBuffer;)I

    move-result p1

    return p1
.end method

.method protected final idx(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->offset:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    return v0
.end method

.method init(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JIIILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;",
            "Ljava/nio/ByteBuffer;",
            "JIII",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->init0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JIIILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V

    .line 4
    return-void
.end method

.method initUnpooled(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v8, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const-wide/16 v3, 0x0

    .line 6
    move v7, p2

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v6, p2

    .line 10
    invoke-direct/range {v0 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->init0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JIIILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V

    .line 13
    return-void
.end method

.method protected final internalNioBuffer()Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->tmpNioBuf:Ljava/nio/ByteBuffer;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->newInternalNioBuffer(Ljava/lang/Object;)Ljava/nio/ByteBuffer;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->tmpNioBuf:Ljava/nio/ByteBuffer;

    return-object v0

    .line 3
    :cond_0
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    return-object v0
.end method

.method public final internalNioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->_internalNioBuffer(IIZ)Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public final isContiguous()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public maxFastWritableBytes()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->maxLength:I

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->maxCapacity()I

    .line 6
    move-result v1

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex:I

    .line 13
    sub-int/2addr v0, v1

    .line 14
    return v0
.end method

.method protected abstract newInternalNioBuffer(Ljava/lang/Object;)Ljava/nio/ByteBuffer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/nio/ByteBuffer;"
        }
    .end annotation
.end method

.method public final nioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->duplicateInternalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final nioBufferCount()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final nioBuffers(II)[Ljava/nio/ByteBuffer;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->nioBuffer(II)Ljava/nio/ByteBuffer;

    .line 4
    move-result-object p1

    .line 5
    filled-new-array {p1}, [Ljava/nio/ByteBuffer;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final order()Ljava/nio/ByteOrder;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 3
    return-object v0
.end method

.method public final readBytes(Ljava/nio/channels/FileChannel;JI)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkReadableBytes(I)V

    .line 5
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->_internalNioBuffer(IIZ)Ljava/nio/ByteBuffer;

    move-result-object p4

    invoke-virtual {p1, p4, p2, p3}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;J)I

    move-result p1

    .line 6
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex:I

    add-int/2addr p2, p1

    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex:I

    return p1
.end method

.method public final readBytes(Ljava/nio/channels/GatheringByteChannel;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkReadableBytes(I)V

    .line 2
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->_internalNioBuffer(IIZ)Ljava/nio/ByteBuffer;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/nio/channels/WritableByteChannel;->write(Ljava/nio/ByteBuffer;)I

    move-result p1

    .line 3
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex:I

    add-int/2addr p2, p1

    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex:I

    return p1
.end method

.method public final retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex()I

    .line 8
    move-result v1

    .line 9
    invoke-static {p0, p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDuplicatedByteBuf;->newInstance(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDuplicatedByteBuf;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    move-result v0

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex()I

    move-result v1

    sub-int/2addr v1, v0

    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public final retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-static {p0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->newInstance(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;

    move-result-object p1

    return-object p1
.end method

.method final reuse(I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->maxCapacity(I)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;->resetRefCnt()V

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setIndex0(II)V

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->discardMarks()V

    .line 14
    return-void
.end method

.method public final setBytes(ILjava/nio/channels/FileChannel;JI)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 2
    :try_start_0
    invoke-virtual {p0, p1, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-virtual {p2, p1, p3, p4}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;J)I

    move-result p1
    :try_end_0
    .catch Ljava/nio/channels/ClosedChannelException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    const/4 p1, -0x1

    return p1
.end method

.method public final setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/nio/channels/ReadableByteChannel;->read(Ljava/nio/ByteBuffer;)I

    move-result p1
    :try_end_0
    .catch Ljava/nio/channels/ClosedChannelException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    const/4 p1, -0x1

    return p1
.end method

.method public final unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
