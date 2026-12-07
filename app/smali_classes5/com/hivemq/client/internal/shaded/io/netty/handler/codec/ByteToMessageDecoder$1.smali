.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$1;
.super Ljava/lang/Object;
.source "ByteToMessageDecoder.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public cumulate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 1
    if-ne p2, p3, :cond_0

    .line 3
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 6
    return-object p2

    .line 7
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isContiguous()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 22
    return-object p3

    .line 23
    :cond_1
    :try_start_0
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->maxWritableBytes()I

    .line 30
    move-result v1

    .line 31
    if-gt v0, v1, :cond_4

    .line 33
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->maxFastWritableBytes()I

    .line 36
    move-result v1

    .line 37
    if-le v0, v1, :cond_2

    .line 39
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->refCnt()I

    .line 42
    move-result v1

    .line 43
    const/4 v2, 0x1

    .line 44
    if-gt v1, v2, :cond_4

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    :goto_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadOnly()Z

    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_3

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 59
    move-result p1

    .line 60
    invoke-virtual {p2, p3, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 63
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 66
    move-result p1

    .line 67
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 73
    return-object p2

    .line 74
    :cond_4
    :goto_1
    :try_start_1
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->expandCumulation(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 77
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 81
    return-object p1

    .line 82
    :goto_2
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 85
    throw p1
.end method
