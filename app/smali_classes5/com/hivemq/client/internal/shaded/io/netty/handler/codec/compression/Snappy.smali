.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;
.super Ljava/lang/Object;
.source "Snappy.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;
    }
.end annotation


# static fields
.field private static final COPY_1_BYTE_OFFSET:I = 0x1

.field private static final COPY_2_BYTE_OFFSET:I = 0x2

.field private static final COPY_4_BYTE_OFFSET:I = 0x3

.field private static final LITERAL:I = 0x0

.field private static final MAX_HT_SIZE:I = 0x4000

.field private static final MIN_COMPRESSIBLE_BYTES:I = 0xf

.field private static final NOT_ENOUGH_INPUT:I = -0x1

.field private static final PREAMBLE_NOT_FULL:I = -0x1


# instance fields
.field private state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

.field private tag:B

.field private written:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_PREAMBLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 8
    return-void
.end method

.method private static bitsToEncode(I)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    shr-int/lit8 p0, p0, 0x1

    .line 8
    if-eqz p0, :cond_0

    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return v0
.end method

.method static calculateChecksum(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v0

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v1

    invoke-static {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->calculateChecksum(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I

    move-result p0

    return p0
.end method

.method static calculateChecksum(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Crc32c;

    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Crc32c;-><init>()V

    .line 3
    :try_start_0
    invoke-virtual {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->update(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 4
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Crc32c;->getValue()J

    move-result-wide p0

    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->maskChecksum(J)I

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Crc32c;->reset()V

    return p0

    :catchall_0
    move-exception p0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Crc32c;->reset()V

    .line 6
    throw p0
.end method

.method private static decodeCopyWith1ByteOffset(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 12
    move-result v0

    .line 13
    and-int/lit8 v1, p0, 0x1c

    .line 15
    shr-int/lit8 v1, v1, 0x2

    .line 17
    add-int/lit8 v1, v1, 0x4

    .line 19
    and-int/lit16 p0, p0, 0xe0

    .line 21
    shl-int/lit8 p0, p0, 0x8

    .line 23
    shr-int/lit8 p0, p0, 0x5

    .line 25
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    .line 28
    move-result p1

    .line 29
    or-int/2addr p0, p1

    .line 30
    invoke-static {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->validateOffset(II)V

    .line 33
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 36
    if-ge p0, v1, :cond_2

    .line 38
    div-int p1, v1, p0

    .line 40
    :goto_0
    if-lez p1, :cond_1

    .line 42
    sub-int p3, v0, p0

    .line 44
    invoke-virtual {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 47
    invoke-virtual {p2, p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 50
    add-int/lit8 p1, p1, -0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    rem-int p1, v1, p0

    .line 55
    if-eqz p1, :cond_3

    .line 57
    sub-int/2addr v0, p0

    .line 58
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 61
    invoke-virtual {p2, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    sub-int/2addr v0, p0

    .line 66
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 69
    invoke-virtual {p2, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 72
    :cond_3
    :goto_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 75
    return v1
.end method

.method private static decodeCopyWith2ByteOffset(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    const/4 p0, -0x1

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 13
    move-result v0

    .line 14
    shr-int/2addr p0, v1

    .line 15
    and-int/lit8 p0, p0, 0x3f

    .line 17
    add-int/lit8 p0, p0, 0x1

    .line 19
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedShortLE()I

    .line 22
    move-result p1

    .line 23
    invoke-static {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->validateOffset(II)V

    .line 26
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 29
    if-ge p1, p0, :cond_2

    .line 31
    div-int p3, p0, p1

    .line 33
    :goto_0
    if-lez p3, :cond_1

    .line 35
    sub-int v1, v0, p1

    .line 37
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 40
    invoke-virtual {p2, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 43
    add-int/lit8 p3, p3, -0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    rem-int p3, p0, p1

    .line 48
    if-eqz p3, :cond_3

    .line 50
    sub-int/2addr v0, p1

    .line 51
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 54
    invoke-virtual {p2, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    sub-int/2addr v0, p1

    .line 59
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 62
    invoke-virtual {p2, p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 65
    :cond_3
    :goto_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 68
    return p0
.end method

.method private static decodeCopyWith4ByteOffset(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    const/4 p0, -0x1

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 13
    move-result v0

    .line 14
    shr-int/lit8 p0, p0, 0x2

    .line 16
    and-int/lit8 p0, p0, 0x3f

    .line 18
    add-int/lit8 p0, p0, 0x1

    .line 20
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readIntLE()I

    .line 23
    move-result p1

    .line 24
    invoke-static {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->validateOffset(II)V

    .line 27
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 30
    if-ge p1, p0, :cond_2

    .line 32
    div-int p3, p0, p1

    .line 34
    :goto_0
    if-lez p3, :cond_1

    .line 36
    sub-int v1, v0, p1

    .line 38
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 41
    invoke-virtual {p2, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 44
    add-int/lit8 p3, p3, -0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    rem-int p3, p0, p1

    .line 49
    if-eqz p3, :cond_3

    .line 51
    sub-int/2addr v0, p1

    .line 52
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 55
    invoke-virtual {p2, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    sub-int/2addr v0, p1

    .line 60
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 63
    invoke-virtual {p2, p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 66
    :cond_3
    :goto_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 69
    return p0
.end method

.method static decodeLiteral(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    const/4 v0, 0x2

    .line 5
    shr-int/2addr p0, v0

    .line 6
    and-int/lit8 p0, p0, 0x3f

    .line 8
    const/4 v1, -0x1

    .line 9
    packed-switch p0, :pswitch_data_0

    .line 12
    goto :goto_0

    .line 13
    :pswitch_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 16
    move-result p0

    .line 17
    const/4 v0, 0x4

    .line 18
    if-ge p0, v0, :cond_0

    .line 20
    return v1

    .line 21
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readIntLE()I

    .line 24
    move-result p0

    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 29
    move-result p0

    .line 30
    const/4 v0, 0x3

    .line 31
    if-ge p0, v0, :cond_1

    .line 33
    return v1

    .line 34
    :cond_1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedMediumLE()I

    .line 37
    move-result p0

    .line 38
    goto :goto_0

    .line 39
    :pswitch_2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 42
    move-result p0

    .line 43
    if-ge p0, v0, :cond_2

    .line 45
    return v1

    .line 46
    :cond_2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedShortLE()I

    .line 49
    move-result p0

    .line 50
    goto :goto_0

    .line 51
    :pswitch_3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_3

    .line 57
    return v1

    .line 58
    :cond_3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    .line 61
    move-result p0

    .line 62
    :goto_0
    add-int/lit8 p0, p0, 0x1

    .line 64
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 67
    move-result v0

    .line 68
    if-ge v0, p0, :cond_4

    .line 70
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 73
    return v1

    .line 74
    :cond_4
    invoke-virtual {p2, p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 77
    return p0

    .line 9
    nop

    :pswitch_data_0
    .packed-switch 0x3c
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static encodeCopy(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 2

    .prologue
    .line 1
    :goto_0
    const/16 v0, 0x44

    .line 3
    const/16 v1, 0x40

    .line 5
    if-lt p2, v0, :cond_0

    .line 7
    invoke-static {p0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->encodeCopyWithOffset(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 10
    add-int/lit8 p2, p2, -0x40

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-le p2, v1, :cond_1

    .line 15
    const/16 v0, 0x3c

    .line 17
    invoke-static {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->encodeCopyWithOffset(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 20
    add-int/lit8 p2, p2, -0x3c

    .line 22
    :cond_1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->encodeCopyWithOffset(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 25
    return-void
.end method

.method private static encodeCopyWithOffset(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    if-ge p2, v0, :cond_0

    .line 5
    const/16 v0, 0x800

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    add-int/lit8 p2, p2, -0x4

    .line 11
    shl-int/lit8 p2, p2, 0x2

    .line 13
    or-int/lit8 p2, p2, 0x1

    .line 15
    shr-int/lit8 v0, p1, 0x8

    .line 17
    shl-int/lit8 v0, v0, 0x5

    .line 19
    or-int/2addr p2, v0

    .line 20
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    and-int/lit16 p1, p1, 0xff

    .line 25
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 28
    return-void

    .line 29
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 31
    shl-int/lit8 p2, p2, 0x2

    .line 33
    or-int/lit8 p2, p2, 0x2

    .line 35
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 38
    and-int/lit16 p2, p1, 0xff

    .line 40
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 43
    shr-int/lit8 p1, p1, 0x8

    .line 45
    and-int/lit16 p1, p1, 0xff

    .line 47
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 50
    return-void
.end method

.method static encodeLiteral(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x3d

    .line 3
    if-ge p2, v0, :cond_0

    .line 5
    add-int/lit8 v0, p2, -0x1

    .line 7
    shl-int/lit8 v0, v0, 0x2

    .line 9
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    add-int/lit8 v0, p2, -0x1

    .line 15
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->bitsToEncode(I)I

    .line 18
    move-result v1

    .line 19
    div-int/lit8 v1, v1, 0x8

    .line 21
    add-int/lit8 v2, v1, 0x1

    .line 23
    add-int/lit8 v1, v1, 0x3c

    .line 25
    shl-int/lit8 v1, v1, 0x2

    .line 27
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    if-ge v1, v2, :cond_1

    .line 33
    mul-int/lit8 v3, v1, 0x8

    .line 35
    shr-int v3, v0, v3

    .line 37
    and-int/lit16 v3, v3, 0xff

    .line 39
    invoke-virtual {p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    :goto_1
    invoke-virtual {p1, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 48
    return-void
.end method

.method private static findMatchingLength(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    add-int/lit8 v1, p3, -0x4

    .line 4
    if-gt p2, v1, :cond_0

    .line 6
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 9
    move-result v1

    .line 10
    add-int v2, p1, v0

    .line 12
    invoke-virtual {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 15
    move-result v2

    .line 16
    if-ne v1, v2, :cond_0

    .line 18
    add-int/lit8 p2, p2, 0x4

    .line 20
    add-int/lit8 v0, v0, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    :goto_1
    if-ge p2, p3, :cond_1

    .line 25
    add-int v1, p1, v0

    .line 27
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 30
    move-result v1

    .line 31
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 34
    move-result v2

    .line 35
    if-ne v1, v2, :cond_1

    .line 37
    add-int/lit8 p2, p2, 0x1

    .line 39
    add-int/lit8 v0, v0, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    return v0
.end method

.method private static getHashTable(I)[S
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x100

    .line 3
    :goto_0
    const/16 v1, 0x4000

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    if-ge v0, p0, :cond_0

    .line 9
    shl-int/lit8 v0, v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-array p0, v0, [S

    .line 14
    return-object p0
.end method

.method private static hash(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 4
    move-result p0

    .line 5
    const p1, 0x1e35a7bd

    .line 8
    mul-int/2addr p0, p1

    .line 9
    ushr-int/2addr p0, p2

    .line 10
    return p0
.end method

.method static maskChecksum(J)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0xf

    .line 3
    shr-long v0, p0, v0

    .line 5
    const/16 v2, 0x11

    .line 7
    shl-long/2addr p0, v2

    .line 8
    or-long/2addr p0, v0

    .line 9
    const-wide/32 v0, -0x5d7d1528

    .line 12
    add-long/2addr p0, v0

    .line 13
    long-to-int p0, p0

    .line 14
    return p0
.end method

.method private static readPreamble(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 7
    move-result v3

    .line 8
    if-eqz v3, :cond_2

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    .line 13
    move-result v3

    .line 14
    and-int/lit8 v4, v3, 0x7f

    .line 16
    add-int/lit8 v5, v2, 0x1

    .line 18
    mul-int/lit8 v2, v2, 0x7

    .line 20
    shl-int v2, v4, v2

    .line 22
    or-int/2addr v1, v2

    .line 23
    and-int/lit16 v2, v3, 0x80

    .line 25
    if-nez v2, :cond_0

    .line 27
    return v1

    .line 28
    :cond_0
    const/4 v2, 0x4

    .line 29
    if-ge v5, v2, :cond_1

    .line 31
    move v2, v5

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 35
    const-string v0, "Preamble is greater than 4 bytes"

    .line 37
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 40
    throw p0

    .line 41
    :cond_2
    return v0
.end method

.method static validateChecksum(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v0

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v1

    invoke-static {p0, p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->validateChecksum(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    return-void
.end method

.method static validateChecksum(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 1

    .prologue
    .line 2
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->calculateChecksum(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I

    move-result p1

    if-ne p1, p0, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "mismatching checksum: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " (expected: "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method private static validateOffset(II)V
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    if-ltz p0, :cond_1

    .line 5
    if-gt p0, p1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 10
    const-string p1, "Offset exceeds size of chunk"

    .line 12
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 15
    throw p0

    .line 16
    :cond_1
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 18
    const-string p1, "Offset is greater than maximum value supported by this implementation"

    .line 20
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p0

    .line 24
    :cond_2
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 26
    const-string p1, "Offset is less than minimum permissible value"

    .line 28
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p0
.end method


# virtual methods
.method public decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 6

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_c

    .line 7
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$1;->$SwitchMap$io$netty$handler$codec$compression$Snappy$State:[I

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result v1

    .line 15
    aget v0, v0, v1

    .line 17
    const/4 v1, 0x2

    .line 18
    const/4 v2, 0x1

    .line 19
    const/4 v3, -0x1

    .line 20
    const/4 v4, 0x3

    .line 21
    if-eq v0, v2, :cond_5

    .line 23
    if-eq v0, v1, :cond_8

    .line 25
    if-eq v0, v4, :cond_4

    .line 27
    const/4 v5, 0x4

    .line 28
    if-eq v0, v5, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->tag:B

    .line 33
    and-int/lit8 v5, v0, 0x3

    .line 35
    if-eq v5, v2, :cond_3

    .line 37
    if-eq v5, v1, :cond_2

    .line 39
    if-eq v5, v4, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 44
    invoke-static {v0, p1, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->decodeCopyWith4ByteOffset(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 47
    move-result v0

    .line 48
    if-eq v0, v3, :cond_c

    .line 50
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 52
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 54
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 56
    add-int/2addr v1, v0

    .line 57
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 62
    invoke-static {v0, p1, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->decodeCopyWith2ByteOffset(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 65
    move-result v0

    .line 66
    if-eq v0, v3, :cond_c

    .line 68
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 70
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 72
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 74
    add-int/2addr v1, v0

    .line 75
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 80
    invoke-static {v0, p1, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->decodeCopyWith1ByteOffset(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 83
    move-result v0

    .line 84
    if-eq v0, v3, :cond_c

    .line 86
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 88
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 90
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 92
    add-int/2addr v1, v0

    .line 93
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 95
    goto :goto_0

    .line 96
    :cond_4
    iget-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->tag:B

    .line 98
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->decodeLiteral(BLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 101
    move-result v0

    .line 102
    if-eq v0, v3, :cond_c

    .line 104
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 106
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 108
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 110
    add-int/2addr v1, v0

    .line 111
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 113
    goto :goto_0

    .line 114
    :cond_5
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->readPreamble(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 117
    move-result v0

    .line 118
    if-ne v0, v3, :cond_6

    .line 120
    goto :goto_1

    .line 121
    :cond_6
    if-nez v0, :cond_7

    .line 123
    goto :goto_1

    .line 124
    :cond_7
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 127
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 129
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 131
    :cond_8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 134
    move-result v0

    .line 135
    if-nez v0, :cond_9

    .line 137
    goto :goto_1

    .line 138
    :cond_9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 141
    move-result v0

    .line 142
    iput-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->tag:B

    .line 144
    and-int/2addr v0, v4

    .line 145
    if-eqz v0, :cond_b

    .line 147
    if-eq v0, v2, :cond_a

    .line 149
    if-eq v0, v1, :cond_a

    .line 151
    if-eq v0, v4, :cond_a

    .line 153
    goto/16 :goto_0

    .line 155
    :cond_a
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_COPY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 157
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 159
    goto/16 :goto_0

    .line 161
    :cond_b
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_LITERAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 163
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 165
    goto/16 :goto_0

    .line 167
    :cond_c
    :goto_1
    return-void
.end method

.method public encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V
    .locals 12

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    mul-int/lit8 v1, v0, 0x7

    .line 4
    ushr-int v1, p3, v1

    .line 6
    and-int/lit8 v2, v1, -0x80

    .line 8
    if-eqz v2, :cond_0

    .line 10
    and-int/lit8 v1, v1, 0x7f

    .line 12
    or-int/lit16 v1, v1, 0x80

    .line 14
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 26
    move-result v0

    .line 27
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->getHashTable(I)[S

    .line 30
    move-result-object v1

    .line 31
    array-length v2, v1

    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    .line 35
    move-result v2

    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 38
    sub-int v3, p3, v0

    .line 40
    const/16 v4, 0xf

    .line 42
    if-lt v3, v4, :cond_5

    .line 44
    add-int/lit8 v3, v0, 0x1

    .line 46
    invoke-static {p1, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->hash(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I

    .line 49
    move-result v4

    .line 50
    move v5, v0

    .line 51
    :goto_1
    const/16 v6, 0x20

    .line 53
    :goto_2
    add-int/lit8 v7, v6, 0x1

    .line 55
    shr-int/lit8 v6, v6, 0x5

    .line 57
    add-int/2addr v6, v3

    .line 58
    add-int/lit8 v8, p3, -0x4

    .line 60
    if-le v6, v8, :cond_1

    .line 62
    :goto_3
    move v0, v5

    .line 63
    goto :goto_5

    .line 64
    :cond_1
    invoke-static {p1, v6, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->hash(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I

    .line 67
    move-result v9

    .line 68
    aget-short v10, v1, v4

    .line 70
    add-int/2addr v10, v0

    .line 71
    sub-int v11, v3, v0

    .line 73
    int-to-short v11, v11

    .line 74
    aput-short v11, v1, v4

    .line 76
    invoke-virtual {p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 79
    move-result v4

    .line 80
    invoke-virtual {p1, v10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 83
    move-result v11

    .line 84
    if-ne v4, v11, :cond_4

    .line 86
    sub-int v4, v3, v5

    .line 88
    invoke-static {p1, p2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->encodeLiteral(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    .line 91
    :goto_4
    add-int/lit8 v4, v10, 0x4

    .line 93
    add-int/lit8 v5, v3, 0x4

    .line 95
    invoke-static {p1, v4, v5, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->findMatchingLength(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)I

    .line 98
    move-result v4

    .line 99
    add-int/lit8 v4, v4, 0x4

    .line 101
    add-int v5, v3, v4

    .line 103
    sub-int/2addr v3, v10

    .line 104
    invoke-static {p2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->encodeCopy(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 107
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 110
    move-result v3

    .line 111
    add-int/2addr v3, v4

    .line 112
    invoke-virtual {p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 115
    add-int/lit8 v3, v5, -0x1

    .line 117
    if-lt v5, v8, :cond_2

    .line 119
    goto :goto_3

    .line 120
    :cond_2
    invoke-static {p1, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->hash(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I

    .line 123
    move-result v3

    .line 124
    sub-int v4, v5, v0

    .line 126
    add-int/lit8 v6, v4, -0x1

    .line 128
    int-to-short v6, v6

    .line 129
    aput-short v6, v1, v3

    .line 131
    invoke-static {p1, v5, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->hash(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I

    .line 134
    move-result v3

    .line 135
    aget-short v6, v1, v3

    .line 137
    add-int v10, v0, v6

    .line 139
    int-to-short v4, v4

    .line 140
    aput-short v4, v1, v3

    .line 142
    invoke-virtual {p1, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 145
    move-result v3

    .line 146
    invoke-virtual {p1, v10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getInt(I)I

    .line 149
    move-result v4

    .line 150
    if-eq v3, v4, :cond_3

    .line 152
    add-int/lit8 v3, v5, 0x1

    .line 154
    invoke-static {p1, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->hash(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)I

    .line 157
    move-result v4

    .line 158
    add-int/lit8 v3, v5, 0x1

    .line 160
    goto :goto_1

    .line 161
    :cond_3
    move v3, v5

    .line 162
    goto :goto_4

    .line 163
    :cond_4
    move v3, v6

    .line 164
    move v6, v7

    .line 165
    move v4, v9

    .line 166
    goto :goto_2

    .line 167
    :cond_5
    :goto_5
    if-ge v0, p3, :cond_6

    .line 169
    sub-int/2addr p3, v0

    .line 170
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->encodeLiteral(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    .line 173
    :cond_6
    return-void
.end method

.method getPreamble(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_PREAMBLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 10
    move-result v0

    .line 11
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->readPreamble(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 14
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 18
    return v1

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    throw v1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public reset()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_PREAMBLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 3
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->state:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->tag:B

    .line 8
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->written:I

    .line 10
    return-void
.end method
