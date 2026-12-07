.class public Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;
.super Ljava/lang/Object;
.source "MqttWebSocketInitializer.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
.end annotation


# static fields
.field private static final HTTP_AGGREGATOR_NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final HTTP_CODEC_NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final mqttWebSocketCodec:Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "http.aggregator"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;->HTTP_AGGREGATOR_NAME:Ljava/lang/String;

    const-string v0, "http.codec"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;->HTTP_CODEC_NAME:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;->mqttWebSocketCodec:Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;

    .line 6
    return-void
.end method


# virtual methods
.method public initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V
    .locals 10
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ljava/util/function/BiConsumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            "Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;",
            "Ljava/util/function/Consumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;",
            "Ljava/util/function/BiConsumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "/"

    .line 3
    :try_start_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getServerAddress()Ljava/net/InetSocketAddress;

    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/net/URI;

    .line 13
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawSslConfig()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 16
    move-result-object p2

    .line 17
    if-nez p2, :cond_0

    .line 19
    const-string p2, "ws"

    .line 21
    :goto_0
    move-object v3, p2

    .line 22
    goto :goto_1

    .line 23
    :catch_0
    move-exception v0

    .line 24
    move-object p2, v0

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    const-string p2, "wss"

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 36
    move-result v6

    .line 37
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    invoke-virtual {p3}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getServerPath()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {p3}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getQueryString()Ljava/lang/String;

    .line 56
    move-result-object v8

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v4, 0x0

    .line 59
    invoke-direct/range {v2 .. v9}, Ljava/net/URI;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V13:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 64
    invoke-virtual {p3}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getSubprotocol()Ljava/lang/String;

    .line 67
    move-result-object v4

    .line 68
    const/4 v8, 0x1

    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v5, 0x1

    .line 71
    const/4 v6, 0x0

    .line 72
    const v7, 0x10000004

    .line 75
    invoke-static/range {v2 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakerFactory;->newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZ)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    .line 78
    move-result-object p2

    .line 79
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 82
    move-result-object p1

    .line 83
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 85
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;-><init>()V

    .line 88
    const-string v1, "http.codec"

    .line 90
    invoke-interface {p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 93
    move-result-object p1

    .line 94
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;

    .line 96
    const v1, 0xffff

    .line 99
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;-><init>(I)V

    .line 102
    const-string v1, "http.aggregator"

    .line 104
    invoke-interface {p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 107
    move-result-object p1

    .line 108
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketHttpHeaders;

    .line 110
    invoke-virtual {p3}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getHttpHeaders()Ljava/util/Map;

    .line 113
    move-result-object v1

    .line 114
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketHttpHeaders;-><init>(Ljava/util/Map;)V

    .line 117
    const-string v1, "http.headers"

    .line 119
    invoke-interface {p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 122
    move-result-object p1

    .line 123
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;

    .line 125
    invoke-virtual {p3}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getHandshakeTimeoutMs()I

    .line 128
    move-result p3

    .line 129
    invoke-direct {v0, p2, p3, p4, p5}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;ILjava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 132
    const-string p2, "ws.handshake"

    .line 134
    invoke-interface {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 137
    move-result-object p1

    .line 138
    const-string p2, "ws.mqtt"

    .line 140
    iget-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;->mqttWebSocketCodec:Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;

    .line 142
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 145
    return-void

    .line 146
    :goto_2
    invoke-interface {p5, p1, p2}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    return-void
.end method
