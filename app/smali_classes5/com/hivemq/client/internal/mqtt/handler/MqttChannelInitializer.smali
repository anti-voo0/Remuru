.class public Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;
.source "MqttChannelInitializer.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
.end annotation


# instance fields
.field private final authHandler:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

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

.field private final connectHandler:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final disconnectHandler:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final encoder:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final webSocketInitializer:Lcom/hivemq/client/internal/shaded/dagger/Lazy;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/dagger/Lazy<",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;Lcom/hivemq/client/internal/shaded/dagger/Lazy;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p7    # Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p8    # Lcom/hivemq/client/internal/shaded/dagger/Lazy;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;",
            "Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;",
            "Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;",
            "Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;",
            "Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;",
            "Lcom/hivemq/client/internal/shaded/dagger/Lazy<",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->connAckFlow:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->encoder:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;

    .line 12
    iput-object p5, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->connectHandler:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;

    .line 14
    iput-object p6, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->disconnectHandler:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;

    .line 16
    iput-object p7, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->authHandler:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;

    .line 18
    iput-object p8, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->webSocketInitializer:Lcom/hivemq/client/internal/shaded/dagger/Lazy;

    .line 20
    return-void
.end method

.method public static synthetic a(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->onError(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->initWebsocket(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->initMqtt(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->initSsl(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 4
    return-void
.end method

.method private initMqtt(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "encoder"

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->encoder:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;

    .line 9
    invoke-interface {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 12
    move-result-object p1

    .line 13
    const-string v0, "auth"

    .line 15
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->authHandler:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;

    .line 17
    invoke-interface {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 20
    move-result-object p1

    .line 21
    const-string v0, "connect"

    .line 23
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->connectHandler:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;

    .line 25
    invoke-interface {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 28
    move-result-object p1

    .line 29
    const-string v0, "disconnect"

    .line 31
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->disconnectHandler:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;

    .line 33
    invoke-interface {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 36
    return-void
.end method

.method private initProxy(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawProxyConfig()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->initSsl(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 19
    new-instance v2, Lcom/hivemq/client/internal/mqtt/handler/a;

    .line 21
    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/handler/a;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V

    .line 24
    new-instance v3, Lcom/hivemq/client/internal/mqtt/handler/b;

    .line 26
    invoke-direct {v3, p0}, Lcom/hivemq/client/internal/mqtt/handler/b;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V

    .line 29
    invoke-static {p1, v1, v0, v2, v3}, Lcom/hivemq/client/internal/mqtt/handler/proxy/MqttProxyInitializer;->initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 32
    return-void
.end method

.method private initSsl(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawSslConfig()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->initWebsocket(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 19
    new-instance v2, Lcom/hivemq/client/internal/mqtt/handler/d;

    .line 21
    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/handler/d;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V

    .line 24
    new-instance v3, Lcom/hivemq/client/internal/mqtt/handler/b;

    .line 26
    invoke-direct {v3, p0}, Lcom/hivemq/client/internal/mqtt/handler/b;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V

    .line 29
    invoke-static {p1, v1, v0, v2, v3}, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslInitializer;->initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 32
    return-void
.end method

.method private initWebsocket(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawWebSocketConfig()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 10
    move-result-object v4

    .line 11
    if-nez v4, :cond_0

    .line 13
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->initMqtt(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->webSocketInitializer:Lcom/hivemq/client/internal/shaded/dagger/Lazy;

    .line 19
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/dagger/Lazy;->get()Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    move-object v1, v0

    .line 24
    check-cast v1, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;

    .line 26
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 28
    new-instance v5, Lcom/hivemq/client/internal/mqtt/handler/c;

    .line 30
    invoke-direct {v5, p0}, Lcom/hivemq/client/internal/mqtt/handler/c;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V

    .line 33
    new-instance v6, Lcom/hivemq/client/internal/mqtt/handler/b;

    .line 35
    invoke-direct {v6, p0}, Lcom/hivemq/client/internal/mqtt/handler/b;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V

    .line 38
    move-object v2, p1

    .line 39
    invoke-virtual/range {v1 .. v6}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;->initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 42
    return-void
.end method

.method private onError(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Throwable;)V
    .locals 6
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
    sget-object v1, Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;->CLIENT:Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;

    .line 8
    new-instance v2, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;

    .line 10
    invoke-direct {v2, p2}, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;-><init>(Ljava/lang/Throwable;)V

    .line 13
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 15
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->connAckFlow:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 17
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 20
    move-result-object v5

    .line 21
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 24
    return-void
.end method


# virtual methods
.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannel;

    .line 14
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;->setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;->setKeepAlive(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;->setTcpNoDelay(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 34
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getSocketConnectTimeoutMs()I

    .line 41
    move-result v1

    .line 42
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 45
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->initProxy(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 52
    return-void
.end method

.method public isSharable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
