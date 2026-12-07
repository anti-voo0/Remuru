.class public Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;
.super Lcom/hivemq/client/internal/mqtt/handler/MqttSessionAwareHandler;
.source "MqttSubscriptionHandler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ClientScope;
.end annotation


# static fields
.field private static final INDEX_SPEC:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/IntIndex$Spec<",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;",
            ">;"
        }
    .end annotation
.end field

.field private static final LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final MAX_SUB_PENDING:I = 0xa

.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private nextSubscriptionIdentifier:I

.field private final packetIdentifiers:Lcom/hivemq/client/internal/util/Ranges;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final pending:Lcom/hivemq/client/internal/util/collections/NodeList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;",
            ">;"
        }
    .end annotation
.end field

.field private final pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/IntIndex<",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;",
            ">;"
        }
    .end annotation
.end field

.field private sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private subscriptionIdentifiersAvailable:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "subscription"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->NAME:Ljava/lang/String;

    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/logging/InternalLoggerFactory;->getLogger(Ljava/lang/Class;)Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/d;

    .line 13
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 16
    const/4 v2, 0x4

    .line 17
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;-><init>(Ljava/util/function/ToIntFunction;I)V

    .line 20
    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->INDEX_SPEC:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 22
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/MqttSessionAwareHandler;-><init>()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 6
    invoke-direct {v0}, Lcom/hivemq/client/internal/util/collections/NodeList;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 11
    const/4 v0, 0x1

    .line 12
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->nextSubscriptionIdentifier:I

    .line 14
    new-instance v0, Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 16
    sget-object v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->INDEX_SPEC:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 18
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/util/collections/IntIndex;-><init>(Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;)V

    .line 21
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 23
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 25
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 27
    new-instance p1, Lcom/hivemq/client/internal/util/Ranges;

    .line 29
    const p2, 0xfff6

    .line 32
    const v0, 0xffff

    .line 35
    invoke-direct {p1, p2, v0}, Lcom/hivemq/client/internal/util/Ranges;-><init>(II)V

    .line 38
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->packetIdentifiers:Lcom/hivemq/client/internal/util/Ranges;

    .line 40
    return-void
.end method

