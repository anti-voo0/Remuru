.class public abstract Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;
.super Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;
.source "MqttTimeoutInboundHandler.java"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# instance fields
.field private timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method protected cancelTimeout()V
    .locals 2
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 12
    :cond_0
    return-void
.end method

.method protected abstract getTimeoutMs()J
.end method

.method protected abstract getTimeoutReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method protected abstract getTimeoutReasonString()Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method protected onDisconnectEvent(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectEvent;)V
    .locals 0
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->cancelTimeout()V

    .line 4
    return-void
.end method

.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->operationSuccessful(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 5
    :cond_1
    instance-of v0, p1, Ljava/io/IOException;

    if-nez v0, :cond_2

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-virtual {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public bridge synthetic operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method

.method protected operationSuccessful(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->scheduleTimeout(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 8
    return-void
.end method

.method public run()V
    .locals 3
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->getTimeoutReasonCode()Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->getTimeoutReasonString()Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5DisconnectReasonCode;Ljava/lang/String;)V

    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->getTimeoutReasonString()Ljava/lang/String;

    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/String;)V

    .line 35
    return-void
.end method

.method protected scheduleTimeout(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->getTimeoutMs()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v2, v0, v2

    .line 9
    if-lez v2, :cond_0

    .line 11
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 14
    move-result-object p1

    .line 15
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 17
    invoke-interface {p1, p0, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/util/MqttTimeoutInboundHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 23
    :cond_0
    return-void
.end method
