.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.source "WebSocket08FrameDecoder.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrameDecoder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;
    }
.end annotation


# static fields
.field private static final OPCODE_BINARY:B = 0x2t

.field private static final OPCODE_CLOSE:B = 0x8t

.field private static final OPCODE_CONT:B = 0x0t

.field private static final OPCODE_PING:B = 0x9t

.field private static final OPCODE_PONG:B = 0xat

.field private static final OPCODE_TEXT:B = 0x1t

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

.field private fragmentedFramesCount:I

.field private frameFinalFlag:Z

.field private frameMasked:Z

.field private frameOpcode:I

.field private framePayloadLen1:I

.field private framePayloadLength:J

.field private frameRsv:I

.field private mask:I

.field private receivedClosingHandshake:Z

.field private state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;)V
    .locals 1

    .prologue
    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;-><init>()V

    .line 10
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->READING_FIRST:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 11
    const-string v0, "decoderConfig"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    return-void
.end method

.method public constructor <init>(ZZI)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;-><init>(ZZIZ)V

    return-void
.end method

.method public constructor <init>(ZZIZ)V
    .locals 1

    .prologue
    .line 2
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->newBuilder()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object v0

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->expectMaskedFrames(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 4
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->allowExtensions(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 5
    invoke-virtual {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->maxFramePayloadLength(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 6
    invoke-virtual {p1, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->allowMaskMismatch(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->build()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    move-result-object p1

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;)V

    return-void
.end method

.method private protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;)V
    .locals 2

    .prologue
    .line 3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->CORRUPT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 4
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v0

    if-lez v0, :cond_0

    .line 5
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object p2

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->closeOnProtocolViolation()Z

    move-result p2

    if-eqz p2, :cond_3

    .line 7
    iget-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->receivedClosingHandshake:Z

    if-nez p2, :cond_2

    .line 8
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;->closeStatus()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    move-result-object p2

    .line 9
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 10
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->reasonText()Ljava/lang/String;

    move-result-object v0

    .line 11
    :cond_1
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CloseWebSocketFrame;

    invoke-direct {v1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CloseWebSocketFrame;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;)V

    goto :goto_0

    .line 12
    :cond_2
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 13
    :goto_0
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;->CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 14
    :cond_3
    throw p3
.end method

.method private protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;

    invoke-direct {v0, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;)V

    return-void
.end method

.method private protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->PROTOCOL_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    invoke-direct {p0, p1, p2, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;)V

    return-void
.end method

.method private static toFrameLength(J)I
    .locals 2

    .prologue
    .line 1
    const-wide/32 v0, 0x7fffffff

    .line 4
    cmp-long v0, p0, v0

    .line 6
    if-gtz v0, :cond_0

    .line 8
    long-to-int p0, p0

    .line 9
    return p0

    .line 10
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/TooLongFrameException;

    .line 12
    const-string v1, "Length:"

    .line 14
    invoke-static {v1, p0, p1}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/TooLongFrameException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0
.end method

.method private unmask(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->order()Ljava/nio/ByteOrder;

    .line 12
    move-result-object v2

    .line 13
    iget v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->mask:I

    .line 15
    int-to-long v4, v3

    .line 16
    const-wide v6, 0xffffffffL

    .line 21
    and-long/2addr v4, v6

    .line 22
    const/16 v6, 0x20

    .line 24
    shl-long v6, v4, v6

    .line 26
    or-long/2addr v4, v6

    .line 27
    add-int/lit8 v6, v1, -0x7

    .line 29
    :goto_0
    if-ge v0, v6, :cond_0

    .line 31
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getLong(I)J

    .line 34
    move-result-wide v7

    .line 35
    xor-long/2addr v7, v4

    .line 36
    invoke-virtual {p1, v0, v7, v8}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 39
    add-int/lit8 v0, v0, 0x8

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    add-int/lit8 v6, v1, -0x3

    .line 44
    if-ge v0, v6, :cond_1

    .line 46
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 49
    move-result v6

    .line 50
    long-to-int v4, v4

    .line 51
    xor-int/2addr v4, v6

    .line 52
    invoke-virtual {p1, v0, v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 55
    add-int/lit8 v0, v0, 0x4

    .line 57
    :cond_1
    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 59
    if-ne v2, v4, :cond_2

    .line 61
    invoke-static {v3}, Ljava/lang/Integer;->reverseBytes(I)I

    .line 64
    move-result v3

    .line 65
    :cond_2
    const/4 v2, 0x0

    .line 66
    :goto_1
    if-ge v0, v1, :cond_3

    .line 68
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 71
    move-result v4

    .line 72
    add-int/lit8 v5, v2, 0x1

    .line 74
    and-int/lit8 v2, v2, 0x3

    .line 76
    invoke-static {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->byteAtIndex(II)I

    .line 79
    move-result v2

    .line 80
    xor-int/2addr v2, v4

    .line 81
    invoke-virtual {p1, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 84
    add-int/lit8 v0, v0, 0x1

    .line 86
    move v2, v5

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    return-void
.end method


# virtual methods
.method protected checkCloseFrameBody(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 4

    .prologue
    .line 1
    if-eqz p2, :cond_3

    .line 3
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    if-ge v0, v1, :cond_1

    .line 17
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->INVALID_PAYLOAD_DATA:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 19
    const-string v2, "Invalid close frame body"

    .line 21
    invoke-direct {p0, p1, p2, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;)V

    .line 24
    :cond_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 27
    move-result v0

    .line 28
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getShort(I)S

    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->isValidStatusCode(I)Z

    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_2

    .line 38
    const-string v2, "Invalid close frame getStatus code: "

    .line 40
    invoke-static {v2, v0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 47
    :cond_2
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 50
    move-result v0

    .line 51
    if-le v0, v1, :cond_3

    .line 53
    :try_start_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/Utf8Validator;

    .line 55
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/Utf8Validator;-><init>()V

    .line 58
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 61
    move-result v2

    .line 62
    add-int/2addr v2, v1

    .line 63
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 66
    move-result v3

    .line 67
    sub-int/2addr v3, v1

    .line 68
    invoke-virtual {v0, p2, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/Utf8Validator;->check(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    :try_end_0
    .catch Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    return-void

    .line 72
    :catch_0
    move-exception v0

    .line 73
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;)V

    .line 76
    :cond_3
    :goto_0
    return-void
.end method

.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 20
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
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    const-string v4, "Cannot decode web socket frame with opcode: "

    .line 11
    iget-boolean v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->receivedClosingHandshake:Z

    .line 13
    if-eqz v5, :cond_0

    .line 15
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->actualReadableBytes()I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 22
    return-void

    .line 23
    :cond_0
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$1;->$SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State:[I

    .line 25
    iget-object v6, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 27
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 30
    move-result v6

    .line 31
    aget v5, v5, v6

    .line 33
    const/16 v6, 0xa

    .line 35
    const/16 v7, 0x9

    .line 37
    const/16 v8, 0x7f

    .line 39
    const/4 v9, 0x4

    .line 40
    const/4 v10, 0x2

    .line 41
    const/16 v11, 0x8

    .line 43
    const-wide/16 v13, 0x0

    .line 45
    const/4 v15, 0x1

    .line 46
    packed-switch v5, :pswitch_data_0

    .line 49
    new-instance v0, Ljava/lang/Error;

    .line 51
    const-string v2, "Shouldn\'t reach here."

    .line 53
    invoke-direct {v0, v2}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 56
    throw v0

    .line 57
    :pswitch_0
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_19

    .line 63
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 66
    return-void

    .line 67
    :pswitch_1
    move-wide/from16 v16, v13

    .line 69
    goto/16 :goto_5

    .line 71
    :pswitch_2
    move-wide/from16 v16, v13

    .line 73
    goto/16 :goto_4

    .line 75
    :pswitch_3
    move-wide/from16 v16, v13

    .line 77
    goto/16 :goto_3

    .line 79
    :pswitch_4
    move-wide/from16 v16, v13

    .line 81
    goto :goto_1

    .line 82
    :pswitch_5
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 85
    move-result v5

    .line 86
    if-nez v5, :cond_1

    .line 88
    goto/16 :goto_6

    .line 90
    :cond_1
    iput-wide v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 92
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 95
    move-result v5

    .line 96
    move-wide/from16 v16, v13

    .line 98
    and-int/lit16 v13, v5, 0x80

    .line 100
    if-eqz v13, :cond_2

    .line 102
    move v13, v15

    .line 103
    goto :goto_0

    .line 104
    :cond_2
    const/4 v13, 0x0

    .line 105
    :goto_0
    iput-boolean v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameFinalFlag:Z

    .line 107
    and-int/lit8 v13, v5, 0x70

    .line 109
    shr-int/2addr v13, v9

    .line 110
    iput v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 112
    and-int/lit8 v5, v5, 0xf

    .line 114
    iput v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameOpcode:I

    .line 116
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 118
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isTraceEnabled()Z

    .line 121
    move-result v13

    .line 122
    if-eqz v13, :cond_3

    .line 124
    iget v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameOpcode:I

    .line 126
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    move-result-object v13

    .line 130
    const-string v14, "Decoding WebSocket Frame opCode={}"

    .line 132
    invoke-interface {v5, v14, v13}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->trace(Ljava/lang/String;Ljava/lang/Object;)V

    .line 135
    :cond_3
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->READING_SECOND:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 137
    iput-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 139
    :goto_1
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 142
    move-result v5

    .line 143
    if-nez v5, :cond_4

    .line 145
    goto/16 :goto_6

    .line 147
    :cond_4
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 150
    move-result v5

    .line 151
    and-int/lit16 v13, v5, 0x80

    .line 153
    if-eqz v13, :cond_5

    .line 155
    move v13, v15

    .line 156
    goto :goto_2

    .line 157
    :cond_5
    const/4 v13, 0x0

    .line 158
    :goto_2
    iput-boolean v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameMasked:Z

    .line 160
    and-int/2addr v5, v8

    .line 161
    iput v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLen1:I

    .line 163
    iget v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 165
    if-eqz v5, :cond_6

    .line 167
    iget-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    .line 169
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->allowExtensions()Z

    .line 172
    move-result v5

    .line 173
    if-nez v5, :cond_6

    .line 175
    new-instance v3, Ljava/lang/StringBuilder;

    .line 177
    const-string v4, "RSV != 0 and no extension negotiated, RSV:"

    .line 179
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 182
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 184
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    move-result-object v3

    .line 191
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 194
    return-void

    .line 195
    :cond_6
    iget-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    .line 197
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->allowMaskMismatch()Z

    .line 200
    move-result v5

    .line 201
    if-nez v5, :cond_7

    .line 203
    iget-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    .line 205
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->expectMaskedFrames()Z

    .line 208
    move-result v5

    .line 209
    iget-boolean v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameMasked:Z

    .line 211
    if-eq v5, v13, :cond_7

    .line 213
    const-string v3, "received a frame that is not masked as expected"

    .line 215
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 218
    return-void

    .line 219
    :cond_7
    iget v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameOpcode:I

    .line 221
    const/4 v13, 0x7

    .line 222
    if-le v5, v13, :cond_b

    .line 224
    iget-boolean v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameFinalFlag:Z

    .line 226
    if-nez v13, :cond_8

    .line 228
    const-string v3, "fragmented control frame"

    .line 230
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 233
    return-void

    .line 234
    :cond_8
    iget v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLen1:I

    .line 236
    const/16 v14, 0x7d

    .line 238
    if-le v13, v14, :cond_9

    .line 240
    const-string v3, "control frame with payload length > 125 octets"

    .line 242
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 245
    return-void

    .line 246
    :cond_9
    if-eq v5, v11, :cond_a

    .line 248
    if-eq v5, v7, :cond_a

    .line 250
    if-eq v5, v6, :cond_a

    .line 252
    new-instance v3, Ljava/lang/StringBuilder;

    .line 254
    const-string v4, "control frame using reserved opcode "

    .line 256
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 259
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameOpcode:I

    .line 261
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    move-result-object v3

    .line 268
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 271
    return-void

    .line 272
    :cond_a
    if-ne v5, v11, :cond_e

    .line 274
    if-ne v13, v15, :cond_e

    .line 276
    const-string v3, "received close control frame with payload len 1"

    .line 278
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 281
    return-void

    .line 282
    :cond_b
    if-eqz v5, :cond_c

    .line 284
    if-eq v5, v15, :cond_c

    .line 286
    if-eq v5, v10, :cond_c

    .line 288
    new-instance v3, Ljava/lang/StringBuilder;

    .line 290
    const-string v4, "data frame using reserved opcode "

    .line 292
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 295
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameOpcode:I

    .line 297
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 300
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    move-result-object v3

    .line 304
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 307
    return-void

    .line 308
    :cond_c
    iget v13, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->fragmentedFramesCount:I

    .line 310
    if-nez v13, :cond_d

    .line 312
    if-nez v5, :cond_d

    .line 314
    const-string v3, "received continuation data frame outside fragmented message"

    .line 316
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 319
    return-void

    .line 320
    :cond_d
    if-eqz v13, :cond_e

    .line 322
    if-eqz v5, :cond_e

    .line 324
    const-string v3, "received non-continuation data frame while inside fragmented message"

    .line 326
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 329
    return-void

    .line 330
    :cond_e
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->READING_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 332
    iput-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 334
    :goto_3
    iget v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLen1:I

    .line 336
    const/16 v13, 0x7e

    .line 338
    const-string v14, "invalid data frame length (not using minimal length encoding)"

    .line 340
    if-ne v5, v13, :cond_10

    .line 342
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 345
    move-result v5

    .line 346
    if-ge v5, v10, :cond_f

    .line 348
    goto/16 :goto_6

    .line 350
    :cond_f
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedShort()I

    .line 353
    move-result v5

    .line 354
    int-to-long v12, v5

    .line 355
    iput-wide v12, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 357
    const-wide/16 v18, 0x7e

    .line 359
    cmp-long v5, v12, v18

    .line 361
    if-gez v5, :cond_14

    .line 363
    invoke-direct {v1, v0, v2, v14}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 366
    return-void

    .line 367
    :cond_10
    if-ne v5, v8, :cond_13

    .line 369
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 372
    move-result v5

    .line 373
    if-ge v5, v11, :cond_11

    .line 375
    goto/16 :goto_6

    .line 377
    :cond_11
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readLong()J

    .line 380
    move-result-wide v12

    .line 381
    iput-wide v12, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 383
    cmp-long v5, v12, v16

    .line 385
    if-gez v5, :cond_12

    .line 387
    const-string v3, "invalid data frame length (negative length)"

    .line 389
    invoke-direct {v1, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 392
    return-void

    .line 393
    :cond_12
    const-wide/32 v18, 0x10000

    .line 396
    cmp-long v5, v12, v18

    .line 398
    if-gez v5, :cond_14

    .line 400
    invoke-direct {v1, v0, v2, v14}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/String;)V

    .line 403
    return-void

    .line 404
    :cond_13
    int-to-long v12, v5

    .line 405
    iput-wide v12, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 407
    :cond_14
    iget-wide v12, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 409
    iget-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    .line 411
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->maxFramePayloadLength()I

    .line 414
    move-result v5

    .line 415
    int-to-long v10, v5

    .line 416
    cmp-long v5, v12, v10

    .line 418
    if-lez v5, :cond_15

    .line 420
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->MESSAGE_TOO_BIG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 422
    new-instance v4, Ljava/lang/StringBuilder;

    .line 424
    const-string v5, "Max frame length of "

    .line 426
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 429
    iget-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    .line 431
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->maxFramePayloadLength()I

    .line 434
    move-result v5

    .line 435
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 438
    const-string v5, " has been exceeded."

    .line 440
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 443
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 446
    move-result-object v4

    .line 447
    invoke-direct {v1, v0, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->protocolViolation(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;)V

    .line 450
    return-void

    .line 451
    :cond_15
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 453
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isTraceEnabled()Z

    .line 456
    move-result v10

    .line 457
    if-eqz v10, :cond_16

    .line 459
    iget-wide v10, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 461
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 464
    move-result-object v10

    .line 465
    const-string v11, "Decoding WebSocket Frame length={}"

    .line 467
    invoke-interface {v5, v11, v10}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->trace(Ljava/lang/String;Ljava/lang/Object;)V

    .line 470
    :cond_16
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->MASKING_KEY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 472
    iput-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 474
    :goto_4
    iget-boolean v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameMasked:Z

    .line 476
    if-eqz v5, :cond_18

    .line 478
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 481
    move-result v5

    .line 482
    if-ge v5, v9, :cond_17

    .line 484
    goto :goto_6

    .line 485
    :cond_17
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readInt()I

    .line 488
    move-result v5

    .line 489
    iput v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->mask:I

    .line 491
    :cond_18
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->PAYLOAD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 493
    iput-object v5, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 495
    :goto_5
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 498
    move-result v5

    .line 499
    int-to-long v9, v5

    .line 500
    iget-wide v11, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 502
    cmp-long v5, v9, v11

    .line 504
    if-gez v5, :cond_1a

    .line 506
    :cond_19
    :goto_6
    return-void

    .line 507
    :cond_1a
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 509
    cmp-long v9, v11, v16

    .line 511
    if-lez v9, :cond_1b

    .line 513
    :try_start_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 516
    move-result-object v9

    .line 517
    iget-wide v10, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 519
    invoke-static {v10, v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->toFrameLength(J)I

    .line 522
    move-result v10

    .line 523
    invoke-static {v9, v2, v10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 526
    move-result-object v5

    .line 527
    goto :goto_7

    .line 528
    :catchall_0
    move-exception v0

    .line 529
    goto/16 :goto_a

    .line 531
    :cond_1b
    :goto_7
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->READING_FIRST:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 533
    iput-object v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 535
    iget-boolean v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameMasked:Z

    .line 537
    iget-wide v9, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->framePayloadLength:J

    .line 539
    cmp-long v9, v9, v16

    .line 541
    if-lez v9, :cond_1c

    .line 543
    move v9, v15

    .line 544
    goto :goto_8

    .line 545
    :cond_1c
    const/4 v9, 0x0

    .line 546
    :goto_8
    and-int/2addr v2, v9

    .line 547
    if-eqz v2, :cond_1d

    .line 549
    invoke-direct {v1, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->unmask(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 552
    :cond_1d
    iget v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameOpcode:I

    .line 554
    if-ne v2, v7, :cond_1e

    .line 556
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/PingWebSocketFrame;

    .line 558
    iget-boolean v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameFinalFlag:Z

    .line 560
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 562
    invoke-direct {v0, v2, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/PingWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 565
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 568
    return-void

    .line 569
    :cond_1e
    if-ne v2, v6, :cond_1f

    .line 571
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/PongWebSocketFrame;

    .line 573
    iget-boolean v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameFinalFlag:Z

    .line 575
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 577
    invoke-direct {v0, v2, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/PongWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 580
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 583
    return-void

    .line 584
    :cond_1f
    const/16 v14, 0x8

    .line 586
    if-ne v2, v14, :cond_20

    .line 588
    iput-boolean v15, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->receivedClosingHandshake:Z

    .line 590
    invoke-virtual {v1, v0, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->checkCloseFrameBody(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 593
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CloseWebSocketFrame;

    .line 595
    iget-boolean v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameFinalFlag:Z

    .line 597
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 599
    invoke-direct {v0, v2, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CloseWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 602
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 605
    return-void

    .line 606
    :cond_20
    iget-boolean v0, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameFinalFlag:Z

    .line 608
    if-eqz v0, :cond_21

    .line 610
    const/4 v6, 0x0

    .line 611
    iput v6, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->fragmentedFramesCount:I

    .line 613
    goto :goto_9

    .line 614
    :cond_21
    iget v6, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->fragmentedFramesCount:I

    .line 616
    add-int/2addr v6, v15

    .line 617
    iput v6, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->fragmentedFramesCount:I

    .line 619
    :goto_9
    if-ne v2, v15, :cond_22

    .line 621
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    .line 623
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 625
    invoke-direct {v2, v0, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 628
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 631
    return-void

    .line 632
    :cond_22
    const/4 v8, 0x2

    .line 633
    if-ne v2, v8, :cond_23

    .line 635
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    .line 637
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 639
    invoke-direct {v2, v0, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 642
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 645
    return-void

    .line 646
    :cond_23
    if-nez v2, :cond_24

    .line 648
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/ContinuationWebSocketFrame;

    .line 650
    iget v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameRsv:I

    .line 652
    invoke-direct {v2, v0, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/ContinuationWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 655
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 658
    return-void

    .line 659
    :cond_24
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 661
    new-instance v2, Ljava/lang/StringBuilder;

    .line 663
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 666
    iget v3, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;->frameOpcode:I

    .line 668
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 671
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 674
    move-result-object v2

    .line 675
    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 678
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 679
    :goto_a
    if-eqz v5, :cond_25

    .line 681
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 684
    :cond_25
    throw v0

    .line 46
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
