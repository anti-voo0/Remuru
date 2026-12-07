.class public final Lcom/hivemq/client/internal/mqtt/handler/proxy/MqttProxyInitializer;
.super Ljava/lang/Object;
.source "MqttProxyInitializer.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V
    .locals 1
    .param p0    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljava/util/function/BiConsumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            "Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;",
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
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/proxy/MqttProxyAdapterHandler;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getServerAddress()Ljava/net/InetSocketAddress;

    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p2, p1, p3, p4}, Lcom/hivemq/client/internal/mqtt/handler/proxy/MqttProxyAdapterHandler;-><init>(Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;Ljava/net/InetSocketAddress;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 14
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 17
    move-result-object p0

    .line 18
    const-string p1, "proxy.adapter"

    .line 20
    invoke-interface {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 23
    return-void
.end method
