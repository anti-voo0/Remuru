.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractUnsafeSwappedByteBuf;
.source "UnsafeHeapSwappedByteBuf.java"


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractUnsafeSwappedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V

    .line 4
    return-void
.end method

.method private static idx(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->arrayOffset()I

    .line 4
    move-result p0

    .line 5
    add-int/2addr p0, p1

    .line 6
    return p0
.end method


# virtual methods
.method protected _getInt(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;->idx(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getInt([BI)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _getLong(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;->idx(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getLong([BI)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method protected _getShort(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)S
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;->idx(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getShort([BI)S

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected _setInt(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;->idx(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->putInt([BII)V

    .line 12
    return-void
.end method

.method protected _setLong(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;IJ)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;->idx(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->putLong([BIJ)V

    .line 12
    return-void
.end method

.method protected _setShort(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;IS)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeHeapSwappedByteBuf;->idx(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->putShort([BIS)V

    .line 12
    return-void
.end method
