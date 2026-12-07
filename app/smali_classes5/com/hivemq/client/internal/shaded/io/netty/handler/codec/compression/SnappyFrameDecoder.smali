.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.source "SnappyFrameDecoder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;
    }
.end annotation


# static fields
.field private static final MAX_COMPRESSED_CHUNK_SIZE:I = 0xffffff

.field private static final MAX_DECOMPRESSED_DATA_SIZE:I = 0x10000

.field private static final MAX_UNCOMPRESSED_DATA_SIZE:I = 0x10004

.field private static final SNAPPY_IDENTIFIER_LEN:I = 0x6


# instance fields
.field private corrupted:Z

.field private numBytesToSkip:I

.field private final snappy:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;

.field private started:Z

.field private final validateChecksums:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;-><init>()V

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;

    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->snappy:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;

    .line 4
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->validateChecksums:Z

    return-void
.end method

.method private static checkByte(BB)V
    .locals 0

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 6
    const-string p1, "Unexpected stream identifier contents. Mismatched snappy protocol version?"

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 11
    throw p0
.end method

.method private static mapChunkType(B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;
    .locals 1

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;->COMPRESSED_DATA:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;

    .line 5
    return-object p0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p0, v0, :cond_1

    .line 9
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;->UNCOMPRESSED_DATA:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;

    .line 11
    return-object p0

    .line 12
    :cond_1
    const/4 v0, -0x1

    .line 13
    if-ne p0, v0, :cond_2

    .line 15
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;->STREAM_IDENTIFIER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;

    .line 17
    return-object p0

    .line 18
    :cond_2
    const/16 v0, 0x80

    .line 20
    and-int/2addr p0, v0

    .line 21
    if-ne p0, v0, :cond_3

    .line 23
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;->RESERVED_SKIPPABLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;

    .line 25
    return-object p0

    .line 26
    :cond_3
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;->RESERVED_UNSKIPPABLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;

    .line 28
    return-object p0
.end method


# virtual methods
.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 9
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
    const-string v0, "Unexpected length of stream identifier: "

    .line 3
    const-string v1, "Found reserved unskippable chunk type: 0x"

    .line 5
    iget-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->corrupted:Z

    .line 7
    if-eqz v2, :cond_0

    .line 9
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    return-void

    .line 17
    :cond_0
    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->numBytesToSkip:I

    .line 19
    if-eqz v2, :cond_1

    .line 21
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 24
    move-result p1

    .line 25
    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    .line 28
    move-result p1

    .line 29
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 32
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->numBytesToSkip:I

    .line 34
    sub-int/2addr p2, p1

    .line 35
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->numBytesToSkip:I

    .line 37
    return-void

    .line 38
    :cond_1
    const/4 v2, 0x1

    .line 39
    :try_start_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 42
    move-result v3

    .line 43
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 46
    move-result v4

    .line 47
    const/4 v5, 0x4

    .line 48
    if-ge v4, v5, :cond_2

    .line 50
    goto/16 :goto_3

    .line 52
    :cond_2
    invoke-virtual {p2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getUnsignedByte(I)S

    .line 55
    move-result v6

    .line 56
    int-to-byte v7, v6

    .line 57
    invoke-static {v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->mapChunkType(B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType;

    .line 60
    move-result-object v7

    .line 61
    add-int/2addr v3, v2

    .line 62
    invoke-virtual {p2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getUnsignedMediumLE(I)I

    .line 65
    move-result v3

    .line 66
    sget-object v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder$1;->$SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType:[I

    .line 68
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 71
    move-result v7

    .line 72
    aget v7, v8, v7

    .line 74
    const/4 v8, 0x5

    .line 75
    if-eq v7, v2, :cond_12

    .line 77
    const/4 v0, 0x2

    .line 78
    if-eq v7, v0, :cond_10

    .line 80
    const/4 v0, 0x3

    .line 81
    if-eq v7, v0, :cond_f

    .line 83
    if-eq v7, v5, :cond_a

    .line 85
    if-eq v7, v8, :cond_3

    .line 87
    goto/16 :goto_3

    .line 89
    :cond_3
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->started:Z

    .line 91
    if-eqz v0, :cond_9

    .line 93
    const v0, 0xffffff

    .line 96
    if-gt v3, v0, :cond_8

    .line 98
    add-int/lit8 v0, v3, 0x4

    .line 100
    if-ge v4, v0, :cond_4

    .line 102
    goto/16 :goto_3

    .line 104
    :cond_4
    invoke-virtual {p2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 107
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readIntLE()I

    .line 110
    move-result v0

    .line 111
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->snappy:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;

    .line 113
    invoke-virtual {v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->getPreamble(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 116
    move-result v1

    .line 117
    const/high16 v4, 0x10000

    .line 119
    if-gt v1, v4, :cond_7

    .line 121
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 124
    move-result-object p1

    .line 125
    invoke-interface {p1, v1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->buffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 128
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    :try_start_1
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->validateChecksums:Z

    .line 131
    if-eqz v1, :cond_5

    .line 133
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 136
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 137
    :try_start_2
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 140
    move-result v4

    .line 141
    add-int/2addr v4, v3

    .line 142
    sub-int/2addr v4, v5

    .line 143
    invoke-virtual {p2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 146
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->snappy:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;

    .line 148
    invoke-virtual {v3, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 151
    :try_start_3
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 154
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 157
    move-result p2

    .line 158
    const/4 v1, 0x0

    .line 159
    invoke-static {v0, p1, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->validateChecksum(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 162
    goto :goto_0

    .line 163
    :catchall_0
    move-exception p2

    .line 164
    goto :goto_1

    .line 165
    :catchall_1
    move-exception p3

    .line 166
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 169
    throw p3

    .line 170
    :cond_5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->snappy:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;

    .line 172
    sub-int/2addr v3, v5

    .line 173
    invoke-virtual {p2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 176
    move-result-object p2

    .line 177
    invoke-virtual {v0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 180
    :goto_0
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 183
    :try_start_4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->snappy:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;

    .line 185
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->reset()V

    .line 188
    return-void

    .line 189
    :catch_0
    move-exception p1

    .line 190
    goto/16 :goto_4

    .line 192
    :goto_1
    if-eqz p1, :cond_6

    .line 194
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 197
    :cond_6
    throw p2

    .line 198
    :cond_7
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 200
    const-string p2, "Received COMPRESSED_DATA that contains uncompressed data that exceeds 65536 bytes"

    .line 202
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 205
    throw p1

    .line 206
    :cond_8
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 208
    const-string p2, "Received COMPRESSED_DATA that contains chunk that exceeds 16777215 bytes"

    .line 210
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 213
    throw p1

    .line 214
    :cond_9
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 216
    const-string p2, "Received COMPRESSED_DATA tag before STREAM_IDENTIFIER"

    .line 218
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 221
    throw p1

    .line 222
    :cond_a
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->started:Z

    .line 224
    if-eqz p1, :cond_e

    .line 226
    const p1, 0x10004

    .line 229
    if-gt v3, p1, :cond_d

    .line 231
    add-int/lit8 p1, v3, 0x4

    .line 233
    if-ge v4, p1, :cond_b

    .line 235
    goto :goto_3

    .line 236
    :cond_b
    invoke-virtual {p2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 239
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->validateChecksums:Z

    .line 241
    if-eqz p1, :cond_c

    .line 243
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readIntLE()I

    .line 246
    move-result p1

    .line 247
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 250
    move-result v0

    .line 251
    add-int/lit8 v1, v3, -0x4

    .line 253
    invoke-static {p1, p2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;->validateChecksum(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 256
    goto :goto_2

    .line 257
    :cond_c
    invoke-virtual {p2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 260
    :goto_2
    sub-int/2addr v3, v5

    .line 261
    invoke-virtual {p2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 264
    move-result-object p1

    .line 265
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 268
    return-void

    .line 269
    :cond_d
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 271
    const-string p2, "Received UNCOMPRESSED_DATA larger than 65540 bytes"

    .line 273
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 276
    throw p1

    .line 277
    :cond_e
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 279
    const-string p2, "Received UNCOMPRESSED_DATA tag before STREAM_IDENTIFIER"

    .line 281
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 284
    throw p1

    .line 285
    :cond_f
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 287
    new-instance p2, Ljava/lang/StringBuilder;

    .line 289
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 292
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 295
    move-result-object p3

    .line 296
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    move-result-object p2

    .line 303
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 306
    throw p1

    .line 307
    :cond_10
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->started:Z

    .line 309
    if-eqz p1, :cond_11

    .line 311
    invoke-virtual {p2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 314
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 317
    move-result p1

    .line 318
    invoke-static {v3, p1}, Ljava/lang/Math;->min(II)I

    .line 321
    move-result p1

    .line 322
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 325
    if-eq p1, v3, :cond_13

    .line 327
    sub-int/2addr v3, p1

    .line 328
    iput v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->numBytesToSkip:I

    .line 330
    return-void

    .line 331
    :cond_11
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 333
    const-string p2, "Received RESERVED_SKIPPABLE tag before STREAM_IDENTIFIER"

    .line 335
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 338
    throw p1

    .line 339
    :cond_12
    const/4 p1, 0x6

    .line 340
    if-ne v3, p1, :cond_15

    .line 342
    const/16 p3, 0xa

    .line 344
    if-ge v4, p3, :cond_14

    .line 346
    :cond_13
    :goto_3
    return-void

    .line 347
    :cond_14
    invoke-virtual {p2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 350
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 353
    move-result p3

    .line 354
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 357
    add-int/lit8 p1, p3, 0x1

    .line 359
    invoke-virtual {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 362
    move-result v0

    .line 363
    const/16 v1, 0x73

    .line 365
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->checkByte(BB)V

    .line 368
    add-int/lit8 v0, p3, 0x2

    .line 370
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 373
    move-result p1

    .line 374
    const/16 v1, 0x4e

    .line 376
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->checkByte(BB)V

    .line 379
    add-int/lit8 p1, p3, 0x3

    .line 381
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 384
    move-result v0

    .line 385
    const/16 v1, 0x61

    .line 387
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->checkByte(BB)V

    .line 390
    add-int/lit8 v0, p3, 0x4

    .line 392
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 395
    move-result p1

    .line 396
    const/16 v1, 0x50

    .line 398
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->checkByte(BB)V

    .line 401
    add-int/2addr p3, v8

    .line 402
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 405
    move-result p1

    .line 406
    const/16 v0, 0x70

    .line 408
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->checkByte(BB)V

    .line 411
    invoke-virtual {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 414
    move-result p1

    .line 415
    const/16 p2, 0x59

    .line 417
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->checkByte(BB)V

    .line 420
    iput-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->started:Z

    .line 422
    return-void

    .line 423
    :cond_15
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;

    .line 425
    new-instance p2, Ljava/lang/StringBuilder;

    .line 427
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 430
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 433
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    move-result-object p2

    .line 437
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/DecompressionException;-><init>(Ljava/lang/String;)V

    .line 440
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 441
    :goto_4
    iput-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/SnappyFrameDecoder;->corrupted:Z

    .line 443
    throw p1
.end method
