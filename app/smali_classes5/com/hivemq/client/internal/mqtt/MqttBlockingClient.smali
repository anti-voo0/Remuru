.class public Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;
.super Ljava/lang/Object;
.source "MqttBlockingClient.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;
    }
.end annotation


# instance fields
.field private final delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttRxClient;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 6
    return-void
.end method

.method static handleSubAck(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;
    .locals 2
    .param p0    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;->getReasonCodes()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;

    .line 21
    invoke-interface {v1}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;->isError()Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v0, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5SubAckException;

    .line 30
    const-string v1, "SUBACK contains at least one error code."

    .line 32
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5SubAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;Ljava/lang/String;)V

    .line 35
    throw v0

    .line 36
    :cond_1
    return-object p0
.end method

.method static handleUnsubAck(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;)Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;
    .locals 2
    .param p0    # Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;->getReasonCodes()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;

    .line 21
    invoke-interface {v1}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;->isError()Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v0, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5UnsubAckException;

    .line 30
    const-string v1, "UNSUBACK contains at least one error code."

    .line 32
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5UnsubAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;Ljava/lang/String;)V

    .line 35
    throw v0

    .line 36
    :cond_1
    return-object p0
.end method


# virtual methods
.method public connect()Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;

    move-result-object v0

    return-object v0
.end method

.method public connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    move-result-object p1

    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->connectUnsafe(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)Lio/reactivex/k0;

    move-result-object p1

    invoke-virtual {p1}, Lio/reactivex/k0;->blockingGet()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/util/AsyncRuntimeException;->fillInStackTrace(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1
.end method

.method public connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Send;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Send<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Send;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/i;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/i;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Send;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic connectWith()Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5ConnectBuilder$Send;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Send;

    move-result-object v0

    return-object v0
.end method

.method public disconnect()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->disconnect(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;)V

    return-void
.end method

.method public disconnect(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->disconnect(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;)Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    move-result-object p1

    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->disconnectUnsafe(Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)Lio/reactivex/c;

    move-result-object p1

    invoke-virtual {p1}, Lio/reactivex/c;->blockingAwait()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/util/AsyncRuntimeException;->fillInStackTrace(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1
.end method

.method public disconnectWith()Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$SendVoid;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$SendVoid;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/j;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/j;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$SendVoid;-><init>(Ljava/util/function/Consumer;)V

    return-object v0
.end method

.method public bridge synthetic disconnectWith()Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectBuilder$SendVoid;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->disconnectWith()Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnectBuilder$SendVoid;

    move-result-object v0

    return-object v0
.end method

.method public getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getConfig()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    move-result-object v0

    return-object v0
.end method

.method public publish(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;)Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->publish(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;)Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publishUnsafe(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)Lio/reactivex/k0;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lio/reactivex/k0;->blockingGet()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-static {p1}, Lcom/hivemq/client/internal/util/AsyncRuntimeException;->fillInStackTrace(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;

    .line 22
    move-result-object p1

    .line 23
    throw p1
.end method

.method public publishWith()Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$Send;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$Send<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$Send;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/g;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/g;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$Send;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic publishWith()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishBuilder$Send;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->publishWith()Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$Send;

    move-result-object v0

    return-object v0
.end method

.method public publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;)Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient$Mqtt5Publishes;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient$Mqtt5Publishes;

    move-result-object p1

    return-object p1
.end method

.method public publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient$Mqtt5Publishes;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    const-string v0, "Global publish filter"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v1, p1, p2}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publishesUnsafe(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;-><init>(Lio/reactivex/l;)V

    return-object v0
.end method

.method public reauth()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->reauthUnsafe()Lio/reactivex/c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lio/reactivex/c;->blockingAwait()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-void

    .line 11
    :catch_0
    move-exception v0

    .line 12
    invoke-static {v0}, Lcom/hivemq/client/internal/util/AsyncRuntimeException;->fillInStackTrace(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;

    .line 15
    move-result-object v0

    .line 16
    throw v0
.end method

.method public subscribe(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->subscribe(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/MqttClient;->getState()Lcom/hivemq/client/mqtt/MqttClientState;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/mqtt/MqttClientState;->isConnectedOrReconnect()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 17
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribeUnsafe(Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)Lio/reactivex/k0;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lio/reactivex/k0;->blockingGet()Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;

    .line 27
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->handleSubAck(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;

    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/exceptions/MqttClientStateExceptions;->notConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 37
    move-result-object p1

    .line 38
    throw p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    :goto_0
    invoke-static {p1}, Lcom/hivemq/client/internal/util/AsyncRuntimeException;->fillInStackTrace(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;

    .line 42
    move-result-object p1

    .line 43
    throw p1
.end method

.method public subscribeWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Send;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Send<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Send;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/h;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/h;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Send;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic subscribeWith()Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Send$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->subscribeWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Send;

    move-result-object v0

    return-object v0
.end method

.method public toAsync()Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->toAsync()Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic toAsync()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5AsyncClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->toAsync()Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;

    move-result-object v0

    return-object v0
.end method

.method public toRx()Lcom/hivemq/client/internal/mqtt/MqttRxClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    return-object v0
.end method

.method public bridge synthetic toRx()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5RxClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->toRx()Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    move-result-object v0

    return-object v0
.end method

.method public unsubscribe(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;)Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->unsubscribe(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;)Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;

    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/MqttClient;->getState()Lcom/hivemq/client/mqtt/MqttClientState;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/mqtt/MqttClientState;->isConnectedOrReconnect()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 17
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->unsubscribeUnsafe(Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;)Lio/reactivex/k0;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lio/reactivex/k0;->blockingGet()Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;

    .line 27
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->handleUnsubAck(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;)Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;

    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/exceptions/MqttClientStateExceptions;->notConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 37
    move-result-object p1

    .line 38
    throw p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    :goto_0
    invoke-static {p1}, Lcom/hivemq/client/internal/util/AsyncRuntimeException;->fillInStackTrace(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;

    .line 42
    move-result-object p1

    .line 43
    throw p1
.end method

.method public unsubscribeWith()Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Send;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Send<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/unsuback/Mqtt5UnsubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Send;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/k;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/k;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Send;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic unsubscribeWith()Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5UnsubscribeBuilder$Send$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;->unsubscribeWith()Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribeBuilder$Send;

    move-result-object v0

    return-object v0
.end method
