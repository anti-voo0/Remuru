.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$HeapArena;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
.source "PoolArena.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "HeapArena"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena<",
        "[B>;"
    }
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;III)V
    .locals 6

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;IIII)V

    .line 10
    return-void
.end method

.method private static newByteArray(I)[B
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->allocateUninitializedArray(I)[B

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method protected destroyChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "[B>;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method isDirect()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected bridge synthetic memoryCopy(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, [B

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$HeapArena;->memoryCopy([BILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V

    return-void
.end method

.method protected memoryCopy([BILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BI",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "[B>;I)V"
        }
    .end annotation

    .prologue
    if-nez p4, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    iget p3, p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->offset:I

    invoke-static {p1, p2, v0, p3, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method

.method protected newByteBuf(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "[B>;"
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
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;->newUnsafeInstance(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledHeapByteBuf;->newInstance(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledHeapByteBuf;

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
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$HeapArena;->newByteArray(I)[B

    .line 7
    move-result-object v3

    .line 8
    move-object v1, p0

    .line 9
    move v4, p1

    .line 10
    move v7, p2

    .line 11
    move v5, p3

    .line 12
    move v6, p4

    .line 13
    invoke-direct/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Ljava/lang/Object;Ljava/lang/Object;IIII)V

    .line 16
    return-object v0
.end method

.method protected newUnpooledChunk(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$HeapArena;->newByteArray(I)[B

    .line 7
    move-result-object v2

    .line 8
    invoke-direct {v0, p0, v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 11
    return-object v0
.end method
