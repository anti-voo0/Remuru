.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;
.source "ByteToMessageDecoder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;
    }
.end annotation


# static fields
.field public static final COMPOSITE_CUMULATOR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

.field public static final MERGE_CUMULATOR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

.field private static final STATE_CALLING_CHILD_DECODE:B = 0x1t

.field private static final STATE_HANDLER_REMOVED_PENDING:B = 0x2t

.field private static final STATE_INIT:B


# instance fields
.field cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

.field private cumulator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

.field private decodeState:B

.field private discardAfterReads:I

.field private firedChannelRead:Z

.field private first:Z

.field private numReads:I

.field private selfFiredChannelRead:Z

.field private singleDecode:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->MERGE_CUMULATOR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$2;

    .line 10
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$2;-><init>()V

    .line 13
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->COMPOSITE_CUMULATOR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 15
    return-void
.end method

.method protected constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;-><init>()V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->MERGE_CUMULATOR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 11
    const/16 v0, 0x10

    .line 13
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardAfterReads:I

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->ensureNotSharable()V

    .line 18
    return-void
.end method

.method private channelInputClosed(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->newInstance()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;

    move-result-object v0

    const/4 v1, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->channelInputClosed(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/util/List;)V
    :try_end_0
    .catch Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    if-eqz v2, :cond_0

    .line 4
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 5
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    move-result v1

    .line 7
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;I)V

    if-lez v1, :cond_1

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    :cond_1
    if-eqz p2, :cond_2

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :cond_2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    return-void

    :goto_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 11
    throw p1

    :catchall_1
    move-exception v2

    goto :goto_2

    :catch_0
    move-exception v2

    .line 12
    :try_start_2
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    invoke-direct {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/Throwable;)V

    throw v3

    :catch_1
    move-exception v2

    .line 13
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 14
    :goto_2
    :try_start_3
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    if-eqz v3, :cond_3

    .line 15
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 16
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    goto :goto_3

    :catchall_2
    move-exception p1

    goto :goto_4

    .line 17
    :cond_3
    :goto_3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    move-result v1

    .line 18
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;I)V

    if-lez v1, :cond_4

    .line 19
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    :cond_4
    if-eqz p2, :cond_5

    .line 20
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 21
    :cond_5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 22
    throw v2

    .line 23
    :goto_4
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 24
    throw p1
.end method

