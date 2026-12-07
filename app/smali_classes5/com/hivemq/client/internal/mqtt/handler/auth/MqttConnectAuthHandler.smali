.class public Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;
.super Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;
.source "MqttConnectAuthHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/netty/DefaultChannelOutboundHandler;


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 4
    move-result-object p2

    .line 5
    const-string v0, "Auth mechanism"

    .line 7
    invoke-static {p2, v0}, Lcom/hivemq/client/internal/util/Checks;->stateNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;)V

    .line 16
    return-void
.end method

.method public static synthetic h(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;->WAIT_FOR_SERVER:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 10
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawClientIdentifier()Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;->build()Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;

    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p1, v0, p2}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->createStateful(Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuth;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttStatefulConnect;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p4, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 29
    return-void
.end method

.method public static synthetic i(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;)Ljava/util/concurrent/CompletableFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->authMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 3
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-interface {v0, p0, p1, p2}, Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;->onAuth(Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5EnhancedAuthBuilder;)Ljava/util/concurrent/CompletableFuture;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic j(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->authMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 3
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;->getCause()Ljava/lang/Throwable;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;->onAuthError(Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;Ljava/lang/Throwable;)V

    .line 12
    return-void
.end method

.method public static synthetic k(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)Ljava/util/concurrent/CompletableFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->authMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 3
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;->onAuthSuccess(Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;)Ljava/util/concurrent/CompletableFuture;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic l(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;

    .line 7
    invoke-direct {v0, p1}, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;-><init>(Ljava/lang/Throwable;)V

    .line 10
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Throwable;)V

    .line 13
    return-void
.end method

.method public static synthetic m(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->authMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 3
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;->onAuthRejected(Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;)V

    .line 8
    return-void
.end method

.method public static synthetic n(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;->NONE:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 8
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthHandler;

    .line 14
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttReAuthHandler;-><init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;)V

    .line 17
    const-string v2, "auth"

    .line 19
    invoke-interface {v0, p0, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->replace(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 22
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 25
    return-void
.end method

.method public static synthetic o(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->NOT_AUTHORIZED:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 7
    new-instance v0, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 9
    const-string v1, "Server CONNACK with reason code SUCCESS not accepted."

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 14
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 17
    return-void
.end method

.method private readConnAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->cancelTimeout()V

    .line 4
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCode;->getReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckReasonCode;

    .line 10
    invoke-interface {v0}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;->isError()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;->readConnAckError(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V

    .line 19
    return-void

    .line 20
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;->validateConnAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;->readConnAckSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V

    .line 29
    :cond_1
    return-void
.end method

.method private readConnAckError(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/auth/k;

    .line 3
    invoke-direct {v0, p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/k;-><init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V

    .line 6
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->callMechanism(Ljava/lang/Runnable;)V

    .line 9
    sget-object v0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;->NONE:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 11
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 13
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    const-string v2, "CONNECT failed as CONNACK contained an Error Code: "

    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties$WithReason$WithCode;->getReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v2, "."

    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v0, p2, v1}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 45
    sget-object p2, Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;->SERVER:Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;

    .line 47
    invoke-static {p1, v0, p2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->fireDisconnectEvent(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Throwable;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;)V

    .line 50
    return-void
.end method

.method private readConnAckSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;->WAIT_FOR_SERVER:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 13
    new-instance v1, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 15
    const-string v2, "Must not receive CONNACK with reason code SUCCESS if client side AUTH is pending."

    .line 17
    invoke-direct {v1, p2, v2}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 20
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 23
    return-void

    .line 24
    :cond_0
    sget-object p1, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;->IN_PROGRESS_DONE:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 26
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 28
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/auth/h;

    .line 30
    invoke-direct {p1, p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/h;-><init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V

    .line 33
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/auth/i;

    .line 35
    invoke-direct {v0, p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/i;-><init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V

    .line 38
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/auth/j;

    .line 40
    invoke-direct {v1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/j;-><init>(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V

    .line 43
    invoke-virtual {p0, p1, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->callMechanismFutureResult(Ljava/util/function/Supplier;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 46
    return-void
.end method

.method private validateConnAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)Z
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;->getRawEnhancedAuth()Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5EnhancedAuth;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 11
    move-result-object p1

    .line 12
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 14
    new-instance v2, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 16
    const-string v3, "Auth method in CONNACK must be present."

    .line 18
    invoke-direct {v2, p2, v3}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 21
    invoke-static {p1, v0, v2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 24
    return v1

    .line 25
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5EnhancedAuth;->getMethod()Lcom/hivemq/client/mqtt/datatypes/MqttUtf8String;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->getMethod()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 39
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 42
    move-result-object p1

    .line 43
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 45
    new-instance v2, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 47
    const-string v3, "Auth method in CONNACK must be the same as in the CONNECT."

    .line 49
    invoke-direct {v2, p2, v3}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 52
    invoke-static {p1, v0, v2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 55
    return v1

    .line 56
    :cond_1
    const/4 p1, 0x1

    .line 57
    return p1
.end method

.method private writeConnect(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->getMethod()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;)V

    .line 10
    sget-object v1, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;->IN_PROGRESS_INIT:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 12
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 14
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/auth/l;

    .line 16
    invoke-direct {v1, p0, p1, v0}, Lcom/hivemq/client/internal/mqtt/handler/auth/l;-><init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;)V

    .line 19
    new-instance v2, Lcom/hivemq/client/internal/mqtt/handler/auth/m;

    .line 21
    invoke-direct {v2, p0, p1, v0, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/m;-><init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 24
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/auth/n;

    .line 26
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 29
    invoke-virtual {p0, v1, v2, p1}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->callMechanismFuture(Ljava/util/function/Supplier;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 32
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
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;->readConnAck(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V

    .line 10
    return-void

    .line 11
    :cond_0
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/auth/MqttAuth;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    check-cast p2, Lcom/hivemq/client/internal/mqtt/message/auth/MqttAuth;

    .line 17
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->readAuth(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/auth/MqttAuth;)V

    .line 20
    return-void

    .line 21
    :cond_1
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 24
    return-void
.end method

.method protected getTimeoutReasonString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Timeout while waiting for AUTH or CONNACK."

    .line 3
    return-object v0
.end method

.method protected onDisconnectEvent(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;)V
    .locals 1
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
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 6
    sget-object v0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;->NONE:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 8
    if-eq p1, v0, :cond_0

    .line 10
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/auth/o;

    .line 12
    invoke-direct {p1, p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/o;-><init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;)V

    .line 15
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->callMechanism(Ljava/lang/Runnable;)V

    .line 18
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler;->state:Lcom/hivemq/client/internal/mqtt/handler/auth/AbstractMqttAuthHandler$MqttAuthState;

    .line 20
    :cond_0
    return-void
.end method

.method readAuthSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/auth/MqttAuth;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/auth/MqttAuth;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 7
    new-instance v1, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5AuthException;

    .line 9
    const-string v2, "Must not receive AUTH with reason code SUCCESS during connect auth."

    .line 11
    invoke-direct {v1, p2, v2}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5AuthException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5Auth;Ljava/lang/String;)V

    .line 14
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 17
    return-void
.end method

.method readReAuth(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/message/auth/MqttAuth;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/auth/MqttAuth;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 7
    new-instance v1, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5AuthException;

    .line 9
    const-string v2, "Must not receive AUTH with reason code REAUTHENTICATE during connect auth."

    .line 11
    invoke-direct {v1, p2, v2}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5AuthException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5Auth;Ljava/lang/String;)V

    .line 14
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/Throwable;)V

    .line 17
    return-void
.end method

.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 7
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;->writeConnect(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 14
    return-void
.end method
