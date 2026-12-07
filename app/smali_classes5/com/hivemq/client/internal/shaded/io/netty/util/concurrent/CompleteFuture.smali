.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractFuture;
.source "CompleteFuture.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractFuture<",
        "TV;>;"
    }
.end annotation


# instance fields
.field private final executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;


# direct methods
.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractFuture;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 6
    return-void
.end method


# virtual methods
.method public addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "listener"

    .line 7
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;

    .line 13
    invoke-static {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->notifyListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)V

    .line 16
    return-object p0
.end method

.method public varargs addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listeners"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, [Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;

    .line 9
    array-length v0, p1

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_1

    .line 13
    aget-object v2, p1, v1

    .line 15
    if-nez v2, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3, p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->notifyListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)V

    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :goto_1
    return-object p0
.end method

.method public await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0
.end method

.method public await(J)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 5
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/InterruptedException;

    invoke-direct {p1}, Ljava/lang/InterruptedException;-><init>()V

    throw p1
.end method

.method public await(JLjava/util/concurrent/TimeUnit;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/InterruptedException;

    invoke-direct {p1}, Ljava/lang/InterruptedException;-><init>()V

    throw p1
.end method

.method public awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public awaitUninterruptibly(J)Z
    .locals 0

    .prologue
    .line 2
    const/4 p1, 0x1

    return p1
.end method

.method public awaitUninterruptibly(JLjava/util/concurrent/TimeUnit;)Z
    .locals 0

    .prologue
    .line 3
    const/4 p1, 0x1

    return p1
.end method

.method public cancel(Z)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->executor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    return-object v0
.end method

.method public isCancellable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isCancelled()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isDone()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public varargs removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method
