.class public Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;
.super Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageWithUserPropertiesEncoder;
.source "Mqtt5PublishEncoder.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Singleton;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageWithUserPropertiesEncoder<",
        "Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;",
        ">;"
    }
.end annotation


# static fields
.field private static final FIXED_HEADER:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;->PUBLISH:Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;->getCode()I

    .line 6
    move-result v0

    .line 7
    shl-int/lit8 v0, v0, 0x4

    .line 9
    sput v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->FIXED_HEADER:I

    .line 11
    return-void
.end method

.method constructor <init>()V
    .locals 0
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageWithUserPropertiesEncoder;-><init>()V

    .line 4
    return-void
.end method

.method private encodeFixedHeader(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->isDup()Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/16 p1, 0x8

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getQos()Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/hivemq/client/mqtt/datatypes/MqttQos;->getCode()I

    .line 24
    move-result v1

    .line 25
    shl-int/lit8 v1, v1, 0x1

    .line 27
    or-int/2addr p1, v1

    .line 28
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->isRetain()Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 34
    or-int/lit8 p1, p1, 0x1

    .line 36
    :cond_1
    sget v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->FIXED_HEADER:I

    .line 38
    or-int/2addr p1, v0

    .line 39
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 42
    invoke-static {p3, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->encode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 45
    return-void
.end method

.method private encodePayload(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawPayload()Ljava/nio/ByteBuffer;

    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->isDirect()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 26
    :cond_0
    return-void
.end method

.method private encodeProperties(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p3, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->encode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 7
    move-result-object p3

    .line 8
    check-cast p3, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 10
    invoke-virtual {p0, p3, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encodeFixedProperties(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 13
    invoke-virtual {p0, p1, p2, p4}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageWithUserPropertiesEncoder;->encodeOmissibleProperties(Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    .line 16
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->getTopicAlias()I

    .line 19
    move-result p3

    .line 20
    const/16 p4, 0x23

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p4, p3, v0, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeShortProperty(IIILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 26
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->getSubscriptionIdentifiers()Lcom/hivemq/client/internal/util/collections/ImmutableIntList;

    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->size()I

    .line 33
    move-result p3

    .line 34
    if-ge v0, p3, :cond_0

    .line 36
    const/16 p3, 0xb

    .line 38
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->get(I)I

    .line 41
    move-result p4

    .line 42
    invoke-static {p3, p4, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeVariableByteIntegerProperty(IILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-void
.end method

.method private encodeVariableHeader(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->getTopicAlias()I

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->isNewTopicAlias()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttBinaryData;->encodeEmpty(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getTopic()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 31
    :goto_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getQos()Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Lcom/hivemq/client/mqtt/datatypes/MqttQos;->AT_MOST_ONCE:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 37
    if-eq v0, v1, :cond_2

    .line 39
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage$WithId;->getPacketIdentifier()I

    .line 42
    move-result v0

    .line 43
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 46
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encodeProperties(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 49
    return-void
.end method


# virtual methods
.method bridge synthetic encode(Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;IIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;

    invoke-virtual/range {p0 .. p6}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encode(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;IIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method encode(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;IIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawPayload()Ljava/nio/ByteBuffer;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->isDirect()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    move-result v1

    sub-int/2addr p3, v1

    .line 6
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    move-result-object p2

    invoke-interface {p2, p3, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->ioBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v3

    move-object v1, p0

    move-object v2, p1

    move v4, p4

    move v5, p5

    move v6, p6

    .line 7
    invoke-virtual/range {v1 .. v6}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encode(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)V

    .line 8
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->wrappedBuffer(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    filled-new-array {v3, p1}, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->wrappedUnmodifiableBuffer([Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1

    :cond_0
    move-object v2, p1

    .line 9
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    move-result-object p1

    invoke-interface {p1, p3, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->ioBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p3

    move-object p1, p0

    move-object p2, v2

    .line 10
    invoke-virtual/range {p1 .. p6}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encode(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)V

    return-object p3
.end method

.method bridge synthetic encode(Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;

    invoke-virtual/range {p0 .. p5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encode(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)V

    return-void
.end method

.method encode(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 11
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encodeFixedHeader(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    .line 12
    invoke-direct {p0, p1, p2, p4, p5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encodeVariableHeader(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encodePayload(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method final encodeFixedProperties(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 6
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawMessageExpiryInterval()J

    .line 4
    move-result-wide v1

    .line 5
    const-wide v3, 0x7fffffffffffffffL

    .line 10
    const/4 v0, 0x2

    .line 11
    move-object v5, p2

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeIntProperty(IJJLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 15
    const/4 p2, 0x1

    .line 16
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawPayloadFormatIndicator()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {p2, v0, v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeNullableProperty(ILcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 23
    const/4 p2, 0x3

    .line 24
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawContentType()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {p2, v0, v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeNullableProperty(ILcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 31
    const/16 p2, 0x8

    .line 33
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawResponseTopic()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {p2, v0, v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeNullableProperty(ILcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 40
    const/16 p2, 0x9

    .line 42
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawCorrelationData()Ljava/nio/ByteBuffer;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {p2, p1, v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeNullableProperty(ILjava/nio/ByteBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 49
    return-void
.end method

.method final fixedPropertyLength(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)I
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawMessageExpiryInterval()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffffffffffffL

    .line 10
    invoke-static {v0, v1, v2, v3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->intPropertyEncodedLength(JJ)I

    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawPayloadFormatIndicator()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->nullablePropertyEncodedLength(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;)I

    .line 21
    move-result v1

    .line 22
    add-int/2addr v0, v1

    .line 23
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawContentType()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->nullablePropertyEncodedLength(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)I

    .line 30
    move-result v1

    .line 31
    add-int/2addr v0, v1

    .line 32
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawResponseTopic()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 35
    move-result-object v1

    .line 36
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->nullablePropertyEncodedLength(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)I

    .line 39
    move-result v1

    .line 40
    add-int/2addr v0, v1

    .line 41
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawCorrelationData()Ljava/nio/ByteBuffer;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->nullablePropertyEncodedLength(Ljava/nio/ByteBuffer;)I

    .line 48
    move-result p1

    .line 49
    add-int/2addr v0, p1

    .line 50
    return v0
.end method

.method bridge synthetic propertyLength(Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;)I
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->propertyLength(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;)I

    move-result p1

    return p1
.end method

.method propertyLength(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;)I
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->fixedPropertyLength(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)I

    move-result v0

    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageWithUserPropertiesEncoder;->omissiblePropertyLength(Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;)I

    move-result v1

    add-int/2addr v0, v1

    .line 4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->getTopicAlias()I

    move-result v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->shortPropertyEncodedLength(II)I

    move-result v1

    add-int/2addr v0, v1

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->getSubscriptionIdentifiers()Lcom/hivemq/client/internal/util/collections/ImmutableIntList;

    move-result-object p1

    .line 6
    :goto_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->size()I

    move-result v1

    if-ge v2, v1, :cond_0

    .line 7
    invoke-interface {p1, v2}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->get(I)I

    move-result v1

    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->variableByteIntegerPropertyEncodedLength(I)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return v0
.end method

.method bridge synthetic remainingLengthWithoutProperties(Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;)I
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->remainingLengthWithoutProperties(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;)I

    move-result p1

    return p1
.end method

.method remainingLengthWithoutProperties(Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;)I
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->getTopicAlias()I

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->isNewTopicAlias()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    goto :goto_1

    .line 4
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getTopic()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encodedLength()I

    move-result p1

    .line 5
    :goto_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getQos()Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    move-result-object v1

    sget-object v2, Lcom/hivemq/client/mqtt/datatypes/MqttQos;->AT_MOST_ONCE:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    if-eq v1, v2, :cond_2

    add-int/lit8 p1, p1, 0x2

    .line 6
    :cond_2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawPayload()Ljava/nio/ByteBuffer;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 7
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    add-int/2addr v0, p1

    return v0

    :cond_3
    return p1
.end method
