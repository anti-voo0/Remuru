.class public Lcom/hivemq/client/internal/mqtt/MqttRxClient;
.super Ljava/lang/Object;
.source "MqttRxClient.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/Mqtt5RxClient;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttRxClient$MqttSubscribePublishesBuilder;
    }
.end annotation


# static fields
.field private static final PUBLISH_MAPPER:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/u;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->PUBLISH_MAPPER:Lqb/o;

    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
    return-void
.end method


# virtual methods
.method public connect()Lio/reactivex/k0;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->connect(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)Lio/reactivex/k0;

    move-result-object v0

    return-object v0
.end method

.method connect(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)Lio/reactivex/k0;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->connectUnsafe(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)Lio/reactivex/k0;

    move-result-object p1

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/reactivex/k0;->observeOn(Lio/reactivex/j0;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method public connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lio/reactivex/k0;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->connect(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method connectUnsafe(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)Lio/reactivex/k0;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)V

    .line 8
    return-object v0
.end method

.method public connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested<",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/p;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/p;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic connectWith()Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5ConnectBuilder$Nested;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public disconnect()Lio/reactivex/c;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->disconnect(Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)Lio/reactivex/c;

    move-result-object v0

    return-object v0
.end method

.method disconnect(Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)Lio/reactivex/c;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->disconnectUnsafe(Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)Lio/reactivex/c;

    move-result-object p1

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/reactivex/c;->observeOn(Lio/reactivex/j0;)Lio/reactivex/c;

    move-result-object p1

    return-object p1
.end method

.method public disconnect(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;)Lio/reactivex/c;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->disconnect(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;)Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->disconnect(Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)Lio/reactivex/c;

    move-result-object p1

    return-object p1
.end method

.method disconnectUnsafe(Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)Lio/reactivex/c;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectCompletable;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectCompletable;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)V

    .line 8
    return-object v0
.end method

.method public disconnectWith()Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$Nested<",
            "Lio/reactivex/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/q;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/q;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic disconnectWith()Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectBuilder$Nested;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->disconnectWith()Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    return-object v0
.end method

.method public bridge synthetic getConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getConfig()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    move-result-object v0

    return-object v0
.end method

.method publish(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)Lio/reactivex/k0;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publishUnsafe(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)Lio/reactivex/k0;

    move-result-object p1

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/reactivex/k0;->observeOn(Lio/reactivex/j0;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method public publish(Lio/reactivex/l;)Lio/reactivex/l;
    .locals 1
    .param p1    # Lio/reactivex/l;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;)",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    const-string v0, "Publish flowable"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    sget-object v0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->PUBLISH_MAPPER:Lqb/o;

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publish(Lio/reactivex/l;Lqb/o;)Lio/reactivex/l;

    move-result-object p1

    return-object p1
.end method

.method public publish(Lio/reactivex/l;Lqb/o;)Lio/reactivex/l;
    .locals 4
    .param p1    # Lio/reactivex/l;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/l<",
            "TP;>;",
            "Lqb/o<",
            "TP;",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;",
            ">;)",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;"
        }
    .end annotation

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object v0

    .line 5
    instance-of v1, p1, Lrb/m;

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    .line 6
    check-cast p1, Lrb/m;

    invoke-interface {p1}, Lrb/m;->call()Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    .line 7
    invoke-static {}, Lio/reactivex/l;->empty()Lio/reactivex/l;

    move-result-object p1

    return-object p1

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p2, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    new-instance p2, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    invoke-direct {p2, v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)V

    invoke-virtual {p2, v0, v2}, Lio/reactivex/l;->observeOn(Lio/reactivex/j0;Z)Lio/reactivex/l;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    .line 10
    invoke-static {p1}, Lio/reactivex/l;->error(Ljava/lang/Throwable;)Lio/reactivex/l;

    move-result-object p1

    return-object p1

    .line 11
    :cond_1
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlowable;

    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 12
    invoke-virtual {p1, v0}, Lio/reactivex/l;->subscribeOn(Lio/reactivex/j0;)Lio/reactivex/l;

    move-result-object p1

    invoke-virtual {p1, p2}, Lio/reactivex/l;->map(Lqb/o;)Lio/reactivex/l;

    move-result-object p1

    invoke-direct {v1, v3, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlowable;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lio/reactivex/l;)V

    invoke-virtual {v1, v0, v2}, Lio/reactivex/l;->observeOn(Lio/reactivex/j0;Z)Lio/reactivex/l;

    move-result-object p1

    return-object p1
.end method

