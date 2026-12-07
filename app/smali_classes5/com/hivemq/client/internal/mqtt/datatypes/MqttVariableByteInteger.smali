.class public final Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;
.super Ljava/lang/Object;
.source "MqttVariableByteInteger.java"


# static fields
.field private static final CONTINUATION_BIT_MASK:I = 0x80

.field public static final FOUR_BYTES_MAX_VALUE:I = 0xfffffff

.field public static final MAXIMUM_PACKET_SIZE_LIMIT:I = 0x10000004

.field private static final MAX_SHIFT:I = 0x15

.field public static final NOT_ENOUGH_BYTES:I = -0x1

.field public static final NOT_MINIMUM_BYTES:I = -0x3

.field private static final ONE_BYTE_MAX_VALUE:I = 0x7f

.field private static final THREE_BYTES_MAX_VALUE:I = 0x1fffff

.field public static final TOO_LARGE:I = -0x2

.field private static final TWO_BYTES_MAX_VALUE:I = 0x3fff

.field private static final VALUE_BITS:B = 0x7t

.field private static final VALUE_MASK:I = 0x7f


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 4
    .param p0    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :cond_0
    const/16 v2, 0x15

    .line 5
    if-le v0, v2, :cond_1

    .line 7
    const/4 p0, -0x2

    .line 8
    return p0

    .line 9
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_2

    .line 15
    const/4 p0, -0x1

    .line 16
    return p0

    .line 17
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 20
    move-result v2

    .line 21
    and-int/lit8 v3, v2, 0x7f

    .line 23
    shl-int/2addr v3, v0

    .line 24
    add-int/2addr v1, v3

    .line 25
    add-int/lit8 v0, v0, 0x7

    .line 27
    int-to-byte v0, v0

    .line 28
    and-int/lit16 v3, v2, 0x80

    .line 30
    if-nez v3, :cond_0

    .line 32
    const/4 p0, 0x7

    .line 33
    if-le v0, p0, :cond_3

    .line 35
    if-nez v2, :cond_3

    .line 37
    const/4 p0, -0x3

    .line 38
    return p0

    .line 39
    :cond_3
    return v1
.end method

.method public static encode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    :cond_0
    and-int/lit8 v0, p0, 0x7f

    .line 3
    ushr-int/lit8 p0, p0, 0x7

    .line 5
    if-lez p0, :cond_1

    .line 7
    or-int/lit16 v0, v0, 0x80

    .line 9
    :cond_1
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    if-gtz p0, :cond_0

    .line 14
    return-void
.end method

.method public static encodedLength(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x7f

    .line 3
    if-le p0, v0, :cond_2

    .line 5
    const/16 v0, 0x3fff

    .line 7
    if-le p0, v0, :cond_1

    .line 9
    const v0, 0x1fffff

    .line 12
    if-le p0, v0, :cond_0

    .line 14
    const/4 p0, 0x4

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x3

    .line 17
    return p0

    .line 18
    :cond_1
    const/4 p0, 0x2

    .line 19
    return p0

    .line 20
    :cond_2
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public static isInRange(I)Z
    .locals 1

    .prologue
    .line 1
    if-ltz p0, :cond_0

    .line 3
    const v0, 0xfffffff

    .line 6
    if-gt p0, v0, :cond_0

    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method
