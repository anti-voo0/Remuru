.class public Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
.super Ljava/lang/Object;
.source "MqttClientConnectionConfig.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConnectionConfig;
.implements Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConnectionConfig$RestrictionsForServer;
.implements Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConnectionConfig$RestrictionsForClient;
.implements Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientConnectionConfig;
.implements Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientConnectionConfig$RestrictionsForClient;


# static fields
.field private static final FLAG_CLEAN_START:I = 0x100

.field private static final FLAG_CLEAN_STOP:I = 0x200

.field private static final FLAG_HAS_SIMPLE_AUTH:I = 0x1

.field private static final FLAG_HAS_WILL_PUBLISH:I = 0x2

.field private static final FLAG_PROBLEM_INFORMATION_REQUESTED:I = 0x4

.field private static final FLAG_RESPONSE_INFORMATION_REQUESTED:I = 0x8

.field private static final FLAG_RETAIN_AVAILABLE:I = 0x10

.field private static final FLAG_SHARED_SUBSCRIPTION_AVAILABLE:I = 0x40

.field private static final FLAG_SUBSCRIPTION_IDENTIFIERS_AVAILABLE:I = 0x80

.field private static final FLAG_WILDCARD_SUBSCRIPTION_AVAILABLE:I = 0x20


# instance fields
.field private final channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final flags:I

.field private final keepAlive:S

.field private final maximumPacketSize:I

.field private final maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final receiveMaximum:S

.field private final sendMaximum:S

.field private final sendMaximumPacketSize:I

.field private final sendTopicAliasMapping:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasMapping;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private volatile sessionExpiryInterval:I

.field private final topicAliasMaximum:S

.field private final transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;IZZJZZLcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;IIIZZIIILcom/hivemq/client/mqtt/datatypes/MqttQos;ZZZZLcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p9    # Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p18    # Lcom/hivemq/client/mqtt/datatypes/MqttQos;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p23    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    move/from16 v0, p17

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    int-to-short p1, p2

    .line 3
    iput-short p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->keepAlive:S

    long-to-int p1, p5

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sessionExpiryInterval:I

    .line 5
    iput-object p9, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    int-to-short p1, p10

    .line 6
    iput-short p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->receiveMaximum:S

    .line 7
    iput p11, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->maximumPacketSize:I

    int-to-short p1, p12

    .line 8
    iput-short p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->topicAliasMaximum:S

    move/from16 p1, p15

    int-to-short p1, p1

    .line 9
    iput-short p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sendMaximum:S

    move/from16 p1, p16

    .line 10
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sendMaximumPacketSize:I

    if-nez v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 11
    :cond_0
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasAutoMapping;

    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasAutoMapping;-><init>(I)V

    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sendTopicAliasMapping:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasMapping;

    move-object/from16 p1, p18

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    move-object/from16 p1, p23

    .line 13
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    if-eqz p8, :cond_1

    or-int/lit8 p7, p7, 0x2

    :cond_1
    if-eqz p13, :cond_2

    or-int/lit8 p7, p7, 0x4

    :cond_2
    if-eqz p14, :cond_3

    or-int/lit8 p7, p7, 0x8

    :cond_3
    if-eqz p19, :cond_4

    or-int/lit8 p7, p7, 0x10

    :cond_4
    if-eqz p20, :cond_5

    or-int/lit8 p7, p7, 0x20

    :cond_5
    if-eqz p21, :cond_6

    or-int/lit8 p7, p7, 0x40

    :cond_6
    if-eqz p22, :cond_7

    or-int/lit16 p7, p7, 0x80

    :cond_7
    if-eqz p3, :cond_8

    or-int/lit16 p7, p7, 0x100

    :cond_8
    if-eqz p4, :cond_9

    or-int/lit16 p7, p7, 0x200

    .line 14
    :cond_9
    iput p7, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    return-void
.end method


# virtual methods
.method public areSubscriptionIdentifiersAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit16 v0, v0, 0x80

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

.method public getChannel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object v0
.end method

.method public getEnhancedAuthMechanism()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getKeepAlive()I
    .locals 2

    .prologue
    .line 1
    iget-short v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->keepAlive:S

    .line 3
    const v1, 0xffff

    .line 6
    and-int/2addr v0, v1

    .line 7
    return v0
.end method

.method public getMaximumPacketSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->maximumPacketSize:I

    .line 3
    return v0
.end method

.method public getMaximumQos()Lcom/hivemq/client/mqtt/datatypes/MqttQos;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 3
    return-object v0
.end method

.method public getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 3
    return-object v0
.end method

.method public getReceiveMaximum()I
    .locals 2

    .prologue
    .line 1
    iget-short v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->receiveMaximum:S

    .line 3
    const v1, 0xffff

    .line 6
    and-int/2addr v0, v1

    .line 7
    return v0
.end method

.method public getRestrictionsForClient()Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic getRestrictionsForClient()Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientConnectionConfig$RestrictionsForClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getRestrictionsForClient()Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getRestrictionsForClient()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConnectionConfig$RestrictionsForClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getRestrictionsForClient()Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    move-result-object v0

    return-object v0
.end method

.method public getRestrictionsForServer()Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic getRestrictionsForServer()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConnectionConfig$RestrictionsForServer;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getRestrictionsForServer()Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    move-result-object v0

    return-object v0
.end method

.method public getSendMaximum()I
    .locals 2

    .prologue
    .line 1
    iget-short v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sendMaximum:S

    .line 3
    const v1, 0xffff

    .line 6
    and-int/2addr v0, v1

    .line 7
    return v0
.end method

.method public getSendMaximumPacketSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sendMaximumPacketSize:I

    .line 3
    return v0
.end method

.method public getSendTopicAliasMapping()Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasMapping;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sendTopicAliasMapping:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasMapping;

    .line 3
    return-object v0
.end method

.method public getSendTopicAliasMaximum()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sendTopicAliasMapping:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasMapping;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasMapping;->getTopicAliasMaximum()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getSessionExpiryInterval()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sessionExpiryInterval:I

    .line 3
    int-to-long v0, v0

    .line 4
    const-wide v2, 0xffffffffL

    .line 9
    and-long/2addr v0, v2

    .line 10
    return-wide v0
.end method

.method public getTopicAliasMaximum()I
    .locals 2

    .prologue
    .line 1
    iget-short v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->topicAliasMaximum:S

    .line 3
    const v1, 0xffff

    .line 6
    and-int/2addr v0, v1

    .line 7
    return v0
.end method

.method public getTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    return-object v0
.end method

.method public bridge synthetic getTransportConfig()Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    move-result-object v0

    return-object v0
.end method

.method public hasSimpleAuth()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public hasWillPublish()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit8 v0, v0, 0x2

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

.method public isCleanStart()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit16 v0, v0, 0x100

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

.method public isCleanStop()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit16 v0, v0, 0x200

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

.method public isProblemInformationRequested()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit8 v0, v0, 0x4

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

.method public isResponseInformationRequested()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit8 v0, v0, 0x8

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

.method public isRetainAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit8 v0, v0, 0x10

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

.method public isSharedSubscriptionAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit8 v0, v0, 0x40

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

.method public isWildcardSubscriptionAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->flags:I

    .line 3
    and-int/lit8 v0, v0, 0x20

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

.method public setSessionExpiryInterval(J)V
    .locals 0

    .prologue
    .line 1
    long-to-int p1, p1

    .line 2
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->sessionExpiryInterval:I

    .line 4
    return-void
.end method
