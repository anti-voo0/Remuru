.class public Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;
.super Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;
.source "MqttPingHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/netty/DefaultChannelOutboundHandler;
.implements Ljava/lang/Runnable;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
.end annotation


# static fields
.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final PINGRESP_REQUIRED:Z


# instance fields
.field private final keepAliveNanos:J

.field private lastFlushTimeNanos:J

.field private lastReadTimeNanos:J

.field private messageRead:Z

.field private pingReqFlushed:Z

.field private pingReqWritten:Z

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
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ping"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->NAME:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(IJJ)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;-><init>()V

    .line 4
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    int-to-long v1, p1

    .line 7
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 10
    move-result-wide v0

    .line 11
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 13
    const-wide/16 v2, 0x64

    .line 15
    invoke-virtual {p1, v2, v3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 18
    move-result-wide v2

    .line 19
    sub-long/2addr v0, v2

    .line 20
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->keepAliveNanos:J

    .line 22
    iput-wide p2, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->lastFlushTimeNanos:J

    .line 24
    iput-wide p4, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->lastReadTimeNanos:J

    .line 26
    return-void
.end method

.method private nextDelay(J)J
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->keepAliveNanos:J

    .line 3
    iget-wide v2, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->lastReadTimeNanos:J

    .line 5
    iget-wide v4, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->lastFlushTimeNanos:J

    .line 7
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr p1, v2

    .line 12
    sub-long/2addr v0, p1

    .line 13
    return-wide v0
.end method

.method private schedule(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;J)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    invoke-interface {p1, p0, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 13
    return-void
.end method


# virtual methods
.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->lastReadTimeNanos:J

    .line 7
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/ping/MqttPingResp;

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iput-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->messageRead:Z

    .line 14
    return-void

    .line 15
    :cond_0
    iput-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->messageRead:Z

    .line 17
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 20
    return-void
.end method

.method public flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->lastFlushTimeNanos:J

    .line 7
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 10
    return-void
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 7
    move-result-wide v0

    .line 8
    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->nextDelay(J)J

    .line 11
    move-result-wide v0

    .line 12
    invoke-direct {p0, p1, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->schedule(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;J)V

    .line 15
    return-void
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
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 9
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 12
    :cond_0
    return-void
.end method

.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->isSuccess()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->pingReqFlushed:Z

    :cond_0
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

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method

.method public run()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->pingReqWritten:Z

    .line 8
    if-eqz v1, :cond_2

    .line 10
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->pingReqFlushed:Z

    .line 12
    if-nez v1, :cond_1

    .line 14
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 17
    move-result-object v0

    .line 18
    const-string v1, "Timeout while writing PINGREQ"

    .line 20
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/String;)V

    .line 23
    return-void

    .line 24
    :cond_1
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->messageRead:Z

    .line 26
    if-nez v1, :cond_2

    .line 28
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 31
    move-result-object v0

    .line 32
    const-string v1, "Timeout while waiting for PINGRESP"

    .line 34
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/String;)V

    .line 37
    return-void

    .line 38
    :cond_2
    const/4 v0, 0x0

    .line 39
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->pingReqFlushed:Z

    .line 41
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->messageRead:Z

    .line 43
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 46
    move-result-wide v1

    .line 47
    invoke-direct {p0, v1, v2}, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->nextDelay(J)J

    .line 50
    move-result-wide v3

    .line 51
    const-wide/16 v5, 0x3e8

    .line 53
    cmp-long v5, v3, v5

    .line 55
    if-lez v5, :cond_3

    .line 57
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->pingReqWritten:Z

    .line 59
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 61
    invoke-direct {p0, v0, v3, v4}, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->schedule(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;J)V

    .line 64
    return-void

    .line 65
    :cond_3
    const/4 v0, 0x1

    .line 66
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->pingReqWritten:Z

    .line 68
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 70
    iget-wide v3, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->keepAliveNanos:J

    .line 72
    invoke-direct {p0, v0, v3, v4}, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->schedule(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;J)V

    .line 75
    iput-wide v1, p0, Lcom/hivemq/client/internal/mqtt/handler/ping/MqttPingHandler;->lastFlushTimeNanos:J

    .line 77
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttConnectionAwareHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 79
    sget-object v1, Lcom/hivemq/client/internal/mqtt/message/ping/MqttPingReq;->INSTANCE:Lcom/hivemq/client/internal/mqtt/message/ping/MqttPingReq;

    .line 81
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 84
    move-result-object v0

    .line 85
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 88
    return-void
.end method
