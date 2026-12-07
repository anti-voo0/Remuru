.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
.source "PoolArena.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "DirectArena"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena<",
        "Ljava/nio/ByteBuffer;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;IIII)V

    .line 4
    return-void
.end method

.method private static allocateDirect(I)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->useDirectBufferNoCleaner()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->allocateDirectNoCleaner(I)Ljava/nio/ByteBuffer;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {p0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method


# virtual methods
.method protected destroyChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "Ljava/nio/ByteBuffer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->useDirectBufferNoCleaner()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->base:Ljava/lang/Object;

    .line 9
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 11
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->freeDirectNoCleaner(Ljava/nio/ByteBuffer;)V

    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->base:Ljava/lang/Object;

    .line 17
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 19
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->freeDirectBuffer(Ljava/nio/ByteBuffer;)V

    .line 22
    return-void
.end method

.method isDirect()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected bridge synthetic memoryCopy(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;->memoryCopy(Ljava/nio/ByteBuffer;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V

    return-void
.end method

.method protected memoryCopy(Ljava/nio/ByteBuffer;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            "I",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "Ljava/nio/ByteBuffer;",
            ">;I)V"
        }
    .end annotation

    .prologue
    if-nez p4, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->access$000()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->directBufferAddress(Ljava/nio/ByteBuffer;)J

    move-result-wide v0

    int-to-long p1, p2

    add-long v2, v0, p1

    iget-object p1, p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    check-cast p1, Ljava/nio/ByteBuffer;

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->directBufferAddress(Ljava/nio/ByteBuffer;)J

    move-result-wide p1

    iget p3, p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->offset:I

    int-to-long v0, p3

    add-long v4, p1, v0

    int-to-long v6, p4

    .line 5
    invoke-static/range {v2 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->copyMemory(JJJ)V

    return-void

    .line 6
    :cond_1
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    move-result-object p1

    .line 7
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->internalNioBuffer()Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 8
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    move-result-object v1

    add-int/2addr p2, p4

    invoke-virtual {v1, p2}, Ljava/nio/Buffer;->limit(I)Ljava/nio/Buffer;

    .line 9
    iget p2, p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->offset:I

    invoke-virtual {v0, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 10
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    return-void
.end method

.method protected newByteBuf(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->access$000()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeDirectByteBuf;->newInstance(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeDirectByteBuf;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDirectByteBuf;->newInstance(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDirectByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method protected newChunk(IIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->directMemoryCacheAlignment:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 8
    move-result-object v2

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 11
    move-object v3, v2

    .line 12
    move-object v1, p0

    .line 13
    move v4, p1

    .line 14
    move v7, p2

    .line 15
    move v5, p3

    .line 16
    move v6, p4

    .line 17
    invoke-direct/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Ljava/lang/Object;Ljava/lang/Object;IIII)V

    .line 20
    return-object v0

    .line 21
    :cond_0
    add-int/2addr v0, p4

    .line 22
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 25
    move-result-object v2

    .line 26
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->directMemoryCacheAlignment:I

    .line 28
    invoke-static {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->alignDirectBuffer(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;

    .line 31
    move-result-object v3

    .line 32
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 34
    move-object v1, p0

    .line 35
    move v4, p1

    .line 36
    move v7, p2

    .line 37
    move v5, p3

    .line 38
    move v6, p4

    .line 39
    invoke-direct/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Ljava/lang/Object;Ljava/lang/Object;IIII)V

    .line 42
    return-object v0
.end method

.method protected newUnpooledChunk(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->directMemoryCacheAlignment:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 11
    invoke-direct {v1, p0, v0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 14
    return-object v1

    .line 15
    :cond_0
    add-int/2addr v0, p1

    .line 16
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 19
    move-result-object v0

    .line 20
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->directMemoryCacheAlignment:I

    .line 22
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->alignDirectBuffer(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;

    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 28
    invoke-direct {v2, p0, v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 31
    return-object v2
.end method
