.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;
.source "PooledSlicedByteBuf.java"


# static fields
.field private static final RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field adjustment:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf$1;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->newPool(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 12
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V

    return-void
.end method

.method private idx(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->adjustment:I

    .line 3
    add-int/2addr p1, v0

    .line 4
    return p1
.end method

.method static newInstance(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-static {p2, p3, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractUnpooledSlicedByteBuf;->checkSliceOutOfBounds(IILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 4
    invoke-static {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->newInstance0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method private static newInstance0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;

    .line 10
    const/4 v4, 0x0

    .line 11
    move v6, p3

    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move v5, p3

    .line 15
    invoke-virtual/range {v1 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->init(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;

    .line 18
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->discardMarks()V

    .line 21
    iput p2, v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->adjustment:I

    .line 23
    return-object v1
.end method


# virtual methods
.method protected _getByte(I)B
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getByte(I)B

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getInt(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getInt(I)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getIntLE(I)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getLong(I)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getLong(I)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method protected _getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getLongLE(I)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method protected _getShort(I)S
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getShort(I)S

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getShortLE(I)S

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getUnsignedMedium(I)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_getUnsignedMediumLE(I)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _setByte(II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setByte(II)V

    .line 12
    return-void
.end method

.method protected _setInt(II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setInt(II)V

    .line 12
    return-void
.end method

.method protected _setIntLE(II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setIntLE(II)V

    .line 12
    return-void
.end method

.method protected _setLong(IJ)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setLong(IJ)V

    .line 12
    return-void
.end method

.method protected _setLongLE(IJ)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    return-void
.end method

.method protected _setMedium(II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setMedium(II)V

    .line 12
    return-void
.end method

.method protected _setMediumLE(II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setMediumLE(II)V

    .line 12
    return-void
.end method

.method protected _setShort(II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setShort(II)V

    .line 12
    return-void
.end method

.method protected _setShortLE(II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->_setShortLE(II)V

    .line 12
    return-void
.end method

.method public arrayOffset()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->arrayOffset()I

    .line 8
    move-result v0

    .line 9
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public capacity()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->maxCapacity()I

    move-result v0

    return v0
.end method

.method public capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "sliced buffer"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->duplicate0()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    .line 8
    move-result v1

    .line 9
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex()I

    .line 16
    move-result v2

    .line 17
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setIndex(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    .line 15
    move-result p1

    .line 16
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->adjustment:I

    .line 18
    if-ge p1, p2, :cond_0

    .line 20
    const/4 p1, -0x1

    .line 21
    return p1

    .line 22
    :cond_0
    sub-int/2addr p1, p2

    .line 23
    return p1
.end method

.method public forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    .line 15
    move-result p1

    .line 16
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->adjustment:I

    .line 18
    if-ge p1, p2, :cond_0

    .line 20
    const/4 p1, -0x1

    .line 21
    return p1

    .line 22
    :cond_0
    sub-int/2addr p1, p2

    .line 23
    return p1
.end method

.method public getByte(I)B
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getByte(I)B

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public getBytes(ILjava/nio/channels/FileChannel;JI)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 11
    invoke-virtual {p0, p1, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result v1

    move-object v2, p2

    move-wide v3, p3

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getBytes(ILjava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public getBytes(ILjava/nio/channels/GatheringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 9
    invoke-virtual {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getBytes(ILjava/nio/channels/GatheringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 7
    invoke-virtual {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p2}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0, p1, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public getInt(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getInt(I)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getIntLE(I)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getLong(I)J

    .line 17
    move-result-wide v0

    .line 18
    return-wide v0
.end method

.method public getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getLongLE(I)J

    .line 17
    move-result-wide v0

    .line 18
    return-wide v0
.end method

.method public getShort(I)S
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getShort(I)S

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getShortLE(I)S

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedMedium(I)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedMediumLE(I)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public memoryAddress()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->memoryAddress()J

    .line 8
    move-result-wide v0

    .line 9
    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->adjustment:I

    .line 11
    int-to-long v2, v2

    .line 12
    add-long/2addr v0, v2

    .line 13
    return-wide v0
.end method

.method public nioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffer(II)Ljava/nio/ByteBuffer;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public nioBuffers(II)[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffers(II)[Ljava/nio/ByteBuffer;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    .line 8
    move-result v1

    .line 9
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex()I

    .line 16
    move-result v2

    .line 17
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 20
    move-result v2

    .line 21
    invoke-static {v0, p0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDuplicatedByteBuf;->newInstance(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDuplicatedByteBuf;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 11
    move-result p1

    .line 12
    invoke-static {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->newInstance0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-object p0
.end method

.method public setBytes(ILjava/io/InputStream;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 7
    invoke-virtual {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(ILjava/io/InputStream;I)I

    move-result p1

    return p1
.end method

.method public setBytes(ILjava/nio/channels/FileChannel;JI)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 11
    invoke-virtual {p0, p1, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result v1

    move-object v2, p2

    move-wide v3, p3

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(ILjava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 9
    invoke-virtual {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0, p1, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p2}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    move-result p1

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-object p0
.end method

.method public setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-object p0
.end method

.method public setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 17
    return-object p0
.end method

.method public setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 17
    return-object p0
.end method

.method public setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-object p0
.end method

.method public setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-object p0
.end method

.method public setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-object p0
.end method

.method public setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-object p0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex0(II)V

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->idx(I)I

    .line 7
    move-result p1

    .line 8
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
