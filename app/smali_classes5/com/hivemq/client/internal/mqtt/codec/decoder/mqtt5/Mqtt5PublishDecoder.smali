.class public Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PublishDecoder;
.super Ljava/lang/Object;
.source "Mqtt5PublishDecoder.java"

# interfaces
.implements Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoder;


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Singleton;
.end annotation


# static fields
.field private static final MIN_REMAINING_LENGTH:I = 0x3


# direct methods
.method constructor <init>()V
    .locals 0
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic decode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;)Lcom/hivemq/client/internal/mqtt/message/MqttMessage;
    .locals 0
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PublishDecoder;->decode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;)Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;

    move-result-object p1

    return-object p1
.end method

.method public decode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;)Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;
    .locals 25
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;
        }
    .end annotation

    .prologue
    move/from16 v0, p1

    move-object/from16 v5, p2

    and-int/lit8 v1, v0, 0x8

    const/4 v7, 0x1

    if-eqz v1, :cond_0

    move v8, v7

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    .line 2
    :goto_0
    invoke-static {v0, v8}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->decodePublishQos(IZ)Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    move-result-object v12

    and-int/2addr v0, v7

    if-eqz v0, :cond_1

    move v13, v7

    goto :goto_1

    :cond_1
    const/4 v13, 0x0

    .line 3
    :goto_1
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v0

    const/4 v9, 0x3

    if-lt v0, v9, :cond_20

    .line 4
    invoke-static {v5}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttBinaryData;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)[B

    move-result-object v0

    if-eqz v0, :cond_1f

    .line 5
    array-length v1, v0

    if-eqz v1, :cond_3

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;->of([B)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    move-result-object v0

    if-eqz v0, :cond_2

    move-object v11, v0

    goto :goto_2

    .line 7
    :cond_2
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->malformedTopic()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    :cond_3
    const/4 v11, 0x0

    .line 8
    :goto_2
    invoke-static {v12, v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->decodePublishPacketIdentifier(Lcom/hivemq/client/mqtt/datatypes/MqttQos;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v14

    .line 9
    invoke-static {v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodePropertyLength(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v15

    .line 10
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v16

    const-wide v0, 0x7fffffffffffffffL

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v10, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v22, 0x0

    .line 11
    :goto_3
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v19

    sub-int v6, v19, v16

    if-ge v6, v15, :cond_14

    .line 12
    invoke-static {v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodePropertyIdentifier(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v6

    if-eq v6, v7, :cond_11

    const/4 v7, 0x2

    if-eq v6, v7, :cond_10

    if-eq v6, v9, :cond_f

    const/16 v7, 0x8

    if-eq v6, v7, :cond_c

    const/16 v7, 0x9

    if-eq v6, v7, :cond_b

    const/16 v7, 0xb

    if-eq v6, v7, :cond_7

    const/16 v7, 0x23

    if-eq v6, v7, :cond_5

    const/16 v7, 0x26

    if-ne v6, v7, :cond_4

    .line 13
    invoke-static {v3, v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeUserProperty(Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;

    move-result-object v3

    goto/16 :goto_5

    .line 14
    :cond_4
    invoke-static {v6}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->wrongProperty(I)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    .line 15
    :cond_5
    const-string v6, "topic alias"

    const/4 v7, 0x0

    invoke-static {v2, v7, v6, v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedShortOnlyOnce(IILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v2

    if-eqz v2, :cond_6

    goto/16 :goto_5

    .line 16
    :cond_6
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->TOPIC_ALIAS_INVALID:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "topic alias must not be 0"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    :cond_7
    if-nez v22, :cond_8

    .line 17
    invoke-static {}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->builder()Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;

    move-result-object v22

    :cond_8
    move-object/from16 v6, v22

    .line 18
    invoke-static {v5}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttVariableByteInteger;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v7

    if-ltz v7, :cond_a

    if-eqz v7, :cond_9

    .line 19
    invoke-virtual {v6, v7}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->add(I)Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;

    move-object/from16 v22, v6

    goto/16 :goto_5

    .line 20
    :cond_9
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "subscription identifier must not be 0"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    .line 21
    :cond_a
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    const-string v1, "malformed subscription identifier"

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 22
    :cond_b
    const-string v6, "correlation data"

    .line 23
    invoke-virtual/range {p3 .. p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->useDirectBufferCorrelationData()Z

    move-result v7

    .line 24
    invoke-static {v10, v6, v5, v7}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeBinaryDataOnlyOnce(Ljava/nio/ByteBuffer;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)Ljava/nio/ByteBuffer;

    move-result-object v10

    goto/16 :goto_5

    :cond_c
    if-nez v18, :cond_e

    .line 25
    invoke-static {v5}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    move-result-object v18

    if-eqz v18, :cond_d

    goto :goto_5

    .line 26
    :cond_d
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->TOPIC_NAME_INVALID:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "malformed response topic"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    .line 27
    :cond_e
    const-string v0, "response topic"

    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->moreThanOnce(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    .line 28
    :cond_f
    const-string v6, "content type"

    invoke-static {v4, v6, v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeUTF8StringOnlyOnce(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    move-result-object v4

    goto :goto_5

    :cond_10
    move v6, v2

    move-object v7, v3

    const-wide v2, 0x7fffffffffffffffL

    move-object/from16 v21, v4

    .line 29
    const-string v4, "message expiry interval"

    move-object/from16 v23, v7

    move v7, v6

    move-object/from16 v6, v17

    move-object/from16 v17, v23

    .line 30
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedIntOnlyOnce(JJLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)J

    move-result-wide v0

    move v2, v7

    move-object/from16 v3, v17

    move-object/from16 v4, v21

    move-object/from16 v17, v6

    goto :goto_5

    :cond_11
    move v7, v2

    move-object/from16 v21, v4

    move-object/from16 v6, v17

    move-object/from16 v17, v3

    if-eqz v6, :cond_12

    const/4 v2, 0x1

    goto :goto_4

    :cond_12
    const/4 v2, 0x0

    .line 31
    :goto_4
    const-string v3, "payload format indicator"

    .line 32
    invoke-static {v2, v3, v5}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedByteOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)S

    move-result v2

    .line 33
    invoke-static {v2}, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;->fromCode(I)Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;

    move-result-object v3

    if-eqz v3, :cond_13

    move-object/from16 v2, v17

    move-object/from16 v17, v3

    move-object v3, v2

    move v2, v7

    move-object/from16 v4, v21

    :goto_5
    const/4 v7, 0x1

    goto/16 :goto_3

    .line 34
    :cond_13
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    const-string v1, "wrong payload format indicator: "

    .line 35
    invoke-static {v1, v2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    .line 36
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_14
    move v7, v2

    move-object/from16 v21, v4

    move-object/from16 v2, v17

    move-object/from16 v17, v3

    if-ne v6, v15, :cond_1e

    if-eqz v7, :cond_18

    .line 37
    invoke-virtual/range {p3 .. p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->getTopicAliasMapping()[Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    move-result-object v3

    if-eqz v3, :cond_17

    .line 38
    array-length v4, v3

    if-gt v7, v4, :cond_17

    if-nez v11, :cond_16

    add-int/lit8 v4, v7, -0x1

    .line 39
    aget-object v11, v3, v4

    if-eqz v11, :cond_15

    goto :goto_6

    .line 40
    :cond_15
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->TOPIC_ALIAS_INVALID:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "topic alias has no mapping"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    :cond_16
    add-int/lit8 v4, v7, -0x1

    .line 41
    aput-object v11, v3, v4

    const/high16 v3, 0x10000

    or-int/2addr v3, v7

    goto :goto_7

    .line 42
    :cond_17
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->TOPIC_ALIAS_INVALID:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "topic alias must not exceed topic alias maximum"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    :cond_18
    if-eqz v11, :cond_1d

    :goto_6
    move v3, v7

    .line 43
    :goto_7
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v4

    if-lez v4, :cond_1a

    .line 44
    invoke-virtual/range {p3 .. p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->useDirectBufferPayload()Z

    move-result v6

    invoke-static {v4, v6}, Lcom/hivemq/client/internal/util/ByteBufferUtil;->allocate(IZ)Ljava/nio/ByteBuffer;

    move-result-object v4

    .line 45
    invoke-virtual {v5, v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    const/4 v7, 0x0

    .line 46
    invoke-virtual {v4, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 47
    sget-object v5, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;->UTF_8:Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;

    if-ne v2, v5, :cond_1b

    invoke-virtual/range {p3 .. p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->validatePayloadFormat()Z

    move-result v5

    if-eqz v5, :cond_1b

    .line 48
    invoke-static {v4}, Lcom/hivemq/client/internal/util/ByteBufferUtil;->getBytes(Ljava/nio/ByteBuffer;)[B

    move-result-object v5

    invoke-static {v5}, Lcom/hivemq/client/internal/util/Utf8Util;->isWellFormed([B)J

    move-result-wide v5

    const-wide/16 v15, 0x0

    cmp-long v5, v5, v15

    if-nez v5, :cond_19

    goto :goto_8

    .line 49
    :cond_19
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PAYLOAD_FORMAT_INVALID:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "payload is not valid UTF-8"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    :cond_1a
    const/4 v4, 0x0

    .line 50
    :cond_1b
    :goto_8
    invoke-static/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->build(Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object v20

    .line 51
    new-instance v9, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    move-object/from16 v17, v21

    const/16 v21, 0x0

    move-wide/from16 v23, v0

    move v0, v14

    move-wide/from16 v14, v23

    move-object/from16 v16, v2

    move-object/from16 v19, v10

    move-object v10, v11

    move-object v11, v4

    invoke-direct/range {v9 .. v21}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;Ljava/nio/ByteBuffer;Lcom/hivemq/client/mqtt/datatypes/MqttQos;ZJLcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;Ljava/nio/ByteBuffer;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;Lcom/hivemq/client/internal/checkpoint/Confirmable;)V

    if-nez v22, :cond_1c

    .line 52
    sget-object v1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;->DEFAULT_NO_SUBSCRIPTION_IDENTIFIERS:Lcom/hivemq/client/internal/util/collections/ImmutableIntList;

    goto :goto_9

    .line 53
    :cond_1c
    invoke-virtual/range {v22 .. v22}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->build()Lcom/hivemq/client/internal/util/collections/ImmutableIntList;

    move-result-object v1

    .line 54
    :goto_9
    invoke-virtual {v9, v0, v8, v3, v1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->createStateful(IZILcom/hivemq/client/internal/util/collections/ImmutableIntList;)Lcom/hivemq/client/internal/mqtt/message/publish/MqttStatefulPublish;

    move-result-object v0

    return-object v0

    .line 55
    :cond_1d
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "topic alias must be present if topic name is zero length"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    .line 56
    :cond_1e
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->malformedPropertyLength()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    .line 57
    :cond_1f
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->malformedTopic()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    .line 58
    :cond_20
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->remainingLengthTooShort()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0
.end method
