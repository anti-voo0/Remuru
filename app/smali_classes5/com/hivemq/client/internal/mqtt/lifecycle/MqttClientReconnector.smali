.class public Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
.super Ljava/lang/Object;
.source "MqttClientReconnector.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;


# instance fields
.field private afterOnDisconnected:Z

.field private final attempts:I

.field private connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private delayNanos:J

.field private final eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private future:Ljava/util/concurrent/CompletableFuture;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CompletableFuture<",
            "*>;"
        }
    .end annotation
.end field

.field private reconnect:Z

.field private republishIfSessionExpired:Z

.field private resubscribeIfSessionExpired:Z

.field private transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;ILcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnect:Z

    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->resubscribeIfSessionExpired:Z

    .line 10
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->republishIfSessionExpired:Z

    .line 12
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 14
    const-wide/16 v1, 0x0

    .line 16
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->delayNanos:J

    .line 22
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 24
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->attempts:I

    .line 26
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 28
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 30
    return-void
.end method

.method private checkInEventLoop()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 6
    move-result v0

    .line 7
    const-string v1, "MqttClientReconnector must be called from the eventLoop."

    .line 9
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/util/Checks;->state(ZLjava/lang/String;)V

    .line 12
    return-void
.end method

.method private checkInOnDisconnected(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->afterOnDisconnected:Z

    .line 6
    if-nez v0, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 11
    const-string v1, " must only be called in onDisconnected."

    .line 13
    invoke-static {p1, v1}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw v0
.end method


# virtual methods
.method public afterOnDisconnected()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->afterOnDisconnected:Z

    .line 4
    return-void
.end method

.method public connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    return-object p0
.end method

.method public bridge synthetic connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested<",
            "Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/lifecycle/a;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/a;-><init>(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic connectWith()Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5ConnectBuilder$Nested;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public delay(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
    .locals 1
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    const-string v0, "delay"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInOnDisconnected(Ljava/lang/String;)V

    .line 4
    const-string v0, "Time unit"

    invoke-static {p3, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->delayNanos:J

    return-object p0
.end method

.method public bridge synthetic delay(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->delay(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic delay(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .locals 0
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->delay(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public getAttempts()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->attempts:I

    .line 6
    return v0
.end method

.method public getConnect()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->connect:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    return-object v0
.end method

.method public bridge synthetic getConnect()Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->getConnect()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    move-result-object v0

    return-object v0
.end method

.method public getDelay(Ljava/util/concurrent/TimeUnit;)J
    .locals 3
    .param p1    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    const-string v0, "Time unit"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    iget-wide v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->delayNanos:J

    .line 11
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 13
    invoke-virtual {p1, v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 16
    move-result-wide v0

    .line 17
    return-wide v0
.end method

.method public getFuture()Ljava/util/concurrent/CompletableFuture;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/CompletableFuture<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->future:Ljava/util/concurrent/CompletableFuture;

    .line 6
    if-nez v0, :cond_0

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, Ljava/util/concurrent/CompletableFuture;->completedFuture(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;

    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public getTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    return-object v0
.end method

.method public bridge synthetic getTransportConfig()Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->getTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    move-result-object v0

    return-object v0
.end method

.method public isReconnect()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnect:Z

    .line 6
    return v0
.end method

.method public isRepublishIfSessionExpired()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->republishIfSessionExpired:Z

    .line 6
    return v0
.end method

.method public isResubscribeIfSessionExpired()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->resubscribeIfSessionExpired:Z

    .line 6
    return v0
.end method

.method public reconnect(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 4
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnect:Z

    return-object p0
.end method

.method public bridge synthetic reconnect(Z)Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnect(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic reconnect(Z)Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnect(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public reconnectWhen(Ljava/util/concurrent/CompletableFuture;Ljava/util/function/BiConsumer;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
    .locals 1
    .param p1    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/BiConsumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/CompletableFuture<",
            "TT;>;",
            "Ljava/util/function/BiConsumer<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;"
        }
    .end annotation

    .prologue
    .line 3
    const-string v0, "reconnectWhen"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInOnDisconnected(Ljava/lang/String;)V

    .line 4
    const-string v0, "Future"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnect:Z

    if-eqz p2, :cond_0

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    invoke-virtual {p1, p2, v0}, Ljava/util/concurrent/CompletableFuture;->whenCompleteAsync(Ljava/util/function/BiConsumer;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;

    move-result-object p1

    .line 7
    :cond_0
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->future:Ljava/util/concurrent/CompletableFuture;

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    filled-new-array {p2, p1}, [Ljava/util/concurrent/CompletableFuture;

    move-result-object p1

    invoke-static {p1}, Ljava/util/concurrent/CompletableFuture;->allOf([Ljava/util/concurrent/CompletableFuture;)Ljava/util/concurrent/CompletableFuture;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->future:Ljava/util/concurrent/CompletableFuture;

    return-object p0
.end method

.method public bridge synthetic reconnectWhen(Ljava/util/concurrent/CompletableFuture;Ljava/util/function/BiConsumer;)Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .param p1    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/BiConsumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnectWhen(Ljava/util/concurrent/CompletableFuture;Ljava/util/function/BiConsumer;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic reconnectWhen(Ljava/util/concurrent/CompletableFuture;Ljava/util/function/BiConsumer;)Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .locals 0
    .param p1    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/BiConsumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->reconnectWhen(Ljava/util/concurrent/CompletableFuture;Ljava/util/function/BiConsumer;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public republishIfSessionExpired(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    const-string v0, "republishIfSessionExpired"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInOnDisconnected(Ljava/lang/String;)V

    .line 4
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->republishIfSessionExpired:Z

    return-object p0
.end method

.method public bridge synthetic republishIfSessionExpired(Z)Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->republishIfSessionExpired(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic republishIfSessionExpired(Z)Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->republishIfSessionExpired(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public resubscribeIfSessionExpired(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    const-string v0, "resubscribeIfSessionExpired"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInOnDisconnected(Ljava/lang/String;)V

    .line 4
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->resubscribeIfSessionExpired:Z

    return-object p0
.end method

.method public bridge synthetic resubscribeIfSessionExpired(Z)Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->resubscribeIfSessionExpired(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic resubscribeIfSessionExpired(Z)Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->resubscribeIfSessionExpired(Z)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public transportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Nested<",
            "Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;",
            ">;"
        }
    .end annotation

    .prologue
    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/lifecycle/b;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/b;-><init>(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;Ljava/util/function/Function;)V

    return-object v0
.end method

.method public transportConfig(Lcom/hivemq/client/mqtt/MqttClientTransportConfig;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->checkInEventLoop()V

    .line 5
    const-class v0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    const-string v1, "Transport config"

    .line 6
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplemented(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->transportConfig:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    return-object p0
.end method

.method public bridge synthetic transportConfig()Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilder$Nested;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->transportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic transportConfig(Lcom/hivemq/client/mqtt/MqttClientTransportConfig;)Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->transportConfig(Lcom/hivemq/client/mqtt/MqttClientTransportConfig;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic transportConfig(Lcom/hivemq/client/mqtt/MqttClientTransportConfig;)Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;->transportConfig(Lcom/hivemq/client/mqtt/MqttClientTransportConfig;)Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    move-result-object p1

    return-object p1
.end method
