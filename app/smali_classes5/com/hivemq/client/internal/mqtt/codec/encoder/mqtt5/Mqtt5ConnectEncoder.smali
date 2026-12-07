.class public Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;
.super Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoder;
.source "Mqtt5ConnectEncoder.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Singleton;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoder<",
        "Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;",
        ">;"
    }
.end annotation


# static fields
.field private static final FIXED_HEADER:I

.field private static final PROTOCOL_VERSION:B = 0x5t

.field private static final VARIABLE_HEADER_FIXED_LENGTH:I = 0xa


# instance fields
.field private final publishEncoder:Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;->CONNECT:Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;->getCode()I

    .line 6
    move-result v0

    .line 7
    shl-int/lit8 v0, v0, 0x4

    .line 9
    sput v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->FIXED_HEADER:I

    .line 11
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoder;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->publishEncoder:Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;

    .line 6
    return-void
.end method

.method private encode(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;IIIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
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
    .line 13
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    move-result-object p2

    invoke-interface {p2, p3, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->ioBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v2

    move-object v0, p0

    move-object v1, p1

    move v3, p4

    move v4, p5

    move v5, p6

    move v6, p7

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encode(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;IIII)V

    return-object v2
.end method

.method private encode(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;IIII)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 15
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encodeFixedHeader(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    .line 16
    invoke-direct {p0, p1, p2, p4, p6}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encodeVariableHeader(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 17
    invoke-direct {p0, p1, p2, p5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encodePayload(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    return-void
.end method

.method private encodeFixedHeader(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->FIXED_HEADER:I

    .line 3
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->encode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 9
    return-void
.end method

.method private encodePayload(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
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
    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;->getClientIdentifier()Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 14
    invoke-direct {p0, v0, p2, p3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encodeWillPublish(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    .line 17
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawSimpleAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;->getRawUsername()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 26
    move-result-object p3

    .line 27
    invoke-static {p3, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodeNullable(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 30
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;->getRawPassword()Ljava/nio/ByteBuffer;

    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodeNullable(Ljava/nio/ByteBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 37
    :cond_0
    return-void
.end method

.method private encodeProperties(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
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
    move-object v6, v0

    .line 6
    check-cast v6, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 8
    invoke-static {p3, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->encode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 11
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getSessionExpiryInterval()J

    .line 14
    move-result-wide v1

    .line 15
    const-wide/16 v3, 0x0

    .line 17
    const/16 v0, 0x11

    .line 19
    move-object v5, p2

    .line 20
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeIntProperty(IJJLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 23
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;->getEnhancedAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;

    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/16 v1, 0x15

    .line 31
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;->getMethod()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 34
    move-result-object v2

    .line 35
    invoke-static {v1, v2, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeProperty(ILcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 38
    const/16 v1, 0x16

    .line 40
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;->getRawData()Ljava/nio/ByteBuffer;

    .line 43
    move-result-object v0

    .line 44
    invoke-static {v1, v0, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeNullableProperty(ILjava/nio/ByteBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 47
    :cond_0
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRestrictions()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 50
    move-result-object v6

    .line 51
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 53
    if-eq v6, v0, :cond_1

    .line 55
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getReceiveMaximum()I

    .line 58
    move-result v0

    .line 59
    const v1, 0xffff

    .line 62
    const/16 v2, 0x21

    .line 64
    invoke-static {v2, v0, v1, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeShortProperty(IIILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 67
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getMaximumPacketSize()I

    .line 70
    move-result v0

    .line 71
    int-to-long v1, v0

    .line 72
    const-wide/32 v3, 0x10000004

    .line 75
    const/16 v0, 0x27

    .line 77
    move-object v5, p2

    .line 78
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeIntProperty(IJJLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 81
    const/16 v0, 0x22

    .line 83
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getTopicAliasMaximum()I

    .line 86
    move-result v1

    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-static {v0, v1, v2, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeShortProperty(IIILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 91
    const/16 v0, 0x19

    .line 93
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestResponseInformation()Z

    .line 96
    move-result v1

    .line 97
    invoke-static {v0, v1, v2, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeBooleanProperty(IZZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 100
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestProblemInformation()Z

    .line 103
    move-result v0

    .line 104
    const/4 v1, 0x1

    .line 105
    const/16 v2, 0x17

    .line 107
    invoke-static {v2, v0, v1, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeBooleanProperty(IZZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 110
    :cond_1
    if-nez p4, :cond_2

    .line 112
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 119
    :cond_2
    return-void
.end method

.method private encodeVariableHeader(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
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
    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 7
    sget-object v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->PROTOCOL_NAME:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 9
    invoke-virtual {v1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 12
    const/4 v1, 0x5

    .line 13
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawSimpleAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_1

    .line 23
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;->getRawUsername()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_0

    .line 29
    const/16 v2, 0x80

    .line 31
    :cond_0
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;->getRawPassword()Ljava/nio/ByteBuffer;

    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    or-int/lit8 v2, v2, 0x40

    .line 39
    :cond_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawWillPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_3

    .line 45
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->isRetain()Z

    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_2

    .line 51
    or-int/lit8 v2, v2, 0x20

    .line 53
    :cond_2
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getQos()Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/hivemq/client/mqtt/datatypes/MqttQos;->getCode()I

    .line 60
    move-result v1

    .line 61
    shl-int/lit8 v1, v1, 0x3

    .line 63
    or-int/2addr v1, v2

    .line 64
    or-int/lit8 v2, v1, 0x4

    .line 66
    :cond_3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->isCleanStart()Z

    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_4

    .line 72
    or-int/lit8 v2, v2, 0x2

    .line 74
    :cond_4
    invoke-virtual {p2, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 77
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getKeepAlive()I

    .line 80
    move-result v0

    .line 81
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 84
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encodeProperties(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V

    .line 87
    return-void
.end method

.method private encodeWillPublish(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V
    .locals 6
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawWillPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-static {p3, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->encode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 10
    iget-object p3, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->publishEncoder:Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;

    .line 12
    invoke-virtual {p3, p1, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->encodeFixedProperties(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 15
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;->getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {p3, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 22
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;->getDelayInterval()J

    .line 25
    move-result-wide v1

    .line 26
    const-wide/16 v3, 0x0

    .line 28
    const/16 v0, 0x18

    .line 30
    move-object v5, p2

    .line 31
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->encodeIntProperty(IJJLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 34
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getTopic()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2, v5}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 41
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawPayload()Ljava/nio/ByteBuffer;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1, v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodeOrEmpty(Ljava/nio/ByteBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 48
    :cond_0
    return-void
.end method

.method private propertyLength(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;)I
    .locals 6
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getSessionExpiryInterval()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    invoke-static {v1, v2, v3, v4}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->intPropertyEncodedLength(JJ)I

    move-result v1

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRestrictions()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    move-result-object v0

    .line 4
    sget-object v2, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    if-eq v0, v2, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getReceiveMaximum()I

    move-result v2

    const v3, 0xffff

    invoke-static {v2, v3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->shortPropertyEncodedLength(II)I

    move-result v2

    add-int/2addr v1, v2

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getMaximumPacketSize()I

    move-result v2

    int-to-long v2, v2

    const-wide/32 v4, 0x10000004

    invoke-static {v2, v3, v4, v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->intPropertyEncodedLength(JJ)I

    move-result v2

    add-int/2addr v1, v2

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getTopicAliasMaximum()I

    move-result v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->shortPropertyEncodedLength(II)I

    move-result v2

    add-int/2addr v1, v2

    .line 8
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestResponseInformation()Z

    move-result v2

    invoke-static {v2, v3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->booleanPropertyEncodedLength(ZZ)I

    move-result v2

    add-int/2addr v1, v2

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestProblemInformation()Z

    move-result v0

    const/4 v2, 0x1

    invoke-static {v0, v2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->booleanPropertyEncodedLength(ZZ)I

    move-result v0

    add-int/2addr v1, v0

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encodedLength()I

    move-result v0

    add-int/2addr v0, v1

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;->getEnhancedAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;->getMethod()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    move-result-object v1

    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->propertyEncodedLength(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)I

    move-result v1

    add-int/2addr v0, v1

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;->getRawData()Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->nullablePropertyEncodedLength(Ljava/nio/ByteBuffer;)I

    move-result p1

    add-int/2addr v0, p1

    :cond_1
    return v0
.end method

.method private propertyLength(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;II)I
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    if-eqz p3, :cond_1

    const/4 v0, 0x1

    if-eq p3, v0, :cond_0

    const/4 p1, -0x1

    return p1

    .line 14
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encodedLength()I

    move-result p1

    sub-int/2addr p2, p1

    :cond_1
    return p2
.end method

.method private remainingLength(III)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodedLengthWithHeader(I)I

    .line 4
    move-result p2

    .line 5
    add-int/2addr p2, p1

    .line 6
    const/4 p1, -0x1

    .line 7
    if-ne p3, p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p3}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodedLengthWithHeader(I)I

    .line 14
    move-result p1

    .line 15
    :goto_0
    add-int/2addr p2, p1

    .line 16
    return p2
.end method

.method private remainingLengthWithoutProperties(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;)I
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;->getClientIdentifier()Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encodedLength()I

    .line 14
    move-result p1

    .line 15
    add-int/lit8 p1, p1, 0xa

    .line 17
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawSimpleAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;->getRawUsername()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->nullableEncodedLength(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)I

    .line 30
    move-result v2

    .line 31
    add-int/2addr v2, p1

    .line 32
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;->getRawPassword()Ljava/nio/ByteBuffer;

    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->nullableEncodedLength(Ljava/nio/ByteBuffer;)I

    .line 39
    move-result p1

    .line 40
    add-int/2addr p1, v2

    .line 41
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawWillPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_1

    .line 47
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getTopic()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->encodedLength()I

    .line 54
    move-result v1

    .line 55
    add-int/2addr v1, p1

    .line 56
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->getRawPayload()Ljava/nio/ByteBuffer;

    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodedOrEmptyLength(Ljava/nio/ByteBuffer;)I

    .line 63
    move-result p1

    .line 64
    add-int/2addr p1, v1

    .line 65
    :cond_1
    return p1
.end method

.method private willPropertyLength(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;)I
    .locals 6
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawWillPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 13
    const/4 p1, -0x1

    .line 14
    return p1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->publishEncoder:Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;

    .line 17
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;->fixedPropertyLength(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;->getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encodedLength()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, v0

    .line 30
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;->getDelayInterval()J

    .line 33
    move-result-wide v2

    .line 34
    const-wide/16 v4, 0x0

    .line 36
    invoke-static {v2, v3, v4, v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5MessageEncoderUtil;->intPropertyEncodedLength(JJ)I

    .line 39
    move-result p1

    .line 40
    add-int/2addr v1, p1

    .line 41
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->isInRange(I)Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_1

    .line 47
    return v1

    .line 48
    :cond_1
    new-instance p1, Lcom/hivemq/client/mqtt/exceptions/MqttEncodeException;

    .line 50
    const-string v0, "Will properties exceeded maximum length."

    .line 52
    invoke-direct {p1, v0}, Lcom/hivemq/client/mqtt/exceptions/MqttEncodeException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1
.end method


# virtual methods
.method protected bridge synthetic encode(Lcom/hivemq/client/internal/mqtt/message/MqttMessage;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/MqttMessage;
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
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encode(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method protected encode(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 9
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;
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
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->propertyLength(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;)I

    move-result v0

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->willPropertyLength(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;)I

    move-result v7

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->remainingLengthWithoutProperties(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;)I

    move-result v1

    .line 5
    invoke-direct {p0, v1, v0, v7}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->remainingLength(III)I

    move-result v2

    .line 6
    invoke-static {v2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodedPacketLength(I)I

    move-result v3

    const/4 v4, 0x0

    move v6, v0

    move v5, v2

    move v8, v4

    move v4, v3

    .line 7
    :goto_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->getMaximumPacketSize()I

    move-result v0

    if-le v4, v0, :cond_1

    add-int/lit8 v8, v8, 0x1

    .line 8
    invoke-direct {p0, p1, v6, v8}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->propertyLength(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;II)I

    move-result v6

    if-ltz v6, :cond_0

    .line 9
    invoke-direct {p0, v1, v6, v7}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->remainingLength(III)I

    move-result v5

    .line 10
    invoke-static {v5}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->encodedPacketLength(I)I

    move-result v4

    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->getMaximumPacketSize()I

    move-result p2

    invoke-static {p1, v4, p2}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoderUtil;->maximumPacketSizeExceeded(Lcom/hivemq/client/internal/mqtt/message/MqttMessage;II)Lcom/hivemq/client/mqtt/exceptions/MqttEncodeException;

    move-result-object p1

    throw p1

    :cond_1
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    .line 12
    invoke-direct/range {v1 .. v8}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;->encode(Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;IIIII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method
