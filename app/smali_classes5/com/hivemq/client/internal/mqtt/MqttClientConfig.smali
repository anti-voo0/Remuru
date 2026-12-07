.class public Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
.super Ljava/lang/Object;
.source "MqttClientConfig.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final advancedConfig:Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final clientComponent:Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private volatile clientIdentifier:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final connectDefaults:Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final connectedListeners:Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedListener;",
            ">;"
        }
    .end annotation
.end field

.field private volatile connectionConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private currentSslContext:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private currentTransportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final disconnectedListeners:Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedListener;",
            ">;"
        }
    .end annotation
.end field

.field private volatile eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private eventLoopAcquireCount:J

.field private eventLoopAcquires:I

.field private final executorConfig:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final mqttVersion:Lcom/hivemq/client/mqtt/MqttVersion;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private republishIfSessionExpired:Z

.field private resubscribeIfSessionExpired:Z

.field private final state:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/hivemq/client/mqtt/MqttClientState;",
            ">;"
        }
    .end annotation
.end field

.field private final transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/mqtt/MqttVersion;Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;Lcom/hivemq/client/internal/util/collections/ImmutableList;Lcom/hivemq/client/internal/util/collections/ImmutableList;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/MqttVersion;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p7    # Lcom/hivemq/client/internal/util/collections/ImmutableList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p8    # Lcom/hivemq/client/internal/util/collections/ImmutableList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttVersion;",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;",
            "Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedListener;",
            ">;",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedListener;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->mqttVersion:Lcom/hivemq/client/mqtt/MqttVersion;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->clientIdentifier:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->executorConfig:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 12
    iput-object p5, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->advancedConfig:Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    .line 14
    iput-object p6, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectDefaults:Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;

    .line 16
    iput-object p7, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectedListeners:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 18
    iput-object p8, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->disconnectedListeners:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 20
    sget-object p1, Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;->INSTANCE:Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;

    .line 22
    invoke-interface {p1}, Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;->clientComponentBuilder()Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;->clientConfig(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;

    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1}, Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;->build()Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->clientComponent:Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;

    .line 36
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 38
    sget-object p2, Lcom/hivemq/client/mqtt/MqttClientState;->DISCONNECTED:Lcom/hivemq/client/mqtt/MqttClientState;

    .line 40
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 43
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->state:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->currentTransportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 47
    return-void
.end method

.method public static synthetic a(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->state:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquireCount:J

    .line 6
    cmp-long p1, p1, v1

    .line 8
    if-nez p1, :cond_0

    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 13
    sget-object p1, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->INSTANCE:Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 15
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->executorConfig:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 17
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getRawNettyExecutor()Ljava/util/concurrent/Executor;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, p0}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->releaseEventLoop(Ljava/util/concurrent/Executor;)V

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p0
.end method


