.class public Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;
.source "UnpooledUnsafeHeapByteBuf.java"


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)V

    .line 4
    return-void
.end method


# virtual methods
.method protected _getByte(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getByte([BI)B

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected _getInt(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getInt([BI)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected _getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getIntLE([BI)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected _getLong(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getLong([BI)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected _getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getLongLE([BI)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected _getShort(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getShort([BI)S

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected _getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getShortLE([BI)S

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected _getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getUnsignedMedium([BI)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected _getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->getUnsignedMediumLE([BI)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected _setByte(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setByte([BII)V

    .line 6
    return-void
.end method

.method protected _setInt(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setInt([BII)V

    .line 6
    return-void
.end method

.method protected _setIntLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setIntLE([BII)V

    .line 6
    return-void
.end method

.method protected _setLong(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setLong([BIJ)V

    .line 6
    return-void
.end method

.method protected _setLongLE(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setLongLE([BIJ)V

    .line 6
    return-void
.end method

.method protected _setMedium(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setMedium([BII)V

    .line 6
    return-void
.end method

.method protected _setMediumLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setMediumLE([BII)V

    .line 6
    return-void
.end method

.method protected _setShort(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setShort([BII)V

    .line 6
    return-void
.end method

.method protected _setShortLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setShortLE([BII)V

    .line 6
    return-void
.end method

.method protected allocateArray(I)[B
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->allocateUninitializedArray(I)[B

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getByte(I)B
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(I)V

    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getByte(I)B

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public getInt(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getInt(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getIntLE(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getLong(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getLongLE(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getShort(I)S
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getShort(I)S

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getShortLE(I)S

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getUnsignedMedium(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_getUnsignedMediumLE(I)I

    .line 8
    move-result p1

    .line 9
    return p1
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

.method public setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(I)V

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setByte(II)V

    .line 7
    return-object p0
.end method

.method public setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setInt(II)V

    .line 8
    return-object p0
.end method

.method public setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setIntLE(II)V

    .line 8
    return-object p0
.end method

.method public setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setLong(IJ)V

    .line 9
    return-object p0
.end method

.method public setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setLongLE(IJ)V

    .line 9
    return-object p0
.end method

.method public setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setMedium(II)V

    .line 8
    return-object p0
.end method

.method public setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setMediumLE(II)V

    .line 8
    return-object p0
.end method

.method public setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setShort(II)V

    .line 8
    return-object p0
.end method

.method public setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;->_setShortLE(II)V

    .line 8
    return-object p0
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 13
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setZero([BII)V

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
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
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex:I

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;->array:[B

    .line 15
    invoke-static {v1, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->setZero([BII)V

    .line 18
    add-int/2addr v0, p1

    .line 19
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex:I

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
