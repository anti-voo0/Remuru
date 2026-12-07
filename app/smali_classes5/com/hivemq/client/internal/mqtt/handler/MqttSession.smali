.class public Lcom/hivemq/client/internal/mqtt/handler/MqttSession;
.super Ljava/lang/Object;
.source "MqttSession.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ClientScope;
.end annotation


# instance fields
.field private expireFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field

.field private hasSession:Z

.field private final incomingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final subscriptionHandler:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->subscriptionHandler:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->incomingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;

    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/hivemq/client/internal/mqtt/handler/MqttSession;Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/hivemq/client/mqtt/exceptions/MqttSessionExpiredException;

    .line 6
    const-string v1, "Session expired as connection was closed."

    .line 8
    invoke-direct {v0, v1, p1}, Lcom/hivemq/client/mqtt/exceptions/MqttSessionExpiredException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 11
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->end(Ljava/lang/Throwable;)V

    .line 14
    return-void
.end method

.method public static synthetic b(Lcom/hivemq/client/internal/mqtt/handler/MqttSession;Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->expireFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->expireFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 8
    new-instance v0, Lcom/hivemq/client/mqtt/exceptions/MqttSessionExpiredException;

    .line 10
    const-string v1, "Session expired after expiry interval"

    .line 12
    invoke-direct {v0, v1, p1}, Lcom/hivemq/client/mqtt/exceptions/MqttSessionExpiredException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->end(Ljava/lang/Throwable;)V

    .line 18
    :cond_0
    return-void
.end method

.method private end(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->hasSession:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->hasSession:Z

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;

    .line 10
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;->onSessionEnd(Ljava/lang/Throwable;)V

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->incomingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;

    .line 15
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;->onSessionEnd(Ljava/lang/Throwable;)V

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->subscriptionHandler:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    .line 20
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->onSessionEnd(Ljava/lang/Throwable;)V

    .line 23
    :cond_0
    return-void
.end method


# virtual methods
.method public expire(Ljava/lang/Throwable;Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getSessionExpiryInterval()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long p2, v0, v2

    .line 9
    if-nez p2, :cond_0

    .line 11
    new-instance p2, Lcom/hivemq/client/internal/mqtt/handler/e;

    .line 13
    invoke-direct {p2, p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/e;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttSession;Ljava/lang/Throwable;)V

    .line 16
    invoke-interface {p3, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    return-void

    .line 20
    :cond_0
    const-wide v2, 0xffffffffL

    .line 25
    cmp-long p2, v0, v2

    .line 27
    if-eqz p2, :cond_1

    .line 29
    new-instance p2, Lcom/hivemq/client/internal/mqtt/handler/f;

    .line 31
    invoke-direct {p2, p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/f;-><init>(Lcom/hivemq/client/internal/mqtt/handler/MqttSession;Ljava/lang/Throwable;)V

    .line 34
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 36
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 39
    move-result-wide v0

    .line 40
    long-to-double v0, v0

    .line 41
    const-wide v2, 0x3ff199999999999aL    # 1.1

    .line 46
    mul-double/2addr v0, v2

    .line 47
    double-to-long v0, v0

    .line 48
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 50
    invoke-interface {p3, p2, v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->expireFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 56
    :cond_1
    return-void
.end method

.method public startOrResume(Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->hasSession:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;->isSessionPresent()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    new-instance v0, Lcom/hivemq/client/mqtt/exceptions/MqttSessionExpiredException;

    .line 13
    new-instance v1, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;

    .line 15
    const-string v2, "Session expired as CONNACK did not contain the session present flag."

    .line 17
    invoke-direct {v1, p1, v2}, Lcom/hivemq/client/mqtt/mqtt5/exceptions/Mqtt5ConnAckException;-><init>(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;Ljava/lang/String;)V

    .line 20
    invoke-direct {v0, v2, v1}, Lcom/hivemq/client/mqtt/exceptions/MqttSessionExpiredException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->end(Ljava/lang/Throwable;)V

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->hasSession:Z

    .line 29
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->expireFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 31
    if-eqz p1, :cond_1

    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 37
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->expireFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 40
    :cond_1
    const-string p1, "subscription"

    .line 42
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->subscriptionHandler:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    .line 44
    const-string v1, "decoder"

    .line 46
    invoke-interface {p3, v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addAfter(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 49
    const-string p1, "qos.incoming"

    .line 51
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->incomingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;

    .line 53
    invoke-interface {p3, v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addAfter(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 56
    const-string p1, "qos.outgoing"

    .line 58
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;

    .line 60
    invoke-interface {p3, v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addAfter(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 63
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->subscriptionHandler:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    .line 65
    invoke-virtual {p1, p2, p4}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->onSessionStartOrResume(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 68
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->incomingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;

    .line 70
    invoke-virtual {p1, p2, p4}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;->onSessionStartOrResume(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 73
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;

    .line 75
    invoke-virtual {p1, p2, p4}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;->onSessionStartOrResume(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 78
    return-void
.end method