# virtual methods
.method public acquireEventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 5
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->state:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquires:I

    .line 6
    add-int/lit8 v1, v1, 0x1

    .line 8
    iput v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquires:I

    .line 10
    iget-wide v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquireCount:J

    .line 12
    const-wide/16 v3, 0x1

    .line 14
    add-long/2addr v1, v3

    .line 15
    iput-wide v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquireCount:J

    .line 17
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 19
    if-nez v1, :cond_0

    .line 21
    sget-object v1, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->INSTANCE:Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 23
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->executorConfig:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 25
    invoke-virtual {v2}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getRawNettyExecutor()Ljava/util/concurrent/Executor;

    .line 28
    move-result-object v2

    .line 29
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->executorConfig:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 31
    invoke-virtual {v3}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getRawNettyThreads()I

    .line 34
    move-result v3

    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->acquireEventLoop(Ljava/util/concurrent/Executor;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 38
    move-result-object v1

    .line 39
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    monitor-exit v0

    .line 45
    return-object v1

    .line 46
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw v1
.end method

.method public executeInEventLoop(Ljava/lang/Runnable;)Z
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/util/ExecutorUtil;->execute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public getAdvancedConfig()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->advancedConfig:Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    return-object v0
.end method

.method public bridge synthetic getAdvancedConfig()Lcom/hivemq/client/mqtt/mqtt5/advanced/Mqtt5ClientAdvancedConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getAdvancedConfig()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    move-result-object v0

    return-object v0
.end method

.method public getAutomaticReconnect()Ljava/util/Optional;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/lifecycle/MqttClientAutoReconnect;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->disconnectedListeners:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->iterator()Lcom/hivemq/client/internal/util/collections/ImmutableList$ImmutableListIterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedListener;

    .line 19
    instance-of v2, v1, Lcom/hivemq/client/mqtt/lifecycle/MqttClientAutoReconnect;

    .line 21
    if-eqz v2, :cond_0

    .line 23
    check-cast v1, Lcom/hivemq/client/mqtt/lifecycle/MqttClientAutoReconnect;

    .line 25
    invoke-static {v1}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_1
    invoke-static {}, Ljava/util/Optional;->empty()Ljava/util/Optional;

    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method

.method public getClientComponent()Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->clientComponent:Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;

    .line 3
    return-object v0
.end method

.method public getClientIdentifier()Ljava/util/Optional;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/datatypes/MqttClientIdentifier;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->clientIdentifier:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;->REQUEST_CLIENT_IDENTIFIER_FROM_SERVER:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    invoke-static {}, Ljava/util/Optional;->empty()Ljava/util/Optional;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->clientIdentifier:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 14
    invoke-static {v0}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getConnectDefaults()Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectDefaults:Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;

    .line 3
    return-object v0
.end method

.method public getConnectedListeners()Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedListener;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectedListeners:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    return-object v0
.end method

.method public bridge synthetic getConnectedListeners()Ljava/util/List;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getConnectedListeners()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object v0

    return-object v0
.end method

.method public getConnectionConfig()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConnectionConfig;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectionConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getCurrentSslContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->currentSslContext:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 3
    return-object v0
.end method

.method public getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->currentTransportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 3
    return-object v0
.end method

.method public getDisconnectedListeners()Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedListener;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->disconnectedListeners:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    return-object v0
.end method

.method public bridge synthetic getDisconnectedListeners()Ljava/util/List;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getDisconnectedListeners()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object v0

    return-object v0
.end method

.method public getEnhancedAuthMechanism()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectDefaults:Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;->enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 5
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->executorConfig:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    return-object v0
.end method

.method public bridge synthetic getExecutorConfig()Lcom/hivemq/client/mqtt/MqttClientExecutorConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getExecutorConfig()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    move-result-object v0

    return-object v0
.end method

.method public getMqttVersion()Lcom/hivemq/client/mqtt/MqttVersion;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->mqttVersion:Lcom/hivemq/client/mqtt/MqttVersion;

    .line 3
    return-object v0
.end method

.method public getRawClientIdentifier()Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->clientIdentifier:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 3
    return-object v0
.end method

.method public getRawConnectionConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectionConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    .line 3
    return-object v0
.end method

.method public getRawState()Ljava/util/concurrent/atomic/AtomicReference;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/hivemq/client/mqtt/MqttClientState;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->state:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    return-object v0
.end method

.method public getSimpleAuth()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5SimpleAuth;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectDefaults:Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;->simpleAuth:Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 5
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getState()Lcom/hivemq/client/mqtt/MqttClientState;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->state:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/mqtt/MqttClientState;

    .line 9
    return-object v0
.end method

.method public getTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    return-object v0
.end method

.method public bridge synthetic getTransportConfig()Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    move-result-object v0

    return-object v0
.end method

.method public getWillPublish()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5WillPublish;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectDefaults:Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig$ConnectDefaults;->willPublish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 5
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public isRepublishIfSessionExpired()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->republishIfSessionExpired:Z

    .line 3
    return v0
.end method

.method public isResubscribeIfSessionExpired()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->resubscribeIfSessionExpired:Z

    .line 3
    return v0
.end method

.method public releaseEventLoop()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->state:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquires:I

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 8
    iput v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquires:I

    .line 10
    if-nez v1, :cond_0

    .line 12
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 14
    iget-wide v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->eventLoopAcquireCount:J

    .line 16
    new-instance v4, Lcom/hivemq/client/internal/mqtt/l;

    .line 18
    invoke-direct {v4, p0, v2, v3}, Lcom/hivemq/client/internal/mqtt/l;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;J)V

    .line 21
    invoke-interface {v1, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw v1
.end method

.method public setClientIdentifier(Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->clientIdentifier:Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 3
    return-void
.end method

.method public setConnectionConfig(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->connectionConfig:Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;

    .line 3
    return-void
.end method

.method public setCurrentSslContext(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->currentSslContext:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 3
    return-void
.end method

.method public setCurrentTransportConfig(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->currentTransportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->currentTransportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 11
    const/4 p1, 0x0

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->currentSslContext:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 14
    :cond_0
    return-void
.end method

.method public setRepublishIfSessionExpired(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->republishIfSessionExpired:Z

    .line 3
    return-void
.end method

.method public setResubscribeIfSessionExpired(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->resubscribeIfSessionExpired:Z

    .line 3
    return-void
.end method
