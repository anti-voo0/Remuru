.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.super Ljava/lang/Object;
.source "ByteBuf.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
.implements Ljava/lang/Comparable;
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufConvertible;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;",
        "Ljava/lang/Comparable<",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
        ">;",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufConvertible;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public abstract alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
.end method

.method public abstract array()[B
.end method

.method public abstract arrayOffset()I
.end method

.method public asByteBuf()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public abstract asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract bytesBefore(B)I
.end method

.method public abstract bytesBefore(IB)I
.end method

.method public abstract bytesBefore(IIB)I
.end method

.method public abstract capacity()I
.end method

.method public abstract capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract clear()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract compareTo(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->compareTo(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result p1

    return p1
.end method

.method public abstract copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract ensureWritable(IZ)I
.end method

.method public abstract ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract equals(Ljava/lang/Object;)Z
.end method

.method public abstract forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
.end method

.method public abstract forEachByte(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
.end method

.method public abstract forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
.end method

.method public abstract forEachByteDesc(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
.end method

.method public abstract getBoolean(I)Z
.end method

.method public abstract getByte(I)B
.end method

.method public abstract getBytes(ILjava/nio/channels/FileChannel;JI)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract getBytes(ILjava/nio/channels/GatheringByteChannel;I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract getChar(I)C
.end method

.method public abstract getCharSequence(IILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
.end method

.method public abstract getDouble(I)D
.end method

.method public getDoubleLE(I)D
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getLongLE(I)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public abstract getFloat(I)F
.end method

.method public getFloatLE(I)F
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getIntLE(I)I

    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public abstract getInt(I)I
.end method

.method public abstract getIntLE(I)I
.end method

.method public abstract getLong(I)J
.end method

.method public abstract getLongLE(I)J
.end method

.method public abstract getMedium(I)I
.end method

.method public abstract getMediumLE(I)I
.end method

.method public abstract getShort(I)S
.end method

.method public abstract getShortLE(I)S
.end method

.method public abstract getUnsignedByte(I)S
.end method

.method public abstract getUnsignedInt(I)J
.end method

.method public abstract getUnsignedIntLE(I)J
.end method

.method public abstract getUnsignedMedium(I)I
.end method

.method public abstract getUnsignedMediumLE(I)I
.end method

.method public abstract getUnsignedShort(I)I
.end method

.method public abstract getUnsignedShortLE(I)I
.end method

.method public abstract hasArray()Z
.end method

.method public abstract hasMemoryAddress()Z
.end method

.method public abstract hashCode()I
.end method

.method public abstract indexOf(IIB)I
.end method

.method public abstract internalNioBuffer(II)Ljava/nio/ByteBuffer;
.end method

.method isAccessible()Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public isContiguous()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract isDirect()Z
.end method

.method public abstract isReadOnly()Z
.end method

.method public abstract isReadable()Z
.end method

.method public abstract isReadable(I)Z
.end method

.method public abstract isWritable()Z
.end method

.method public abstract isWritable(I)Z
.end method

.method public abstract markReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract markWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract maxCapacity()I
.end method

.method public maxFastWritableBytes()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writableBytes()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public abstract maxWritableBytes()I
.end method

.method public abstract memoryAddress()J
.end method

.method public abstract nioBuffer()Ljava/nio/ByteBuffer;
.end method

.method public abstract nioBuffer(II)Ljava/nio/ByteBuffer;
.end method

.method public abstract nioBufferCount()I
.end method

.method public abstract nioBuffers()[Ljava/nio/ByteBuffer;
.end method

.method public abstract nioBuffers(II)[Ljava/nio/ByteBuffer;
.end method

.method public abstract order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract order()Ljava/nio/ByteOrder;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract readBoolean()Z
.end method

.method public abstract readByte()B
.end method

.method public abstract readBytes(Ljava/nio/channels/FileChannel;JI)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract readBytes(Ljava/nio/channels/GatheringByteChannel;I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readChar()C
.end method

.method public abstract readCharSequence(ILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
.end method

.method public abstract readDouble()D
.end method

.method public readDoubleLE()D
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readLongLE()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public abstract readFloat()F
.end method

.method public readFloatLE()F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readIntLE()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public abstract readInt()I
.end method

.method public abstract readIntLE()I
.end method

.method public abstract readLong()J
.end method

.method public abstract readLongLE()J
.end method

.method public abstract readMedium()I
.end method

.method public abstract readMediumLE()I
.end method

.method public abstract readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readShort()S
.end method

.method public abstract readShortLE()S
.end method

.method public abstract readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract readUnsignedByte()S
.end method

.method public abstract readUnsignedInt()J
.end method

.method public abstract readUnsignedIntLE()J
.end method

.method public abstract readUnsignedMedium()I
.end method

.method public abstract readUnsignedMediumLE()I
.end method

.method public abstract readUnsignedShort()I
.end method

.method public abstract readUnsignedShortLE()I
.end method

.method public abstract readableBytes()I
.end method

.method public abstract readerIndex()I
.end method

.method public abstract readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract resetReaderIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract resetWriterIndex()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public abstract retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setBytes(ILjava/io/InputStream;I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract setBytes(ILjava/nio/channels/FileChannel;JI)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I
.end method

.method public abstract setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public setDoubleLE(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-static {p2, p3}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 4
    move-result-wide p2

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public setFloatLE(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 4
    move-result p2

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract setIndex(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract toString()Ljava/lang/String;
.end method

.method public abstract toString(IILjava/nio/charset/Charset;)Ljava/lang/String;
.end method

.method public abstract toString(Ljava/nio/charset/Charset;)Ljava/lang/String;
.end method

.method public abstract touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public abstract unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writableBytes()I
.end method

.method public abstract writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeBytes(Ljava/io/InputStream;I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract writeBytes(Ljava/nio/channels/FileChannel;JI)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract writeBytes(Ljava/nio/channels/ScatteringByteChannel;I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I
.end method

.method public abstract writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public writeDoubleLE(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public writeFloatLE(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeMediumLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeShortLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract writerIndex()I
.end method

.method public abstract writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method
