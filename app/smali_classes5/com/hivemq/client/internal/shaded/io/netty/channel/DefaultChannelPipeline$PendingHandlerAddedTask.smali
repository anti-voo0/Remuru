.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;
.source "DefaultChannelPipeline.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "PendingHandlerAddedTask"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 6
    return-void
.end method


# virtual methods
.method execute()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 15
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 17
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 20
    return-void

    .line 21
    :cond_0
    :try_start_0
    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return-void

    .line 25
    :catch_0
    move-exception v1

    .line 26
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 28
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 34
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 36
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 38
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->name()Ljava/lang/String;

    .line 41
    move-result-object v3

    .line 42
    filled-new-array {v0, v3, v1}, [Ljava/lang/Object;

    .line 45
    move-result-object v0

    .line 46
    const-string v1, "Can\'t invoke handlerAdded() as the EventExecutor {} rejected it, removing handler {}."

    .line 48
    invoke-interface {v2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 53
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 55
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 58
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 60
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->setRemoved()V

    .line 63
    return-void
.end method

.method public run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerAddedTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 8
    return-void
.end method
