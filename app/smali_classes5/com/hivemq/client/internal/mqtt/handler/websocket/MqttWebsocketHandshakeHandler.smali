.class Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;
.source "MqttWebsocketHandshakeHandler.java"


# static fields
.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private handshakeDone:Z

.field private handshakeStarted:Z

.field private final handshakeTimeoutMs:I

.field private final handshaker:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final onError:Ljava/util/function/BiConsumer;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/BiConsumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field private final onSuccess:Ljava/util/function/Consumer;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Consumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation
.end field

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

    const-string v0, "ws.handshake"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->NAME:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;ILjava/util/function/Consumer;Ljava/util/function/BiConsumer;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;",
            "I",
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
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeStarted:Z

    .line 7
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeDone:Z

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshaker:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    .line 11
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeTimeoutMs:I

    .line 13
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->onSuccess:Ljava/util/function/Consumer;

    .line 15
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->onError:Ljava/util/function/BiConsumer;

    .line 17
    return-void
.end method

.method public static synthetic a(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->setHandshakeDone(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->onError:Ljava/util/function/BiConsumer;

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 12
    move-result-object p1

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketHandshakeException;

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    const-string v3, "handshake timed out after "

    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    iget p0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeTimeoutMs:I

    .line 24
    const-string v3, "ms"

    .line 26
    invoke-static {v2, p0, v3}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object p0

    .line 30
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketHandshakeException;-><init>(Ljava/lang/String;)V

    .line 33
    invoke-interface {v0, p1, v1}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    :cond_0
    return-void
.end method

.method private finishHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->setHandshakeDone(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshaker:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->finishHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V

    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->onSuccess:Ljava/util/function/Consumer;

    .line 18
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v0, v1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->onError:Ljava/util/function/BiConsumer;

    .line 29
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 32
    move-result-object p1

    .line 33
    invoke-interface {v1, p1, v0}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    :cond_0
    :goto_0
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 39
    return-void
.end method

.method private setHandshakeDone(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeDone:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeDone:Z

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 16
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 23
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 26
    :cond_0
    return v0

    .line 27
    :cond_1
    return v1
.end method

.method private startHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 5
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeStarted:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeStarted:Z

    .line 8
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeTimeoutMs:I

    .line 10
    if-lez v0, :cond_0

    .line 12
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/websocket/b;

    .line 22
    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/b;-><init>(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 25
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshakeTimeoutMs:I

    .line 27
    int-to-long v2, v2

    .line 28
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 30
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->timeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->handshaker:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    .line 38
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 41
    move-result-object v1

    .line 42
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->handshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 49
    :cond_1
    return-void
.end method


# virtual methods
.method public channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->startHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 7
    return-void
.end method

.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->setHandshakeDone(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->onError:Ljava/util/function/BiConsumer;

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketHandshakeException;

    .line 15
    const-string v3, "connection was closed during handshake"

    .line 17
    invoke-direct {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketHandshakeException;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-interface {v0, v1, v2}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 26
    return-void
.end method

.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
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
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->finishHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 14
    return-void
.end method

.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->setHandshakeDone(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->onError:Ljava/util/function/BiConsumer;

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p1, p2}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    return-void

    .line 17
    :cond_0
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 20
    return-void
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->startHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 14
    :cond_0
    return-void
.end method

.method public isSharable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
