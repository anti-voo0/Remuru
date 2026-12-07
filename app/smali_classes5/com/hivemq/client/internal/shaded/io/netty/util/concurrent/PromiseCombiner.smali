.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;
.super Ljava/lang/Object;
.source "PromiseCombiner.java"


# instance fields
.field private aggregatePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private cause:Ljava/lang/Throwable;

.field private doneCount:I

.field private final executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

.field private expectedCount:I

.field private final listener:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->listener:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;

    .line 4
    const-string v0, "executor"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    return-object p0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->doneCount:I

    .line 3
    return p0
.end method

.method static synthetic access$204(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->doneCount:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->doneCount:I

    .line 7
    return v0
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->cause:Ljava/lang/Throwable;

    .line 3
    return-object p0
.end method

.method static synthetic access$302(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->cause:Ljava/lang/Throwable;

    .line 3
    return-object p1
.end method

.method static synthetic access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->expectedCount:I

    .line 3
    return p0
.end method

.method static synthetic access$500(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->aggregatePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    return-object p0
.end method

.method static synthetic access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->tryPromise()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private checkAddAllowed()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->aggregatePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "Adding promises is not allowed after finished adding"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private checkInEventLoop()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    const-string v1, "Must be called from EventExecutor thread"

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    throw v0
.end method

.method private tryPromise()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->cause:Ljava/lang/Throwable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->aggregatePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->trySuccess(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    return v0

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->aggregatePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 15
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 18
    move-result v0

    .line 19
    return v0
.end method


# virtual methods
.method public add(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->checkAddAllowed()V

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->checkInEventLoop()V

    .line 4
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->expectedCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->expectedCount:I

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->listener:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;

    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    return-void
.end method

.method public add(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->add(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    return-void
.end method

.method public varargs addAll([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 3

    .prologue
    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 3
    invoke-virtual {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->add(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public varargs addAll([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    check-cast p1, [Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->addAll([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    return-void
.end method

.method public finish(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "aggregatePromise"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->checkInEventLoop()V

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->aggregatePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 11
    if-nez v0, :cond_1

    .line 13
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->aggregatePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 15
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->doneCount:I

    .line 17
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->expectedCount:I

    .line 19
    if-ne p1, v0, :cond_0

    .line 21
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->tryPromise()Z

    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    const-string v0, "Already finished"

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1
.end method
