.class final Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;
.super Ljava/lang/Object;
.source "Mqtt5MessageEncoderUtil.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static booleanPropertyEncodedLength(ZZ)I
    .locals 0

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x2

    .line 6
    return p0
.end method

.method static encodeBooleanProperty(IZZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eq p1, p2, :cond_0

    .line 3
    invoke-virtual {p3, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    :cond_0
    return-void
.end method

.method static encodeIntProperty(IJJLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p5    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    cmp-long p3, p1, p3

    .line 3
    if-eqz p3, :cond_0

    .line 5
    invoke-virtual {p5, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    long-to-int p0, p1

    .line 9
    invoke-virtual {p5, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    :cond_0
    return-void
.end method

.method static encodeNullableProperty(ILcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    if-eqz p1, :cond_0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeProperty(ILcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    :cond_0
    return-void
.end method

.method static encodeNullableProperty(ILcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;->getCode()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    :cond_0
    return-void
.end method

.method static encodeNullableProperty(ILjava/nio/ByteBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttBinaryData;->encode(Ljava/nio/ByteBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    :cond_0
    return-void
.end method

.method static encodeProperty(ILcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 7
    return-void
.end method

.method static encodeShortProperty(IIILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eq p1, p2, :cond_0

    .line 3
    invoke-virtual {p3, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    :cond_0
    return-void
.end method

.method static encodeVariableByteIntegerProperty(IIJLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 2
    .param p4    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    int-to-long v0, p1

    cmp-long p2, v0, p2

    if-eqz p2, :cond_0

    .line 3
    invoke-static {p0, p1, p4}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeVariableByteIntegerProperty(IILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    :cond_0
    return-void
.end method

.method static encodeVariableByteIntegerProperty(IILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 2
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->encode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method static intPropertyEncodedLength(JJ)I
    .locals 0

    .prologue
    .line 1
    cmp-long p0, p0, p2

    .line 3
    if-nez p0, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x5

    .line 8
    return p0
.end method

.method static nullablePropertyEncodedLength(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)I
    .locals 0
    .param p0    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    .line 2
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->propertyEncodedLength(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)I

    move-result p0

    return p0
.end method

.method static nullablePropertyEncodedLength(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;)I
    .locals 0
    .param p0    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    const/4 p0, 0x2

    return p0
.end method

.method static nullablePropertyEncodedLength(Ljava/nio/ByteBuffer;)I
    .locals 0
    .param p0    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    .line 3
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttBinaryData;->encodedLength(Ljava/nio/ByteBuffer;)I

    move-result p0

    add-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static propertyEncodedLength(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)I
    .locals 0
    .param p0    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encodedLength()I

    .line 4
    move-result p0

    .line 5
    add-int/lit8 p0, p0, 0x1

    .line 7
    return p0
.end method

.method static shortPropertyEncodedLength(II)I
    .locals 0

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x3

    .line 6
    return p0
.end method

.method static variableByteIntegerPropertyEncodedLength(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->encodedLength(I)I

    move-result p0

    add-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static variableByteIntegerPropertyEncodedLength(II)I
    .locals 0

    .prologue
    if-ne p0, p1, :cond_0

    const/4 p0, 0x0

    return p0

    .line 2
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->variableByteIntegerPropertyEncodedLength(I)I

    move-result p0

    return p0
.end method