.method publishUnsafe(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)Lio/reactivex/k0;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingle;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingle;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)V

    .line 8
    return-object v0
.end method

.method public publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;)Lio/reactivex/l;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;",
            ")",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;

    move-result-object p1

    return-object p1
.end method

.method public publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;",
            "Z)",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    const-string v0, "Global publish filter"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publishesUnsafe(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;

    move-result-object p1

    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 4
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object p2

    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object p2

    const/4 v0, 0x1

    .line 5
    invoke-virtual {p1, p2, v0}, Lio/reactivex/l;->observeOn(Lio/reactivex/j0;Z)Lio/reactivex/l;

    move-result-object p1

    return-object p1
.end method

.method publishesUnsafe(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;",
            "Z)",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttGlobalIncomingPublishFlowable;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, p1, v1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttGlobalIncomingPublishFlowable;-><init>(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Z)V

    .line 8
    return-object v0
.end method

.method public reauth()Lio/reactivex/c;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->reauthUnsafe()Lio/reactivex/c;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 7
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lio/reactivex/c;->observeOn(Lio/reactivex/j0;)Lio/reactivex/c;

    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method reauthUnsafe()Lio/reactivex/c;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthCompletable;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthCompletable;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V

    .line 8
    return-object v0
.end method

.method subscribe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)Lio/reactivex/k0;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribeUnsafe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)Lio/reactivex/k0;

    move-result-object p1

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/reactivex/k0;->observeOn(Lio/reactivex/j0;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method public subscribe(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lio/reactivex/k0;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->subscribe(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method subscribePublishes(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;",
            "Z)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribePublishesUnsafe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 4
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object p2

    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object p2

    const/4 v0, 0x1

    .line 5
    invoke-virtual {p1, p2, v0}, Lcom/hivemq/client/rx/FlowableWithSingle;->observeOnBoth(Lio/reactivex/j0;Z)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    return-object p1
.end method

.method public subscribePublishes(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;",
            ")",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribePublishes(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    return-object p1
.end method

.method public subscribePublishes(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;",
            "Z)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->subscribe(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribePublishes(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    return-object p1
.end method

.method subscribePublishesUnsafe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;",
            "Z)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowable;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, p1, v1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowable;-><init>(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Z)V

    .line 8
    return-object v0
.end method

.method public subscribePublishesWith()Lcom/hivemq/client/internal/mqtt/MqttRxClient$MqttSubscribePublishesBuilder;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttRxClient$MqttSubscribePublishesBuilder;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient$MqttSubscribePublishesBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;Lcom/hivemq/client/internal/mqtt/MqttRxClient$1;)V

    return-object v0
.end method

.method public bridge synthetic subscribePublishesWith()Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Publishes$Start;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribePublishesWith()Lcom/hivemq/client/internal/mqtt/MqttRxClient$MqttSubscribePublishesBuilder;

    move-result-object v0

    return-object v0
.end method

.method public subscribeStream(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;",
            ")",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribePublishes(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public subscribeStreamWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested<",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/t;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/t;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic subscribeStreamWith()Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Nested$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribeStreamWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method subscribeUnsafe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)Lio/reactivex/k0;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubAckSingle;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubAckSingle;-><init>(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V

    .line 8
    return-object v0
.end method

.method public subscribeWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested<",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/r;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/r;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic subscribeWith()Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Nested$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribeWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public toAsync()Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V

    return-object v0
.end method

.method public bridge synthetic toAsync()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5AsyncClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->toAsync()Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;

    move-result-object v0

    return-object v0
.end method

.method public toBlocking()Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V

    return-object v0
.end method

.method public bridge synthetic toBlocking()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->toBlocking()Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;

    move-result-object v0

    return-object v0
.end method

.method unsubscribe(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;)Lio/reactivex/k0;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->unsubscribeUnsafe(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;)Lio/reactivex/k0;

    move-result-object p1

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/reactivex/k0;->observeOn(Lio/reactivex/j0;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method public unsubscribe(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;)Lio/reactivex/k0;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->unsubscribe(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;)Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->unsubscribe(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method unsubscribeUnsafe(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;)Lio/reactivex/k0;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubAckSingle;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttUnsubAckSingle;-><init>(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V

    .line 8
    return-object v0
.end method

.method public unsubscribeWith()Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Nested<",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/s;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/s;-><init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic unsubscribeWith()Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5UnsubscribeBuilder$Nested$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->unsubscribeWith()Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Nested;

    move-result-object v0

    return-object v0
.end method
