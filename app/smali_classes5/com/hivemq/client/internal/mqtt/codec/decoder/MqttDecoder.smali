.class public Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.source "MqttDecoder.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
.end annotation


# static fields
.field private static final MIN_FIXED_HEADER_LENGTH:I = 0x2

.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final context:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final decoders:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "decoder"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;->NAME:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)V
    .locals 9
    .param p1    # Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;->decoders:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;

    .line 6
    invoke-virtual {p3}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRestrictions()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;

    .line 12
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getMaximumPacketSize()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getTopicAliasMaximum()I

    .line 19
    move-result v2

    .line 20
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestProblemInformation()Z

    .line 23
    move-result v3

    .line 24
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestResponseInformation()Z

    .line 27
    move-result v4

    .line 28
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getAdvancedConfig()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->isValidatePayloadFormat()Z

    .line 35
    move-result v5

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    invoke-direct/range {v0 .. v8}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;-><init>(IIZZZZZZ)V

    .line 42
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;->context:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;

    .line 44
    return-void
.end method


# virtual methods
.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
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
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    goto/16 :goto_1

    .line 10
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 13
    move-result v0

    .line 14
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    .line 17
    move-result v1

    .line 18
    shr-int/lit8 v2, v1, 0x4

    .line 20
    and-int/lit8 v1, v1, 0xf

    .line 22
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 25
    move-result v3

    .line 26
    if-gez v3, :cond_2

    .line 28
    const/4 p3, -0x1

    .line 29
    if-ne v3, p3, :cond_1

    .line 31
    :try_start_0
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance p3, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    .line 39
    const-string v0, "malformed remaining length"

    .line 41
    invoke-direct {p3, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p3

    .line 45
    :cond_2
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 48
    move-result v4

    .line 49
    sub-int v5, v4, v0

    .line 51
    add-int/2addr v5, v3

    .line 52
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;->context:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;

    .line 54
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->getMaximumPacketSize()I

    .line 57
    move-result v6

    .line 58
    if-gt v5, v6, :cond_5

    .line 60
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 63
    move-result v5

    .line 64
    add-int/2addr v4, v3

    .line 65
    if-ge v5, v4, :cond_3

    .line 67
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 70
    return-void

    .line 71
    :cond_3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;->decoders:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;

    .line 73
    invoke-virtual {v0, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;->get(I)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoder;

    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_4

    .line 79
    invoke-virtual {p2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 82
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;->context:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;

    .line 84
    invoke-interface {v0, v1, p2, v3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoder;->decode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;)Lcom/hivemq/client/internal/mqtt/message/MqttMessage;

    .line 87
    move-result-object v0

    .line 88
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    invoke-virtual {p2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 94
    return-void

    .line 95
    :cond_4
    new-instance p3, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    .line 97
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 99
    const-string v1, "must not receive this packet type"

    .line 101
    invoke-direct {p3, v0, v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 104
    throw p3

    .line 105
    :cond_5
    new-instance p3, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    .line 107
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PACKET_TOO_LARGE:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 109
    const-string v1, "incoming packet exceeded maximum packet size"

    .line 111
    invoke-direct {p3, v0, v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 114
    throw p3
    :try_end_0
    .catch Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    :goto_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->clear()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 118
    invoke-static {v2}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;->fromCode(I)Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;

    .line 121
    move-result-object p2

    .line 122
    new-instance v0, Ljava/lang/StringBuilder;

    .line 124
    const-string v1, "Exception while decoding "

    .line 126
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    if-nez p2, :cond_6

    .line 131
    const-string p2, "UNKNOWN"

    .line 133
    :cond_6
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    const-string p2, ": "

    .line 138
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    move-result-object p2

    .line 152
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;->getReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 159
    move-result-object p3

    .line 160
    new-instance v0, Lcom/hivemq/client/mqtt/exceptions/MqttDecodeException;

    .line 162
    invoke-direct {v0, p2}, Lcom/hivemq/client/mqtt/exceptions/MqttDecodeException;-><init>(Ljava/lang/String;)V

    .line 165
    invoke-static {p1, p3, v0}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 168
    :goto_1
    return-void
.end method

.method public isSharable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
