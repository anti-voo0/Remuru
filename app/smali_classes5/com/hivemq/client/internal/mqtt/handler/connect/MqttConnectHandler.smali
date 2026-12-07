.class public Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;
.super Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;
.source "MqttConnectHandler.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
.end annotation


# static fields
.field private static final LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final connAckFlow:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private connectFlushTime:J

.field private connectWritten:Z

.field private final decoder:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final session:Lcom/hivemq/client/internal/mqtt/handler/MqttSession;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "connect"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->NAME:Ljava/lang/String;

    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/logging/InternalLoggerFactory;->getLogger(Ljava/lang/Class;)Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/MqttSession;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/mqtt/handler/MqttSession;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connectWritten:Z

    .line 7
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 9
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connAckFlow:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 11
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 13
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->session:Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

    .line 15
    iput-object p5, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->decoder:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;

    .line 17
    return-void
.end method

.method private addConnectionConfig(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
    .locals 26
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;->getRawServerKeepAlive()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 12
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getKeepAlive()I

    .line 15
    move-result v1

    .line 16
    :cond_0
    move v4, v1

    .line 17
    invoke-virtual/range {p1 .. p1}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;->getRawSessionExpiryInterval()J

    .line 20
    move-result-wide v1

    .line 21
    const-wide/16 v5, -0x1

    .line 23
    cmp-long v3, v1, v5

    .line 25
    if-nez v3, :cond_1

    .line 27
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 29
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getSessionExpiryInterval()J

    .line 32
    move-result-wide v1

    .line 33
    :cond_1
    move-wide v7, v1

    .line 34
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 36
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRestrictions()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 39
    move-result-object v1

    .line 40
    invoke-virtual/range {p1 .. p1}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;->getRestrictions()Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    .line 43
    move-result-object v2

    .line 44
    move-object v3, v2

    .line 45
    new-instance v2, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    .line 47
    iget-object v5, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 49
    invoke-virtual {v5}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 52
    move-result-object v5

    .line 53
    iget-object v6, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 55
    invoke-virtual {v6}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->isCleanStart()Z

    .line 58
    move-result v6

    .line 59
    iget-object v9, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 61
    invoke-virtual {v9}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getSessionExpiryInterval()J

    .line 64
    move-result-wide v9

    .line 65
    const-wide/16 v11, 0x0

    .line 67
    cmp-long v9, v9, v11

    .line 69
    const/4 v10, 0x0

    .line 70
    const/4 v11, 0x1

    .line 71
    if-nez v9, :cond_2

    .line 73
    move-object v9, v3

    .line 74
    move-object v3, v5

    .line 75
    move v5, v6

    .line 76
    move v6, v11

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    move-object v9, v3

    .line 79
    move-object v3, v5

    .line 80
    move v5, v6

    .line 81
    move v6, v10

    .line 82
    :goto_0
    iget-object v12, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 84
    invoke-virtual {v12}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawSimpleAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 87
    move-result-object v12

    .line 88
    if-eqz v12, :cond_3

    .line 90
    move-object v12, v9

    .line 91
    move v9, v11

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move-object v12, v9

    .line 94
    move v9, v10

    .line 95
    :goto_1
    iget-object v13, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 97
    invoke-virtual {v13}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawWillPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 100
    move-result-object v13

    .line 101
    if-eqz v13, :cond_4

    .line 103
    move v10, v11

    .line 104
    :cond_4
    iget-object v11, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 106
    invoke-virtual {v11}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 109
    move-result-object v11

    .line 110
    move-object v13, v12

    .line 111
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getReceiveMaximum()I

    .line 114
    move-result v12

    .line 115
    move-object v14, v13

    .line 116
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getMaximumPacketSize()I

    .line 119
    move-result v13

    .line 120
    move-object v15, v14

    .line 121
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getTopicAliasMaximum()I

    .line 124
    move-result v14

    .line 125
    move-object/from16 v16, v15

    .line 127
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestProblemInformation()Z

    .line 130
    move-result v15

    .line 131
    move-object/from16 v17, v16

    .line 133
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->isRequestResponseInformation()Z

    .line 136
    move-result v16

    .line 137
    move-object/from16 v18, v1

    .line 139
    invoke-virtual/range {v18 .. v18}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getSendMaximum()I

    .line 142
    move-result v1

    .line 143
    move-object/from16 p1, v2

    .line 145
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->getReceiveMaximum()I

    .line 148
    move-result v2

    .line 149
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 152
    move-result v1

    .line 153
    invoke-virtual/range {v18 .. v18}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getSendMaximumPacketSize()I

    .line 156
    move-result v2

    .line 157
    move/from16 v19, v1

    .line 159
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->getMaximumPacketSize()I

    .line 162
    move-result v1

    .line 163
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 166
    move-result v1

    .line 167
    invoke-virtual/range {v18 .. v18}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->getSendTopicAliasMaximum()I

    .line 170
    move-result v2

    .line 171
    move/from16 v18, v1

    .line 173
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->getTopicAliasMaximum()I

    .line 176
    move-result v1

    .line 177
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 180
    move-result v1

    .line 181
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->getMaximumQos()Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 184
    move-result-object v20

    .line 185
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->isRetainAvailable()Z

    .line 188
    move-result v21

    .line 189
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->isWildcardSubscriptionAvailable()Z

    .line 192
    move-result v22

    .line 193
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->isSharedSubscriptionAvailable()Z

    .line 196
    move-result v23

    .line 197
    invoke-virtual/range {v17 .. v17}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->areSubscriptionIdentifiersAvailable()Z

    .line 200
    move-result v24

    .line 201
    move-object/from16 v2, p1

    .line 203
    move-object/from16 v25, p2

    .line 205
    move/from16 v17, v19

    .line 207
    move/from16 v19, v1

    .line 209
    invoke-direct/range {v2 .. v25}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;IZZJZZLcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;IIIZZIIILcom/hivemq/client/mqtt/datatypes/MqttQos;ZZZZLcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 212
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 214
    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->setConnectionConfig(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;)V

    .line 217
    return-object v2
.end method

.method private readConnAck(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 10
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCode;->getReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;->isError()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    new-instance v0, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    const-string v2, "CONNECT failed as CONNACK contained an Error Code: "

    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCode;->getReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    const-string v2, "."

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 41
    sget-object p1, Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;->SERVER:Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;

    .line 43
    invoke-static {p2, v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->fireDisconnectEvent(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Throwable;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;)V

    .line 46
    return-void

    .line 47
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->validateClientIdentifier(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Z

    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 53
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->addConnectionConfig(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    .line 56
    move-result-object v0

    .line 57
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 64
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 67
    move-result-object v1

    .line 68
    const-string v2, "encoder"

    .line 70
    invoke-interface {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->get(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;

    .line 76
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->onConnected(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;)V

    .line 79
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->session:Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

    .line 81
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 84
    move-result-object v2

    .line 85
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v1, p1, v0, v2, v3}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->startOrResume(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 92
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getKeepAlive()I

    .line 95
    move-result v5

    .line 96
    if-lez v5, :cond_1

    .line 98
    new-instance v4, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;

    .line 100
    iget-wide v6, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connectFlushTime:J

    .line 102
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 105
    move-result-wide v8

    .line 106
    invoke-direct/range {v4 .. v9}, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;-><init>(IJJ)V

    .line 109
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 112
    move-result-object p2

    .line 113
    const-string v0, "decoder"

    .line 115
    const-string v1, "ping"

    .line 117
    invoke-interface {p2, v0, v1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addAfter(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 120
    :cond_1
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 122
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawState()Ljava/util/concurrent/atomic/AtomicReference;

    .line 125
    move-result-object p2

    .line 126
    sget-object v0, Lcom/hivemq/client/mqtt/MqttClientState;->CONNECTED:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 128
    invoke-virtual {p2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 131
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 133
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getConnectedListeners()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 136
    move-result-object p2

    .line 137
    invoke-interface {p2}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->isEmpty()Z

    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_2

    .line 143
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 145
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 147
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientConnectedContextImpl;->of(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedContext;

    .line 150
    move-result-object v1

    .line 151
    invoke-interface {p2}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->iterator()Lcom/hivemq/client/internal/util/collections/ImmutableList$ImmutableListIterator;

    .line 154
    move-result-object p2

    .line 155
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_2

    .line 161
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedListener;

    .line 167
    :try_start_0
    invoke-interface {v0, v1}, Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedListener;->onConnected(Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 170
    goto :goto_0

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    sget-object v2, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 174
    const-string v3, "Unexpected exception thrown by connected listener."

    .line 176
    invoke-interface {v2, v3, v0}, Lcom/hivemq/client/internal/logging/InternalLogger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 179
    goto :goto_0

    .line 180
    :cond_2
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connAckFlow:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 182
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->onSuccess(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;)V

    .line 185
    :cond_3
    return-void
.end method

.method private readOtherThanConnAck(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/mqtt/message/MqttMessage;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/MqttMessage;

    .line 14
    invoke-interface {p1}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5Message;->getType()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    const-string p1, " message must not be received before CONNACK"

    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    invoke-static {p2, v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 33
    return-void

    .line 34
    :cond_0
    const-string p1, "No data must be received before CONNECT is sent"

    .line 36
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/String;)V

    .line 39
    return-void
.end method

.method private validateClientIdentifier(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Z
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawClientIdentifier()Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;->getRawAssignedClientIdentifier()Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;->REQUEST_CLIENT_IDENTIFIER_FROM_SERVER:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 13
    if-ne v0, v2, :cond_0

    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 17
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getMqttVersion()Lcom/hivemq/client/mqtt/MqttVersion;

    .line 20
    move-result-object v0

    .line 21
    sget-object v2, Lcom/hivemq/client/mqtt/MqttVersion;->MQTT_5_0:Lcom/hivemq/client/mqtt/MqttVersion;

    .line 23
    if-ne v0, v2, :cond_1

    .line 25
    if-nez v1, :cond_1

    .line 27
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 29
    new-instance v1, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 31
    const-string v2, "Server did not assign a Client Identifier"

    .line 33
    invoke-direct {v1, p1, v2}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 36
    invoke-static {p2, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 39
    const/4 p1, 0x0

    .line 40
    return p1

    .line 41
    :cond_0
    if-eqz v1, :cond_1

    .line 43
    sget-object p1, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 45
    const-string p2, "Server overwrote the Client Identifier {} with {}"

    .line 47
    invoke-interface {p1, p2, v0, v1}, Lcom/hivemq/client/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    :cond_1
    if-eqz v1, :cond_2

    .line 52
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 54
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->setClientIdentifier(Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;)V

    .line 57
    :cond_2
    const/4 p1, 0x1

    .line 58
    return p1
.end method

.method private writeConnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connectWritten:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connectWritten:Z

    .line 8
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connectFlushTime:J

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 16
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 24
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 26
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawClientIdentifier()Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 29
    move-result-object v1

    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->createStateful(Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;

    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 38
    :goto_0
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 45
    :cond_1
    return-void
.end method


# virtual methods
.method public channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->writeConnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 7
    return-void
.end method

.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->cancelTimeout()V

    .line 4
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    check-cast p2, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    .line 10
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->readConnAck(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->readOtherThanConnAck(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 25
    return-void
.end method

.method protected getTimeoutMs()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getMqttConnectTimeoutMs()I

    .line 10
    move-result v0

    .line 11
    int-to-long v0, v0

    .line 12
    return-wide v0
.end method

.method protected getTimeoutReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 3
    return-object v0
.end method

.method protected getTimeoutReasonString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Timeout while waiting for CONNACK"

    .line 3
    return-object v0
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->writeConnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 17
    :cond_0
    return-void
.end method

.method protected onDisconnectEvent(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;)V
    .locals 6
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->onDisconnectEvent(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;)V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;->getSource()Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;->getCause()Ljava/lang/Throwable;

    .line 13
    move-result-object v2

    .line 14
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 16
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connAckFlow:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 18
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 25
    move-result-object v5

    .line 26
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 29
    return-void
.end method

.method protected operationSuccessful(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->scheduleTimeout(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 16
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 19
    move-result-object p1

    .line 20
    const-string v0, "decoder"

    .line 22
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;->decoder:Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;

    .line 24
    const-string v2, "encoder"

    .line 26
    invoke-interface {p1, v2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addAfter(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 29
    return-void
.end method