.method public static synthetic a(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->init()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->nextSubscriptionIdentifier:I

    .line 12
    add-int/lit8 v1, v0, 0x1

    .line 14
    iput v1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->nextSubscriptionIdentifier:I

    .line 16
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 18
    instance-of v2, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    .line 20
    if-eqz v2, :cond_0

    .line 22
    move-object v2, p1

    .line 23
    check-cast v2, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    invoke-virtual {v1, p2, v0, v2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;->subscribe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;ILcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;)V

    .line 30
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 32
    invoke-direct {v1, p2, v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;-><init>(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;ILcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;)V

    .line 35
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->queue(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;)V

    .line 38
    :cond_1
    return-void
.end method

.method public static synthetic b(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->init()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;

    .line 12
    invoke-direct {v0, p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;-><init>(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;)V

    .line 15
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->queue(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;)V

    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic c(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Ljava/lang/Integer;Ljava/util/List;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 6
    invoke-static {p2}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->copyOf(Ljava/util/Collection;)Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 9
    move-result-object p2

    .line 10
    sget-object v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 12
    invoke-direct {v0, p2, v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;-><init>(Lcom/hivemq/client/internal/util/collections/ImmutableList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;)V

    .line 15
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 17
    new-instance p2, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 22
    move-result p1

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {p2, v0, p1, v1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;-><init>(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;ILcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;)V

    .line 27
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/util/collections/NodeList;->addFirst(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 30
    return-void
.end method

.method private completePending(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/util/collections/NodeList;->remove(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->packetIdentifiers:Lcom/hivemq/client/internal/util/Ranges;

    .line 8
    iget p1, p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 10
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/util/Ranges;->returnId(I)V

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->run()V

    .line 16
    return-void
.end method

.method public static synthetic d(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttGlobalIncomingPublishFlow;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->init()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 12
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;->subscribeGlobal(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttGlobalIncomingPublishFlow;)V

    .line 15
    :cond_0
    return-void
.end method

.method public static synthetic e(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 3
    return p0
.end method

.method private queue(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/util/collections/NodeList;->add(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 8
    if-nez v0, :cond_0

    .line 10
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->run()V

    .line 15
    :cond_0
    return-void
.end method

.method private readSubAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/MqttSubAck;)V
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/MqttSubAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 3
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCodesAndId;->getPacketIdentifier()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/util/collections/IntIndex;->remove(I)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 18
    move-result-object p1

    .line 19
    sget-object p2, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 21
    const-string v0, "Unknown packet identifier for SUBACK"

    .line 23
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 26
    return-void

    .line 27
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 29
    if-nez v1, :cond_1

    .line 31
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 34
    move-result-object p1

    .line 35
    sget-object p2, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 37
    const-string v0, "SUBACK received for an UNSUBSCRIBE"

    .line 39
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 42
    return-void

    .line 43
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 45
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->getFlow()Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCodesAndId;->getReasonCodes()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->subscribe:Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 55
    invoke-virtual {v2}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;->getSubscriptions()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 62
    move-result v2

    .line 63
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 66
    move-result v3

    .line 67
    if-eq v2, v3, :cond_2

    .line 69
    const/4 v2, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 v2, 0x0

    .line 72
    :goto_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCodesAndId;->getReasonCodes()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 75
    move-result-object v3

    .line 76
    invoke-static {v3}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->allErrors(Lcom/hivemq/client/internal/util/collections/ImmutableList;)Z

    .line 79
    move-result v3

    .line 80
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 82
    iget-object v5, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->subscribe:Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 84
    iget v6, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->subscriptionIdentifier:I

    .line 86
    invoke-virtual {v4, v5, v6, v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;->subAck(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;ILcom/hivemq/client/internal/util/collections/ImmutableList;)V

    .line 89
    if-eqz p1, :cond_7

    .line 91
    if-nez v2, :cond_4

    .line 93
    if-nez v3, :cond_4

    .line 95
    invoke-interface {p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->isCancelled()Z

    .line 98
    move-result v1

    .line 99
    if-nez v1, :cond_3

    .line 101
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->onSuccess(Ljava/lang/Object;)V

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    sget-object p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 107
    const-string p2, "Subscribe was successful but the SubAck flow has been cancelled"

    .line 109
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 112
    goto :goto_2

    .line 113
    :cond_4
    if-eqz v2, :cond_5

    .line 115
    const-string v1, "Count of Reason Codes in SUBACK does not match count of subscriptions in SUBSCRIBE"

    .line 117
    goto :goto_1

    .line 118
    :cond_5
    const-string v1, "SUBACK contains only Error Codes"

    .line 120
    :goto_1
    invoke-interface {p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->isCancelled()Z

    .line 123
    move-result v2

    .line 124
    if-nez v2, :cond_6

    .line 126
    new-instance v2, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5SubAckException;

    .line 128
    invoke-direct {v2, p2, v1}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5SubAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;Ljava/lang/String;)V

    .line 131
    invoke-interface {p1, v2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->onError(Ljava/lang/Throwable;)V

    .line 134
    goto :goto_2

    .line 135
    :cond_6
    sget-object p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 137
    const-string p2, " but the SubAck flow has been cancelled"

    .line 139
    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    move-result-object p2

    .line 143
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 146
    :cond_7
    :goto_2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->completePending(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;)V

    .line 149
    return-void
.end method

.method private readUnsubAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/unsubscribe/unsuback/MqttUnsubAck;)V
    .locals 5
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/unsubscribe/unsuback/MqttUnsubAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 3
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCodesAndId;->getPacketIdentifier()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/util/collections/IntIndex;->remove(I)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 18
    move-result-object p1

    .line 19
    sget-object p2, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 21
    const-string v0, "Unknown packet identifier for UNSUBACK"

    .line 23
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 26
    return-void

    .line 27
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;

    .line 29
    if-nez v1, :cond_1

    .line 31
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 34
    move-result-object p1

    .line 35
    sget-object p2, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 37
    const-string v0, "UNSUBACK received for a SUBSCRIBE"

    .line 39
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 42
    return-void

    .line 43
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;

    .line 45
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;->getFlow()Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCodesAndId;->getReasonCodes()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;->unsubscribe:Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;

    .line 55
    invoke-virtual {v2}, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;->getTopicFilters()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 62
    move-result v2

    .line 63
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 66
    move-result v3

    .line 67
    if-eq v2, v3, :cond_2

    .line 69
    const/4 v2, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 v2, 0x0

    .line 72
    :goto_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCodesAndId;->getReasonCodes()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 75
    move-result-object v3

    .line 76
    invoke-static {v3}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->allErrors(Lcom/hivemq/client/internal/util/collections/ImmutableList;)Z

    .line 79
    move-result v3

    .line 80
    sget-object v4, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/unsuback/mqtt3/Mqtt3UnsubAckView;->REASON_CODES_ALL_SUCCESS:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 82
    if-eq v1, v4, :cond_6

    .line 84
    if-nez v2, :cond_3

    .line 86
    if-nez v3, :cond_3

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    if-eqz v2, :cond_4

    .line 91
    const-string v1, "Count of Reason Codes in UNSUBACK does not match count of Topic Filters in UNSUBSCRIBE"

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    const-string v1, "UNSUBACK contains only Error Codes"

    .line 96
    :goto_1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->isCancelled()Z

    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_5

    .line 102
    new-instance v2, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5UnsubAckException;

    .line 104
    invoke-direct {v2, p2, v1}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5UnsubAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;Ljava/lang/String;)V

    .line 107
    invoke-virtual {p1, v2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;->onError(Ljava/lang/Throwable;)V

    .line 110
    goto :goto_3

    .line 111
    :cond_5
    sget-object p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 113
    const-string p2, " but the UnsubAck flow has been cancelled"

    .line 115
    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    move-result-object p2

    .line 119
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 122
    goto :goto_3

    .line 123
    :cond_6
    :goto_2
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 125
    iget-object v3, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;->unsubscribe:Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;

    .line 127
    invoke-virtual {v2, v3, v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;->unsubscribe(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;Lcom/hivemq/client/internal/util/collections/ImmutableList;)V

    .line 130
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->isCancelled()Z

    .line 133
    move-result v1

    .line 134
    if-nez v1, :cond_7

    .line 136
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;->onSuccess(Ljava/lang/Object;)V

    .line 139
    goto :goto_3

    .line 140
    :cond_7
    sget-object p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 142
    const-string p2, "Unsubscribe was successful but the UnsubAck flow has been cancelled"

    .line 144
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 147
    :goto_3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->completePending(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;)V

    .line 150
    return-void
.end method

.method private writeSubscribe(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->subscriptionIdentifiersAvailable:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p2, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->subscriptionIdentifier:I

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, -0x1

    .line 9
    :goto_0
    iget-object v1, p2, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->subscribe:Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 11
    iget v2, p2, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 13
    invoke-virtual {v1, v2, v0}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;->createStateful(II)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttStatefulSubscribe;

    .line 16
    move-result-object v0

    .line 17
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 19
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 26
    const/4 p1, 0x0

    .line 27
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 29
    return-void
.end method

.method private writeUnsubscribe(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p2, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;->unsubscribe:Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;

    .line 3
    iget v1, p2, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 5
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;->createStateful(I)Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttStatefulUnsubscribe;

    .line 8
    move-result-object v0

    .line 9
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 11
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 18
    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 21
    return-void
.end method


# virtual methods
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
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/MqttSubAck;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/MqttSubAck;

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->readSubAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/MqttSubAck;)V

    .line 10
    return-void

    .line 11
    :cond_0
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/unsuback/MqttUnsubAck;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    check-cast p2, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/unsuback/MqttUnsubAck;

    .line 17
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->readUnsubAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/unsubscribe/unsuback/MqttUnsubAck;)V

    .line 20
    return-void

    .line 21
    :cond_1
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 24
    return-void
.end method

.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p2, Ljava/io/IOException;

    .line 3
    if-nez v0, :cond_2

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 11
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/util/collections/NodeList;->remove(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 14
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->packetIdentifiers:Lcom/hivemq/client/internal/util/Ranges;

    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 18
    iget v0, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 20
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/util/Ranges;->returnId(I)V

    .line 23
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 25
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 27
    iget v0, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 29
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->remove(I)Ljava/lang/Object;

    .line 32
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 34
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->getFlow()Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_0

    .line 40
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->onError(Ljava/lang/Throwable;)V

    .line 43
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 45
    instance-of p2, p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 47
    if-eqz p2, :cond_1

    .line 49
    check-cast p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 51
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 53
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->subscribe:Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 55
    iget p1, p1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;->subscriptionIdentifier:I

    .line 57
    sget-object v1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAckReasonCode;->UNSPECIFIED_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAckReasonCode;

    .line 59
    invoke-static {v1}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->of(Ljava/lang/Object;)Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {p2, v0, p1, v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;->subAck(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;ILcom/hivemq/client/internal/util/collections/ImmutableList;)V

    .line 66
    :cond_1
    const/4 p1, 0x0

    .line 67
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->currentPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 69
    return-void

    .line 70
    :cond_2
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 73
    return-void
.end method

.method public onSessionEnd(Ljava/lang/Throwable;)V
    .locals 3
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttSessionAwareHandler;->onSessionEnd(Ljava/lang/Throwable;)V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->clear()V

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 14
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 17
    move-result-object v0

    .line 18
    :goto_0
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget v1, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 24
    if-nez v1, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->packetIdentifiers:Lcom/hivemq/client/internal/util/Ranges;

    .line 29
    invoke-virtual {v2, v1}, Lcom/hivemq/client/internal/util/Ranges;->returnId(I)V

    .line 32
    const/4 v1, 0x0

    .line 33
    iput v1, v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 35
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 42
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->isResubscribeIfSessionExpired()Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 48
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 50
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getState()Lcom/hivemq/client/mqtt/MqttClientState;

    .line 53
    move-result-object v0

    .line 54
    sget-object v1, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 56
    if-eq v0, v1, :cond_2

    .line 58
    return-void

    .line 59
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 61
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;->clear(Ljava/lang/Throwable;)V

    .line 64
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 66
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 69
    move-result-object v0

    .line 70
    :goto_2
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 72
    if-eqz v0, :cond_4

    .line 74
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->getFlow()Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;

    .line 77
    move-result-object v1

    .line 78
    if-eqz v1, :cond_3

    .line 80
    invoke-interface {v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->onError(Ljava/lang/Throwable;)V

    .line 83
    :cond_3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 86
    move-result-object v0

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 90
    invoke-virtual {p1}, Lcom/hivemq/client/internal/util/collections/NodeList;->clear()V

    .line 93
    const/4 p1, 0x1

    .line 94
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->nextSubscriptionIdentifier:I

    .line 96
    return-void
.end method

.method public onSessionStartOrResume(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->areSubscriptionIdentifiersAvailable()Z

    .line 4
    move-result v0

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->subscriptionIdentifiersAvailable:Z

    .line 7
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSessionAwareHandler;->hasSession:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->incomingPublishFlows:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;

    .line 13
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows;->getSubscriptions()Ljava/util/Map;

    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/a;

    .line 19
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/a;-><init>(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;)V

    .line 22
    invoke-interface {v0, v1}, Ljava/util/Map;->forEach(Ljava/util/function/BiConsumer;)V

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 27
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->clear()V

    .line 30
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pending:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 32
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 38
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-interface {p2, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 45
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/MqttSessionAwareHandler;->onSessionStartOrResume(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 48
    return-void
.end method

.method public run()V
    .locals 5
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-eqz v1, :cond_4

    .line 11
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 13
    invoke-virtual {v3}, Lcom/hivemq/client/internal/util/collections/IntIndex;->size()I

    .line 16
    move-result v3

    .line 17
    const/16 v4, 0xa

    .line 19
    if-ge v3, v4, :cond_4

    .line 21
    iget v3, v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 23
    if-nez v3, :cond_2

    .line 25
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->packetIdentifiers:Lcom/hivemq/client/internal/util/Ranges;

    .line 27
    invoke-virtual {v3}, Lcom/hivemq/client/internal/util/Ranges;->getId()I

    .line 30
    move-result v3

    .line 31
    const/4 v4, -0x1

    .line 32
    if-ne v3, v4, :cond_1

    .line 34
    sget-object v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 36
    const-string v1, "No Packet Identifier available for (UN)SUBSCRIBE. This must not happen and is a bug."

    .line 38
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/logging/InternalLogger;->error(Ljava/lang/String;)V

    .line 41
    return-void

    .line 42
    :cond_1
    iput v3, v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;->packetIdentifier:I

    .line 44
    :cond_2
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->pendingIndex:Lcom/hivemq/client/internal/util/collections/IntIndex;

    .line 46
    invoke-virtual {v3, v1}, Lcom/hivemq/client/internal/util/collections/IntIndex;->put(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 51
    instance-of v3, v3, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 53
    if-eqz v3, :cond_3

    .line 55
    move-object v3, v1

    .line 56
    check-cast v3, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;

    .line 58
    invoke-direct {p0, v0, v3}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->writeSubscribe(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscribeWithFlow;)V

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    move-object v3, v1

    .line 63
    check-cast v3, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;

    .line 65
    invoke-direct {p0, v0, v3}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->writeUnsubscribe(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubscribeWithFlow;)V

    .line 68
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 70
    invoke-virtual {v1}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 76
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->sendPending:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubWithFlow;

    .line 78
    goto :goto_0

    .line 79
    :cond_4
    if-lez v2, :cond_5

    .line 81
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 84
    :cond_5
    :goto_2
    return-void
.end method

.method public subscribe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow<",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/MqttSubAck;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;->getEventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;

    .line 7
    invoke-direct {v1, p0, p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;-><init>(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)V

    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method

.method public subscribeGlobal(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttGlobalIncomingPublishFlow;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttGlobalIncomingPublishFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->getEventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/e;

    .line 7
    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/e;-><init>(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttGlobalIncomingPublishFlow;)V

    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method

.method public unsubscribe(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow<",
            "Lcom/hivemq/client/internal/mqtt/message/unsubscribe/unsuback/MqttUnsubAck;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->getEventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/subscribe/c;

    .line 7
    invoke-direct {v1, p0, p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/c;-><init>(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubOrUnsubAckFlow;Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;)V

    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method
