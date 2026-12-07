.class public Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectCompletable;
.super Lio/reactivex/c;
.source "MqttDisconnectCompletable.java"


# instance fields
.field private final clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final disconnect:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/c;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectCompletable;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectCompletable;->disconnect:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/f;)V
    .locals 2
    .param p1    # Lio/reactivex/f;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectCompletable;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawConnectionConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/exceptions/MqttClientStateExceptions;->notConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->g(Ljava/lang/Throwable;Lio/reactivex/f;)V

    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getChannel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 24
    move-result-object v0

    .line 25
    const-string v1, "disconnect"

    .line 27
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->get(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;

    .line 33
    if-nez v0, :cond_1

    .line 35
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/exceptions/MqttClientStateExceptions;->notConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->g(Ljava/lang/Throwable;Lio/reactivex/f;)V

    .line 42
    return-void

    .line 43
    :cond_1
    new-instance v1, Lcom/hivemq/client/internal/rx/CompletableFlow;

    .line 45
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/rx/CompletableFlow;-><init>(Lio/reactivex/f;)V

    .line 48
    invoke-interface {p1, v1}, Lio/reactivex/f;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 51
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectCompletable;->disconnect:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    .line 53
    invoke-virtual {v0, p1, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;->disconnect(Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;Lcom/hivemq/client/internal/rx/CompletableFlow;)V

    .line 56
    return-void
.end method