.method static expandCumulation(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 8
    move-result v1

    .line 9
    add-int v2, v0, v1

    .line 11
    const v3, 0x7fffffff

    .line 14
    invoke-interface {p0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->calculateNewCapacity(II)I

    .line 17
    move-result v3

    .line 18
    invoke-interface {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 21
    move-result-object p0

    .line 22
    :try_start_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-virtual {p0, v4, p1, v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 34
    move-result v4

    .line 35
    invoke-virtual {v3, v0, p2, v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 42
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 45
    move-result v0

    .line 46
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 52
    return-object p0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 57
    throw p1
.end method

.method static fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;I)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_0

    .line 4
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->getUnsafe(I)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method static fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;

    if-eqz v0, :cond_0

    .line 2
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;

    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;I)V

    return-void

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_1

    .line 3
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method


# virtual methods
.method protected actualReadableBytes()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->internalBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method protected callDecode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    :try_start_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 7
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_1

    .line 13
    invoke-static {p1, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/util/List;I)V

    .line 16
    invoke-interface {p3}, Ljava/util/List;->clear()V

    .line 19
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :catch_1
    move-exception p1

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeRemovalReentryProtection(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V

    .line 37
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_3

    .line 50
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 53
    move-result v1

    .line 54
    if-ne v0, v1, :cond_0

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 60
    move-result v1

    .line 61
    if-eq v0, v1, :cond_4

    .line 63
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->isSingleDecode()Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_0

    .line 69
    goto :goto_0

    .line 70
    :cond_4
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 72
    new-instance p2, Ljava/lang/StringBuilder;

    .line 74
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    move-result-object p3

    .line 81
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Class;)Ljava/lang/String;

    .line 84
    move-result-object p3

    .line 85
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    const-string p3, ".decode() did not read anything but decoded a message."

    .line 90
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    move-result-object p2

    .line 97
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/String;)V

    .line 100
    throw p1
    :try_end_0
    .catch Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    :cond_5
    :goto_0
    return-void

    .line 102
    :goto_1
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 104
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/Throwable;)V

    .line 107
    throw p2

    .line 108
    :goto_2
    throw p1
.end method

.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->channelInputClosed(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V

    .line 5
    return-void
.end method

.method channelInputClosed(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 25
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    if-eqz v0, :cond_2

    .line 26
    invoke-virtual {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->callDecode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V

    .line 27
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    move-result v0

    if-nez v0, :cond_1

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    if-nez v0, :cond_0

    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 29
    :cond_0
    invoke-virtual {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeLast(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V

    :cond_1
    return-void

    .line 30
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeLast(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V

    return-void
.end method

.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "#decode() might have released its input buffer, or passed it down the pipeline without a retain() call, which is not allowed."

    .line 3
    instance-of v1, p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 5
    if-eqz v1, :cond_7

    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->selfFiredChannelRead:Z

    .line 10
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->newInstance()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;

    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    :try_start_0
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 18
    if-nez v5, :cond_0

    .line 20
    move v5, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v5, v4

    .line 23
    :goto_0
    iput-boolean v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->first:Z

    .line 25
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 27
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 30
    move-result-object v6

    .line 31
    iget-boolean v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->first:Z

    .line 33
    if-eqz v7, :cond_1

    .line 35
    sget-object v7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 37
    goto :goto_1

    .line 38
    :catchall_0
    move-exception p2

    .line 39
    goto :goto_6

    .line 40
    :catch_0
    move-exception p2

    .line 41
    goto :goto_4

    .line 42
    :catch_1
    move-exception p2

    .line 43
    goto :goto_5

    .line 44
    :cond_1
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 46
    :goto_1
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 48
    invoke-interface {v5, v6, v7, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;->cumulate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 51
    move-result-object p2

    .line 52
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 54
    invoke-virtual {p0, p1, p2, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->callDecode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    :try_end_0
    .catch Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    :try_start_1
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 59
    if-eqz p2, :cond_2

    .line 61
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 64
    move-result p2

    .line 65
    if-nez p2, :cond_2

    .line 67
    iput v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    :try_start_2
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 71
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_2
    .catch Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 74
    :try_start_3
    iput-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 76
    goto :goto_2

    .line 77
    :catchall_1
    move-exception p1

    .line 78
    goto :goto_3

    .line 79
    :catch_2
    move-exception p1

    .line 80
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;

    .line 82
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    move-result-object v0

    .line 94
    invoke-direct {p2, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 97
    throw p2

    .line 98
    :cond_2
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 100
    add-int/2addr p2, v1

    .line 101
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 103
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardAfterReads:I

    .line 105
    if-lt p2, v0, :cond_3

    .line 107
    iput v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 109
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardSomeReadBytes()V

    .line 112
    :cond_3
    :goto_2
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    .line 115
    move-result p2

    .line 116
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->firedChannelRead:Z

    .line 118
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->insertSinceRecycled()Z

    .line 121
    move-result v1

    .line 122
    or-int/2addr v0, v1

    .line 123
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->firedChannelRead:Z

    .line 125
    invoke-static {p1, v2, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 128
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 131
    return-void

    .line 132
    :goto_3
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 135
    throw p1

    .line 136
    :goto_4
    :try_start_4
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 138
    invoke-direct {v5, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/Throwable;)V

    .line 141
    throw v5

    .line 142
    :goto_5
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 143
    :goto_6
    :try_start_5
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 145
    if-eqz v5, :cond_5

    .line 147
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 150
    move-result v5

    .line 151
    if-eqz v5, :cond_4

    .line 153
    goto :goto_7

    .line 154
    :cond_4
    iput v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 156
    :try_start_6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 158
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_6
    .catch Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 161
    :try_start_7
    iput-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 163
    goto :goto_8

    .line 164
    :catchall_2
    move-exception p1

    .line 165
    goto :goto_9

    .line 166
    :catch_3
    move-exception p1

    .line 167
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;

    .line 169
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 180
    move-result-object v0

    .line 181
    invoke-direct {p2, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 184
    throw p2

    .line 185
    :cond_5
    :goto_7
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 187
    add-int/2addr v0, v1

    .line 188
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 190
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardAfterReads:I

    .line 192
    if-lt v0, v1, :cond_6

    .line 194
    iput v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 196
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardSomeReadBytes()V

    .line 199
    :cond_6
    :goto_8
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    .line 202
    move-result v0

    .line 203
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->firedChannelRead:Z

    .line 205
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->insertSinceRecycled()Z

    .line 208
    move-result v3

    .line 209
    or-int/2addr v1, v3

    .line 210
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->firedChannelRead:Z

    .line 212
    invoke-static {p1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;I)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 215
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 218
    throw p2

    .line 219
    :goto_9
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 222
    throw p1

    .line 223
    :cond_7
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 226
    return-void
.end method

.method public channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardSomeReadBytes()V

    .line 7
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->selfFiredChannelRead:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->firedChannelRead:Z

    .line 13
    if-nez v1, :cond_0

    .line 15
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 29
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 32
    :cond_0
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->firedChannelRead:Z

    .line 34
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 37
    return-void
.end method

.method protected abstract decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected decodeLast(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeRemovalReentryProtection(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V

    .line 10
    :cond_0
    return-void
.end method

.method final decodeRemovalReentryProtection(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 4
    const/4 v1, 0x2

    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-byte p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 11
    if-ne p2, v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    :goto_0
    iput-byte v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 22
    move-result p2

    .line 23
    invoke-static {p1, p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/util/List;I)V

    .line 26
    invoke-interface {p3}, Ljava/util/List;->clear()V

    .line 29
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 32
    :cond_1
    return-void

    .line 33
    :catchall_0
    move-exception p2

    .line 34
    iget-byte v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 36
    if-ne v3, v1, :cond_2

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v0, v2

    .line 40
    :goto_1
    iput-byte v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 42
    if-eqz v0, :cond_3

    .line 44
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 47
    move-result v0

    .line 48
    invoke-static {p1, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->fireChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/util/List;I)V

    .line 51
    invoke-interface {p3}, Ljava/util/List;->clear()V

    .line 54
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 57
    :cond_3
    throw p2
.end method

.method protected final discardSomeReadBytes()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->first:Z

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->refCnt()I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 18
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 21
    :cond_0
    return-void
.end method

.method public final handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 p1, 0x2

    .line 7
    iput-byte p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeState:B

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    if-eqz v0, :cond_2

    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 17
    const/4 v1, 0x0

    .line 18
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->numReads:I

    .line 20
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 23
    move-result v1

    .line 24
    if-lez v1, :cond_1

    .line 26
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 29
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 36
    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->handlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 39
    return-void
.end method

.method protected handlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected internalBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulation:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    return-object v0
.end method

.method public isSingleDecode()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->singleDecode:Z

    .line 3
    return v0
.end method

.method public setCumulator(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "cumulator"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->cumulator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 11
    return-void
.end method

.method public setDiscardAfterReads(I)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "discardAfterReads"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    .line 6
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardAfterReads:I

    .line 8
    return-void
.end method

.method public setSingleDecode(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->singleDecode:Z

    .line 3
    return-void
.end method

.method public userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownEvent;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->channelInputClosed(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V

    .line 9
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 12
    return-void
.end method
