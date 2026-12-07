.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeadersEncoder;
.super Ljava/lang/Object;
.source "HttpHeadersEncoder.java"


# static fields
.field private static final COLON_AND_SPACE_SHORT:I = 0x3a20


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static encoderHeader(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 8
    move-result v1

    .line 9
    add-int v2, v0, v1

    .line 11
    add-int/lit8 v2, v2, 0x4

    .line 13
    invoke-virtual {p2, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 19
    move-result v2

    .line 20
    invoke-static {p2, v2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeadersEncoder;->writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/lang/CharSequence;)V

    .line 23
    add-int/2addr v2, v0

    .line 24
    const/16 p0, 0x3a20

    .line 26
    invoke-static {p2, v2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->setShortBE(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 29
    add-int/lit8 v2, v2, 0x2

    .line 31
    invoke-static {p2, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeadersEncoder;->writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/lang/CharSequence;)V

    .line 34
    add-int/2addr v2, v1

    .line 35
    const/16 p0, 0xd0a

    .line 37
    invoke-static {p2, v2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->setShortBE(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 40
    add-int/lit8 v2, v2, 0x2

    .line 42
    invoke-virtual {p2, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 45
    return-void
.end method

.method private static writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/lang/CharSequence;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 12
    move-result p2

    .line 13
    invoke-static {v0, v1, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->copy(Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 16
    return-void

    .line 17
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    .line 19
    invoke-virtual {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 22
    return-void
.end method
