.class abstract Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule;
.super Ljava/lang/Object;
.source "ConnectionModule.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/dagger/Module;
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static provideAuthHandler(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/shaded/dagger/Lazy;Lcom/hivemq/client/internal/shaded/dagger/Lazy;)Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;
    .locals 0
    .param p0    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/shaded/dagger/Lazy;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/dagger/Lazy;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
    .end annotation

    .annotation runtime Lcom/hivemq/client/internal/shaded/dagger/Provides;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;",
            "Lcom/hivemq/client/internal/shaded/dagger/Lazy<",
            "Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/dagger/Lazy<",
            "Lcom/hivemq/client/internal/mqtt/handler/auth/MqttDisconnectOnAuthHandler;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/dagger/Lazy;->get()Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/dagger/Lazy;->get()Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;

    .line 20
    return-object p0
.end method

.method static provideBootstrap(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 2
    .param p0    # Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/dagger/Provides;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;-><init>()V

    .line 6
    sget-object v1, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->INSTANCE:Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 8
    invoke-virtual {v1}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->getChannelFactory()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 18
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->handler(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 24
    return-object p0
.end method
