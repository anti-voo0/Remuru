.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;
.super Ljava/lang/Object;
.source "AbstractChannelHandlerContext.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "WriteTask"
.end annotation


# static fields
.field private static final ESTIMATE_TASK_SIZE_ON_SUBMIT:Z

.field private static final RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;",
            ">;"
        }
    .end annotation
.end field

.field private static final WRITE_TASK_OVERHEAD:I


# instance fields
.field private ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

.field private final handle:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;",
            ">;"
        }
    .end annotation
.end field

.field private msg:Ljava/lang/Object;

.field private promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field private size:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask$1;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->newPool(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 12
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.transport.estimateSizeOnSubmit"

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 18
    move-result v0

    .line 19
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ESTIMATE_TASK_SIZE_ON_SUBMIT:Z

    .line 21
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.transport.writeTaskSizeOverhead"

    .line 23
    const/16 v1, 0x20

    .line 25
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 28
    move-result v0

    .line 29
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->WRITE_TASK_OVERHEAD:I

    .line 31
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V

    return-void
.end method

.method private decrementPendingOutboundBytes()V
    .locals 3

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ESTIMATE_TASK_SIZE_ON_SUBMIT:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 7
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->access$1700(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->size:I

    .line 13
    const v2, 0x7fffffff

    .line 16
    and-int/2addr v1, v2

    .line 17
    int-to-long v1, v1

    .line 18
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->decrementPendingOutboundBytes(J)V

    .line 21
    :cond_0
    return-void
.end method

.method protected static init(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->msg:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 7
    sget-boolean p3, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ESTIMATE_TASK_SIZE_ON_SUBMIT:Z

    .line 9
    if-eqz p3, :cond_0

    .line 11
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->access$1700(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->estimatorHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 18
    move-result-object p3

    .line 19
    invoke-interface {p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;->size(Ljava/lang/Object;)I

    .line 22
    move-result p2

    .line 23
    sget p3, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->WRITE_TASK_OVERHEAD:I

    .line 25
    add-int/2addr p2, p3

    .line 26
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->size:I

    .line 28
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->access$1700(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 31
    move-result-object p1

    .line 32
    iget p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->size:I

    .line 34
    int-to-long p2, p2

    .line 35
    invoke-virtual {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->incrementPendingOutboundBytes(J)V

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->size:I

    .line 42
    :goto_0
    if-eqz p4, :cond_1

    .line 44
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->size:I

    .line 46
    const/high16 p2, -0x80000000

    .line 48
    or-int/2addr p1, p2

    .line 49
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->size:I

    .line 51
    :cond_1
    return-void
.end method

.method static newInstance(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;

    .line 9
    invoke-static {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->init(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V

    .line 12
    return-object v0
.end method

.method private recycle()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 4
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->msg:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;

    .line 10
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;->recycle(Ljava/lang/Object;)V

    .line 13
    return-void
.end method


# virtual methods
.method cancel()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->decrementPendingOutboundBytes()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->recycle()V

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->recycle()V

    .line 12
    throw v0
.end method

.method public run()V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->decrementPendingOutboundBytes()V

    .line 4
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->size:I

    .line 6
    if-ltz v0, :cond_0

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 10
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->msg:Ljava/lang/Object;

    .line 12
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeWrite(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 22
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->msg:Ljava/lang/Object;

    .line 24
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 26
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeWriteAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    :goto_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->recycle()V

    .line 32
    return-void

    .line 33
    :goto_1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;->recycle()V

    .line 36
    throw v0
.end method
