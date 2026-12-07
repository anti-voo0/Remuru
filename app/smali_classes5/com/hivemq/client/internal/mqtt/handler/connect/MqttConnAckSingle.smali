.class public Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;
.super Lio/reactivex/k0;
.source "MqttConnAckSingle.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/reactivex/k0<",
        "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
        ">;"
    }
.end annotation


# static fields
.field private static final LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/logging/InternalLoggerFactory;->getLogger(Ljava/lang/Class;)Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->setDefaults(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 12
    return-void
.end method

.method private static connect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->getDisposable()Lio/reactivex/disposables/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lio/reactivex/disposables/c;->isDisposed()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->releaseEventLoop()V

    .line 14
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawState()Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    move-result-object p0

    .line 18
    sget-object p1, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 20
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getClientComponent()Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;->connectionComponentBuilder()Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent$Builder;

    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent$Builder;->connect(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent$Builder;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent$Builder;->connAckFlow(Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent$Builder;

    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent$Builder;->build()Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent;

    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent;->bootstrap()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 58
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawLocalAddress()Ljava/net/InetSocketAddress;

    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/connect/c;

    .line 72
    invoke-direct {v1, p3, p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/connect/c;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)V

    .line 75
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 78
    return-void
.end method

.method public static synthetic d(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 6

    .prologue
    .line 1
    invoke-interface {p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 4
    move-result-object p4

    .line 5
    if-eqz p4, :cond_1

    .line 7
    new-instance v2, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;

    .line 9
    invoke-direct {v2, p4}, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;-><init>(Ljava/lang/Throwable;)V

    .line 12
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 15
    move-result p4

    .line 16
    if-eqz p4, :cond_0

    .line 18
    sget-object v1, Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;->CLIENT:Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;

    .line 20
    move-object v5, p0

    .line 21
    move-object v0, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v4, p3

    .line 24
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 27
    return-void

    .line 28
    :cond_0
    move-object v5, p0

    .line 29
    move-object v0, p1

    .line 30
    move-object v3, p2

    .line 31
    move-object v4, p3

    .line 32
    new-instance p0, Lcom/hivemq/client/internal/mqtt/handler/connect/b;

    .line 34
    move-object v1, v0

    .line 35
    move-object v0, p0

    .line 36
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/handler/connect/b;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 39
    invoke-interface {v5, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 42
    :cond_1
    return-void
.end method

.method public static synthetic e(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->isReconnect()Z

    .line 4
    move-result p4

    .line 5
    if-eqz p4, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawState()Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    move-result-object p4

    .line 11
    sget-object p5, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED_RECONNECT:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 13
    sget-object v0, Lcom/hivemq/client/mqtt/MqttClientState;->CONNECTING_RECONNECT:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 15
    invoke-static {p4, p5, v0}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result p4

    .line 19
    if-eqz p4, :cond_2

    .line 21
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->getTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 24
    move-result-object p4

    .line 25
    invoke-virtual {p1, p4}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->setCurrentTransportConfig(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V

    .line 28
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->getConnect()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 31
    move-result-object p0

    .line 32
    new-instance p4, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 34
    invoke-direct {p4, p2}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;-><init>(Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)V

    .line 37
    invoke-static {p1, p0, p4, p3}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->connect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 40
    return-void

    .line 41
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawState()Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    move-result-object p0

    .line 45
    sget-object p3, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED_RECONNECT:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 47
    sget-object p4, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 49
    invoke-static {p0, p3, p4}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_2

    .line 55
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->releaseEventLoop()V

    .line 58
    if-eqz p2, :cond_2

    .line 60
    if-nez p5, :cond_1

    .line 62
    new-instance p0, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;

    .line 64
    const-string p1, "Reconnect was cancelled."

    .line 66
    invoke-direct {p0, p1}, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;-><init>(Ljava/lang/String;)V

    .line 69
    invoke-virtual {p2, p0}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->onError(Ljava/lang/Throwable;)V

    .line 72
    return-void

    .line 73
    :cond_1
    new-instance p0, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;

    .line 75
    invoke-direct {p0, p5}, Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;-><init>(Ljava/lang/Throwable;)V

    .line 78
    invoke-virtual {p2, p0}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->onError(Ljava/lang/Throwable;)V

    .line 81
    :cond_2
    return-void
.end method

.method public static synthetic f(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->getFuture()Ljava/util/concurrent/CompletableFuture;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/connect/a;

    .line 7
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/handler/connect/a;-><init>(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/concurrent/CompletableFuture;->whenComplete(Ljava/util/function/BiConsumer;)Ljava/util/concurrent/CompletableFuture;

    .line 13
    return-void
.end method

.method public static synthetic g(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/exceptions/ConnectionFailedException;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 6

    .prologue
    .line 1
    sget-object v1, Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;->CLIENT:Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;

    .line 3
    move-object v0, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 11
    return-void
.end method

.method private static reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;ILcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p6    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 4
    new-instance v0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    move-result-object v1

    invoke-direct {v0, p6, p4, p3, v1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;ILcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V

    .line 6
    invoke-static {p0, p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientDisconnectedContextImpl;->of(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;)Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedContext;

    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getDisconnectedListeners()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object p3

    invoke-interface {p3}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->iterator()Lcom/hivemq/client/internal/util/collections/ImmutableList$ImmutableListIterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_0

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedListener;

    .line 8
    :try_start_0
    invoke-interface {p4, p1}, Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedListener;->onDisconnected(Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p4

    .line 9
    sget-object v1, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    const-string v2, "Unexpected exception thrown by disconnected listener."

    invoke-interface {v1, v2, p4}, Lcom/hivemq/client/internal/logging/InternalLogger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->isReconnect()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawState()Ljava/util/concurrent/atomic/AtomicReference;

    move-result-object p1

    sget-object p2, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED_RECONNECT:Lcom/hivemq/client/mqtt/MqttClientState;

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 12
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/connect/d;

    invoke-direct {p1, v0, p0, p5, p6}, Lcom/hivemq/client/internal/mqtt/handler/connect/d;-><init>(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    sget-object p2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 13
    invoke-virtual {v0, p2}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->getDelay(Ljava/util/concurrent/TimeUnit;)J

    move-result-wide p3

    .line 14
    invoke-interface {p6, p1, p3, p4, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 15
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->isResubscribeIfSessionExpired()Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->setResubscribeIfSessionExpired(Z)V

    .line 16
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->isRepublishIfSessionExpired()Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->setRepublishIfSessionExpired(Z)V

    .line 17
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->afterOnDisconnected()V

    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawState()Ljava/util/concurrent/atomic/AtomicReference;

    move-result-object p1

    sget-object p3, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED:Lcom/hivemq/client/mqtt/MqttClientState;

    invoke-virtual {p1, p3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 19
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->releaseEventLoop()V

    if-eqz p5, :cond_2

    .line 20
    invoke-virtual {p5, p2}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->onError(Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public static reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 8
    .param p0    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p4}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->setDone()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p4}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->getAttempts()I

    move-result v0

    add-int/lit8 v5, v0, 0x1

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    move-object v7, p5

    invoke-static/range {v1 .. v7}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;ILcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    :cond_0
    return-void
.end method

.method public static reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 7
    .param p0    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v6, p4

    .line 3
    invoke-static/range {v0 .. v6}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->reconnect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;ILcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 3
    .param p1    # Lio/reactivex/n0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getRawState()Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 9
    sget-object v2, Lcom/hivemq/client/mqtt/MqttClientState;->CONNECTING:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 11
    invoke-static {v0, v1, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/exceptions/MqttClientStateExceptions;->alreadyConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 24
    return-void

    .line 25
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 27
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;-><init>(Lio/reactivex/n0;)V

    .line 30
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->getDisposable()Lio/reactivex/disposables/c;

    .line 33
    move-result-object v1

    .line 34
    invoke-interface {p1, v1}, Lio/reactivex/n0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 37
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->clientConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 39
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 41
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->acquireEventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 44
    move-result-object v2

    .line 45
    invoke-static {p1, v1, v0, v2}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->connect(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 48
    return-void
.end method
