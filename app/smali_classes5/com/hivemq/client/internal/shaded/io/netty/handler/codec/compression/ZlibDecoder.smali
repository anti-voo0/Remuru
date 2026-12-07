.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.source "ZlibDecoder.java"


# instance fields
.field protected final maxAllocation:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;-><init>()V

    .line 3
    const-string v0, "maxAllocation"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;->maxAllocation:I

    return-void
.end method


# virtual methods
.method protected decompressionBufferExhausted(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract isClosed()Z
.end method

.method protected prepareDecompressBuffer(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    if-nez p2, :cond_1

    .line 3
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;->maxAllocation:I

    .line 5
    if-nez p2, :cond_0

    .line 7
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 19
    move-result-object p1

    .line 20
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;->maxAllocation:I

    .line 22
    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    .line 25
    move-result p2

    .line 26
    iget p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;->maxAllocation:I

    .line 28
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    const/4 p1, 0x1

    .line 34
    invoke-virtual {p2, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->ensureWritable(IZ)I

    .line 37
    move-result p3

    .line 38
    if-eq p3, p1, :cond_2

    .line 40
    return-object p2

    .line 41
    :cond_2
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;->decompressionBufferExhausted(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 48
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 51
    move-result p1

    .line 52
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 55
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 57
    new-instance p3, Ljava/lang/StringBuilder;

    .line 59
    const-string v0, "Decompression buffer has reached maximum size: "

    .line 61
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->maxCapacity()I

    .line 67
    move-result p2

    .line 68
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    move-result-object p2

    .line 75
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 78
    throw p1
.end method
