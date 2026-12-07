.class abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
.super Ljava/lang/Object;
.source "AbstractChannelHandlerContext.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakHint;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final ADD_COMPLETE:I = 0x2

.field private static final ADD_PENDING:I = 0x1

.field private static final HANDLER_STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;",
            ">;"
        }
    .end annotation
.end field

.field private static final INIT:I = 0x0

.field private static final REMOVE_COMPLETE:I = 0x3

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final executionMask:I

.field final executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

.field private volatile handlerState:I

.field private invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

.field private final name:Ljava/lang/String;

.field volatile next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

.field private final ordered:Z

.field private final pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

.field volatile prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

.field private succeededFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    const-string v1, "handlerState"

    .line 11
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->HANDLER_STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 17
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/String;Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->handlerState:I

    .line 7
    const-string v1, "name"

    .line 9
    invoke-static {p3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    move-result-object p3

    .line 13
    check-cast p3, Ljava/lang/String;

    .line 15
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name:Ljava/lang/String;

    .line 17
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 19
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 21
    invoke-static {p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerMask;->mask(Ljava/lang/Class;)I

    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executionMask:I

    .line 27
    if-eqz p2, :cond_0

    .line 29
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/OrderedEventExecutor;

    .line 31
    if-eqz p1, :cond_1

    .line 33
    :cond_0
    const/4 v0, 0x1

    .line 34
    :cond_1
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->ordered:Z

    .line 36
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRegistered()V

    .line 4
    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelUnregistered()V

    .line 4
    return-void
.end method

.method static synthetic access$1000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static synthetic access$1100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeDisconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static synthetic access$1200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeClose(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static synthetic access$1300(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeDeregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static synthetic access$1700(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    return-object p0
.end method

.method static synthetic access$1900(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelReadComplete()V

    .line 4
    return-void
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelActive()V

    .line 4
    return-void
.end method

.method static synthetic access$2000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeRead()V

    .line 4
    return-void
.end method

.method static synthetic access$2100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelWritabilityChanged()V

    .line 4
    return-void
.end method

.method static synthetic access$2200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeFlush()V

    .line 4
    return-void
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelInactive()V

    .line 4
    return-void
.end method

.method static synthetic access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method static synthetic access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeUserEventTriggered(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method static synthetic access$600(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRead(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method static synthetic access$900(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeBind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method private findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object v0

    .line 5
    move-object v1, p0

    .line 6
    :cond_0
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 8
    const/16 v2, 0x1fe

    .line 10
    invoke-static {v1, v0, p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->skipContext(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;II)Z

    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 16
    return-object v1
.end method

.method private findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object v0

    .line 5
    move-object v1, p0

    .line 6
    :cond_0
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 8
    const v2, 0x1fe00

    .line 11
    invoke-static {v1, v0, p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->skipContext(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;II)Z

    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 17
    return-object v1
.end method

.method private invokeBind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 13
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    invoke-virtual {v1, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 29
    invoke-virtual {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 32
    return-void

    .line 33
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 35
    invoke-interface {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    return-void

    .line 39
    :goto_0
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->notifyOutboundHandlerException(Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 46
    return-void
.end method

.method private invokeChannelActive()V
    .locals 2

    .prologue
    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 9
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 10
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 11
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 12
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 13
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method static invokeChannelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelActive()V

    return-void

    .line 4
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$3;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private invokeChannelInactive()V
    .locals 2

    .prologue
    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 9
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 10
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 11
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 12
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 13
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method static invokeChannelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelInactive()V

    return-void

    .line 4
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$4;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$4;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method static invokeChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    const-string v1, "msg"

    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->touch(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Ljava/lang/Object;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRead(Ljava/lang/Object;)V

    return-void

    .line 5
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$7;

    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$7;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private invokeChannelRead(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 6
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 10
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 11
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    return-void

    .line 12
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 13
    :goto_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 14
    :cond_2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method private invokeChannelReadComplete()V
    .locals 2

    .prologue
    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 8
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 10
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 11
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 12
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 13
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 14
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 15
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method static invokeChannelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelReadComplete()V

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    if-nez v1, :cond_1

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    .line 6
    :cond_1
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private invokeChannelRegistered()V
    .locals 2

    .prologue
    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 9
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 10
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 11
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 12
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 13
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method static invokeChannelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRegistered()V

    return-void

    .line 4
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$1;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private invokeChannelUnregistered()V
    .locals 2

    .prologue
    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->channelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 9
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 10
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 11
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 12
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 13
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method static invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelUnregistered()V

    return-void

    .line 4
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$2;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private invokeChannelWritabilityChanged()V
    .locals 2

    .prologue
    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 8
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 10
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->channelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 11
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 12
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 13
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 14
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 15
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method static invokeChannelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelWritabilityChanged()V

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    if-nez v1, :cond_1

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    .line 6
    :cond_1
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private invokeClose(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 13
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    invoke-virtual {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 29
    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 32
    return-void

    .line 33
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 35
    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    return-void

    .line 39
    :goto_0
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->notifyOutboundHandlerException(Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 46
    return-void
.end method

.method private invokeConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 13
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    invoke-virtual {v1, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 29
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 32
    return-void

    .line 33
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 35
    invoke-interface {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    return-void

    .line 39
    :goto_0
    invoke-static {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->notifyOutboundHandlerException(Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 46
    return-void
.end method

.method private invokeDeregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 13
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    invoke-virtual {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 29
    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 32
    return-void

    .line 33
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 35
    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    return-void

    .line 39
    :goto_0
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->notifyOutboundHandlerException(Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 46
    return-void
.end method

.method private invokeDisconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 13
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    invoke-virtual {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 29
    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 32
    return-void

    .line 33
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 35
    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    return-void

    .line 39
    :goto_0
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->notifyOutboundHandlerException(Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 46
    return-void
.end method

.method static invokeExceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "cause"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 5
    :cond_0
    :try_start_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$5;

    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$5;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Throwable;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 6
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 7
    const-string v1, "Failed to submit an exceptionCaught() event."

    invoke-interface {v0, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    const-string p0, "The exceptionCaught() event that was failed to submit was:"

    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    return-void
.end method

.method private invokeExceptionCaught(Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 10
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;->exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 11
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 12
    const-string v2, "An exception {}was thrown by a user handler\'s exceptionCaught() method while handling the following exception:"

    .line 13
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThrowableUtil;->stackTraceToString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 14
    invoke-interface {v1, v2, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    .line 15
    :cond_0
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 16
    const-string v2, "An exception \'{}\' [enable DEBUG level for full stacktrace] was thrown by a user handler\'s exceptionCaught() method while handling the following exception:"

    invoke-interface {v1, v2, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_1
    :goto_0
    return-void

    .line 17
    :cond_2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method private invokeFlush()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeFlush0()V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 14
    return-void
.end method

.method private invokeFlush0()V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 7
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 23
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 26
    return-void

    .line 27
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 29
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    return-void

    .line 33
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    .line 36
    return-void
.end method

.method private invokeHandler()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->handlerState:I

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_1

    .line 7
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->ordered:Z

    .line 9
    if-nez v1, :cond_0

    .line 11
    if-ne v0, v2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    return v2
.end method

.method private invokeRead()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 13
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 29
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 32
    return-void

    .line 33
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 35
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    return-void

    .line 39
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 46
    return-void
.end method

.method static invokeUserEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "event"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeUserEventTriggered(Ljava/lang/Object;)V

    return-void

    .line 5
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$6;

    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$6;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private invokeUserEventTriggered(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 6
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 10
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    if-eqz v1, :cond_1

    .line 11
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    return-void

    .line 12
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 13
    :goto_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Ljava/lang/Throwable;)V

    return-void

    .line 14
    :cond_2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void
.end method

.method private invokeWrite0(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 7
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    invoke-virtual {v1, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;->write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;

    .line 23
    invoke-virtual {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 26
    return-void

    .line 27
    :cond_1
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 29
    invoke-interface {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    return-void

    .line 33
    :goto_0
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->notifyOutboundHandlerException(Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 36
    return-void
.end method

.method private isNotValidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Z
    .locals 3

    .prologue
    .line 1
    const-string v0, "promise"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-interface {p1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {p1}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    const-string v1, "promise already done: "

    .line 26
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    throw p2

    .line 40
    :cond_1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 47
    move-result-object v1

    .line 48
    if-ne v0, v1, :cond_6

    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    move-result-object v0

    .line 54
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    .line 56
    const/4 v2, 0x0

    .line 57
    if-ne v0, v1, :cond_2

    .line 59
    return v2

    .line 60
    :cond_2
    if-nez p2, :cond_4

    .line 62
    instance-of p2, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 64
    if-nez p2, :cond_3

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 69
    new-instance p2, Ljava/lang/StringBuilder;

    .line 71
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 76
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Class;)Ljava/lang/String;

    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    const-string v0, " not allowed for this operation"

    .line 85
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    move-result-object p2

    .line 92
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 95
    throw p1

    .line 96
    :cond_4
    :goto_0
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 98
    if-nez p1, :cond_5

    .line 100
    return v2

    .line 101
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 103
    new-instance p2, Ljava/lang/StringBuilder;

    .line 105
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 110
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Class;)Ljava/lang/String;

    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    const-string v0, " not allowed in a pipeline"

    .line 119
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    move-result-object p2

    .line 126
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 129
    throw p1

    .line 130
    :cond_6
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 132
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 139
    move-result-object v0

    .line 140
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 143
    move-result-object p1

    .line 144
    const-string v0, "promise.channel does not match: %s (expected: %s)"

    .line 146
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    move-result-object p1

    .line 150
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 153
    throw p2
.end method

.method private static notifyOutboundHandlerException(Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    :goto_0
    invoke-static {p1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PromiseNotificationUtil;->tryFailure(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V

    .line 12
    return-void
.end method

.method private static safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p4, :cond_0

    .line 3
    :try_start_0
    instance-of p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;

    .line 5
    if-eqz p4, :cond_0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;

    .line 9
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->lazyExecute(Ljava/lang/Runnable;)V

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-interface {p0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    :goto_0
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :goto_1
    if-eqz p3, :cond_1

    .line 22
    :try_start_1
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 25
    goto :goto_2

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    invoke-interface {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 30
    throw p1

    .line 31
    :cond_1
    :goto_2
    invoke-interface {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 34
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method private static skipContext(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;II)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executionMask:I

    .line 3
    or-int/2addr p3, p2

    .line 4
    and-int/2addr p3, v0

    .line 5
    if-eqz p3, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 10
    move-result-object p3

    .line 11
    if-ne p3, p1, :cond_0

    .line 13
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executionMask:I

    .line 15
    and-int/2addr p0, p2

    .line 16
    if-nez p0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method private write(Ljava/lang/Object;ZLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 4

    .prologue
    .line 3
    const-string v0, "msg"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x1

    .line 4
    :try_start_0
    invoke-direct {p0, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->isNotValidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p2

    goto :goto_1

    :cond_0
    if-eqz p2, :cond_1

    const v1, 0x18000

    goto :goto_0

    :cond_1
    const v1, 0x8000

    .line 6
    :goto_0
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v2, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->touch(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Ljava/lang/Object;

    move-result-object p1

    .line 8
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v2

    .line 9
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v3

    if-eqz v3, :cond_3

    if-eqz p2, :cond_2

    .line 10
    invoke-virtual {v1, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeWriteAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-void

    .line 11
    :cond_2
    invoke-virtual {v1, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeWrite(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-void

    .line 12
    :cond_3
    invoke-static {v1, p1, p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->newInstance(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;

    move-result-object v1

    xor-int/2addr p2, v0

    .line 13
    invoke-static {v2, v1, p3, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z

    move-result p1

    if-nez p1, :cond_4

    .line 14
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->cancel()V

    :cond_4
    return-void

    .line 15
    :goto_1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 16
    throw p2
.end method


# virtual methods
.method public alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public attr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;->attr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 4

    .prologue
    .line 2
    const-string v0, "localAddress"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->isNotValidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p2

    :cond_0
    const/16 v1, 0x200

    .line 4
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v1

    .line 5
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v2

    .line 6
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 7
    invoke-direct {v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeBind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p2

    .line 8
    :cond_1
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$8;

    invoke-direct {v3, p0, v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$8;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    const/4 p1, 0x0

    invoke-static {v2, v3, p2, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z

    return-object p2
.end method

.method final callHandlerAdded()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setAddComplete()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 14
    :cond_0
    return-void
.end method

.method final callHandlerRemoved()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->handlerState:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;->handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setRemoved()V

    .line 19
    return-void

    .line 20
    :goto_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setRemoved()V

    .line 23
    throw v0
.end method

.method public channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 4

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->isNotValidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p1

    :cond_0
    const/16 v1, 0x1000

    .line 3
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v1

    .line 4
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v2

    .line 5
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 6
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeClose(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p1

    .line 7
    :cond_1
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$11;

    invoke-direct {v3, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$11;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    const/4 v1, 0x0

    invoke-static {v2, v3, p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 8

    .prologue
    .line 4
    const-string v0, "remoteAddress"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->isNotValidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p3

    :cond_0
    const/16 v1, 0x400

    .line 6
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v4

    .line 7
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v1

    .line 8
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 9
    invoke-direct {v4, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p3

    .line 10
    :cond_1
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;

    move-object v3, p0

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    invoke-direct/range {v2 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    const/4 p1, 0x0

    invoke-static {v1, v2, v7, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z

    return-object v7
.end method

.method public deregister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 4

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->isNotValidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p1

    :cond_0
    const/16 v1, 0x2000

    .line 3
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v1

    .line 4
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v2

    .line 5
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 6
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeDeregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p1

    .line 7
    :cond_1
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$12;

    invoke-direct {v3, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$12;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    const/4 v1, 0x0

    invoke-static {v2, v3, p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z

    return-object p1
.end method

.method public disconnect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 4

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v0

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->metadata()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;->hasDisconnect()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->isNotValidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    return-object p1

    :cond_1
    const/16 v1, 0x800

    .line 5
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v1

    .line 6
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v2

    .line 7
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 8
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeDisconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p1

    .line 9
    :cond_2
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$10;

    invoke-direct {v3, p0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$10;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    const/4 v1, 0x0

    invoke-static {v2, v3, p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z

    return-object p1
.end method

.method public executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/16 v0, 0x8

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/16 v0, 0x10

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/16 v0, 0x20

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    return-object p1
.end method

.method public fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/16 v0, 0x40

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/16 v0, 0x100

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Throwable;)V

    return-object p0
.end method

.method public bridge synthetic fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    return-object p1
.end method

.method public fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    const/16 v0, 0x80

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextInbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeUserEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    return-object p1
.end method

.method public flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 5

    .prologue
    const/high16 v0, 0x10000

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeFlush()V

    return-object p0

    .line 6
    :cond_0
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    if-nez v2, :cond_1

    .line 7
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    invoke-direct {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    iput-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    .line 8
    :cond_1
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->access$1500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;

    move-result-object v0

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v2

    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v1, v0, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->safeExecute(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Object;Z)Z

    return-object p0
.end method

.method public bridge synthetic flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public hasAttr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;->hasAttr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method invokeWrite(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeWrite0(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 14
    return-void
.end method

.method invokeWriteAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeHandler()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeWrite0(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 10
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeFlush0()V

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 17
    return-void
.end method

.method public isRemoved()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->handlerState:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public newFailedFuture(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Throwable;)V

    .line 14
    return-object v0
.end method

.method public newProgressivePromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 14
    return-object v0
.end method

.method public newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 14
    return-object v0
.end method

.method public newSucceededFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->succeededFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/SucceededChannelFuture;

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SucceededChannelFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 18
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->succeededFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 20
    :cond_0
    return-object v0
.end method

.method public pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    return-object v0
.end method

.method public read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 3

    .prologue
    const/16 v0, 0x4000

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->findContextOutbound(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeRead()V

    return-object p0

    .line 6
    :cond_0
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    if-nez v2, :cond_1

    .line 7
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    invoke-direct {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    iput-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeTasks:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    .line 8
    :cond_1
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->access$1400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-object p0
.end method

.method public bridge synthetic read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method final setAddComplete()Z
    .locals 3

    .prologue
    .line 1
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->handlerState:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    const/4 v0, 0x0

    .line 7
    return v0

    .line 8
    :cond_1
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->HANDLER_STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-virtual {v1, p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0
.end method

.method final setAddPending()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->HANDLER_STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 8
    return-void
.end method

.method final setRemoved()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->handlerState:I

    .line 4
    return-void
.end method

.method public toHintString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "\'"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name:Ljava/lang/String;

    .line 10
    const-string v2, "\' will handle the message from this point."

    .line 12
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 8
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Class;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const/16 v1, 0x28

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name:Ljava/lang/String;

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, ", "

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    const/16 v1, 0x29

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method public voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->write(Ljava/lang/Object;ZLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p2
.end method

.method public writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->write(Ljava/lang/Object;ZLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p2
.end method
