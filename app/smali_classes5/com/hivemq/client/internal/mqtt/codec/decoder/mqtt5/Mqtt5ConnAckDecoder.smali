.class public Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ConnAckDecoder;
.super Ljava/lang/Object;
.source "Mqtt5ConnAckDecoder.java"

# interfaces
.implements Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoder;


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Singleton;
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final FLAGS:I = 0x0

.field private static final MIN_REMAINING_LENGTH:I = 0x3


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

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
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ConnAckDecoder;->decode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;)Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    move-result-object p1

    return-object p1
.end method

.method public decode(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;)Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
    .locals 41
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
    move-object/from16 v0, p2

    const/4 v1, 0x0

    move/from16 v2, p1

    .line 2
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->checkFixedHeaderFlags(II)V

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v2

    const/4 v3, 0x3

    if-ge v2, v3, :cond_0

    move-object/from16 v2, p0

    .line 4
    invoke-virtual {v2, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ConnAckDecoder;->tryDecodeMqtt3(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    move-result-object v0

    return-object v0

    :cond_0
    move-object/from16 v2, p0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    move-result v3

    and-int/lit16 v4, v3, 0xfe

    if-nez v4, :cond_18

    const/4 v4, 0x1

    and-int/2addr v3, v4

    if-eqz v3, :cond_1

    move v7, v4

    goto :goto_0

    :cond_1
    move v7, v1

    .line 6
    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    move-result v3

    invoke-static {v3}, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;->fromCode(I)Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;

    move-result-object v6

    if-eqz v6, :cond_17

    .line 7
    sget-object v3, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;->SUCCESS:Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;

    if-eq v6, v3, :cond_3

    if-nez v7, :cond_2

    goto :goto_1

    .line 8
    :cond_2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    const-string v1, "session present must be 0 if reason code is not SUCCESS"

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 9
    :cond_3
    :goto_1
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->checkPropertyLengthNoPayload(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 10
    sget-object v3, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckRestrictions;->DEFAULT_MAXIMUM_QOS:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    const-wide/16 v10, -0x1

    const v12, 0x10000004

    move v5, v1

    move v8, v5

    move v9, v8

    move/from16 v19, v9

    move/from16 v23, v19

    move/from16 v25, v23

    move/from16 v26, v25

    move/from16 v27, v26

    move/from16 v29, v27

    move-object/from16 v17, v3

    move/from16 v30, v4

    move/from16 v31, v30

    move/from16 v32, v31

    move/from16 v33, v32

    move v15, v12

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v12, 0x0

    const/4 v13, -0x1

    const/4 v14, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const v28, 0xffff

    move/from16 v4, v29

    const/4 v1, 0x0

    .line 11
    :goto_2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    move-result v34

    if-eqz v34, :cond_13

    .line 12
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodePropertyIdentifier(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v34

    move-object/from16 v35, v6

    .line 13
    const-string v6, "receive maximum"

    packed-switch v34, :pswitch_data_0

    .line 14
    :pswitch_0
    invoke-static/range {v34 .. v34}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->wrongProperty(I)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    .line 15
    :pswitch_1
    const-string v6, "shared subscription available"

    .line 16
    invoke-static {v4, v6, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->booleanOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Z

    move-result v4

    const/4 v6, 0x1

    if-eq v4, v6, :cond_4

    move/from16 v21, v6

    goto :goto_3

    :cond_4
    const/16 v21, 0x0

    :goto_3
    or-int v19, v19, v21

    move/from16 v32, v4

    move v4, v6

    move/from16 v36, v7

    move/from16 v7, v26

    :goto_4
    const v20, 0xffff

    move-object/from16 v6, p3

    move-object/from16 v26, v2

    :goto_5
    const/4 v2, -0x1

    goto/16 :goto_17

    :pswitch_2
    move/from16 v34, v4

    const/4 v6, 0x1

    .line 17
    const-string v4, "subscription identifier available"

    move/from16 v36, v7

    move/from16 v7, v27

    invoke-static {v7, v4, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->booleanOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Z

    move-result v4

    if-eq v4, v6, :cond_5

    move/from16 v21, v6

    goto :goto_6

    :cond_5
    const/16 v21, 0x0

    :goto_6
    or-int v19, v19, v21

    move/from16 v33, v4

    move/from16 v27, v6

    move/from16 v7, v26

    move/from16 v4, v34

    goto :goto_4

    :pswitch_3
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v7, v27

    const/4 v6, 0x1

    .line 18
    const-string v4, "wildcard subscription available"

    move/from16 v7, v26

    .line 19
    invoke-static {v7, v4, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->booleanOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Z

    move-result v4

    if-eq v4, v6, :cond_6

    const/4 v6, 0x1

    goto :goto_7

    :cond_6
    const/4 v6, 0x0

    :goto_7
    or-int v19, v19, v6

    move-object/from16 v6, p3

    move-object/from16 v26, v2

    move/from16 v31, v4

    move/from16 v4, v34

    const/4 v2, -0x1

    const/4 v7, 0x1

    :goto_8
    const v20, 0xffff

    goto/16 :goto_17

    :pswitch_4
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v7, v26

    .line 20
    const-string v4, "maximum packet size"

    move/from16 v6, v25

    move/from16 v25, v7

    .line 21
    invoke-static {v6, v4, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedIntOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)J

    move-result-wide v6

    const-wide/16 v37, 0x0

    cmp-long v4, v6, v37

    if-eqz v4, :cond_8

    const-wide/32 v37, 0x10000004

    cmp-long v4, v6, v37

    if-gez v4, :cond_7

    long-to-int v4, v6

    move-object/from16 v6, p3

    move-object/from16 v26, v2

    move v15, v4

    move/from16 v7, v25

    move/from16 v4, v34

    const/4 v2, -0x1

    const/16 v19, 0x1

    :goto_9
    const v20, 0xffff

    const/16 v25, 0x1

    goto/16 :goto_17

    :cond_7
    move-object/from16 v6, p3

    move-object/from16 v26, v2

    move/from16 v7, v25

    move/from16 v4, v34

    const/4 v2, -0x1

    goto :goto_9

    .line 22
    :cond_8
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "maximum packet size must not be 0"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    :pswitch_5
    move/from16 v34, v4

    move/from16 v36, v7

    move-object/from16 v4, v24

    move/from16 v6, v25

    move/from16 v25, v26

    .line 23
    invoke-static {v4, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeUserProperty(Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;

    move-result-object v24

    move-object/from16 v26, v2

    :goto_a
    move/from16 v7, v25

    move/from16 v4, v34

    const/4 v2, -0x1

    :goto_b
    const v20, 0xffff

    move/from16 v25, v6

    :goto_c
    move-object/from16 v6, p3

    goto/16 :goto_17

    :pswitch_6
    move/from16 v34, v4

    move/from16 v36, v7

    move-object/from16 v4, v24

    move/from16 v6, v25

    move/from16 v25, v26

    .line 24
    const-string v7, "retain available"

    move/from16 v4, v23

    invoke-static {v4, v7, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->booleanOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Z

    move-result v4

    const/4 v7, 0x1

    if-eq v4, v7, :cond_9

    move/from16 v21, v7

    goto :goto_d

    :cond_9
    const/16 v21, 0x0

    :goto_d
    or-int v19, v19, v21

    move-object/from16 v26, v2

    move/from16 v30, v4

    move/from16 v23, v7

    goto :goto_a

    :pswitch_7
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v6, v25

    move/from16 v25, v26

    .line 25
    const-string v7, "maximum Qos"

    invoke-static {v5, v7, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedByteOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)S

    move-result v5

    const/4 v7, 0x1

    if-eqz v5, :cond_b

    if-ne v5, v7, :cond_a

    goto :goto_e

    .line 26
    :cond_a
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "wrong maximum Qos"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    .line 27
    :cond_b
    :goto_e
    invoke-static {v5}, Lcom/hivemq/client/mqtt/datatypes/MqttQos;->fromCode(I)Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    move-result-object v5

    .line 28
    sget-object v7, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckRestrictions;->DEFAULT_MAXIMUM_QOS:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    if-eq v5, v7, :cond_c

    const/4 v7, 0x1

    goto :goto_f

    :cond_c
    const/4 v7, 0x0

    :goto_f
    or-int v19, v19, v7

    move-object/from16 v26, v2

    move/from16 v23, v4

    move-object/from16 v17, v5

    move/from16 v7, v25

    move/from16 v4, v34

    const/4 v2, -0x1

    const/4 v5, 0x1

    goto :goto_b

    :pswitch_8
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    .line 29
    invoke-static {v8, v6, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedShortOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v29

    if-eqz v29, :cond_d

    const/4 v6, 0x1

    goto :goto_10

    :cond_d
    const/4 v6, 0x0

    :goto_10
    or-int v19, v19, v6

    move/from16 v6, v25

    move/from16 v25, v7

    move v7, v6

    move-object/from16 v6, p3

    move-object/from16 v26, v2

    move/from16 v23, v4

    move/from16 v4, v34

    const/4 v2, -0x1

    const/4 v8, 0x1

    goto/16 :goto_8

    :pswitch_9
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    .line 30
    invoke-static {v9, v6, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedShortOnlyOnce(ZLjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v6

    if-eqz v6, :cond_f

    const v9, 0xffff

    if-eq v6, v9, :cond_e

    const/16 v20, 0x1

    goto :goto_11

    :cond_e
    const/16 v20, 0x0

    :goto_11
    or-int v19, v19, v20

    move/from16 v20, v25

    move/from16 v25, v7

    move/from16 v7, v20

    move-object/from16 v26, v2

    move/from16 v23, v4

    move/from16 v28, v6

    move/from16 v20, v9

    move/from16 v4, v34

    const/4 v2, -0x1

    const/4 v9, 0x1

    goto/16 :goto_c

    .line 31
    :cond_f
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "receive maximum must not be 0"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    :pswitch_a
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    .line 32
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeReasonString(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    move-result-object v1

    :goto_12
    move/from16 v6, v25

    move/from16 v25, v7

    move v7, v6

    move-object/from16 v6, p3

    move-object/from16 v26, v2

    :goto_13
    move/from16 v4, v34

    goto/16 :goto_5

    :pswitch_b
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    .line 33
    invoke-static {v14, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeServerReference(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    move-result-object v14

    goto :goto_12

    :pswitch_c
    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    .line 34
    invoke-virtual/range {p3 .. p3}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->isResponseInformationRequested()Z

    move-result v6

    if-eqz v6, :cond_10

    .line 35
    const-string v6, "response information"

    invoke-static {v2, v6, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeUTF8StringOnlyOnce(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    move-result-object v2

    move/from16 v6, v25

    move/from16 v25, v7

    move v7, v6

    move-object/from16 v6, p3

    :goto_14
    move-object/from16 v26, v2

    move/from16 v23, v4

    goto :goto_13

    .line 36
    :cond_10
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "response information must not be included if it was not requested"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    :pswitch_d
    move-object/from16 v6, p3

    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    .line 37
    invoke-static {v12, v0, v6}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeAuthData(Ljava/nio/ByteBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;)Ljava/nio/ByteBuffer;

    move-result-object v12

    :goto_15
    move/from16 v23, v25

    move/from16 v25, v7

    move/from16 v7, v23

    goto :goto_14

    :pswitch_e
    move-object/from16 v6, p3

    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    .line 38
    invoke-static {v3, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeAuthMethod(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    move-result-object v3

    goto :goto_15

    :pswitch_f
    move-object/from16 v6, p3

    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    move-object/from16 v23, v1

    .line 39
    const-string v1, "server keep alive"

    move-object/from16 v26, v2

    const/4 v2, -0x1

    .line 40
    invoke-static {v13, v2, v1, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->unsignedShortOnlyOnce(IILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    move-result v13

    :goto_16
    move/from16 v1, v25

    move/from16 v25, v7

    move v7, v1

    move-object/from16 v1, v23

    move/from16 v23, v4

    move/from16 v4, v34

    goto :goto_17

    :pswitch_10
    move-object/from16 v6, p3

    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    move-object/from16 v23, v1

    move-object/from16 v26, v2

    const/4 v2, -0x1

    .line 41
    const-string v1, "client identifier"

    if-nez v22, :cond_12

    .line 42
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    move-result-object v22

    if-eqz v22, :cond_11

    goto :goto_16

    .line 43
    :cond_11
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->malformedUTF8String(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    .line 44
    :cond_12
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->moreThanOnce(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    :pswitch_11
    move-object/from16 v6, p3

    move/from16 v34, v4

    move/from16 v36, v7

    move/from16 v4, v23

    move/from16 v7, v25

    move/from16 v25, v26

    const v20, 0xffff

    move-object/from16 v23, v1

    move-object/from16 v26, v2

    const/4 v2, -0x1

    .line 45
    invoke-static {v10, v11, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->decodeSessionExpiryInterval(JLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)J

    move-result-wide v10

    goto :goto_16

    :goto_17
    move-object/from16 v2, v26

    move-object/from16 v6, v35

    move/from16 v26, v7

    move/from16 v7, v36

    goto/16 :goto_2

    :cond_13
    move-object/from16 v23, v1

    move-object/from16 v26, v2

    move-object/from16 v35, v6

    move/from16 v36, v7

    if-eqz v3, :cond_14

    .line 46
    new-instance v9, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;

    invoke-direct {v9, v3, v12}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Ljava/nio/ByteBuffer;)V

    move-object v12, v9

    goto :goto_18

    :cond_14
    if-nez v12, :cond_16

    const/4 v12, 0x0

    .line 47
    :goto_18
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    move v8, v13

    if-eqz v19, :cond_15

    .line 48
    new-instance v13, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    move-object v9, v14

    move/from16 v14, v28

    move/from16 v16, v29

    move/from16 v18, v30

    move/from16 v19, v31

    move/from16 v20, v32

    move/from16 v21, v33

    invoke-direct/range {v13 .. v21}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;-><init>(IIILcom/hivemq/client/mqtt/datatypes/MqttQos;ZZZZ)V

    goto :goto_19

    :cond_15
    move-object v9, v14

    move-object v13, v0

    .line 49
    :goto_19
    invoke-static/range {v24 .. v24}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->build(Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object v17

    .line 50
    new-instance v5, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    move-object v15, v9

    move-object/from16 v16, v23

    move-object/from16 v14, v26

    move-object/from16 v6, v35

    move/from16 v7, v36

    move-wide/from16 v39, v10

    move v10, v8

    move-wide/from16 v8, v39

    move-object/from16 v11, v22

    invoke-direct/range {v5 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;ZJILcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5EnhancedAuth;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;)V

    return-object v5

    .line 51
    :cond_16
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    const-string v2, "auth data must not be included if auth method is absent"

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    throw v0

    .line 52
    :cond_17
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5MessageDecoderUtil;->wrongReasonCode()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    move-result-object v0

    throw v0

    .line 53
    :cond_18
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    const-string v1, "wrong CONNACK flags, bits 7-1 must be 0"

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 13
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_0
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_c
        :pswitch_0
        :pswitch_b
        :pswitch_0
        :pswitch_0
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public tryDecodeMqtt3(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
    .locals 14
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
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
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAckReturnCode;->fromCode(I)Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAckReturnCode;

    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAckReturnCode;->UNSUPPORTED_PROTOCOL_VERSION:Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAckReturnCode;

    .line 21
    if-ne p1, v0, :cond_0

    .line 23
    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    .line 25
    sget-object v2, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;->UNSUPPORTED_PROTOCOL_VERSION:Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;

    .line 27
    sget-object v9, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    .line 29
    const/4 v12, 0x0

    .line 30
    sget-object v13, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 32
    const/4 v3, 0x0

    .line 33
    const-wide/16 v4, -0x1

    .line 35
    const/4 v6, -0x1

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v11, 0x0

    .line 40
    invoke-direct/range {v1 .. v13}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;ZJILcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5EnhancedAuth;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;)V

    .line 43
    return-object v1

    .line 44
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoderUtil;->remainingLengthTooShort()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderException;

    .line 47
    move-result-object p1

    .line 48
    throw p1
.end method
