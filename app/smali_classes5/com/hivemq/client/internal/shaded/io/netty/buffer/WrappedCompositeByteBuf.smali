.class Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.source "WrappedCompositeByteBuf.java"


# instance fields
.field private final wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V

    .line 8
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 10
    return-void
.end method


# virtual methods
.method protected final _getByte(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getByte(I)B

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final _getInt(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getInt(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final _getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getIntLE(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final _getLong(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getLong(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected final _getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getLongLE(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected final _getShort(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getShort(I)S

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final _getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getShortLE(I)S

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final _getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getUnsignedMedium(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final _getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_getUnsignedMediumLE(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final _setByte(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setByte(II)V

    .line 6
    return-void
.end method

.method protected final _setInt(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setInt(II)V

    .line 6
    return-void
.end method

.method protected final _setIntLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setIntLE(II)V

    .line 6
    return-void
.end method

.method protected final _setLong(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setLong(IJ)V

    .line 6
    return-void
.end method

.method protected final _setLongLE(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setLongLE(IJ)V

    .line 6
    return-void
.end method

.method protected final _setMedium(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setMedium(II)V

    .line 6
    return-void
.end method

.method protected final _setMediumLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setMediumLE(II)V

    .line 6
    return-void
.end method

.method protected final _setShort(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setShort(II)V

    .line 6
    return-void
.end method

.method protected final _setShortLE(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->_setShortLE(II)V

    .line 6
    return-void
.end method

.method public addComponent(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponent(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public addComponent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public addComponent(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponent(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public addComponent(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponent(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public addComponents(ILjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Iterable<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;"
        }
    .end annotation

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponents(ILjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public varargs addComponents(I[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponents(I[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public addComponents(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;"
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponents(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public addComponents(ZLjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/Iterable<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;"
        }
    .end annotation

    .prologue
    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponents(ZLjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public varargs addComponents(Z[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponents(Z[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public varargs addComponents([Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponents([Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public addFlattenedComponents(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addFlattenedComponents(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 6
    return-object p0
.end method

.method public final alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final array()[B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->array()[B

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final arrayOffset()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->arrayOffset()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bytesBefore(B)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->bytesBefore(B)I

    move-result p1

    return p1
.end method

.method public bytesBefore(IB)I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->bytesBefore(IB)I

    move-result p1

    return p1
.end method

.method public bytesBefore(IIB)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->bytesBefore(IIB)I

    move-result p1

    return p1
.end method

.method public final capacity()I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->capacity()I

    move-result v0

    return v0
.end method

.method public bridge synthetic capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->clear()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public final clear()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->clear()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public final compareTo(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->compareTo(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->compareTo(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result p1

    return p1
.end method

.method public final component(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->component(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final componentAtOffset(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->componentAtOffset(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public consolidate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->consolidate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public consolidate(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->consolidate(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public final deallocate()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->deallocate()V

    .line 6
    return-void
.end method

.method public decompose(II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->decompose(II)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public discardReadComponents()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->discardReadComponents()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 6
    return-object p0
.end method

.method public bridge synthetic discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public ensureWritable(IZ)I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->ensureWritable(IZ)I

    move-result p1

    return p1
.end method

.method public bridge synthetic ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByte(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->forEachByte(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method protected forEachByteAsc0(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->forEachByteAsc0(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByteDesc(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->forEachByteDesc(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method protected forEachByteDesc0(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->forEachByteDesc0(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getBoolean(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getBoolean(I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getByte(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getByte(I)B

    .line 6
    move-result p1

    .line 7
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
    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move v1, p1

    move-object v2, p2

    move-wide v3, p3

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(ILjava/nio/channels/FileChannel;JI)I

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
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(ILjava/nio/channels/GatheringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public getChar(I)C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getChar(I)C

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getCharSequence(IILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getCharSequence(IILjava/nio/charset/Charset;)Ljava/lang/CharSequence;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getDouble(I)D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getDouble(I)D

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getFloat(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getFloat(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getInt(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getInt(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getIntLE(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getLong(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getLongLE(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getMedium(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getMediumLE(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getShort(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getShort(I)S

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getShortLE(I)S

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getUnsignedByte(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedByte(I)S

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getUnsignedInt(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedInt(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getUnsignedIntLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedIntLE(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedMedium(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedMediumLE(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getUnsignedShort(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedShort(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getUnsignedShortLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->getUnsignedShortLE(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final hasArray()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->hasArray()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final hasMemoryAddress()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->hasMemoryAddress()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public indexOf(IIB)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->indexOf(IIB)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final internalComponent(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->internalComponent(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final internalComponentAtOffset(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->internalComponentAtOffset(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public internalNioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method final isAccessible()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->isAccessible()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isDirect()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->isDirect()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isReadOnly()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->isReadOnly()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isReadable()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->isReadable()Z

    move-result v0

    return v0
.end method

.method public final isReadable(I)Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->isReadable(I)Z

    move-result p1

    return p1
.end method

.method public final isWritable()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->isWritable()Z

    move-result v0

    return v0
.end method

.method public final isWritable(I)Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->isWritable(I)Z

    move-result p1

    return p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public final markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic markWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->markWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public final markWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->markWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public final maxCapacity()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->maxCapacity()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public maxFastWritableBytes()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->maxFastWritableBytes()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final maxNumComponents()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->maxNumComponents()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final maxWritableBytes()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->maxWritableBytes()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final memoryAddress()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->memoryAddress()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected newSwappedByteBuf()Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->newSwappedByteBuf()Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public nioBuffer()Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->nioBuffer()Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public nioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->nioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public nioBufferCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->nioBufferCount()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public nioBuffers()[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->nioBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public nioBuffers(II)[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->nioBuffers(II)[Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public final numComponents()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->numComponents()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public final order()Ljava/nio/ByteOrder;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->order()Ljava/nio/ByteOrder;

    move-result-object v0

    return-object v0
.end method

.method public readBoolean()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readBoolean()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readByte()B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readByte()B

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readBytes(Ljava/nio/channels/FileChannel;JI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readBytes(Ljava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public readBytes(Ljava/nio/channels/GatheringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readBytes(Ljava/nio/channels/GatheringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public readChar()C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readChar()C

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readCharSequence(ILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readCharSequence(ILjava/nio/charset/Charset;)Ljava/lang/CharSequence;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public readDouble()D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readDouble()D

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public readFloat()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readFloat()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readInt()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readInt()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readIntLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readIntLE()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readLong()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readLong()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public readLongLE()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readLongLE()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public readMedium()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readMedium()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readMediumLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readMediumLE()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public readShort()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readShort()S

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readShortLE()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readShortLE()S

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public readUnsignedByte()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readUnsignedByte()S

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readUnsignedInt()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readUnsignedInt()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public readUnsignedIntLE()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readUnsignedIntLE()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public readUnsignedMedium()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readUnsignedMedium()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readUnsignedMediumLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readUnsignedMediumLE()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readUnsignedShort()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readUnsignedShort()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public readUnsignedShortLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readUnsignedShortLE()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final readableBytes()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readableBytes()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final readerIndex()I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    move-result v0

    return v0
.end method

.method public bridge synthetic readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public final readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public final refCnt()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;->refCnt()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public release()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;->release()Z

    move-result v0

    return v0
.end method

.method public release(I)Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;->release(I)Z

    move-result p1

    return p1
.end method

.method public removeComponent(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->removeComponent(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 6
    return-object p0
.end method

.method public removeComponents(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->removeComponents(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 6
    return-object p0
.end method

.method public bridge synthetic resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public final resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic resetWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->resetWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public final resetWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->resetWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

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
    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(ILjava/io/InputStream;I)I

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
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move v1, p1

    move-object v2, p2

    move-wide v3, p3

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(ILjava/nio/channels/FileChannel;JI)I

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
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic setIndex(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setIndex(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public final setIndex(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setIndex(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public final toByteIndex(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->toByteIndex(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final toComponentIndex(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->toComponentIndex(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public toString(IILjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->toString(IILjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->toString(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public final unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    return-object v0
.end method

.method public final writableBytes()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writableBytes()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeBytes(Ljava/io/InputStream;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeBytes(Ljava/io/InputStream;I)I

    move-result p1

    return p1
.end method

.method public writeBytes(Ljava/nio/channels/FileChannel;JI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeBytes(Ljava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public writeBytes(Ljava/nio/channels/ScatteringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeBytes(Ljava/nio/channels/ScatteringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public bridge synthetic writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeMediumLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeMediumLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public writeShortLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writeShortLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method

.method public final writerIndex()I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex()I

    move-result v0

    return v0
.end method

.method public bridge synthetic writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public final writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    return-object p0
.end method
