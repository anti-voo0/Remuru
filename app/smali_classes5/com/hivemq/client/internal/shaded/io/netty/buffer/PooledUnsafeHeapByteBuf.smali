.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledHeapByteBuf;
.source "PooledUnsafeHeapByteBuf.java"


# static fields
.field private static final RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf$1;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->newPool(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 12
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledHeapByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;I)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;I)V

    return-void
.end method

.method static newUnsafeInstance(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledUnsafeHeapByteBuf;

    .line 9
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->reuse(I)V

    .line 12
    return-object v0
.end method


# virtual methods
.method protected _getByte(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getByte([BI)B

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getInt(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getInt([BI)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getIntLE([BI)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getLong(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getLong([BI)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method protected _getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getLongLE([BI)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method protected _getShort(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getShort([BI)S

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getShortLE([BI)S

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getUnsignedMedium([BI)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getUnsignedMediumLE([BI)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _setByte(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setByte([BII)V

    .line 12
    return-void
.end method

.method protected _setInt(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setInt([BII)V

    .line 12
    return-void
.end method

.method protected _setIntLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setIntLE([BII)V

    .line 12
    return-void
.end method

.method protected _setLong(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setLong([BIJ)V

    .line 12
    return-void
.end method

.method protected _setLongLE(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setLongLE([BIJ)V

    .line 12
    return-void
.end method

.method protected _setMedium(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setMedium([BII)V

    .line 12
    return-void
.end method

.method protected _setMediumLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setMediumLE([BII)V

    .line 12
    return-void
.end method

.method protected _setShort(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setShort([BII)V

    .line 12
    return-void
.end method

.method protected _setShortLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 3
    check-cast v0, [B

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setShortLE([BII)V

    .line 12
    return-void
.end method

.method protected newSwappedByteBuf()Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->isUnaligned()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;

    .line 9
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V

    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->newSwappedByteBuf()Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 13
    check-cast v0, [B

    .line 15
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 18
    move-result p1

    .line 19
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setZero([BII)V

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex:I

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->memory:Ljava/lang/Object;

    .line 15
    check-cast v1, [B

    .line 17
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;->idx(I)I

    .line 20
    move-result v2

    .line 21
    invoke-static {v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setZero([BII)V

    .line 24
    add-int/2addr v0, p1

    .line 25
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex:I

    .line 27
    return-object p0

    .line 28
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
