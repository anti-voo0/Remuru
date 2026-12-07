.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
.super Ljava/lang/Object;
.source "DefaultChannelPipeline.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerRemovedTask;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final ESTIMATOR:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;",
            ">;"
        }
    .end annotation
.end field

.field private static final HEAD_NAME:Ljava/lang/String;

.field private static final TAIL_NAME:Ljava/lang/String;

.field static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

.field private static final nameCaches:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field private final channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field private childExecutors:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;",
            ">;"
        }
    .end annotation
.end field

.field private volatile estimatorHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

.field private firstRegistration:Z

.field final head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

.field private pendingHandlerCallbackHead:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

.field private registered:Z

.field private final succeededFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

.field final tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

.field private final touch:Z

.field private final voidPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 11
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->generateName0(Ljava/lang/Class;)Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->HEAD_NAME:Ljava/lang/String;

    .line 17
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 19
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->generateName0(Ljava/lang/Class;)Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->TAIL_NAME:Ljava/lang/String;

    .line 25
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$1;

    .line 27
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$1;-><init>()V

    .line 30
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->nameCaches:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 32
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 34
    const-string v2, "estimatorHandle"

    .line 36
    invoke-static {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->ESTIMATOR:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 42
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->isEnabled()Z

    .line 7
    move-result v0

    .line 8
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->touch:Z

    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->firstRegistration:Z

    .line 13
    const-string v1, "channel"

    .line 15
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 21
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 23
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/SucceededChannelFuture;

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v1, p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SucceededChannelFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 29
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->succeededFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 31
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 33
    invoke-direct {v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Z)V

    .line 36
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->voidPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 38
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 40
    invoke-direct {p1, p0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;)V

    .line 43
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 45
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 47
    invoke-direct {v0, p0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;)V

    .line 50
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 52
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 54
    iput-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 56
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 4
    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAdded0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 4
    return-void
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->destroyUp(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 4
    return-void
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Ljava/lang/Thread;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->destroyDown(Ljava/lang/Thread;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 4
    return-void
.end method

.method static synthetic access$400()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->TAIL_NAME:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method static synthetic access$500()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->HEAD_NAME:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method static synthetic access$600(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object p0
.end method

.method static synthetic access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->destroy()V

    .line 4
    return-void
.end method

.method static synthetic access$800(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->atomicRemoveFromHandlerList(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 4
    return-void
.end method

.method private static addAfter0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    iput-object p0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iput-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 9
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 13
    return-void
.end method

.method private static addBefore0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    iput-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iput-object p0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 9
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 13
    return-void
.end method

.method private addFirst0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 7
    iput-object v1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 9
    iput-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 13
    iput-object p1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 15
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 17
    return-void
.end method

.method private addLast0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iput-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 9
    iput-object v1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 11
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 15
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 17
    return-void
.end method

.method private declared-synchronized atomicRemoveFromHandlerList(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 4
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 6
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 8
    iput-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw p1
.end method

.method private callHandlerAdded0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 5

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->callHandlerAdded()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    :try_start_1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->atomicRemoveFromHandlerList(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->callHandlerRemoved()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 12
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;

    .line 14
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    const-string v2, ".handlerAdded() has thrown an exception; removed."

    .line 28
    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 38
    goto :goto_0

    .line 39
    :catchall_1
    move-exception v1

    .line 40
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 42
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 48
    new-instance v3, Ljava/lang/StringBuilder;

    .line 50
    const-string v4, "Failed to remove a handler: "

    .line 52
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name()Ljava/lang/String;

    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object v3

    .line 66
    invoke-interface {v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 69
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;

    .line 71
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 82
    move-result-object p1

    .line 83
    const-string v2, ".handlerAdded() has thrown an exception; also failed to remove."

    .line 85
    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    invoke-direct {v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 92
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 95
    :goto_0
    return-void
.end method

.method private callHandlerAddedForAllHandlers()V
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->registered:Z

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->pendingHandlerCallbackHead:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->pendingHandlerCallbackHead:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :goto_0
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->execute()V

    .line 16
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw v0
.end method

.method private callHandlerAddedInEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setAddPending()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$6;

    .line 6
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$6;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 9
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    return-void
.end method

.method private callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V
    .locals 1

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;

    .line 5
    invoke-direct {p2, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerRemovedTask;

    .line 11
    invoke-direct {p2, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerRemovedTask;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 14
    :goto_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->pendingHandlerCallbackHead:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

    .line 16
    if-nez p1, :cond_1

    .line 18
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->pendingHandlerCallbackHead:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

    .line 20
    return-void

    .line 21
    :cond_1
    :goto_1
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

    .line 23
    if-eqz v0, :cond_2

    .line 25
    move-object p1, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iput-object p2, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;

    .line 29
    return-void
.end method

.method private callHandlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->callHandlerRemoved()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    const-string v2, ".handlerRemoved() has thrown an exception."

    .line 22
    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v1, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 32
    return-void
.end method

.method private checkDuplicateName(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context0(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string v1, "Duplicate handler name: "

    .line 12
    invoke-static {v1, p1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw v0
.end method

.method private static checkMultiplicity(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->isSharable()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->added:Z

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;

    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 27
    move-result-object p0

    .line 28
    const-string v1, " is not a @Sharable handler, so can\'t be added or removed multiple times."

    .line 30
    invoke-virtual {p0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object p0

    .line 34
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;-><init>(Ljava/lang/String;)V

    .line 37
    throw v0

    .line 38
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 39
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->added:Z

    .line 41
    :cond_2
    return-void
.end method

.method private childExecutor(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SINGLE_EVENTEXECUTOR_PER_GROUP:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 13
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 27
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->childExecutors:Ljava/util/Map;

    .line 34
    if-nez v0, :cond_2

    .line 36
    new-instance v0, Ljava/util/IdentityHashMap;

    .line 38
    const/4 v1, 0x4

    .line 39
    invoke-direct {v0, v1}, Ljava/util/IdentityHashMap;-><init>(I)V

    .line 42
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->childExecutors:Ljava/util/Map;

    .line 44
    :cond_2
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 50
    if-nez v1, :cond_3

    .line 52
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    :cond_3
    return-object v1
.end method

.method private context0(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method private declared-synchronized destroy()V
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 4
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->destroyUp(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method private destroyDown(Ljava/lang/Thread;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 3
    :goto_0
    if-ne p2, v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 9
    move-result-object v1

    .line 10
    if-nez p3, :cond_2

    .line 12
    invoke-interface {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop(Ljava/lang/Thread;)Z

    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$5;

    .line 21
    invoke-direct {p1, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$5;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 24
    invoke-interface {v1, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 27
    return-void

    .line 28
    :cond_2
    :goto_1
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->atomicRemoveFromHandlerList(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 31
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 34
    iget-object p2, p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 36
    const/4 p3, 0x0

    .line 37
    goto :goto_0
.end method

.method private destroyUp(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 7
    :goto_0
    if-ne p1, v1, :cond_0

    .line 9
    iget-object p1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 11
    invoke-direct {p0, v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->destroyDown(Ljava/lang/Thread;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 18
    move-result-object v2

    .line 19
    if-nez p2, :cond_1

    .line 21
    invoke-interface {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop(Ljava/lang/Thread;)Z

    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_1

    .line 27
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$4;

    .line 29
    invoke-direct {p2, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$4;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 32
    invoke-interface {v2, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 35
    return-void

    .line 36
    :cond_1
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 38
    const/4 p2, 0x0

    .line 39
    goto :goto_0
.end method

.method private filterName(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->generateName(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->checkDuplicateName(Ljava/lang/String;)V

    .line 11
    return-object p1
.end method

.method private generateName(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->nameCaches:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/String;

    .line 19
    if-nez v1, :cond_0

    .line 21
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->generateName0(Ljava/lang/Class;)Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    :cond_0
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context0(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_2

    .line 34
    const/4 p1, 0x1

    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-static {v1, p1, v0}, Landroidx/core/content/g;->a(Ljava/lang/String;II)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    move-result-object v1

    .line 55
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context0(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 58
    move-result-object v2

    .line 59
    if-nez v2, :cond_1

    .line 61
    return-object v1

    .line 62
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    return-object v1
.end method

.method private static generateName0(Ljava/lang/Class;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Class;)Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string p0, "#0"

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private getContextOrDie(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private getContextOrDie(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;"
        }
    .end annotation

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    if-eqz v0, :cond_0

    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private getContextOrDie(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    if-eqz v0, :cond_0

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private newContext(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelHandlerContext;

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->childExecutor(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelHandlerContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    .line 10
    return-object v0
.end method

.method private remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 2

    .prologue
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->atomicRemoveFromHandlerList(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 6
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->registered:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 8
    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 10
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-nez v1, :cond_1

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$2;

    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    monitor-exit p0

    return-object p1

    .line 13
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p1

    .line 15
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method private removeIfExists(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            ")TT;"
        }
    .end annotation

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 4
    :cond_0
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method private replace(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 1

    .prologue
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->checkMultiplicity(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    if-nez p2, :cond_0

    .line 6
    invoke-direct {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->generateName(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 7
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 8
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->checkDuplicateName(Ljava/lang/String;)V

    .line 9
    :cond_1
    :goto_0
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    invoke-direct {p0, v0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newContext(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p2

    .line 10
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->replace0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 11
    iget-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->registered:Z

    if-nez p3, :cond_2

    const/4 p3, 0x1

    .line 12
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    const/4 p2, 0x0

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 14
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    monitor-exit p0

    return-object p1

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object p3

    .line 16
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v0

    if-nez v0, :cond_3

    .line 17
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$3;

    invoke-direct {v0, p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    invoke-interface {p3, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 18
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    monitor-exit p0

    return-object p1

    .line 19
    :cond_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAdded0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 21
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 22
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1

    .line 23
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method private static replace0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iput-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 7
    iput-object v1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 9
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 11
    iput-object p1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 13
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 15
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 17
    return-void
.end method


# virtual methods
.method public final addAfter(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 0

    .prologue
    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    invoke-static {p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->checkMultiplicity(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    .line 4
    invoke-direct {p0, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->filterName(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;

    move-result-object p3

    .line 5
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p2

    .line 6
    invoke-direct {p0, p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newContext(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    .line 7
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addAfter0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 8
    iget-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->registered:Z

    if-nez p2, :cond_0

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setAddPending()V

    const/4 p2, 0x1

    .line 10
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 11
    monitor-exit p0

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object p2

    .line 13
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result p3

    if-nez p3, :cond_1

    .line 14
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAddedInEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 15
    monitor-exit p0

    return-object p0

    .line 16
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAdded0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0

    .line 18
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final addAfter(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addAfter(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final addBefore(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 0

    .prologue
    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    invoke-static {p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->checkMultiplicity(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    .line 4
    invoke-direct {p0, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->filterName(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;

    move-result-object p3

    .line 5
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p2

    .line 6
    invoke-direct {p0, p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newContext(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    .line 7
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addBefore0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 8
    iget-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->registered:Z

    if-nez p2, :cond_0

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setAddPending()V

    const/4 p2, 0x1

    .line 10
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 11
    monitor-exit p0

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object p2

    .line 13
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result p3

    if-nez p3, :cond_1

    .line 14
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAddedInEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 15
    monitor-exit p0

    return-object p0

    .line 16
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAdded0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0

    .line 18
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final addBefore(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addBefore(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final addFirst(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addFirst(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final addFirst(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 0

    .prologue
    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->checkMultiplicity(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    .line 4
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->filterName(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;

    move-result-object p2

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newContext(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    .line 6
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addFirst0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 7
    iget-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->registered:Z

    if-nez p2, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setAddPending()V

    const/4 p2, 0x1

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 10
    monitor-exit p0

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object p2

    .line 12
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result p3

    if-nez p3, :cond_1

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAddedInEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 14
    monitor-exit p0

    return-object p0

    .line 15
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAdded0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0

    .line 17
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final varargs addFirst(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 3

    .prologue
    .line 20
    const-string v0, "handlers"

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    array-length v0, p2

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    aget-object v0, p2, v0

    if-nez v0, :cond_0

    goto :goto_3

    :cond_0
    const/4 v0, 0x1

    move v1, v0

    .line 22
    :goto_0
    array-length v2, p2

    if-ge v1, v2, :cond_2

    .line 23
    aget-object v2, p2, v1

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    sub-int/2addr v1, v0

    :goto_2
    if-ltz v1, :cond_3

    .line 24
    aget-object v0, p2, v1

    const/4 v2, 0x0

    .line 25
    invoke-virtual {p0, p1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addFirst(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    add-int/lit8 v1, v1, -0x1

    goto :goto_2

    :cond_3
    :goto_3
    return-object p0
.end method

.method public final addFirst(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addFirst(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final varargs addFirst([Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addFirst(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final addLast(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final addLast(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 0

    .prologue
    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->checkMultiplicity(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    .line 4
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->filterName(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newContext(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addLast0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 6
    iget-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->registered:Z

    if-nez p2, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setAddPending()V

    const/4 p2, 0x1

    .line 8
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerCallbackLater(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Z)V

    .line 9
    monitor-exit p0

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object p2

    .line 11
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result p3

    if-nez p3, :cond_1

    .line 12
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAddedInEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 13
    monitor-exit p0

    return-object p0

    .line 14
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAdded0(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0

    .line 16
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final varargs addLast(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 4

    .prologue
    .line 19
    const-string v0, "handlers"

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    array-length v0, p2

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p2, v1

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    const/4 v3, 0x0

    .line 21
    invoke-virtual {p0, p1, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addLast(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return-object p0
.end method

.method public final addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addLast(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final varargs addLast([Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->addLast(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object v0
.end method

.method public final close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public final close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final context(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 2

    .prologue
    .line 2
    const-string v0, "handler"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    :goto_0
    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 4
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v1

    if-ne v1, p1, :cond_1

    return-object v0

    .line 5
    :cond_1
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    goto :goto_0
.end method

.method public final context(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;"
        }
    .end annotation

    .prologue
    .line 6
    const-string v0, "handlerType"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    :goto_0
    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 8
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-object v0

    .line 9
    :cond_1
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    goto :goto_0
.end method

.method public final context(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 1
    const-string v0, "name"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context0(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    return-object p1
.end method

.method protected decrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->decrementPendingOutboundBytes(J)V

    .line 16
    :cond_0
    return-void
.end method

.method public final deregister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->deregister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public final deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final disconnect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->disconnect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public final disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method final estimatorHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->estimatorHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getMessageSizeEstimator()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;->newHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->ESTIMATOR:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-static {v1, p0, v2, v0}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->estimatorHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 30
    :cond_0
    return-object v0
.end method

.method public bridge synthetic fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    return-object p0
.end method

.method public bridge synthetic fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeExceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Throwable;)V

    return-object p0
.end method

.method public bridge synthetic fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    return-object p1
.end method

.method public final fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeUserEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;)V

    return-object p0
.end method

.method public final first()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->firstContext()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final firstContext()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 13
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 15
    return-object v0
.end method

.method public bridge synthetic flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public final get(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 4
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final get(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method protected incrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->incrementPendingOutboundBytes(J)V

    .line 16
    :cond_0
    return-void
.end method

.method final invokeHandlerAddedIfNeeded()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->firstRegistration:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->firstRegistration:Z

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->callHandlerAddedForAllHandlers()V

    .line 11
    :cond_0
    return-void
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->toMap()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final last()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public final lastContext()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    :cond_0
    return-object v0
.end method

.method public final names()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 8
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 10
    :goto_0
    if-nez v1, :cond_0

    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name()Ljava/lang/String;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 22
    goto :goto_0
.end method

.method public final newFailedFuture(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Throwable;)V

    .line 9
    return-object v0
.end method

.method public final newProgressivePromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 8
    return-object v0
.end method

.method public final newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 8
    return-object v0
.end method

.method public final newSucceededFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->succeededFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 3
    return-object v0
.end method

.method protected onUnhandledChannelWritabilityChanged()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected onUnhandledInboundChannelActive()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected onUnhandledInboundChannelInactive()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected onUnhandledInboundChannelReadComplete()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected onUnhandledInboundException(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    const-string v1, "An exceptionCaught() event was fired, and it reached at the tail of the pipeline. It usually means the last handler in the pipeline did not handle the exception."

    .line 5
    invoke-interface {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 16
    throw v0
.end method

.method protected onUnhandledInboundMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 4
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->onUnhandledInboundMessage(Ljava/lang/Object;)V

    .line 5
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->names()Ljava/util/List;

    move-result-object v0

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object p1

    .line 7
    const-string v1, "Discarded message pipeline : {}. Channel : {}."

    invoke-interface {p2, v1, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method protected onUnhandledInboundMessage(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    const-string v1, "Discarded inbound message {} that reached at the tail of the pipeline. Please check your pipeline configuration."

    invoke-interface {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    return-void

    :catchall_0
    move-exception v0

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 3
    throw v0
.end method

.method protected onUnhandledInboundUserEventTriggered(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 4
    return-void
.end method

.method public bridge synthetic read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object v0

    return-object v0
.end method

.method public final read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public final remove(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final remove(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    return-object p0
.end method

.method public final removeFirst()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 11
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 13
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 24
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 27
    throw v0
.end method

.method public final removeIfExists(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->removeIfExists(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final removeIfExists(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->removeIfExists(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final removeIfExists(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->context(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->removeIfExists(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final removeLast()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    iget-object v0, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->prev:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 11
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 22
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 25
    throw v0
.end method

.method public final replace(Ljava/lang/Class;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->replace(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final replace(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->replace(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object p1

    return-object p1
.end method

.method public final replace(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->getContextOrDie(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->replace(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    return-object p0
.end method

.method public final toMap()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 8
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 10
    :goto_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    return-object v0

    .line 15
    :cond_0
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name()Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 28
    goto :goto_0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x7b

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->head:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$HeadContext;

    .line 20
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 22
    :goto_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 24
    if-ne v1, v2, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/16 v2, 0x28

    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name()Ljava/lang/String;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    const-string v2, " = "

    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    const/16 v2, 0x29

    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 64
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 66
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    .line 68
    if-ne v1, v2, :cond_1

    .line 70
    :goto_1
    const/16 v1, 0x7d

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    move-result-object v0

    .line 79
    return-object v0

    .line 80
    :cond_1
    const-string v2, ", "

    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    goto :goto_0
.end method

.method final touch(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->touch:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->touch(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    return-object p1
.end method

.method public final voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->voidPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    return-object v0
.end method

.method public final write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public final writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->tail:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$TailContext;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method
