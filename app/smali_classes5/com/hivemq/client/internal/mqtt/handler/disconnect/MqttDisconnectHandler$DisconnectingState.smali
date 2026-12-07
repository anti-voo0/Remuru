.class Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;
.super Ljava/lang/Object;
.source "MqttDisconnectHandler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "DisconnectingState"
.end annotation


# instance fields
.field private final channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final disconnectEvent:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent$ByUser;

.field private final timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent$ByUser;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;->disconnectEvent:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent$ByUser;

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 11
    move-result-object p1

    .line 12
    const-wide/16 v0, 0xa

    .line 14
    sget-object p2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 16
    invoke-interface {p1, p0, v0, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 22
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 3
    return-object p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object p0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;)Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent$ByUser;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;->disconnectEvent:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent$ByUser;

    .line 3
    return-object p0
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler$DisconnectingState;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 6
    return-void
.end method
