.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;
.source "DefaultChannelProgressivePromise.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$FlushCheckpoint;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise<",
        "Ljava/lang/Void;",
        ">;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFlushPromiseNotifier$FlushCheckpoint;"
    }
.end annotation


# instance fields
.field private final channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field private checkpoint:J


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    return-void
.end method


# virtual methods
.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;"
        }
    .end annotation

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public varargs addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;"
        }
    .end annotation

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 1

    .prologue
    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object v0
.end method

.method protected checkDeadLock()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isRegistered()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->checkDeadLock()V

    .line 14
    :cond_0
    return-void
.end method

.method protected executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public flushCheckpoint()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->checkpoint:J

    return-wide v0
.end method

.method public flushCheckpoint(J)V
    .locals 0

    .prologue
    .line 2
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->checkpoint:J

    return-void
.end method

.method public isVoid()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public promise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic promise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->promise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;"
        }
    .end annotation

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public varargs removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;"
        }
    .end annotation

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public setProgress(JJ)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->setProgress(JJ)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic setProgress(JJ)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setProgress(JJ)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0

    .prologue
    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 0

    .prologue
    .line 3
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 4
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;

    return-object p0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 1

    .prologue
    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method

.method public trySuccess()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->trySuccess(Ljava/lang/Object;)Z

    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public unvoid()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic unvoid()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;->unvoid()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    move-result-object v0

    return-object v0
.end method
