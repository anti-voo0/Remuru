.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeDirectSwappedByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractUnsafeSwappedByteBuf;
.source "UnsafeDirectSwappedByteBuf.java"


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractUnsafeSwappedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V

    .line 4
    return-void
.end method

.method private static addr(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->memoryAddress()J

    .line 4
    move-result-wide v0

    .line 5
    int-to-long p0, p1

    .line 6
    add-long/2addr v0, p0

    .line 7
    return-wide v0
.end method


# virtual methods
.method protected _getInt(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeDirectSwappedByteBuf;->addr(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getInt(J)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method protected _getLong(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeDirectSwappedByteBuf;->addr(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getLong(J)J

    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method protected _getShort(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)S
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeDirectSwappedByteBuf;->addr(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getShort(J)S

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method protected _setInt(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;II)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeDirectSwappedByteBuf;->addr(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->putInt(JI)V

    .line 8
    return-void
.end method

.method protected _setLong(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;IJ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeDirectSwappedByteBuf;->addr(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->putLong(JJ)V

    .line 8
    return-void
.end method

.method protected _setShort(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;IS)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeDirectSwappedByteBuf;->addr(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;I)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->putShort(JS)V

    .line 8
    return-void
.end method
