.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;
.source "ProxyHandler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;
    }
.end annotation


# static fields
.field static final AUTH_NONE:Ljava/lang/String;

.field private static final DEFAULT_CONNECT_TIMEOUT_MILLIS:J = 0x2710L

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

.field private connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;"
        }
    .end annotation
.end field

.field private volatile connectTimeoutMillis:J

.field private volatile ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

.field private volatile destinationAddress:Ljava/net/SocketAddress;

.field private finished:Z

.field private flushedPrematurely:Z

.field private pendingWrites:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

.field private final proxyAddress:Ljava/net/SocketAddress;

.field private suppressChannelReadComplete:Z

.field private final writeListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "none"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->AUTH_NONE:Ljava/lang/String;

    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method protected constructor <init>(Ljava/net/SocketAddress;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;-><init>()V

    .line 4
    const-wide/16 v0, 0x2710

    .line 6
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectTimeoutMillis:J

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$1;)V

    .line 14
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 16
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$1;

    .line 18
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)V

    .line 21
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->writeListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 23
    const-string v0, "proxyAddress"

    .line 25
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/net/SocketAddress;

    .line 31
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->proxyAddress:Ljava/net/SocketAddress;

    .line 33
    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->setConnectFailure(Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 3
    return-object p0
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    return-object p0
.end method

.method private addPendingWrite(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->pendingWrites:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

    .line 7
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->pendingWrites:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

    .line 12
    :cond_0
    invoke-virtual {v0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;->add(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 15
    return-void
.end method

.method private cancelConnectTimeoutFuture()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 12
    :cond_0
    return-void
.end method

.method private failPendingWrites(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->pendingWrites:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;->removeAndFailAll(Ljava/lang/Throwable;)V

    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->pendingWrites:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

    .line 11
    :cond_0
    return-void
.end method

.method private failPendingWritesAndClose(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->failPendingWrites(Ljava/lang/Throwable;)V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 6
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 11
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 14
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 19
    return-void
.end method

.method private static readIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 18
    :cond_0
    return-void
.end method

.method private safeRemoveDecoder()Z
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->removeDecoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 11
    const-string v2, "Failed to remove proxy decoders:"

    .line 13
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method private safeRemoveEncoder()Z
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->removeEncoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 11
    const-string v2, "Failed to remove proxy encoders:"

    .line 13
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method private sendInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectTimeoutMillis:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-lez v2, :cond_0

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$2;

    .line 15
    invoke-direct {v3, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)V

    .line 18
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 20
    invoke-interface {v2, v3, v0, v1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 26
    :cond_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->newInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->sendToProxyServer(Ljava/lang/Object;)V

    .line 35
    :cond_1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->readIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 38
    return-void
.end method

.method private setConnectFailure(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->finished:Z

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->cancelConnectTimeoutFuture()V

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isDone()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 15
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 17
    if-nez v0, :cond_0

    .line 19
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    move-object p1, v0

    .line 33
    :cond_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->safeRemoveDecoder()Z

    .line 36
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->safeRemoveEncoder()Z

    .line 39
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->failPendingWritesAndClose(Ljava/lang/Throwable;)V

    .line 42
    :cond_1
    return-void
.end method

.method private setConnectSuccess()V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->finished:Z

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->cancelConnectTimeoutFuture()V

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isDone()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 15
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->safeRemoveEncoder()Z

    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 21
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectionEvent;

    .line 23
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->protocol()Ljava/lang/String;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->authScheme()Ljava/lang/String;

    .line 30
    move-result-object v4

    .line 31
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->proxyAddress:Ljava/net/SocketAddress;

    .line 33
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->destinationAddress:Ljava/net/SocketAddress;

    .line 35
    invoke-direct {v2, v3, v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectionEvent;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/net/SocketAddress;Ljava/net/SocketAddress;)V

    .line 38
    invoke-interface {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 41
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->safeRemoveDecoder()Z

    .line 44
    move-result v1

    .line 45
    and-int/2addr v0, v1

    .line 46
    if-eqz v0, :cond_1

    .line 48
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->writePendingWrites()V

    .line 51
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->flushedPrematurely:Z

    .line 53
    if-eqz v0, :cond_0

    .line 55
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 57
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 60
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 62
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 64
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->trySuccess(Ljava/lang/Object;)Z

    .line 71
    return-void

    .line 72
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 74
    const-string v1, "failed to remove all codec handlers added by the proxy handler; bug?"

    .line 76
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 79
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->failPendingWritesAndClose(Ljava/lang/Throwable;)V

    .line 82
    :cond_2
    return-void
.end method

.method private writePendingWrites()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->pendingWrites:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;->removeAndWriteAll()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->pendingWrites:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;

    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method protected abstract addCodec(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract authScheme()Ljava/lang/String;
.end method

.method public final channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->sendInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 7
    return-void
.end method

.method public final channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->finished:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 11
    const-string v0, "disconnected"

    .line 13
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->setConnectFailure(Ljava/lang/Throwable;)V

    .line 23
    return-void
.end method

.method public final channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->finished:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->suppressChannelReadComplete:Z

    .line 8
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->suppressChannelReadComplete:Z

    .line 15
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->handleResponse(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 21
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->setConnectSuccess()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 30
    return-void

    .line 31
    :goto_1
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 34
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->setConnectFailure(Ljava/lang/Throwable;)V

    .line 37
    return-void
.end method

.method public final channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->suppressChannelReadComplete:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->suppressChannelReadComplete:Z

    .line 8
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->readIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 15
    return-void
.end method

.method public final connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->destinationAddress:Ljava/net/SocketAddress;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance p1, Ljava/nio/channels/ConnectionPendingException;

    .line 7
    invoke-direct {p1}, Ljava/nio/channels/ConnectionPendingException;-><init>()V

    .line 10
    invoke-interface {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 13
    return-void

    .line 14
    :cond_0
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->destinationAddress:Ljava/net/SocketAddress;

    .line 16
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->proxyAddress:Ljava/net/SocketAddress;

    .line 18
    invoke-interface {p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 21
    return-void
.end method

.method public final connectFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 3
    return-object v0
.end method

.method public final connectTimeoutMillis()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectTimeoutMillis:J

    .line 3
    return-wide v0
.end method

.method public final destinationAddress()Ljava/net/SocketAddress;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/net/SocketAddress;",
            ">()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->destinationAddress:Ljava/net/SocketAddress;

    .line 3
    return-object v0
.end method

.method public final exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->finished:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->setConnectFailure(Ljava/lang/Throwable;)V

    .line 12
    return-void
.end method

.method protected final exceptionMessage(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const-string p1, ""

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    move-result v1

    .line 11
    add-int/lit16 v1, v1, 0x80

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 16
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->protocol()Ljava/lang/String;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", "

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->authScheme()Ljava/lang/String;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->proxyAddress:Ljava/net/SocketAddress;

    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const-string v2, " => "

    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->destinationAddress:Ljava/net/SocketAddress;

    .line 50
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_1

    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    move-result-object p1

    .line 69
    return-object p1
.end method

.method public final flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->finished:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->writePendingWrites()V

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 11
    return-void

    .line 12
    :cond_0
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->flushedPrematurely:Z

    .line 15
    return-void
.end method

.method protected abstract handleResponse(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public final handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->addCodec(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->sendInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 19
    :cond_0
    return-void
.end method

.method public final isConnected()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isSuccess()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected abstract newInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract protocol()Ljava/lang/String;
.end method

.method public final proxyAddress()Ljava/net/SocketAddress;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/net/SocketAddress;",
            ">()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->proxyAddress:Ljava/net/SocketAddress;

    .line 3
    return-object v0
.end method

.method protected abstract removeDecoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract removeEncoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected final sendToProxyServer(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->writeListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 9
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 12
    return-void
.end method

.method public final setConnectTimeoutMillis(J)V
    .locals 3

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v2, p1, v0

    .line 5
    if-gtz v2, :cond_0

    .line 7
    move-wide p1, v0

    .line 8
    :cond_0
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->connectTimeoutMillis:J

    .line 10
    return-void
.end method

.method public final write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->finished:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->writePendingWrites()V

    .line 8
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->addPendingWrite(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 15
    return-void
.end method
