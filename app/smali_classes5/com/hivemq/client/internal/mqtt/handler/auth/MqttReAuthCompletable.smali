.class public Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthCompletable;
.super Lio/reactivex/c;
.source "MqttReAuthCompletable.java"


# instance fields
.field private final clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/c;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthCompletable;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthCompletable;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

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
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 25
    const-string v1, "Reauth is not available if enhanced auth was not used during connect"

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->g(Ljava/lang/Throwable;Lio/reactivex/f;)V

    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getChannel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 41
    move-result-object v0

    .line 42
    const-string v1, "auth"

    .line 44
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->get(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 47
    move-result-object v0

    .line 48
    if-nez v0, :cond_2

    .line 50
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/exceptions/MqttClientStateExceptions;->notConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->g(Ljava/lang/Throwable;Lio/reactivex/f;)V

    .line 57
    return-void

    .line 58
    :cond_2
    instance-of v1, v0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthHandler;

    .line 60
    if-nez v1, :cond_3

    .line 62
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 64
    const-string v1, "Auth is still pending"

    .line 66
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 69
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->g(Ljava/lang/Throwable;Lio/reactivex/f;)V

    .line 72
    return-void

    .line 73
    :cond_3
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthHandler;

    .line 75
    new-instance v1, Lcom/hivemq/client/internal/rx/CompletableFlow;

    .line 77
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/rx/CompletableFlow;-><init>(Lio/reactivex/f;)V

    .line 80
    invoke-interface {p1, v1}, Lio/reactivex/f;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 83
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthHandler;->reauth(Lcom/hivemq/client/internal/rx/CompletableFlow;)V

    .line 86
    return-void
.end method
